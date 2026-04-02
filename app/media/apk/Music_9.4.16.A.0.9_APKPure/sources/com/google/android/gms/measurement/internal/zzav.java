package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
/* loaded from: classes.dex */
public final class zzav {
    private final String zza;
    private long zzb;
    private final /* synthetic */ zzap zzc;

    public zzav(zzap zzapVar, String str) {
        this.zzc = zzapVar;
        Preconditions.checkNotEmpty(str);
        this.zza = str;
        this.zzb = -1L;
    }

    public zzav(zzap zzapVar, String str, long j) {
        long zza;
        this.zzc = zzapVar;
        Preconditions.checkNotEmpty(str);
        this.zza = str;
        zza = zzapVar.zza("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)}, -1L);
        this.zzb = zza;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List zza() {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzav.zza():java.util.List");
    }
}
