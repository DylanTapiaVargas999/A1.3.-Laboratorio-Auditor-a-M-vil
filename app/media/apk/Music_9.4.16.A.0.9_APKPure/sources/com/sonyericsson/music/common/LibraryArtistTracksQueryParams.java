package com.sonyericsson.music.common;

import android.net.Uri;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public final class LibraryArtistTracksQueryParams {
    private LibraryArtistTracksQueryParams() {
    }

    public static String[] getColumns(boolean z) {
        return DBUtils.getAllTracksProjection(z);
    }

    public static String getSelection(long j) {
        return DBUtils.getArtistAllTracksSelection(j);
    }

    public static String[] getSelectionArgs() {
        return null;
    }

    public static String getSortOrder() {
        return "title COLLATE NOCASE";
    }

    public static Uri getUri() {
        return MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI;
    }
}
