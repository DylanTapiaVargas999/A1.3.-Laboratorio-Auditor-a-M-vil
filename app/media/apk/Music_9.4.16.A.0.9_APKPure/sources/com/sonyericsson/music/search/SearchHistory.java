package com.sonyericsson.music.search;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.AsyncTask;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.ArtistImageUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.search.SearchConstants;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
/* loaded from: classes.dex */
public class SearchHistory {
    private static final Executor EXECUTOR = Executors.newSingleThreadExecutor();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.search.SearchHistory$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type;

        static {
            int[] iArr = new int[SearchConstants.Type.values().length];
            $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type = iArr;
            try {
                iArr[SearchConstants.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[SearchConstants.Type.TRACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[SearchConstants.Type.ARTIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    private static class DeleteTask extends AsyncTask<Context, Void, Boolean> {
        private final SearchItem mItem;

        public DeleteTask(SearchItem searchItem) {
            this.mItem = searchItem;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(Context... contextArr) {
            boolean z = false;
            if (contextArr != null && SearchHistory.delete(contextArr[0], this.mItem)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
        }
    }

    /* loaded from: classes.dex */
    private static class InsertTask extends AsyncTask<Context, Void, Boolean> {
        private final SearchItem mItem;

        public InsertTask(SearchItem searchItem) {
            this.mItem = searchItem;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(Context... contextArr) {
            boolean z = false;
            if (contextArr != null && SearchHistory.insert(contextArr[0], this.mItem)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean bool) {
        }
    }

    private SearchHistory() {
    }

    public static boolean delete(Context context, SearchItem searchItem) {
        return context.getContentResolver().delete(MusicInfoStore.SearchHistoryTable.getContentUri(), "content_id = ? AND source = ? AND type = ?", new String[]{String.valueOf(searchItem.getContentId()), String.valueOf(searchItem.getSource().toTableSource().id()), String.valueOf(searchItem.getType().toTableType().id())}) > 0;
    }

    public static void deleteAsync(Context context, SearchItem searchItem) {
        new DeleteTask(searchItem).executeOnExecutor(EXECUTOR, context.getApplicationContext());
    }

    public static SearchResult fetch(ContentResolver contentResolver, SearchCancelCallback searchCancelCallback) {
        Cursor query = contentResolver.query(MusicInfoStore.SearchHistoryTable.getContentUri(), null, null, null, "date_updated DESC");
        SearchHistoryResult searchHistoryResult = new SearchHistoryResult();
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    do {
                        searchHistoryResult.add(itemFromCursor(query));
                        if (!query.moveToNext()) {
                            break;
                        }
                    } while (!searchCancelCallback.isCancelled());
                }
            } finally {
                query.close();
            }
        }
        return searchHistoryResult;
    }

    public static boolean insert(Context context, SearchItem searchItem) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put(MusicInfoStore.SearchHistoryTable.Columns.CONTENT_ID, String.valueOf(searchItem.getContentId()));
        contentValues.put("type", Integer.valueOf(searchItem.getType().toTableType().id()));
        contentValues.put("source", Integer.valueOf(searchItem.getSource().toTableSource().id()));
        contentValues.put("track", prepare(searchItem.getTrackName()));
        contentValues.put("artist", prepare(searchItem.getArtistName()));
        contentValues.put("album", prepare(searchItem.getAlbumName()));
        contentValues.put("date_updated", Long.valueOf(System.currentTimeMillis()));
        return contentResolver.insert(MusicInfoStore.SearchHistoryTable.getContentUri(), contentValues) != null;
    }

    public static void insertAsync(Context context, SearchItem searchItem) {
        new InsertTask(searchItem).executeOnExecutor(EXECUTOR, context.getApplicationContext());
    }

    private static SearchItem itemFromCursor(Cursor cursor) {
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(MusicInfoStore.SearchHistoryTable.Columns.CONTENT_ID);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("type");
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("source");
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("track");
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("artist");
        int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("album");
        long j = cursor.getLong(columnIndexOrThrow);
        SearchConstants.Type fromTableType = SearchConstants.Type.fromTableType(MusicInfoStore.SearchHistoryTable.Type.getType(cursor.getInt(columnIndexOrThrow2)));
        SearchConstants.Source fromTableSource = SearchConstants.Source.fromTableSource(MusicInfoStore.SearchHistoryTable.Source.getSource(cursor.getInt(columnIndexOrThrow3)));
        String string = cursor.getString(columnIndexOrThrow5);
        String string2 = cursor.getString(columnIndexOrThrow6);
        String string3 = cursor.getString(columnIndexOrThrow4);
        int value = SearchConstants.Priority.VERY_LOW.value();
        int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$search$SearchConstants$Type[fromTableType.ordinal()];
        return new SearchItem(fromTableType, fromTableSource, j, (i == 1 || i == 2) ? AlbumArtUtils.getAlbumArtUri(string, string2) : i != 3 ? null : ArtistImageUtils.getArtistArtUri(string), string, string2, string3, value);
    }

    private static String prepare(String str) {
        return str != null ? str : GoogleAnalyticsConstants.EMPTY_LABEL;
    }
}
