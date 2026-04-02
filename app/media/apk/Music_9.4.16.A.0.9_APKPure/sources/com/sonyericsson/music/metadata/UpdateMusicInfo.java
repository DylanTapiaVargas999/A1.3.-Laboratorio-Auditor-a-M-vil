package com.sonyericsson.music.metadata;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class UpdateMusicInfo {
    private final Context mAppContext;

    public UpdateMusicInfo(Context context) {
        this.mAppContext = context.getApplicationContext();
    }

    private static void removeUnused(Context context, String str, ArrayList<String> arrayList) {
        File externalFilesDir = context.getExternalFilesDir(str);
        File[] listFiles = externalFilesDir != null ? externalFilesDir.listFiles() : null;
        if (listFiles == null || listFiles.length <= 0) {
            return;
        }
        for (File file : listFiles) {
            if (!arrayList.contains(file.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void cleanUpUnusedArt() {
        /*
            r16 = this;
            r1 = r16
            java.lang.String r0 = "album"
            java.lang.String r2 = "art_path"
            java.lang.String r3 = "artist"
            com.sonymobile.music.common.ThreadingUtils.throwIfMainDebug()
            android.content.Context r4 = r1.mAppContext
            boolean r4 = com.sonyericsson.music.common.PermissionUtils.isStoragePermissionGranted(r4)
            if (r4 != 0) goto L14
            return
        L14:
            android.content.Context r4 = r1.mAppContext
            android.content.ContentResolver r4 = r4.getContentResolver()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r12 = 0
            android.net.Uri r6 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Artists.getContentUri()     // Catch: java.lang.Throwable -> Lde
            r13 = 2
            java.lang.String[] r7 = new java.lang.String[r13]     // Catch: java.lang.Throwable -> Lde
            r14 = 0
            r7[r14] = r3     // Catch: java.lang.Throwable -> Lde
            r15 = 1
            r7[r15] = r2     // Catch: java.lang.Throwable -> Lde
            r9 = 0
            r10 = 0
            r8 = 0
            r5 = r4
            android.database.Cursor r10 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lde
            if (r10 == 0) goto L6a
            int r5 = r10.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L63
            int r6 = r10.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L63
        L3f:
            boolean r7 = r10.moveToNext()     // Catch: java.lang.Throwable -> L63
            if (r7 == 0) goto L67
            java.lang.String r7 = r10.getString(r5)     // Catch: java.lang.Throwable -> L63
            r11.add(r7)     // Catch: java.lang.Throwable -> L63
            java.io.File r8 = new java.io.File     // Catch: java.lang.Throwable -> L63
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L63
            boolean r7 = r8.exists()     // Catch: java.lang.Throwable -> L63
            if (r7 != 0) goto L3f
            java.lang.String r7 = r10.getString(r6)     // Catch: java.lang.Throwable -> L63
            android.net.Uri r7 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Artists.getContentUri(r7)     // Catch: java.lang.Throwable -> L63
            r4.delete(r7, r12, r12)     // Catch: java.lang.Throwable -> L63
            goto L3f
        L63:
            r0 = move-exception
            r12 = r10
            goto Ldf
        L67:
            r10.close()     // Catch: java.lang.Throwable -> L63
        L6a:
            android.net.Uri r6 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Albums.getContentUri()     // Catch: java.lang.Throwable -> Ldb
            r5 = 3
            java.lang.String[] r7 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> Ldb
            r7[r14] = r2     // Catch: java.lang.Throwable -> Ldb
            r7[r15] = r3     // Catch: java.lang.Throwable -> Ldb
            r7[r13] = r0     // Catch: java.lang.Throwable -> Ldb
            r9 = 0
            r13 = 0
            r8 = 0
            r5 = r4
            r14 = r10
            r10 = r13
            android.database.Cursor r5 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Ld8
            if (r5 == 0) goto Lba
            int r2 = r5.getColumnIndex(r2)     // Catch: java.lang.Throwable -> Lb7
            int r3 = r5.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Lb7
            int r0 = r5.getColumnIndex(r0)     // Catch: java.lang.Throwable -> Lb7
        L8f:
            boolean r6 = r5.moveToNext()     // Catch: java.lang.Throwable -> Lb7
            if (r6 == 0) goto Lba
            java.lang.String r6 = r5.getString(r2)     // Catch: java.lang.Throwable -> Lb7
            r11.add(r6)     // Catch: java.lang.Throwable -> Lb7
            java.io.File r7 = new java.io.File     // Catch: java.lang.Throwable -> Lb7
            r7.<init>(r6)     // Catch: java.lang.Throwable -> Lb7
            boolean r6 = r7.exists()     // Catch: java.lang.Throwable -> Lb7
            if (r6 != 0) goto L8f
            java.lang.String r6 = r5.getString(r3)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r7 = r5.getString(r0)     // Catch: java.lang.Throwable -> Lb7
            android.net.Uri r6 = com.sonyericsson.music.metadata.provider.MusicInfoStore.Albums.getContentUri(r6, r7)     // Catch: java.lang.Throwable -> Lb7
            r4.delete(r6, r12, r12)     // Catch: java.lang.Throwable -> Lb7
            goto L8f
        Lb7:
            r0 = move-exception
            r12 = r5
            goto Ldf
        Lba:
            if (r5 == 0) goto Lbf
            r5.close()
        Lbf:
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto Ld7
            android.content.Context r0 = r1.mAppContext
            java.lang.String r2 = com.sonyericsson.music.common.ArtistImageUtils.getArtistArtFolderName()
            removeUnused(r0, r2, r11)
            android.content.Context r0 = r1.mAppContext
            java.lang.String r2 = com.sonyericsson.music.common.AlbumArtUtils.getAlbumArtFolderName()
            removeUnused(r0, r2, r11)
        Ld7:
            return
        Ld8:
            r0 = move-exception
        Ld9:
            r12 = r14
            goto Ldf
        Ldb:
            r0 = move-exception
            r14 = r10
            goto Ld9
        Lde:
            r0 = move-exception
        Ldf:
            if (r12 == 0) goto Le4
            r12.close()
        Le4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.UpdateMusicInfo.cleanUpUnusedArt():void");
    }
}
