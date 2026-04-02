package com.sonyericsson.music.common;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.loader.content.CursorLoader;
/* loaded from: classes.dex */
public class PermissionCursorLoader extends CursorLoader {
    private final String mPermission;

    public PermissionCursorLoader(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3) {
        super(context, uri, strArr, str, strArr2, str2);
        this.mPermission = str3;
    }

    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        if (TextUtils.isEmpty(this.mPermission) || PermissionUtils.isPermissionGranted(getContext(), this.mPermission)) {
            return super.loadInBackground();
        }
        return null;
    }
}
