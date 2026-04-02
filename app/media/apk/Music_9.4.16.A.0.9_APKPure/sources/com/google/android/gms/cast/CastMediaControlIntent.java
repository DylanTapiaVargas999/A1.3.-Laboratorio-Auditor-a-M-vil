package com.google.android.gms.cast;
/* loaded from: classes.dex */
public abstract class CastMediaControlIntent {
    public static String categoryForCast(String str) {
        if (str != null) {
            zzt zztVar = new zzt(null);
            zzt.zza(zztVar, str);
            return zzu.zza(zzt.zzd(zztVar));
        }
        throw new IllegalArgumentException("applicationId cannot be null");
    }
}
