package com.sonyericsson.music.common;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
import com.sonymobile.music.common.ThreadingUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class AlbumArtUtils {
    private static final String ALBUM_COVER_FOLDER = "album_images";
    private static final String DRIVE_ART_FOLDER = "drive_images";
    public static final int PLAYLIST_SHORTCUT_ALBUMS = 4;
    public static final int USE_IMAGE_DIMENSIONS = -1;

    /* loaded from: classes.dex */
    public static class ExternalStorageNotMountedException extends Exception {
    }

    private AlbumArtUtils() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
        if (r3 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
        if (r3 == null) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri createFolderBitmapUri(android.content.Context r2, java.util.HashMap<java.lang.Integer, java.util.List<java.lang.Integer>> r3, java.util.HashMap<java.lang.Integer, java.util.List<java.lang.Object>> r4, java.lang.String r5) {
        /*
            com.sonymobile.music.common.ThreadingUtils.throwIfMainDebug()
            r0 = 0
            if (r2 == 0) goto L2d
            if (r5 == 0) goto L2d
            android.database.Cursor r3 = com.sonyericsson.music.common.FolderUtils.getAudioFilesFromFolder(r3, r4, r5)     // Catch: java.lang.Throwable -> L22 java.lang.SecurityException -> L29
            if (r3 == 0) goto L1c
            java.lang.String r4 = "artist"
            java.lang.String r5 = "album"
            java.lang.String r1 = "album_id"
            android.net.Uri r0 = getFolderArtUri(r2, r3, r4, r5, r1)     // Catch: java.lang.Throwable -> L19 java.lang.SecurityException -> L2a
            goto L1c
        L19:
            r2 = move-exception
            r0 = r3
            goto L23
        L1c:
            if (r3 == 0) goto L2d
        L1e:
            r3.close()
            goto L2d
        L22:
            r2 = move-exception
        L23:
            if (r0 == 0) goto L28
            r0.close()
        L28:
            throw r2
        L29:
            r3 = r0
        L2a:
            if (r3 == 0) goto L2d
            goto L1e
        L2d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.AlbumArtUtils.createFolderBitmapUri(android.content.Context, java.util.HashMap, java.util.HashMap, java.lang.String):android.net.Uri");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap createPlaylistBitmap(android.content.Context r16, android.net.Uri[] r17, int r18) {
        /*
            r0 = r17
            r1 = r18
            r2 = 0
            if (r0 == 0) goto L90
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>()
            int r4 = r0.length
            r5 = 4
            if (r4 > r5) goto L20
            android.content.res.Resources r6 = r16.getResources()
            int r7 = com.sonyericsson.music.R.drawable.playlist_default
            com.sonyericsson.music.common.ScalingUtilities$ScalingLogic r8 = com.sonyericsson.music.common.ScalingUtilities.ScalingLogic.FIT
            android.graphics.Bitmap r6 = com.sonyericsson.music.common.ScalingUtilities.createScaledBitmap(r6, r7, r1, r1, r8)
            r3.setBitmap(r6)
            goto L21
        L20:
            r6 = r2
        L21:
            int r7 = r1 / 2
            android.graphics.Paint r8 = new android.graphics.Paint
            r9 = 6
            r8.<init>(r9)
            r9 = 1
            if (r4 != r9) goto L2d
            r5 = r9
        L2d:
            if (r5 != r9) goto L31
            r10 = r1
            goto L32
        L31:
            r10 = r7
        L32:
            r11 = 0
            r12 = r11
            r13 = r12
        L35:
            if (r12 >= r5) goto L89
            if (r12 >= r4) goto L89
            r14 = r0[r12]
            boolean r15 = com.sonyericsson.music.common.DBUtils.isMusicInfoStoreUri(r14)
            if (r15 == 0) goto L48
            r15 = r16
            android.graphics.Bitmap r14 = getDecodeArt(r15, r14, r10, r2, r11)
            goto L4b
        L48:
            r15 = r16
            r14 = r2
        L4b:
            if (r5 != r9) goto L51
            r0 = r1
        L4e:
            r2 = r0
            r9 = r11
            goto L6f
        L51:
            if (r13 == 0) goto L6d
            if (r13 == r9) goto L69
            r9 = 2
            if (r13 == r9) goto L64
            r9 = 3
            if (r13 == r9) goto L5f
            r0 = r11
            r2 = r0
            r9 = r2
            goto L6f
        L5f:
            r0 = r1
            r2 = r0
            r9 = r7
            r11 = r9
            goto L6f
        L64:
            r0 = r1
            r2 = r7
            r9 = r11
            r11 = r2
            goto L6f
        L69:
            r2 = r1
            r0 = r7
            r9 = r0
            goto L6f
        L6d:
            r0 = r7
            goto L4e
        L6f:
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>(r9, r11, r2, r0)
            r0 = 0
            if (r14 == 0) goto L7f
            r3.drawBitmap(r14, r0, r1, r8)
            int r13 = r13 + 1
            r14.recycle()
        L7f:
            int r12 = r12 + 1
            r1 = r18
            r2 = r0
            r9 = 1
            r11 = 0
            r0 = r17
            goto L35
        L89:
            r0 = r2
            if (r13 != 0) goto L8e
            r2 = r0
            goto L91
        L8e:
            r2 = r6
            goto L91
        L90:
            r0 = r2
        L91:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.AlbumArtUtils.createPlaylistBitmap(android.content.Context, android.net.Uri[], int):android.graphics.Bitmap");
    }

    public static void deleteGoogleDriveArtwork(Context context) {
        File externalFilesDir;
        File[] listFiles;
        ThreadingUtils.throwIfMainDebug();
        if (!MusicUtils.isExternalStorageMounted() || (externalFilesDir = context.getExternalFilesDir(DRIVE_ART_FOLDER)) == null || !externalFilesDir.exists() || (listFiles = externalFilesDir.listFiles()) == null) {
            return;
        }
        for (File file : listFiles) {
            file.delete();
        }
    }

    public static void deleteGoogleDriveArtworkFiles(Context context, final List<String> list) {
        File externalFilesDir;
        File[] listFiles;
        ThreadingUtils.throwIfMainDebug();
        if (!MusicUtils.isExternalStorageMounted() || list == null || list.size() <= 0 || (externalFilesDir = context.getExternalFilesDir(DRIVE_ART_FOLDER)) == null || !externalFilesDir.exists() || (listFiles = externalFilesDir.listFiles(new FilenameFilter() { // from class: com.sonyericsson.music.common.AlbumArtUtils.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return AlbumArtUtils.DRIVE_ART_FOLDER.equals(file.getName()) && list.contains(str);
            }
        })) == null) {
            return;
        }
        for (File file : listFiles) {
            file.delete();
        }
    }

    public static String getAlbumArtFolderName() {
        return ALBUM_COVER_FOLDER;
    }

    public static Uri getAlbumArtUri(String str, String str2) {
        boolean z = true;
        boolean z2 = TextUtils.isEmpty(str2) || DBUtils.DEFAULT_UNKNOWN_ALBUM.equals(str2) || DBUtils.UNKNOWN_ALBUM_SUBSTITUTION_STRING.equals(str2) || DBUtils.DEFAULT_UNKNOWN_LABEL.equals(str2);
        if (!TextUtils.isEmpty(str) && !DBUtils.UNKNOWN_ARTIST_SUBSTITUTION_STRING.equals(str) && !DBUtils.DEFAULT_UNKNOWN_ARTIST.equals(str) && !DBUtils.DEFAULT_UNKNOWN_LABEL.equals(str)) {
            z = false;
        }
        if (z2 && z) {
            return null;
        }
        if (z) {
            str = DBUtils.DEFAULT_UNKNOWN_LABEL;
        }
        if (z2) {
            str2 = DBUtils.DEFAULT_UNKNOWN_LABEL;
        }
        return MusicInfoStore.Albums.getContentUri(str, str2);
    }

    public static Bitmap getDecodeAlbumArt(Context context, String str, String str2, int i, Bitmap.Config config) {
        return getDecodeArt(context, getAlbumArtUri(str, str2), i, config, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
        if (r9 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
        android.util.Log.e(com.sonyericsson.music.Constants.LOG_TAG, "File InputStream close Error.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
        if (r9 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008d, code lost:
        if (r9 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
        if (r9 == null) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap getDecodeArt(android.content.Context r8, android.net.Uri r9, int r10, android.graphics.Bitmap.Config r11, boolean r12) {
        /*
            java.lang.String r0 = "File InputStream close Error."
            java.lang.String r1 = "SemcMusicPlayer"
            r2 = 0
            if (r9 != 0) goto L8
            return r2
        L8:
            boolean r3 = com.sonyericsson.music.metadata.provider.MusicInfoStore.isMediaStoreUri(r9)
            java.lang.String r4 = "com.sonyericsson.music.musicinfo"
            java.lang.String r5 = r9.getAuthority()
            boolean r4 = r4.equals(r5)
            boolean r5 = com.sonyericsson.music.common.DBUtils.isUriCloudFileType(r9)
            if (r3 != 0) goto L20
            if (r4 == 0) goto L27
            if (r5 != 0) goto L27
        L20:
            boolean r5 = com.sonyericsson.music.common.PermissionUtils.isReadStoragePermissionGranted(r8)
            if (r5 != 0) goto L27
            return r2
        L27:
            android.graphics.BitmapFactory$Options r5 = new android.graphics.BitmapFactory$Options
            r5.<init>()
            r5.inPreferredConfig = r11
            r11 = 1
            r5.inSampleSize = r11
            r11 = -1
            if (r10 == r11) goto L4e
            if (r3 != 0) goto L38
            if (r4 == 0) goto L4e
        L38:
            android.graphics.BitmapFactory$Options r11 = getDecodeOptions(r8, r9)
            int r3 = r11.outWidth
            int r11 = r11.outHeight
            int r11 = java.lang.Math.min(r3, r11)
            double r3 = (double) r11
            double r6 = (double) r10
            double r3 = r3 / r6
            double r3 = java.lang.Math.floor(r3)
            int r11 = (int) r3
            r5.inSampleSize = r11
        L4e:
            if (r8 == 0) goto L94
            android.content.ContentResolver r11 = r8.getContentResolver()
            java.io.InputStream r9 = r11.openInputStream(r9)     // Catch: java.lang.Throwable -> L7d java.lang.Exception -> L88 java.lang.IllegalStateException -> L8c java.io.FileNotFoundException -> L90
            if (r9 == 0) goto L73
            android.graphics.Bitmap r11 = android.graphics.BitmapFactory.decodeStream(r9, r2, r5)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L89 java.lang.IllegalStateException -> L8d java.io.FileNotFoundException -> L91
            if (r12 == 0) goto L72
            android.content.res.Resources r8 = r8.getResources()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L89 java.lang.IllegalStateException -> L8d java.io.FileNotFoundException -> L91
            android.util.DisplayMetrics r8 = r8.getDisplayMetrics()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L89 java.lang.IllegalStateException -> L8d java.io.FileNotFoundException -> L91
            com.sonyericsson.music.common.ScalingUtilities$ScalingLogic r12 = com.sonyericsson.music.common.ScalingUtilities.ScalingLogic.FIT     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L89 java.lang.IllegalStateException -> L8d java.io.FileNotFoundException -> L91
            android.graphics.Bitmap r2 = com.sonyericsson.music.common.ScalingUtilities.createScaledBitmap(r11, r8, r10, r10, r12)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L89 java.lang.IllegalStateException -> L8d java.io.FileNotFoundException -> L91
            goto L73
        L6f:
            r8 = move-exception
            r2 = r9
            goto L7e
        L72:
            r2 = r11
        L73:
            if (r9 == 0) goto L94
        L75:
            r9.close()     // Catch: java.io.IOException -> L79
            goto L94
        L79:
            android.util.Log.e(r1, r0)
            goto L94
        L7d:
            r8 = move-exception
        L7e:
            if (r2 == 0) goto L87
            r2.close()     // Catch: java.io.IOException -> L84
            goto L87
        L84:
            android.util.Log.e(r1, r0)
        L87:
            throw r8
        L88:
            r9 = r2
        L89:
            if (r9 == 0) goto L94
            goto L75
        L8c:
            r9 = r2
        L8d:
            if (r9 == 0) goto L94
            goto L75
        L90:
            r9 = r2
        L91:
            if (r9 == 0) goto L94
            goto L75
        L94:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.AlbumArtUtils.getDecodeArt(android.content.Context, android.net.Uri, int, android.graphics.Bitmap$Config, boolean):android.graphics.Bitmap");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003d, code lost:
        if (r3 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003f, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
        if (r3 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
        if (r3 == null) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.BitmapFactory.Options getDecodeOptions(android.content.Context r4, android.net.Uri r5) {
        /*
            java.lang.String r0 = "File InputStream close Error."
            java.lang.String r1 = "SemcMusicPlayer"
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options
            r2.<init>()
            r3 = 1
            r2.inJustDecodeBounds = r3
            r2.inSampleSize = r3
            if (r4 == 0) goto L49
            android.content.ContentResolver r4 = r4.getContentResolver()
            r3 = 0
            java.io.InputStream r4 = r4.openInputStream(r5)     // Catch: java.lang.Throwable -> L32 java.lang.RuntimeException -> L3d java.lang.IllegalStateException -> L43 java.io.FileNotFoundException -> L46
            if (r4 == 0) goto L28
            android.graphics.BitmapFactory.decodeStream(r4, r3, r2)     // Catch: java.lang.Throwable -> L1f java.lang.RuntimeException -> L22 java.lang.IllegalStateException -> L24 java.io.FileNotFoundException -> L26
            goto L28
        L1f:
            r5 = move-exception
            r3 = r4
            goto L33
        L22:
            r3 = r4
            goto L3d
        L24:
            r3 = r4
            goto L43
        L26:
            r3 = r4
            goto L46
        L28:
            if (r4 == 0) goto L49
            r4.close()     // Catch: java.io.IOException -> L2e
            goto L49
        L2e:
            android.util.Log.e(r1, r0)
            goto L49
        L32:
            r5 = move-exception
        L33:
            if (r3 == 0) goto L3c
            r3.close()     // Catch: java.io.IOException -> L39
            goto L3c
        L39:
            android.util.Log.e(r1, r0)
        L3c:
            throw r5
        L3d:
            if (r3 == 0) goto L49
        L3f:
            r3.close()     // Catch: java.io.IOException -> L2e
            goto L49
        L43:
            if (r3 == 0) goto L49
            goto L3f
        L46:
            if (r3 == 0) goto L49
            goto L3f
        L49:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.AlbumArtUtils.getDecodeOptions(android.content.Context, android.net.Uri):android.graphics.BitmapFactory$Options");
    }

    public static Uri getFolderArtUri(Context context, Cursor cursor, String str, String str2, String str3) {
        List<Pair<String, String>> unique2by2Images = getUnique2by2Images(cursor, str, str2, str3);
        if (unique2by2Images.size() != 0) {
            return PlaylistArtStore.PlaylistArt.getPlaylistArtUri(context, unique2by2Images);
        }
        return null;
    }

    public static List<Pair<String, String>> getUnique2by2Images(Cursor cursor, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (cursor != null && cursor.moveToFirst()) {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow(str);
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(str2);
            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(str3);
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            boolean z = false;
            do {
                String string = cursor.getString(columnIndexOrThrow);
                String string2 = cursor.getString(columnIndexOrThrow2);
                int i2 = cursor.getInt(columnIndexOrThrow3);
                if (!arrayList2.contains(Integer.valueOf(i2))) {
                    arrayList2.add(Integer.valueOf(i2));
                    arrayList.add(new Pair(string, string2));
                    i++;
                }
                if (i == 4) {
                    z = true;
                }
                if (z) {
                    break;
                }
            } while (cursor.moveToNext());
        }
        return arrayList;
    }

    public static String saveGoogleDriveArtwork(Context context, String str, byte[] bArr) throws ExternalStorageNotMountedException {
        int length;
        Bitmap decodeByteArray;
        ThreadingUtils.throwIfMainDebug();
        if (MusicUtils.isExternalStorageMounted()) {
            File externalFilesDir = context.getExternalFilesDir(DRIVE_ART_FOLDER);
            if (externalFilesDir != null) {
                String str2 = externalFilesDir + FolderUtils.SLASH + str;
                if (FileUtils.fileExists(str2)) {
                    return str2;
                }
                if (bArr == null || (length = bArr.length) <= 0 || (decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length)) == null) {
                    return null;
                }
                return FileUtils.storeImageToExternalStorage(context, DRIVE_ART_FOLDER, str, decodeByteArray);
            }
            throw new ExternalStorageNotMountedException();
        }
        throw new ExternalStorageNotMountedException();
    }

    public static Bitmap scaleBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f = i / i2;
            Matrix matrix = new Matrix();
            if (f != 0.0f) {
                matrix.postScale(f, f);
            }
            return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        }
        return null;
    }
}
