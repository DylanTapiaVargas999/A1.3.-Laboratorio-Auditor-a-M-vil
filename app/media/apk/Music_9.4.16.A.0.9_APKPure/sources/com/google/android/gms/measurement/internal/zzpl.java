package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzpl implements zzhi {
    private final /* synthetic */ String zza;
    private final /* synthetic */ List zzb;
    private final /* synthetic */ zzpk zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpl(zzpk zzpkVar, String str, List list) {
        this.zza = str;
        this.zzb = list;
        this.zzc = zzpkVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzhi
    public final void zza(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.zzc.zza(true, i, th, bArr, this.zza, this.zzb);
    }
}
