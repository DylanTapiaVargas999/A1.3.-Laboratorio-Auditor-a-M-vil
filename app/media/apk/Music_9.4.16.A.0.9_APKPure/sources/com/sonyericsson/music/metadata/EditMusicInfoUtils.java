package com.sonyericsson.music.metadata;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.ArtistImageUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.Debug;
import com.sonyericsson.music.common.FileUtils;
import com.sonyericsson.music.common.GawUtils;
import com.sonyericsson.music.common.IOUtils;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.PaletteUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.PicassoUtils;
import com.sonyericsson.music.landingpage.LandingPageArtUriCache;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.proxyservice.PlaybackService;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.music.common.MediaPlaybackInternalIntents;
import com.sonymobile.music.common.ThreadingUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
/* loaded from: classes.dex */
public class EditMusicInfoUtils {
    public static final String ART_URI = "art_uri";
    public static final String COVER_CHANGED = "cover_changed";
    public static final String EXTRA_ALBUM_ART_CHANGED = "has_album_art_changed";
    public static final String EXTRA_ARTIST_ART_CHANGED = "has_artist_art_changed";
    public static final String ID = "id";
    public static final String NAME = "name";
    public static final String NOTIFICATION_ACTION = "com.sonyericsson.music.UpdateAsYouPlay.ART_UPDATED";
    private static float sScreenWidth = -1.0f;

    /* renamed from: com.sonyericsson.music.metadata.EditMusicInfoUtils$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$metadata$EditMusicInfoUtils$ImageType;

        static {
            int[] iArr = new int[ImageType.values().length];
            $SwitchMap$com$sonyericsson$music$metadata$EditMusicInfoUtils$ImageType = iArr;
            try {
                iArr[ImageType.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$metadata$EditMusicInfoUtils$ImageType[ImageType.ARTIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum ImageType {
        ALBUM,
        ARTIST
    }

    private EditMusicInfoUtils() {
    }

    public static void clearCaches(Context context) {
        ArtDecoder.clearDefaultCache();
        PaletteUtils.clearColorPickCache();
        LandingPageArtUriCache.getInstance().clearCache();
        Intent intent = new Intent(context, PlaybackService.class);
        intent.setAction(MediaPlaybackInternalIntents.PLAYER_SERVICE_CLEAR_ARTDECODER);
        try {
            context.startService(intent);
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean entryExists(android.content.ContentResolver r7, android.net.Uri r8, java.lang.String r9) {
        /*
            r0 = 0
            java.lang.String[] r3 = new java.lang.String[]{r9}     // Catch: java.lang.Throwable -> L18
            r5 = 0
            r6 = 0
            r4 = 0
            r1 = r7
            r2 = r8
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1a
            int r7 = r0.getCount()     // Catch: java.lang.Throwable -> L18
            if (r7 <= 0) goto L1a
            r7 = 1
            goto L1b
        L18:
            r7 = move-exception
            goto L21
        L1a:
            r7 = 0
        L1b:
            if (r0 == 0) goto L20
            r0.close()
        L20:
            return r7
        L21:
            if (r0 == 0) goto L26
            r0.close()
        L26:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.EditMusicInfoUtils.entryExists(android.content.ContentResolver, android.net.Uri, java.lang.String):boolean");
    }

    private static ContentValues getContentValues(EditMusicInfo editMusicInfo) {
        String year;
        ContentValues contentValues = new ContentValues();
        if (editMusicInfo.isTitleChanged()) {
            contentValues.put("title", editMusicInfo.getTitle());
        }
        if (editMusicInfo.isArtistChanged()) {
            contentValues.put("artist", editMusicInfo.getArtist());
        }
        if (editMusicInfo.isAlbumChanged()) {
            contentValues.put("album", editMusicInfo.getAlbum());
        }
        if (MusicUtils.SUPPORT_SDK_R_API && editMusicInfo.isGenreChanged()) {
            contentValues.put("genre", editMusicInfo.getGenres()[0]);
        }
        if (editMusicInfo.isYearChanged() && (year = editMusicInfo.getYear()) != null) {
            try {
                if (year.trim().equals(GoogleAnalyticsConstants.EMPTY_LABEL) || Integer.parseInt(year) > 0) {
                    contentValues.put(GoogleAnalyticsConstants.Labels.YEAR, year);
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (editMusicInfo.isDiscNbrChanged() || editMusicInfo.isTrackNbrChanged()) {
            contentValues.put("track", Integer.valueOf(MusicUtils.discAndTrackNumberToMediaStoreTrackNumber(editMusicInfo.getDiscNbr(), editMusicInfo.getTrackNbr())));
        }
        return contentValues;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent getCropImageIntent(Uri uri, Uri uri2) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", true);
        intent.putExtra("aspectX", 1);
        intent.putExtra("aspectY", 1);
        intent.putExtra("scale", true);
        intent.putExtra("return-data", false);
        intent.putExtra(MusicInfoStore.EXTRA_OUTPUT, uri2);
        intent.addFlags(1);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bitmap getDefaultAlbumArt(Context context, String str) {
        return GawUtils.generateArtwork(str, (int) context.getResources().getDimension(R.dimen.edit_music_info_album_size));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bitmap getDefaultArtistArt(Context context, String str) {
        return GawUtils.generateArtwork(str, (int) context.getResources().getDimension(R.dimen.edit_music_info_artist_size));
    }

    static HashMap<String, String> getExistingImageMap(Context context) {
        HashMap<String, String> hashMap = new HashMap<>();
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursor = null;
        try {
            Cursor query = contentResolver.query(MusicInfoStore.Artists.getContentUri(), new String[]{"art_path", "art_source"}, null, null, null);
            if (query != null) {
                int columnIndex = query.getColumnIndex("art_path");
                int columnIndex2 = query.getColumnIndex("art_source");
                while (query.moveToNext()) {
                    hashMap.put(query.getString(columnIndex2), query.getString(columnIndex));
                }
                query.close();
            }
            cursor = contentResolver.query(MusicInfoStore.Albums.getContentUri(), new String[]{"art_path", "art_source"}, null, null, null);
            if (cursor != null) {
                int columnIndex3 = cursor.getColumnIndex("art_path");
                int columnIndex4 = cursor.getColumnIndex("art_source");
                while (cursor.moveToNext()) {
                    hashMap.put(cursor.getString(columnIndex4), cursor.getString(columnIndex3));
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return hashMap;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public static float getImageResizeWidth(Context context) {
        if (sScreenWidth == -1.0f) {
            sScreenWidth = context.getResources().getDisplayMetrics().widthPixels;
        }
        return sScreenWidth;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long getOrCreateGenreId(android.content.ContentResolver r15, java.lang.String r16) {
        /*
            java.lang.String r0 = "name"
            java.lang.String r1 = "_id"
            java.lang.String r2 = r16.trim()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            r3 = -1
            if (r2 == 0) goto L11
            return r3
        L11:
            r2 = 0
            java.lang.String r5 = "external"
            android.net.Uri r5 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Audio.Genres.getContentUri(r5)     // Catch: java.lang.Throwable -> L45
            r12 = 2
            java.lang.String[] r8 = new java.lang.String[r12]     // Catch: java.lang.Throwable -> L45
            r13 = 0
            r8[r13] = r1     // Catch: java.lang.Throwable -> L45
            r14 = 1
            r8[r14] = r0     // Catch: java.lang.Throwable -> L45
            java.lang.String r9 = "name =?"
            java.lang.String[] r10 = new java.lang.String[]{r16}     // Catch: java.lang.Throwable -> L45
            r11 = 0
            r6 = r15
            r7 = r5
            android.database.Cursor r2 = r6.query(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L47
            int r6 = r2.getCount()     // Catch: java.lang.Throwable -> L45
            if (r6 <= 0) goto L47
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L8b
            int r0 = r2.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L45
        L40:
            long r3 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L45
            goto L8b
        L45:
            r0 = move-exception
            goto L91
        L47:
            android.content.ContentValues r6 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L45
            r6.<init>()     // Catch: java.lang.Throwable -> L45
            r7 = r16
            r6.put(r0, r7)     // Catch: java.lang.Throwable -> L45
            r8 = r15
            android.net.Uri r6 = r15.insert(r5, r6)     // Catch: java.lang.Throwable -> L45
            if (r6 != 0) goto L5e
            if (r2 == 0) goto L5d
            r2.close()
        L5d:
            return r3
        L5e:
            if (r2 == 0) goto L63
            r2.close()     // Catch: java.lang.Throwable -> L45
        L63:
            java.lang.String[] r9 = new java.lang.String[r12]     // Catch: java.lang.Throwable -> L45
            r9[r13] = r1     // Catch: java.lang.Throwable -> L45
            r9[r14] = r0     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "name =?"
            java.lang.String[] r10 = new java.lang.String[]{r16}     // Catch: java.lang.Throwable -> L45
            r11 = 0
            r6 = r15
            r7 = r5
            r8 = r9
            r9 = r0
            android.database.Cursor r2 = r6.query(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L8b
            int r0 = r2.getCount()     // Catch: java.lang.Throwable -> L45
            if (r0 <= 0) goto L8b
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L8b
            int r0 = r2.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L45
            goto L40
        L8b:
            if (r2 == 0) goto L90
            r2.close()
        L90:
            return r3
        L91:
            if (r2 == 0) goto L96
            r2.close()
        L96:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.EditMusicInfoUtils.getOrCreateGenreId(android.content.ContentResolver, java.lang.String):long");
    }

    private static Uri insertOrUpdateGenre(ContentResolver contentResolver, long j, int i) {
        Cursor cursor = null;
        try {
            Cursor query = contentResolver.query(MusicInfoStore.Audio.Genres.getContentUriForAudioId(DBUtils.EXTERNAL_MEDIA, i), new String[]{"_id"}, null, null, null);
            if (query != null) {
                try {
                    int columnIndex = query.getColumnIndex("_id");
                    while (query.moveToNext()) {
                        Uri contentUri = MusicInfoStore.Audio.Genres.Members.getContentUri(DBUtils.EXTERNAL_MEDIA, query.getLong(columnIndex));
                        contentResolver.delete(contentUri, MusicInfoStore.Audio.Genres.Members.AUDIO_ID + " =?", new String[]{String.valueOf(i)});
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
            if (j != -1) {
                Uri contentUri2 = MusicInfoStore.Audio.Genres.Members.getContentUri(DBUtils.EXTERNAL_MEDIA, j);
                ContentValues contentValues = new ContentValues();
                contentValues.put(MusicInfoStore.Audio.Genres.Members.AUDIO_ID, Integer.valueOf(i));
                return contentResolver.insert(contentUri2, contentValues);
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isCropAvailable(Context context) {
        return context.getPackageManager().queryIntentActivities(new Intent("com.android.camera.action.CROP"), 0).size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isImageCropAppAvailable(Context context) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setType("image/*");
        return context.getPackageManager().queryIntentActivities(intent, 0).size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"InlinedApi"})
    public static boolean isPhotoPickerAvailable(Context context) {
        if (MusicUtils.SUPPORT_SDK_T_API) {
            return context.getPackageManager().queryIntentActivities(new Intent("android.provider.action.PICK_IMAGES"), 0).size() > 0;
        }
        return false;
    }

    public static void notifyArtChanged(Context context, boolean z, boolean z2) {
        Intent intent = new Intent(NOTIFICATION_ACTION);
        intent.putExtra(EXTRA_ALBUM_ART_CHANGED, z);
        intent.putExtra(EXTRA_ARTIST_ART_CHANGED, z2);
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent, PermissionUtils.BROADCAST_PERMISSION);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long saveAlbumData(Context context, long j, EditMusicInfo editMusicInfo) {
        boolean z;
        ThreadingUtils.throwIfMainDebug();
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI;
        String[] strArr = {Long.toString(j)};
        ContentValues contentValues = getContentValues(editMusicInfo);
        boolean z2 = false;
        if (contentValues.size() <= 0 || contentResolver.update(uri, contentValues, "album_id = ?", strArr) <= 0) {
            z = false;
        } else {
            long albumId = !editMusicInfo.isAlbumChanged() ? j : DBUtils.getAlbumId(contentResolver, editMusicInfo.getAlbum());
            z = true;
            if (albumId != -1) {
                editMusicInfo.setAlbumId(albumId);
                if (editMusicInfo.isYearChanged()) {
                    DBUtils.addYearToTracksWithAlbumId(contentResolver, albumId, editMusicInfo.getYear());
                }
                if (albumId != j) {
                    z2 = true;
                }
            }
            j = albumId;
        }
        Cursor cursor = null;
        if (((editMusicInfo.isAlbumArtChanged() || z2) && updateAlbumArt(context, editMusicInfo, null)) || z) {
            try {
                cursor = DBUtils.getAlbumTracksCursor(contentResolver, j);
                if (cursor != null) {
                    int columnIndex = cursor.getColumnIndex("_id");
                    while (cursor.moveToNext()) {
                        saveTrackIdChanged(contentResolver, cursor.getLong(columnIndex));
                    }
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
        if (r1.update(r9, r13, null, null) > 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
        r7 = r7 & r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
        if (r1.insert(com.sonyericsson.music.metadata.provider.MusicInfoStore.Albums.getContentUri(), r13) != null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean saveAlbumImage(android.content.Context r16, long r17, java.lang.String r19, java.lang.String r20) {
        /*
            r0 = r19
            com.sonymobile.music.common.ThreadingUtils.throwIfMainDebug()
            android.content.ContentResolver r1 = r16.getContentResolver()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            r4 = r17
            android.database.Cursor r4 = com.sonyericsson.music.common.DBUtils.getAlbumTracksCursor(r1, r4)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r5 = "album"
            java.lang.String r6 = "artist"
            if (r4 == 0) goto L44
            int r7 = r4.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L40
            int r8 = r4.getColumnIndex(r5)     // Catch: java.lang.Throwable -> L40
        L23:
            boolean r9 = r4.moveToNext()     // Catch: java.lang.Throwable -> L40
            if (r9 == 0) goto L44
            android.util.Pair r9 = new android.util.Pair     // Catch: java.lang.Throwable -> L40
            java.lang.String r10 = r4.getString(r7)     // Catch: java.lang.Throwable -> L40
            java.lang.String r11 = r4.getString(r8)     // Catch: java.lang.Throwable -> L40
            r9.<init>(r10, r11)     // Catch: java.lang.Throwable -> L40
            boolean r10 = r2.contains(r9)     // Catch: java.lang.Throwable -> L40
            if (r10 != 0) goto L23
            r2.add(r9)     // Catch: java.lang.Throwable -> L40
            goto L23
        L40:
            r0 = move-exception
            r3 = r4
            goto Lb3
        L44:
            if (r4 == 0) goto L49
            r4.close()
        L49:
            java.util.Iterator r2 = r2.iterator()
            r4 = 1
            r7 = r4
        L4f:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto Lb1
            java.lang.Object r8 = r2.next()
            android.util.Pair r8 = (android.util.Pair) r8
            java.lang.Object r9 = r8.first
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r8.second
            java.lang.String r10 = (java.lang.String) r10
            android.net.Uri r9 = com.sonyericsson.music.common.AlbumArtUtils.getAlbumArtUri(r9, r10)
            r10 = 0
            if (r9 == 0) goto Laf
            java.lang.String r11 = "art_path"
            boolean r12 = entryExists(r1, r9, r11)
            android.content.ContentValues r13 = new android.content.ContentValues
            r13.<init>()
            r13.put(r11, r0)
            boolean r14 = android.text.TextUtils.isEmpty(r20)
            if (r14 != 0) goto L81
            r14 = r20
            goto L83
        L81:
            java.lang.String r14 = ""
        L83:
            java.lang.String r15 = "art_source"
            r13.put(r15, r14)
            if (r12 == 0) goto L93
            int r8 = r1.update(r9, r13, r3, r3)
            if (r8 <= 0) goto L91
        L90:
            r10 = r4
        L91:
            r7 = r7 & r10
            goto L4f
        L93:
            java.lang.Object r9 = r8.first
            java.lang.String r9 = (java.lang.String) r9
            r13.put(r6, r9)
            java.lang.Object r8 = r8.second
            java.lang.String r8 = (java.lang.String) r8
            r13.put(r5, r8)
            r13.put(r11, r0)
            android.net.Uri r8 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Albums.getContentUri()
            android.net.Uri r8 = r1.insert(r8, r13)
            if (r8 == 0) goto L91
            goto L90
        Laf:
            r7 = r10
            goto L4f
        Lb1:
            return r7
        Lb2:
            r0 = move-exception
        Lb3:
            if (r3 == 0) goto Lb8
            r3.close()
        Lb8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.EditMusicInfoUtils.saveAlbumImage(android.content.Context, long, java.lang.String, java.lang.String):boolean");
    }

    private static boolean saveAlbumImage(Context context, EditMusicInfo editMusicInfo, Bitmap bitmap, String str) {
        String storeImageToExternalStorage = FileUtils.storeImageToExternalStorage(context, AlbumArtUtils.getAlbumArtFolderName(), String.valueOf(System.currentTimeMillis()), bitmap);
        if (storeImageToExternalStorage != null) {
            return saveAlbumImage(context, editMusicInfo.getAlbumId(), storeImageToExternalStorage, str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long saveArtistData(android.content.Context r9, long r10, com.sonyericsson.music.metadata.EditMusicInfo r12) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.EditMusicInfoUtils.saveArtistData(android.content.Context, long, com.sonyericsson.music.metadata.EditMusicInfo):long");
    }

    private static boolean saveArtistImage(Context context, String str, Bitmap bitmap, String str2) {
        ThreadingUtils.throwIfMainDebug();
        String storeImageToExternalStorage = FileUtils.storeImageToExternalStorage(context, ArtistImageUtils.getArtistArtFolderName(), String.valueOf(System.currentTimeMillis()), bitmap);
        if (storeImageToExternalStorage != null) {
            return saveArtistImage(context, str, storeImageToExternalStorage, str2);
        }
        return false;
    }

    private static boolean saveArtistImage(Context context, String str, String str2, String str3) {
        ContentResolver contentResolver = context.getContentResolver();
        if (str2 != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("art_path", str2);
            contentValues.put("artist", str);
            if (TextUtils.isEmpty(str3)) {
                str3 = GoogleAnalyticsConstants.EMPTY_LABEL;
            }
            contentValues.put("art_source", str3);
            return contentResolver.insert(MusicInfoStore.Artists.getContentUri(), contentValues) != null;
        }
        return false;
    }

    static boolean saveOnlineImage(Context context, Object obj, String str, ImageType imageType) {
        String str2 = getExistingImageMap(context).get(str);
        if (str2 == null) {
            try {
                Bitmap bitmap = PicassoUtils.getBitmap(context, str, (int) getImageResizeWidth(context));
                if (bitmap != null) {
                    str2 = FileUtils.storeImageToExternalStorage(context, imageType == ImageType.ALBUM ? AlbumArtUtils.getAlbumArtFolderName() : ArtistImageUtils.getArtistArtFolderName(), String.valueOf(System.currentTimeMillis()), bitmap);
                }
            } catch (IOException unused) {
                return false;
            } catch (OutOfMemoryError unused2) {
                Debug.DEBUG.logE(EditMusicInfoUtils.class, "No memory available when allocating image");
                return false;
            }
        }
        if (str2 != null) {
            int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$metadata$EditMusicInfoUtils$ImageType[imageType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return false;
                }
                return saveArtistImage(context, (String) obj, str2, str);
            }
            return saveAlbumImage(context, ((Integer) obj).intValue(), str2, str);
        }
        return false;
    }

    public static boolean savePhotoFromUri(Context context, Uri uri, File file) {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    inputStream = context.getContentResolver().openInputStream(uri);
                    byte[] readInputStreamFully = IOUtils.readInputStreamFully(inputStream);
                    if (readInputStreamFully != null) {
                        fileOutputStream.write(readInputStreamFully);
                        IOUtils.closeQuietly(inputStream);
                        IOUtils.closeQuietly(fileOutputStream);
                        return true;
                    }
                } catch (IOException | IllegalStateException unused) {
                    IOUtils.closeQuietly(inputStream);
                    IOUtils.closeQuietly(inputStream);
                    IOUtils.closeQuietly(fileOutputStream);
                    return false;
                } catch (SecurityException e) {
                    e = e;
                    IOUtils.closeQuietly(inputStream);
                    String str = Build.TYPE;
                    if (str.equalsIgnoreCase("eng") || str.equalsIgnoreCase("userdebug")) {
                        throw new SecurityException(e.getMessage());
                    }
                    IOUtils.closeQuietly(inputStream);
                    IOUtils.closeQuietly(fileOutputStream);
                    return false;
                } catch (Exception e2) {
                    e = e2;
                    IOUtils.closeQuietly(inputStream);
                    String str2 = Build.TYPE;
                    if (str2.equalsIgnoreCase("eng") || str2.equalsIgnoreCase("userdebug")) {
                        throw new RuntimeException(e.getMessage());
                    }
                    IOUtils.closeQuietly(inputStream);
                    IOUtils.closeQuietly(fileOutputStream);
                    return false;
                }
            } catch (Throwable th) {
                th = th;
                IOUtils.closeQuietly(null);
                IOUtils.closeQuietly(null);
                throw th;
            }
        } catch (IOException unused2) {
            fileOutputStream = null;
        } catch (IllegalStateException unused3) {
            fileOutputStream = null;
        } catch (SecurityException e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Exception e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.closeQuietly(null);
            IOUtils.closeQuietly(null);
            throw th;
        }
        IOUtils.closeQuietly(inputStream);
        IOUtils.closeQuietly(fileOutputStream);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean saveTrackData(android.content.Context r11, long r12, com.sonyericsson.music.metadata.EditMusicInfo r14, java.util.HashMap<java.lang.String, java.lang.String> r15) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.EditMusicInfoUtils.saveTrackData(android.content.Context, long, com.sonyericsson.music.metadata.EditMusicInfo, java.util.HashMap):boolean");
    }

    static void saveTrackIdChanged(ContentResolver contentResolver, long j) {
        if (contentResolver == null || j == -1) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("track_id", String.valueOf(j));
        contentResolver.insert(MusicInfoStore.Tracks.getContentUri(), contentValues);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean updateAlbumArt(android.content.Context r5, com.sonyericsson.music.metadata.EditMusicInfo r6, java.util.HashMap<java.lang.String, java.lang.String> r7) {
        /*
            com.sonymobile.music.common.ThreadingUtils.throwIfMainDebug()
            android.content.ContentResolver r7 = r5.getContentResolver()
            java.lang.String r0 = r6.getArtist()
            java.lang.String r1 = r6.getAlbum()
            android.net.Uri r0 = com.sonyericsson.music.common.AlbumArtUtils.getAlbumArtUri(r0, r1)
            float r1 = getImageResizeWidth(r5)
            int r1 = (int) r1
            r2 = 0
            r3 = 0
            java.io.File r4 = r6.getAlbumArt()     // Catch: java.io.IOException -> L2c
            if (r4 == 0) goto L2e
            java.io.File r7 = r6.getAlbumArt()     // Catch: java.io.IOException -> L2c
            android.graphics.Bitmap r7 = com.sonyericsson.music.common.PicassoUtils.getBitmap(r5, r7, r1)     // Catch: java.io.IOException -> L2c
            r1 = r7
            r7 = r2
            r4 = r7
            goto L47
        L2c:
            r7 = r2
            goto L45
        L2e:
            if (r0 == 0) goto L43
            int r7 = r7.delete(r0, r3, r3)     // Catch: java.io.IOException -> L2c
            if (r7 <= 0) goto L38
            r7 = 1
            goto L39
        L38:
            r7 = r2
        L39:
            if (r7 == 0) goto L41
            clearCaches(r5)     // Catch: java.io.IOException -> L45
            com.sonyericsson.music.common.PicassoUtils.invalidate(r5, r0)     // Catch: java.io.IOException -> L45
        L41:
            r4 = r7
            goto L46
        L43:
            r7 = r2
            goto L41
        L45:
            r4 = r2
        L46:
            r1 = r3
        L47:
            if (r7 != 0) goto L5a
            if (r1 == 0) goto L4f
            boolean r2 = saveAlbumImage(r5, r6, r1, r3)
        L4f:
            if (r2 == 0) goto L59
            if (r0 == 0) goto L59
            clearCaches(r5)
            com.sonyericsson.music.common.PicassoUtils.invalidate(r5, r0)
        L59:
            r4 = r2
        L5a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.EditMusicInfoUtils.updateAlbumArt(android.content.Context, com.sonyericsson.music.metadata.EditMusicInfo, java.util.HashMap):boolean");
    }
}
