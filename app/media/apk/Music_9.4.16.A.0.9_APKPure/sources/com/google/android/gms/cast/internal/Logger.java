package com.google.android.gms.cast.internal;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.Locale;
/* loaded from: classes.dex */
public class Logger {
    protected final String zza;
    private final boolean zzb;
    private final String zzc;
    private boolean zzd;

    public Logger(String str) {
        this(str, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Logger(String str, String str2) {
        Preconditions.checkNotEmpty(str, "The log tag cannot be null or empty.");
        this.zza = str;
        this.zzc = str2;
        this.zzb = str.length() <= 23;
        this.zzd = false;
    }

    private static final boolean zzd() {
        return !Build.TYPE.equals("user");
    }

    public void d(String str, Object... objArr) {
        if (zzc()) {
            Log.d(this.zza, zza(str, objArr));
        }
    }

    public void d(Throwable th, String str, Object... objArr) {
        if (zzc()) {
            Log.d(this.zza, zza(str, objArr), th);
        }
    }

    public void e(String str, Object... objArr) {
        Log.e(this.zza, zza(str, objArr));
    }

    public void e(Throwable th, String str, Object... objArr) {
        Log.e(this.zza, zza(str, objArr), th);
    }

    public void v(String str, Object... objArr) {
        if (zzd() && this.zzb && Log.isLoggable(this.zza, 2)) {
            Log.v(this.zza, zza(str, objArr));
        }
    }

    public void w(String str, Object... objArr) {
        Log.w(this.zza, zza(str, objArr));
    }

    protected final String zza(String str, Object... objArr) {
        if (objArr.length != 0) {
            str = String.format(Locale.ROOT, str, objArr);
        }
        String format = TextUtils.isEmpty(this.zzc) ? GoogleAnalyticsConstants.EMPTY_LABEL : String.format("[%s] ", this.zzc);
        return !TextUtils.isEmpty(format) ? format.concat(String.valueOf(str)) : str;
    }

    public final boolean zzc() {
        if (zzd()) {
            if (this.zzd) {
                return true;
            }
            return this.zzb && Log.isLoggable(this.zza, 3);
        }
        return false;
    }
}
