package com.sonyericsson.music.proxyservice.mediabrowser;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import androidx.media.MediaBrowserServiceCompat;
import com.sonyericsson.music.common.MediaStoreUriMatcher;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.proxyservice.mediabrowser.PackageValidator;
import com.sonyericsson.music.proxyservice.mediabrowser.QueryAlbumsRunnable;
import com.sonyericsson.music.proxyservice.mediabrowser.QueryArtistsRunnable;
import com.sonyericsson.music.proxyservice.mediabrowser.QueryPlaylistsRunnable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class MediaBrowserHelper {
    private static final String ROOT = "com.sonyericsson.music.mediabrowser.root";
    private static final String ROOT_FULL_LIBRARY_BROWSE = "com.sonyericsson.music.mediabrowser.root.full_library_browse";
    private Context mContext;
    private PackageValidator mPackageValidator;
    private Handler mQueryHandler;

    public MediaBrowserHelper(Context context) {
        this.mContext = context;
        HandlerThread handlerThread = new HandlerThread("QueryThread");
        handlerThread.start();
        this.mQueryHandler = new Handler(handlerThread.getLooper());
        this.mPackageValidator = new PackageValidator(this.mContext);
    }

    private List<MediaBrowserCompat.MediaItem> createCategoriesForRoot(boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getCategoryDescription(MusicLibraryCategory.RECENTLY_PLAYED, false));
        arrayList.add(getCategoryDescription(MusicLibraryCategory.PLAYLISTS, z));
        arrayList.add(getCategoryDescription(MusicLibraryCategory.ARTISTS, z));
        arrayList.add(getCategoryDescription(MusicLibraryCategory.ALBUMS, z));
        arrayList.add(z ? getCategoryDescription(MusicLibraryCategory.TRACKS_BROWSABLE, true) : getCategoryDescription(MusicLibraryCategory.TRACKS_NON_BROWSABLE, false));
        return arrayList;
    }

    private MediaBrowserCompat.MediaItem getCategoryDescription(MusicLibraryCategory musicLibraryCategory, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("android.media.extra.BT_FOLDER_TYPE", musicLibraryCategory.getBluetoothCategoryType());
        return new MediaBrowserCompat.MediaItem(new MediaDescriptionCompat.Builder().setMediaId(musicLibraryCategory.getMediaBrowserId(z)).setMediaUri(musicLibraryCategory.getMediaBrowserIdAsUri(z)).setTitle(this.mContext.getString(musicLibraryCategory.getNameResourceId())).setIconUri(null).setExtras(bundle).build(), musicLibraryCategory.isBrowsable() ? 1 : 2);
    }

    private void getLibraryContainerChildren(String str, MediaBrowserServiceCompat.Result result) {
        Runnable queryArtistAlbumsRunnable;
        if (SmartPlaylistUtils.SmartPlaylistType.getSmartPlaylistType(Uri.parse(str)) != null) {
            result.detach();
            queryArtistAlbumsRunnable = new QuerySmartPlaylistTracksRunnable(this.mContext, str, result);
        } else {
            int uriType = MediaStoreUriMatcher.getUriType(Uri.parse(str));
            if (uriType == 1) {
                result.detach();
                queryArtistAlbumsRunnable = new QueryArtistsRunnable.QueryArtistAlbumsRunnable(this.mContext, str, result);
            } else if (uriType == 2) {
                result.detach();
                queryArtistAlbumsRunnable = new QueryAlbumsRunnable.QueryAlbumTracksRunnable(this.mContext, str, result);
            } else if (uriType != 10) {
                result.sendResult(null);
                return;
            } else {
                result.detach();
                queryArtistAlbumsRunnable = new QueryPlaylistsRunnable.QueryPlaylistTracksRunnable(this.mContext, str, result);
            }
        }
        this.mQueryHandler.post(queryArtistAlbumsRunnable);
    }

    private boolean getRootCategoryChildren(String str, MediaBrowserServiceCompat.Result result) {
        Runnable queryTracksRunnable;
        Runnable queryAlbumsRunnable;
        if (str.equalsIgnoreCase(ROOT) || str.equalsIgnoreCase(ROOT_FULL_LIBRARY_BROWSE)) {
            result.sendResult(createCategoriesForRoot(str.equalsIgnoreCase(ROOT_FULL_LIBRARY_BROWSE)));
        } else {
            if (MusicLibraryCategory.RECENTLY_PLAYED.equals(str)) {
                result.detach();
                queryTracksRunnable = new QueryRecentlyPlayedRunnable(this.mContext, result);
            } else {
                if (MusicLibraryCategory.PLAYLISTS.equals(str)) {
                    result.detach();
                    queryAlbumsRunnable = new QueryPlaylistsRunnable(this.mContext, result, MusicLibraryCategory.isFullLibraryBrowse(str));
                } else if (MusicLibraryCategory.ARTISTS.equals(str)) {
                    result.detach();
                    queryAlbumsRunnable = new QueryArtistsRunnable(this.mContext, result, MusicLibraryCategory.isFullLibraryBrowse(str));
                } else if (MusicLibraryCategory.ALBUMS.equals(str)) {
                    result.detach();
                    queryAlbumsRunnable = new QueryAlbumsRunnable(this.mContext, result, MusicLibraryCategory.isFullLibraryBrowse(str));
                } else if (!MusicLibraryCategory.TRACKS_BROWSABLE.equals(str)) {
                    return false;
                } else {
                    result.detach();
                    queryTracksRunnable = new QueryTracksRunnable(this.mContext, result);
                }
                this.mQueryHandler.post(queryAlbumsRunnable);
            }
            this.mQueryHandler.post(queryTracksRunnable);
        }
        return true;
    }

    public MediaBrowserServiceCompat.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
        if (PermissionUtils.isReadStoragePermissionGranted(this.mContext)) {
            PackageValidator.CallerAllowanceInfo isCallerAllowed = this.mPackageValidator.isCallerAllowed(this.mContext, str, i);
            if (isCallerAllowed.usageAllowed) {
                if (!MusicUtils.SUPPORT_SDK_R_API || bundle == null || !bundle.getBoolean("android.service.media.extra.RECENT")) {
                    return new MediaBrowserServiceCompat.BrowserRoot(isCallerAllowed.fullLibraryBrowseAllowed ? ROOT_FULL_LIBRARY_BROWSE : ROOT, null);
                }
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("android.service.media.extra.RECENT", true);
                return new MediaBrowserServiceCompat.BrowserRoot(SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED.getContainerUri().toString(), bundle2);
            }
            return null;
        }
        return null;
    }

    public void onLoadChildren(String str, MediaBrowserServiceCompat.Result result) {
        if (getRootCategoryChildren(str, result)) {
            return;
        }
        getLibraryContainerChildren(str, result);
    }

    public void release() {
        this.mQueryHandler.removeCallbacksAndMessages(null);
        this.mQueryHandler.getLooper().quit();
    }
}
