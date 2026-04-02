package com.sonyericsson.music.proxyservice.mediabrowser;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import androidx.media.MediaBrowserServiceCompat;
import com.sonyericsson.music.common.LibraryTracksQueryParams;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.StringUtils;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class QueryTracksRunnable extends QueryRunnable {
    /* JADX INFO: Access modifiers changed from: package-private */
    public QueryTracksRunnable(Context context, MediaBrowserServiceCompat.Result result) {
        super(context, result, false);
    }

    @Override // com.sonyericsson.music.proxyservice.mediabrowser.QueryRunnable
    List<MediaBrowserCompat.MediaItem> getMediaItems() {
        int i = 0;
        if (PermissionUtils.isPermissionGranted(this.mAppContext, PermissionUtils.getStoragePermissionString(false))) {
            ArrayList arrayList = new ArrayList();
            Cursor query = this.mAppContext.getContentResolver().query(LibraryTracksQueryParams.getUri(), LibraryTracksQueryParams.getColumns(), LibraryTracksQueryParams.getSelection(), LibraryTracksQueryParams.getSelectionArgs(), LibraryTracksQueryParams.getSortOrder());
            if (query != null) {
                try {
                    int columnIndex = query.getColumnIndex("title");
                    int columnIndex2 = query.getColumnIndex("artist");
                    while (query.moveToNext()) {
                        String string = query.getString(columnIndex);
                        String replaceUnknownArtistWithLocalizedString = StringUtils.replaceUnknownArtistWithLocalizedString(this.mAppContext, query.getString(columnIndex2));
                        Bundle bundle = new Bundle();
                        bundle.putLong("android.media.extra.BT_FOLDER_TYPE", 1L);
                        int i2 = i + 1;
                        Uri build = MediaBrowserId.build(MusicLibraryCategory.TRACKS_BROWSABLE.getMediaBrowserIdAsUri(), i);
                        arrayList.add(new MediaBrowserCompat.MediaItem(new MediaDescriptionCompat.Builder().setMediaId(build.toString()).setMediaUri(build).setTitle(string).setSubtitle(replaceUnknownArtistWithLocalizedString).setIconUri(null).setExtras(bundle).build(), 2));
                        i = i2;
                    }
                } finally {
                    query.close();
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.sonyericsson.music.proxyservice.mediabrowser.QueryRunnable
    public /* bridge */ /* synthetic */ boolean isBrowsable() {
        return super.isBrowsable();
    }

    @Override // com.sonyericsson.music.proxyservice.mediabrowser.QueryRunnable, java.lang.Runnable
    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }
}
