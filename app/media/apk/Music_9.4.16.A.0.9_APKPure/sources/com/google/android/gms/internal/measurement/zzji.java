package com.google.android.gms.internal.measurement;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzji {
    private final zzjr zza;
    private final byte[] zzb;

    private zzji(int i) {
        byte[] bArr = new byte[i];
        this.zzb = bArr;
        this.zza = zzjr.zzb(bArr);
    }

    public final zziz zza() {
        this.zza.zzb();
        return new zzjk(this.zzb);
    }

    public final zzjr zzb() {
        return this.zza;
    }
}
