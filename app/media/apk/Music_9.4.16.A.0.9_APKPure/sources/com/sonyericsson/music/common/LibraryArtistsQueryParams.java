package com.sonyericsson.music.common;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.sonyericsson.music.R;
import com.sonyericsson.music.library.ArtistsCursorWrapper;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public final class LibraryArtistsQueryParams {
    private static final String ARTISTS_SORT_ORDER = "replace(artist, '<unknown>', 'unknown_artist') COLLATE NOCASE";
    private static final String[] AUDIO_COLUMNS = {"replace(artist, \"<unknown>\", \"unknown_artist\") AS artist", "_id", "title"};
    private static final String[] AUDIO_COLUMNS_FROM_Q = {"artist", "_id", "title"};
    private static final String[] ARTISTS_COLUMNS = {"_id", "replace(artist, \"<unknown>\", \"unknown_artist\")", ArtistsCursorWrapper.NUMBER_OF_TRACKS_COLUMN};
    private static final String[] ARTISTS_COLUMNS_FROM_Q = {"_id", "artist", ArtistsCursorWrapper.NUMBER_OF_TRACKS_COLUMN};

    private LibraryArtistsQueryParams() {
    }

    public static String[] getArtistsColumns(Context context) {
        return Build.VERSION.SDK_INT >= 29 ? getLocalizedColumns(context, ARTISTS_COLUMNS_FROM_Q) : getLocalizedColumns(context, ARTISTS_COLUMNS);
    }

    public static String[] getAudioColumns(Context context) {
        return Build.VERSION.SDK_INT >= 29 ? getLocalizedColumns(context, AUDIO_COLUMNS_FROM_Q) : getLocalizedColumns(context, AUDIO_COLUMNS);
    }

    private static String[] getLocalizedColumns(Context context, String[] strArr) {
        return StringUtils.getLocalizedStringArray(context.getString(R.string.music_library_unknown_artist_txt), DBUtils.UNKNOWN_ARTIST_SUBSTITUTION_STRING, strArr);
    }

    public static String getSelection() {
        return null;
    }

    public static String[] getSelectionArgs() {
        return null;
    }

    public static String getSortOrder(Context context) {
        return ARTISTS_SORT_ORDER.replaceAll(DBUtils.UNKNOWN_ARTIST_SUBSTITUTION_STRING, context.getString(R.string.music_library_unknown_artist_txt));
    }

    public static Uri getUri() {
        return MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI;
    }
}
