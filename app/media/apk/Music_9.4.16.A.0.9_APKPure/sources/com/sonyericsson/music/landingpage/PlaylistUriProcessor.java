package com.sonyericsson.music.landingpage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.sonyericsson.music.landingpage.LandingPageCategoryAdapter;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
/* loaded from: classes.dex */
class PlaylistUriProcessor implements LandingPageCategoryAdapter.AsyncUriProcessor {
    private final Uri mPlaylistArtStoreUri;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlaylistUriProcessor(Uri uri) {
        this.mPlaylistArtStoreUri = uri;
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageCategoryAdapter.AsyncUriProcessor
    public Uri getImageUri(Context context) {
        String string;
        Uri uri = null;
        uri = null;
        uri = null;
        uri = null;
        Cursor cursor = null;
        uri = null;
        if (context != null && this.mPlaylistArtStoreUri != null) {
            try {
                Cursor query = context.getContentResolver().query(this.mPlaylistArtStoreUri, new String[]{PlaylistArtStore.Columns.ART_URI}, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst() && (string = query.getString(query.getColumnIndexOrThrow(PlaylistArtStore.Columns.ART_URI))) != null) {
                            uri = Uri.parse(string);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (query != null) {
                    query.close();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return uri;
    }

    @Override // com.sonyericsson.music.landingpage.LandingPageCategoryAdapter.AsyncUriProcessor
    public Uri getProcessingUri() {
        return this.mPlaylistArtStoreUri;
    }
}
