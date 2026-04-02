package com.sonyericsson.music.library;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import androidx.loader.content.CursorLoader;
import androidx.loader.content.Loader;
import androidx.loader.content.Loader.ForceLoadContentObserver;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.FolderUtils;
import com.sonyericsson.music.common.HDAudioUtils;
import com.sonyericsson.music.common.HighResAttachedCursor;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public class FolderLoader extends CursorLoader {
    private String mFolderId;
    private volatile boolean mIsObserverRegistered;
    private ForceLoadContentObserver mObserver;

    public FolderLoader(Context context, String str) {
        super(context);
        this.mObserver = new Loader.ForceLoadContentObserver();
        this.mIsObserverRegistered = false;
        this.mFolderId = str;
    }

    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        if (PermissionUtils.isReadStoragePermissionGranted(getContext())) {
            ContentResolver contentResolver = getContext().getContentResolver();
            Cursor audioFilesFromFolder = FolderUtils.getAudioFilesFromFolder(contentResolver, this.mFolderId);
            r1 = audioFilesFromFolder != null ? new HighResAttachedCursor(audioFilesFromFolder, HDAudioUtils.getHDContent(getContext(), MusicInfoStore.HighResMedia.Source.MEDIA_STORE, MusicInfoStore.HighResMedia.Type.TRACK)) : null;
            if (!this.mIsObserverRegistered && !isReset()) {
                synchronized (this) {
                    try {
                        if (!this.mIsObserverRegistered) {
                            contentResolver.registerContentObserver(MediaStore.Files.getContentUri(DBUtils.EXTERNAL_MEDIA), false, this.mObserver);
                            contentResolver.registerContentObserver(MusicInfoStore.HighResMedia.getContentUri(), false, this.mObserver);
                            this.mIsObserverRegistered = true;
                        }
                    } finally {
                    }
                }
            }
        }
        return r1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.Loader
    public void onReset() {
        super.onReset();
        synchronized (this) {
            try {
                if (this.mIsObserverRegistered) {
                    getContext().getContentResolver().unregisterContentObserver(this.mObserver);
                }
                this.mIsObserverRegistered = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
