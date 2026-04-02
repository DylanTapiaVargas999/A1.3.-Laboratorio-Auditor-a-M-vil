package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public abstract class zzfp extends SQLiteOpenHelper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfp(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, true == str.equals(GoogleAnalyticsConstants.EMPTY_LABEL) ? null : str, (SQLiteDatabase.CursorFactory) null, 1);
        int i2 = zzfr.zza;
        zzfm.zza();
    }
}
