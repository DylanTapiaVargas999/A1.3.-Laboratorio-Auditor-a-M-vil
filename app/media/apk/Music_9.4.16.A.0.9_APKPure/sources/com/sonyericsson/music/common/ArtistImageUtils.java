package com.sonyericsson.music.common;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public class ArtistImageUtils {
    private static final String ARTIST_COVER_FOLDER = "artist_images";
    public static final int ARTIST_IMAGE_LANDSCAPE_ORIENTATION = 1;
    public static final int ARTIST_IMAGE_PORTRAIT_ORIENTATION = 0;
    private static final int USE_IMAGE_DIMENSIONS = -1;

    private ArtistImageUtils() {
    }

    public static Bitmap decodeArtistArt(String str, int i, int i2, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = config;
        options.inSampleSize = 1;
        if (i2 != -1 && i2 > 0) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inJustDecodeBounds = true;
            options2.inSampleSize = 1;
            options.inSampleSize = (int) Math.floor((i == 0 ? options2.outWidth : options2.outHeight) / i2);
        }
        try {
            return BitmapFactory.decodeFile(str, options);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getArtistArtFolderName() {
        return ARTIST_COVER_FOLDER;
    }

    public static Uri getArtistArtUri(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return MusicInfoStore.Artists.getContentUri(str);
    }

    private static String getArtistImagePath(Context context, long j) {
        String str = null;
        str = null;
        str = null;
        Cursor cursor = null;
        if (isMediaReady(context) && j != -1) {
            ContentResolver contentResolver = context.getContentResolver();
            String artistName = DBUtils.getArtistName(contentResolver, j);
            if (artistName != null) {
                try {
                    Cursor query = contentResolver.query(getArtistArtUri(artistName), null, null, null, null);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                str = query.getString(query.getColumnIndex("art_path"));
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
            return str;
        }
        return null;
    }

    public static Bitmap getArtistShortcutImage(Context context, long j, int i) {
        String artistImagePath = getArtistImagePath(context, j);
        if (artistImagePath != null) {
            return decodeArtistArt(artistImagePath, 0, i, null);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        if (r1 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (r1 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002d, code lost:
        if (r1 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0030, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getNumberOfArtistArts(android.content.Context r8) {
        /*
            r0 = -1
            if (r8 != 0) goto L4
            return r0
        L4:
            r1 = 0
            android.content.ContentResolver r2 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L1c java.lang.UnsupportedOperationException -> L2a java.lang.SecurityException -> L2d
            android.net.Uri r3 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Artists.getContentUri()     // Catch: java.lang.Throwable -> L1c java.lang.UnsupportedOperationException -> L2a java.lang.SecurityException -> L2d
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L1c java.lang.UnsupportedOperationException -> L2a java.lang.SecurityException -> L2d
            if (r1 == 0) goto L1e
            int r0 = r1.getCount()     // Catch: java.lang.Throwable -> L1c java.lang.UnsupportedOperationException -> L2a java.lang.SecurityException -> L2d
            goto L1e
        L1c:
            r8 = move-exception
            goto L24
        L1e:
            if (r1 == 0) goto L30
        L20:
            r1.close()
            goto L30
        L24:
            if (r1 == 0) goto L29
            r1.close()
        L29:
            throw r8
        L2a:
            if (r1 == 0) goto L30
            goto L20
        L2d:
            if (r1 == 0) goto L30
            goto L20
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.ArtistImageUtils.getNumberOfArtistArts(android.content.Context):int");
    }

    public static boolean isMediaReady(Context context) {
        return !DBUtils.isMediaScannerScanning(context.getContentResolver(), context) && MusicUtils.isExternalStorageMounted();
    }
}
