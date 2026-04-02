package com.sonyericsson.music.proxyservice.mediabrowser;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextUtils;
import androidx.media.MediaBrowserServiceCompat;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.landingpage.provider.RecentlyPlayedStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
class QueryRecentlyPlayedRunnable extends QueryRunnable {
    private static final int MAX_NBR_OF_ITEMS_IN_CATEGORY = 10;

    /* JADX INFO: Access modifiers changed from: package-private */
    public QueryRecentlyPlayedRunnable(Context context, MediaBrowserServiceCompat.Result result) {
        super(context, result, false);
    }

    private long getBluetoothCategory(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return i != 5 ? 0L : 4L;
                    }
                    return 1L;
                }
                return 3L;
            }
            return 2L;
        }
        return 5L;
    }

    private String getDisplaySubTitle(int i, String str) {
        Context context;
        int i2;
        if (i == 1) {
            context = this.mAppContext;
            i2 = R.string.music_playlist_type;
        } else if (i == 2) {
            String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(this.mAppContext, str);
            if (!TextUtils.isEmpty(replaceUnknownArtistWithLocalizedString)) {
                return replaceUnknownArtistWithLocalizedString;
            }
            context = this.mAppContext;
            i2 = R.string.music_album_type;
        } else if (i == 3) {
            context = this.mAppContext;
            i2 = R.string.music_artist_type;
        } else if (i == 4) {
            context = this.mAppContext;
            i2 = R.string.music_folder_type;
        } else if (i != 5) {
            return GoogleAnalyticsConstants.EMPTY_LABEL;
        } else {
            context = this.mAppContext;
            i2 = R.string.music_genre_type;
        }
        return context.getString(i2);
    }

    private String getDisplayTitle(int i, String str) {
        return i != 2 ? i != 3 ? str : StringUtils.replaceUnknownArtistWithLocalizedString(this.mAppContext, str) : StringUtils.replaceUnknownAlbumWithLocalizedString(this.mAppContext, str);
    }

    @Override // com.sonyericsson.music.proxyservice.mediabrowser.QueryRunnable
    List<MediaBrowserCompat.MediaItem> getMediaItems() {
        Cursor cursor;
        Object obj;
        Object obj2 = null;
        if (PermissionUtils.isPermissionGranted(this.mAppContext, PermissionUtils.getStoragePermissionString(false))) {
            ArrayList arrayList = new ArrayList();
            Cursor query = this.mAppContext.getContentResolver().query(RecentlyPlayedStore.setMaxNumberOfItems(RecentlyPlayedStore.getRecentlyPlayedContentUri(this.mAppContext), 10), null, null, null, "timestamp DESC");
            if (query != null) {
                try {
                    int columnIndex = query.getColumnIndex("type");
                    int columnIndex2 = query.getColumnIndex(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TITLE);
                    int columnIndex3 = query.getColumnIndex(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_SUB_TITLE);
                    int columnIndex4 = query.getColumnIndex("container_uri");
                    while (query.moveToNext()) {
                        int i = query.getInt(columnIndex);
                        String displayTitle = getDisplayTitle(i, query.getString(columnIndex2));
                        String displaySubTitle = getDisplaySubTitle(i, query.getString(columnIndex3));
                        String string = query.getString(columnIndex4);
                        if (string != null) {
                            Bundle bundle = new Bundle();
                            cursor = query;
                            try {
                                bundle.putLong("android.media.extra.BT_FOLDER_TYPE", getBluetoothCategory(i));
                                Uri build = MediaBrowserId.build(string, 0);
                                obj = null;
                                arrayList.add(new MediaBrowserCompat.MediaItem(new MediaDescriptionCompat.Builder().setMediaId(build.toString()).setMediaUri(build).setTitle(displayTitle).setSubtitle(displaySubTitle).setIconUri(null).setExtras(bundle).build(), 2));
                            } catch (Throwable th) {
                                th = th;
                                cursor.close();
                                throw th;
                            }
                        } else {
                            cursor = query;
                            obj = obj2;
                        }
                        obj2 = obj;
                        query = cursor;
                    }
                    query.close();
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                }
            }
            return arrayList;
        }
        return null;
    }
}
