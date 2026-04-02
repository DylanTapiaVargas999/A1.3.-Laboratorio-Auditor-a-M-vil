package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzce extends zzbr {
    private final zzau zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzce(zzbu zzbuVar) {
        super(zzbuVar);
        this.zza = new zzau();
    }

    public final zzau zza() {
        zzV();
        return this.zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzbr
    protected final void zzd() {
        zzq().zzc().zzc(this.zza);
        zzfg zzB = zzB();
        zzB.zzV();
        String str = zzB.zzb;
        if (str != null) {
            this.zza.zzk(str);
        }
        zzB.zzV();
        String str2 = zzB.zza;
        if (str2 != null) {
            this.zza.zzl(str2);
        }
    }
}
