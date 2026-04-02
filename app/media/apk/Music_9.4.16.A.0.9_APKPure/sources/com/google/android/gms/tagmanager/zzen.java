package com.google.android.gms.tagmanager;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzen {
    private final zzdn zza;
    private final com.google.android.gms.internal.gtm.zzap zzb;

    public zzen(zzdn zzdnVar, com.google.android.gms.internal.gtm.zzap zzapVar) {
        this.zza = zzdnVar;
        this.zzb = zzapVar;
    }

    public final int zza() {
        int zzY = ((com.google.android.gms.internal.gtm.zzap) this.zza.zza()).zzY();
        com.google.android.gms.internal.gtm.zzap zzapVar = this.zzb;
        return zzY + (zzapVar == null ? 0 : zzapVar.zzY());
    }

    public final com.google.android.gms.internal.gtm.zzap zzb() {
        return this.zzb;
    }

    public final zzdn zzc() {
        return this.zza;
    }
}
