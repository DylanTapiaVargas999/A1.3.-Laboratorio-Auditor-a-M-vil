package com.sonyericsson.music.common;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
import com.sonymobile.music.common.ThreadingUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class FolderUtils {
    private static final String EXTERNAL_MEDIA = "external";
    private static final String[] FOLDER_AUDIO_PROJECTION = {"_id", "title", "album", "artist", "_data", "duration", "album_id", "artist_id", "_display_name"};
    private static final String[] FOLDER_FILES_PROJECTION = {"_id", "_data", "title", MusicInfoStore.CloudFiles.PARENT_PATH};
    private static final String[] FOLDER_FILES_PROJECTION_FROM_R = {"_id", "_data", "title", "bucket_id"};
    public static final String SLASH = "/";
    private static final String SORT_ORDER_AUDIO = "_data COLLATE NOCASE";
    private static final String SORT_ORDER_FILES = "_data COLLATE NOCASE";

    private FolderUtils() {
    }

    public static Cursor getAllAudioFiles(ContentResolver contentResolver, String[] strArr) {
        return contentResolver.query(MusicInfoStore.Files.getContentUri("external"), strArr, "media_type=?", new String[]{String.valueOf(2)}, "_data COLLATE NOCASE");
    }

    public static Cursor getAllTracks(ContentResolver contentResolver) {
        return contentResolver.query(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, FOLDER_AUDIO_PROJECTION, null, null, "_data COLLATE NOCASE");
    }

    public static HashMap<Integer, List<Object>> getAllTracksIds(ContentResolver contentResolver) {
        Throwable th;
        Cursor cursor;
        HashMap<Integer, List<Object>> hashMap = null;
        try {
            cursor = getAllTracks(contentResolver);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        hashMap = new HashMap<>();
                        int columnIndex = cursor.getColumnIndex("_id");
                        do {
                            hashMap.put(Integer.valueOf(cursor.getInt(columnIndex)), newAudioRow(cursor));
                        } while (cursor.moveToNext());
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return hashMap;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    public static Cursor getAudioFilesFromFolder(ContentResolver contentResolver, String str) {
        Cursor cursor;
        try {
            cursor = getAllTracks(contentResolver);
        } catch (Throwable th) {
            th = th;
            cursor = null;
        }
        try {
            Cursor audioItemsFromFolder = getAudioItemsFromFolder(contentResolver, str, cursor);
            if (cursor != null) {
                cursor.close();
            }
            return audioItemsFromFolder;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public static Cursor getAudioFilesFromFolder(HashMap<Integer, List<Integer>> hashMap, HashMap<Integer, List<Object>> hashMap2, String str) {
        List<Integer> list;
        MatrixCursor matrixCursor = new MatrixCursor(FOLDER_AUDIO_PROJECTION);
        if (hashMap != null && hashMap.size() > 0 && hashMap2 != null && hashMap2.size() > 0) {
            try {
                list = hashMap.get(Integer.valueOf(Integer.parseInt(str)));
            } catch (NumberFormatException unused) {
                list = null;
            }
            if (list != null && list.size() > 0) {
                for (Integer num : list) {
                    List<Object> list2 = hashMap2.get(num);
                    if (list2 != null) {
                        matrixCursor.addRow(list2);
                    }
                }
            }
        }
        return matrixCursor;
    }

    private static Cursor getAudioItemsFromFolder(ContentResolver contentResolver, String str, Cursor cursor) {
        MatrixCursor matrixCursor = new MatrixCursor(FOLDER_AUDIO_PROJECTION);
        Cursor musicFilesFromFolder = getMusicFilesFromFolder(contentResolver, str);
        ArrayList arrayList = null;
        if (musicFilesFromFolder != null) {
            try {
                if (musicFilesFromFolder.moveToFirst()) {
                    arrayList = new ArrayList(musicFilesFromFolder.getCount());
                    int columnIndex = musicFilesFromFolder.getColumnIndex("_id");
                    do {
                        arrayList.add(Integer.valueOf(musicFilesFromFolder.getInt(columnIndex)));
                    } while (musicFilesFromFolder.moveToNext());
                }
            } finally {
                musicFilesFromFolder.close();
            }
        }
        if (arrayList != null && !arrayList.isEmpty() && cursor != null && cursor.moveToFirst()) {
            int columnIndex2 = cursor.getColumnIndex("_id");
            int i = 0;
            int intValue = ((Integer) arrayList.get(0)).intValue();
            int size = arrayList.size();
            int i2 = intValue;
            boolean z = false;
            do {
                if (i2 == cursor.getInt(columnIndex2)) {
                    matrixCursor.addRow(newAudioRow(cursor));
                    i++;
                    if (i < size) {
                        i2 = ((Integer) arrayList.get(i)).intValue();
                    } else {
                        z = true;
                    }
                }
                if (!cursor.moveToNext()) {
                    break;
                }
            } while (!z);
        }
        return matrixCursor;
    }

    public static Set<Folder> getFolderSet(Context context) {
        ThreadingUtils.throwIfMainDebug();
        ContentResolver contentResolver = context.getContentResolver();
        Cursor allAudioFiles = getAllAudioFiles(contentResolver, MusicUtils.SUPPORT_SDK_R_API ? new String[]{"_data", "bucket_id", "title"} : new String[]{"_data", MusicInfoStore.CloudFiles.PARENT_PATH, "title"});
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Cursor cursor = null;
        String absolutePath = externalStorageDirectory != null ? externalStorageDirectory.getAbsolutePath() : null;
        if (absolutePath != null) {
            hashSet.add(absolutePath);
        }
        try {
            Cursor query = contentResolver.query(PlaylistArtStore.FolderArtUri.getUri(context), null, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        int columnIndex = query.getColumnIndex("playlist_id");
                        int columnIndex2 = query.getColumnIndex(PlaylistArtStore.Columns.ART_URI);
                        do {
                            hashMap.put(Integer.valueOf(query.getInt(columnIndex)), Uri.parse(query.getString(columnIndex2)));
                        } while (query.moveToNext());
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
            if (allAudioFiles != null) {
                try {
                    HashSet<Folder> hashSet2 = new HashSet(Math.max(10, allAudioFiles.getCount() / 4));
                    if (allAudioFiles.moveToFirst()) {
                        int columnIndex3 = allAudioFiles.getColumnIndex("_data");
                        int columnIndex4 = MusicUtils.SUPPORT_SDK_R_API ? allAudioFiles.getColumnIndex("bucket_id") : allAudioFiles.getColumnIndex(MusicInfoStore.CloudFiles.PARENT_PATH);
                        long j = -1;
                        String str = null;
                        do {
                            int i = allAudioFiles.getInt(columnIndex4);
                            long j2 = i;
                            if (j2 != j) {
                                String string = allAudioFiles.getString(columnIndex3);
                                if (!TextUtils.isEmpty(string)) {
                                    int lastIndexOf = string.lastIndexOf(SLASH);
                                    String substring = lastIndexOf != -1 ? string.substring(0, lastIndexOf) : null;
                                    hashSet2.add(new Folder(substring, i, absolutePath, (Uri) hashMap.get(Integer.valueOf(i))));
                                    str = getNonExternalCommonPrefix(str, substring, absolutePath);
                                }
                                j = j2;
                            }
                        } while (allAudioFiles.moveToNext());
                        if (str != null) {
                            hashSet.add(str);
                        }
                    }
                    allAudioFiles.close();
                    for (Folder folder : hashSet2) {
                        folder.setPathDisplayName(hashSet);
                    }
                    return hashSet2;
                } catch (Throwable th2) {
                    allAudioFiles.close();
                    throw th2;
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static HashMap<Integer, List<Integer>> getFolderTracksIds(ContentResolver contentResolver, String str) {
        Cursor cursor = null;
        r3 = null;
        HashMap<Integer, List<Integer>> hashMap = null;
        try {
            Cursor musicFilesFromFolder = str != null ? getMusicFilesFromFolder(contentResolver, str) : MusicUtils.SUPPORT_SDK_R_API ? getAllAudioFiles(contentResolver, new String[]{"bucket_id", "_id"}) : getAllAudioFiles(contentResolver, new String[]{MusicInfoStore.CloudFiles.PARENT_PATH, "_id"});
            if (musicFilesFromFolder != null) {
                try {
                    if (musicFilesFromFolder.moveToFirst()) {
                        hashMap = new HashMap<>();
                        int columnIndex = MusicUtils.SUPPORT_SDK_R_API ? musicFilesFromFolder.getColumnIndex("bucket_id") : musicFilesFromFolder.getColumnIndex(MusicInfoStore.CloudFiles.PARENT_PATH);
                        int columnIndex2 = musicFilesFromFolder.getColumnIndex("_id");
                        do {
                            int i = musicFilesFromFolder.getInt(columnIndex);
                            int i2 = musicFilesFromFolder.getInt(columnIndex2);
                            List<Integer> list = hashMap.get(Integer.valueOf(i));
                            if (list == null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(Integer.valueOf(i2));
                                hashMap.put(Integer.valueOf(i), arrayList);
                            } else {
                                list.add(Integer.valueOf(i2));
                            }
                        } while (musicFilesFromFolder.moveToNext());
                    }
                } catch (Throwable th) {
                    cursor = musicFilesFromFolder;
                    th = th;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (musicFilesFromFolder != null) {
                musicFilesFromFolder.close();
            }
            return hashMap;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String getGreatestCommonPath(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String[] split = str.split(SLASH);
        String[] split2 = str2.split(SLASH);
        int min = Math.min(split.length, split2.length);
        int i = 0;
        while (i < min && TextUtils.equals(split[i], split2[i])) {
            i++;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(split[i2]);
            sb.append(SLASH);
        }
        return sb.toString();
    }

    public static Cursor getMusicFilesFromFolder(ContentResolver contentResolver, String str) {
        boolean z = MusicUtils.SUPPORT_SDK_R_API;
        return contentResolver.query(MusicInfoStore.Files.getContentUri("external"), z ? FOLDER_FILES_PROJECTION_FROM_R : FOLDER_FILES_PROJECTION, z ? "bucket_id=? AND media_type=?" : "parent=? AND media_type=?", new String[]{str, String.valueOf(2)}, "_data COLLATE NOCASE");
    }

    private static String getNonExternalCommonPrefix(String str, String str2, String str3) {
        return (str2 == null || !str2.startsWith(str3)) ? str == null ? str2 : str2 == null ? str : getGreatestCommonPath(str, str2) : str;
    }

    private static List<Object> newAudioRow(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex("title");
        int columnIndex3 = cursor.getColumnIndex("album");
        int columnIndex4 = cursor.getColumnIndex("artist");
        int columnIndex5 = cursor.getColumnIndex("_data");
        int columnIndex6 = cursor.getColumnIndex("duration");
        int columnIndex7 = cursor.getColumnIndex("album_id");
        int columnIndex8 = cursor.getColumnIndex("artist_id");
        int columnIndex9 = cursor.getColumnIndex("_display_name");
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursor.getString(columnIndex));
        arrayList.add(cursor.getString(columnIndex2));
        arrayList.add(cursor.getString(columnIndex3));
        arrayList.add(cursor.getString(columnIndex4));
        arrayList.add(cursor.getString(columnIndex5));
        arrayList.add(Long.valueOf(cursor.getLong(columnIndex6)));
        arrayList.add(Long.valueOf(cursor.getLong(columnIndex7)));
        arrayList.add(Long.valueOf(cursor.getLong(columnIndex8)));
        arrayList.add(cursor.getString(columnIndex9));
        return arrayList;
    }
}
