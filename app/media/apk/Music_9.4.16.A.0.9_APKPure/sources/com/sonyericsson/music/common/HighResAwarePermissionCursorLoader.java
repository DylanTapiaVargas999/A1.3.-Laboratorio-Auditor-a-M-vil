package com.sonyericsson.music.common;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.loader.content.Loader;
import androidx.loader.content.Loader.ForceLoadContentObserver;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public class HighResAwarePermissionCursorLoader extends PermissionCursorLoader {
    private final Context mContext;
    private final MusicInfoStore.HighResMedia.Type mHighResType;
    private ForceLoadContentObserver mObserver;
    private boolean mRegisteredObserver;

    public HighResAwarePermissionCursorLoader(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3, MusicInfoStore.HighResMedia.Type type) {
        super(context, uri, strArr, str, strArr2, str2, str3);
        this.mContext = context.getApplicationContext();
        this.mHighResType = type;
        this.mObserver = new Loader.ForceLoadContentObserver();
    }

    @Override // com.sonyericsson.music.common.PermissionCursorLoader, androidx.loader.content.CursorLoader, androidx.loader.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        Cursor loadInBackground = super.loadInBackground();
        if (loadInBackground != null) {
            MusicInfoStore.HighResMedia.Type type = this.mHighResType;
            return new HighResAttachedCursor(loadInBackground, type != null ? HDAudioUtils.getHDContent(this.mContext, MusicInfoStore.HighResMedia.Source.MEDIA_STORE, type) : null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.Loader
    public void onReset() {
        super.onReset();
        if (this.mRegisteredObserver) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mObserver);
            this.mRegisteredObserver = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.Loader
    public void onStartLoading() {
        super.onStartLoading();
        if (this.mRegisteredObserver || this.mHighResType == null) {
            return;
        }
        this.mContext.getContentResolver().registerContentObserver(MusicInfoStore.HighResMedia.getContentUri(), true, this.mObserver);
        this.mRegisteredObserver = true;
    }
}
