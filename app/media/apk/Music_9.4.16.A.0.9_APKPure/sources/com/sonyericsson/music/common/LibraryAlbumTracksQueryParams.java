package com.sonyericsson.music.common;

import android.net.Uri;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public final class LibraryAlbumTracksQueryParams {
    private static final String[] COLUMNS = {"_id", "title", "artist", "artist_id", "album", "duration", "_data", "track"};

    private LibraryAlbumTracksQueryParams() {
    }

    public static String[] getColumns() {
        return COLUMNS;
    }

    public static String getSelection(long j) {
        return DBUtils.getAlbumTracksSelection(j);
    }

    public static String[] getSelectionArgs() {
        return null;
    }

    public static String getSortOrder() {
        return "track, title COLLATE NOCASE";
    }

    public static Uri getUri() {
        return MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI;
    }
}
