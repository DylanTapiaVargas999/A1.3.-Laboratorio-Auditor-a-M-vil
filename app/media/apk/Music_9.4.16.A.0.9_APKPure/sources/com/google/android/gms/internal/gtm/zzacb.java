package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public class zzacb extends zzaca implements zzadm {
    /* JADX INFO: Access modifiers changed from: protected */
    public zzacb(zzacc zzaccVar) {
        super(zzaccVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzaca
    public final void zzH() {
        super.zzH();
        if (((zzacc) this.zza).zza != zzabv.zze()) {
            zzacc zzaccVar = (zzacc) this.zza;
            zzaccVar.zza = zzaccVar.zza.clone();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaca, com.google.android.gms.internal.gtm.zzadk
    /* renamed from: zzJ */
    public final zzacc zzE() {
        zzacf zzE;
        if (((zzacc) this.zza).zzar()) {
            ((zzacc) this.zza).zza.zzi();
            zzE = super.zzE();
        } else {
            zzE = this.zza;
        }
        return (zzacc) zzE;
    }
}
