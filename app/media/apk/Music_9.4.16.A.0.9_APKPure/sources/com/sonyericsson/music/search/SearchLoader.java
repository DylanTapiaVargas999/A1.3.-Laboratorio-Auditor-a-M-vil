package com.sonyericsson.music.search;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.sonyericsson.music.common.BackgroundLoader;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SearchLoader extends BackgroundLoader<SearchResult> implements SearchCancelCallback {
    private final Handler mHandler;
    private ContentObserver mMediaStoreObserver;
    private final String mQuery;
    private ContentObserver mSearchHistoryObserver;
    private static final Uri SEARCH_HISTORY_URI = MusicInfoStore.SearchHistoryTable.getContentUri();
    private static final String[] MEDIASTORE_COLUMNS = {"_id", "artist_id", "album_id", "title", "artist", "album"};

    public SearchLoader(Context context, String str) {
        super(context);
        this.mHandler = new Handler();
        this.mQuery = str;
    }

    private String sanitizeString(String str) {
        return str.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_").replace("'", "\\'");
    }

    @Override // com.sonyericsson.music.common.BackgroundLoader
    public void close(SearchResult searchResult) {
    }

    @Override // com.sonyericsson.music.search.SearchCancelCallback
    public boolean isCancelled() {
        return isLoadInBackgroundCanceled();
    }

    @Override // com.sonyericsson.music.common.BackgroundLoader, androidx.loader.content.AsyncTaskLoader
    public SearchResult loadInBackground() {
        String sanitizeString;
        String str;
        Context context = getContext();
        if (PermissionUtils.isReadStoragePermissionGranted(context)) {
            ContentResolver contentResolver = context.getContentResolver();
            if (TextUtils.isEmpty(this.mQuery)) {
                return SearchHistory.fetch(contentResolver, this).crop(10);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                sanitizeString = sanitizeString(this.mQuery).trim();
                str = "title||album||artist LIKE ? ESCAPE '\\'";
            } else {
                sanitizeString = sanitizeString(MusicInfoStore.Audio.keyFor(this.mQuery));
                str = "title_key||album_key||artist_key LIKE ? ESCAPE '\\'";
            }
            String str2 = str;
            return Search.prepare(contentResolver.query(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, MEDIASTORE_COLUMNS, str2, new String[]{"%" + sanitizeString + "%"}, null)).execute(this.mQuery.trim(), this).crop(10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.common.BackgroundLoader, androidx.loader.content.Loader
    public void onReset() {
        super.onReset();
        ContentResolver contentResolver = getContext().getContentResolver();
        ContentObserver contentObserver = this.mMediaStoreObserver;
        if (contentObserver != null) {
            contentResolver.unregisterContentObserver(contentObserver);
            this.mMediaStoreObserver = null;
        }
        ContentObserver contentObserver2 = this.mSearchHistoryObserver;
        if (contentObserver2 != null) {
            contentResolver.unregisterContentObserver(contentObserver2);
            this.mSearchHistoryObserver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.common.BackgroundLoader, androidx.loader.content.Loader
    public void onStartLoading() {
        ContentResolver contentResolver = getContext().getContentResolver();
        if (this.mMediaStoreObserver == null) {
            ContentObserver contentObserver = new ContentObserver(this.mHandler) { // from class: com.sonyericsson.music.search.SearchLoader.1
                @Override // android.database.ContentObserver
                public void onChange(boolean z) {
                    onChange(z, null);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean z, Uri uri) {
                    SearchLoader.this.onContentChanged();
                }
            };
            this.mMediaStoreObserver = contentObserver;
            contentResolver.registerContentObserver(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, false, contentObserver);
        }
        if (this.mSearchHistoryObserver == null) {
            ContentObserver contentObserver2 = new ContentObserver(this.mHandler) { // from class: com.sonyericsson.music.search.SearchLoader.2
                @Override // android.database.ContentObserver
                public void onChange(boolean z) {
                    onChange(z, null);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean z, Uri uri) {
                    SearchResult searchResult = (SearchResult) SearchLoader.this.getCachedData();
                    if (searchResult == null || !searchResult.hasHistoryData()) {
                        return;
                    }
                    SearchLoader.this.onContentChanged();
                }
            };
            this.mSearchHistoryObserver = contentObserver2;
            contentResolver.registerContentObserver(SEARCH_HISTORY_URI, true, contentObserver2);
        }
        super.onStartLoading();
    }
}
