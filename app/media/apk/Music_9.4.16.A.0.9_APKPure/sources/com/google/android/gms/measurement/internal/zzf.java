package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
/* loaded from: classes.dex */
final class zzf {
    private final zzjx zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzf(zzjx zzjxVar) {
        this.zza = zzjxVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzf zza(String str) {
        return new zzf((TextUtils.isEmpty(str) || str.length() > 1) ? zzjx.UNINITIALIZED : zzju.zza(str.charAt(0)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzjx zza() {
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzb() {
        return String.valueOf(zzju.zza(this.zza));
    }
}
