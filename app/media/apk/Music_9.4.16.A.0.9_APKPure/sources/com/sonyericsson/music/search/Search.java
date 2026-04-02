package com.sonyericsson.music.search;

import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.ArtistImageUtils;
import com.sonyericsson.music.search.SearchConstants;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class Search {
    private static final String DELIMITERS = "[-\\., ]+";
    private Matcher mAfterDelimiterMatcher;
    private int mAlbumCol;
    private int mAlbumIdCol;
    private Matcher mAllTokensAnywhereMatcher;
    private Matcher mAnywhereMatcher;
    private int mArtistCol;
    private int mArtistIdCol;
    private int mContentIdCol;
    private Cursor mCursor;
    private Matcher mStartMatcher;
    private int mTitleCol;

    private Search(Cursor cursor) {
        this.mCursor = cursor;
    }

    private void addSearchResult(SearchResult searchResult, SearchConstants.Type type, String str, String str2, String str3, String str4, String str5, long j, Uri uri) {
        SearchConstants.Priority priority;
        SearchConstants.Priority priority2 = SearchConstants.Priority.NO_MATCH;
        if (this.mStartMatcher.reset(str).find()) {
            priority = SearchConstants.Priority.VERY_HIGH;
        } else if (this.mAfterDelimiterMatcher.reset(str).find()) {
            priority = SearchConstants.Priority.HIGH;
        } else {
            if (!this.mAnywhereMatcher.reset(str).find()) {
                if (!this.mStartMatcher.reset(str2).find()) {
                    Matcher matcher = this.mAllTokensAnywhereMatcher;
                    if (!matcher.reset(denull(str3) + denull(str4) + denull(str5)).find()) {
                        if (!this.mAfterDelimiterMatcher.reset(str2).find()) {
                            priority = this.mAnywhereMatcher.reset(str2).find() ? SearchConstants.Priority.VERY_LOW : priority2;
                        }
                    }
                }
                priority = SearchConstants.Priority.MEDIUM;
            }
            priority = SearchConstants.Priority.LOW;
        }
        if (priority != priority2) {
            searchResult.add(new SearchItem(type, SearchConstants.Source.MEDIA_STORE, j, uri, str4, str3, str5, priority.value()));
        }
    }

    private void cacheColumnIndices(Cursor cursor) {
        this.mContentIdCol = cursor.getColumnIndex("_id");
        this.mArtistIdCol = cursor.getColumnIndex("artist_id");
        this.mAlbumIdCol = cursor.getColumnIndex("album_id");
        this.mArtistCol = cursor.getColumnIndex("artist");
        this.mAlbumCol = cursor.getColumnIndex("album");
        this.mTitleCol = cursor.getColumnIndex("title");
    }

    private static String denull(String str) {
        return str == null ? GoogleAnalyticsConstants.EMPTY_LABEL : str;
    }

    public static Search prepare(Cursor cursor) {
        return new Search(cursor);
    }

    private void searchRow(Cursor cursor, SearchQueryResult searchQueryResult) {
        String string = cursor.getString(this.mAlbumCol);
        String string2 = cursor.getString(this.mArtistCol);
        String string3 = cursor.getString(this.mTitleCol);
        long j = cursor.getLong(this.mArtistIdCol);
        long j2 = cursor.getLong(this.mAlbumIdCol);
        long j3 = cursor.getLong(this.mContentIdCol);
        boolean find = this.mAnywhereMatcher.reset(string2).find();
        boolean find2 = this.mAnywhereMatcher.reset(string).find();
        boolean find3 = this.mAnywhereMatcher.reset(string3).find();
        if (find) {
            addSearchResult(searchQueryResult, SearchConstants.Type.ARTIST, denull(string2), GoogleAnalyticsConstants.EMPTY_LABEL, null, string2, null, j, ArtistImageUtils.getArtistArtUri(string2));
        }
        if (find2 || find) {
            addSearchResult(searchQueryResult, SearchConstants.Type.ALBUM, denull(string), denull(string2), string, string2, null, j2, AlbumArtUtils.getAlbumArtUri(string2, string));
        }
        if (find3 || find2 || find) {
            addSearchResult(searchQueryResult, SearchConstants.Type.TRACK, denull(string3), denull(string2), string, string2, string3, j3, AlbumArtUtils.getAlbumArtUri(string2, string));
        }
    }

    public SearchQueryResult execute(String str, SearchCancelCallback searchCancelCallback) {
        SearchQueryResult searchQueryResult = new SearchQueryResult();
        if (this.mCursor != null && !TextUtils.isEmpty(str)) {
            String quote = Pattern.quote(str);
            this.mStartMatcher = Pattern.compile("^" + quote, 2).matcher(GoogleAnalyticsConstants.EMPTY_LABEL);
            this.mAfterDelimiterMatcher = Pattern.compile(DELIMITERS + quote, 2).matcher(GoogleAnalyticsConstants.EMPTY_LABEL);
            this.mAnywhereMatcher = Pattern.compile(quote, 2).matcher(GoogleAnalyticsConstants.EMPTY_LABEL);
            this.mAllTokensAnywhereMatcher = Pattern.compile("(?=.*\\Q" + str.replaceAll(DELIMITERS, "\\\\E)(?=.*\\\\Q") + "\\E)", 2).matcher(GoogleAnalyticsConstants.EMPTY_LABEL);
            cacheColumnIndices(this.mCursor);
            try {
                if (this.mCursor.moveToFirst()) {
                    do {
                        searchRow(this.mCursor, searchQueryResult);
                        if (!this.mCursor.moveToNext()) {
                            break;
                        }
                    } while (!searchCancelCallback.isCancelled());
                }
            } finally {
                this.mCursor.close();
                this.mCursor = null;
            }
        }
        return searchQueryResult;
    }
}
