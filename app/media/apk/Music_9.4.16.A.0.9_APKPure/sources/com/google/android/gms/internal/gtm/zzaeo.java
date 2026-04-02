package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
final class zzaeo extends zzaem {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.gtm.zzaem
    public final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzacf zzacfVar = (zzacf) obj;
        zzaen zzaenVar = zzacfVar.zzc;
        if (zzaenVar == zzaen.zzc()) {
            zzaen zzf = zzaen.zzf();
            zzacfVar.zzc = zzf;
            return zzf;
        }
        return zzaenVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzaem
    final /* synthetic */ Object zzb() {
        return zzaen.zzf();
    }

    @Override // com.google.android.gms.internal.gtm.zzaem
    final /* synthetic */ Object zzc(Object obj) {
        zzaen zzaenVar = (zzaen) obj;
        zzaenVar.zzh();
        return zzaenVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzaem
    final /* bridge */ /* synthetic */ void zzd(Object obj, int i, int i2) {
        ((zzaen) obj).zzj((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.gtm.zzaem
    final /* bridge */ /* synthetic */ void zze(Object obj, int i, long j) {
        ((zzaen) obj).zzj((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.gtm.zzaem
    final /* bridge */ /* synthetic */ void zzf(Object obj, int i, Object obj2) {
        ((zzaen) obj).zzj((i << 3) | 3, (zzaen) obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.gtm.zzaem
    public final /* bridge */ /* synthetic */ void zzg(Object obj, int i, zzyx zzyxVar) {
        ((zzaen) obj).zzj((i << 3) | 2, zzyxVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.gtm.zzaem
    public final /* bridge */ /* synthetic */ void zzh(Object obj, int i, long j) {
        ((zzaen) obj).zzj(i << 3, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.gtm.zzaem
    public final void zzi(Object obj) {
        ((zzacf) obj).zzc.zzh();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.gtm.zzaem
    public final /* synthetic */ void zzj(Object obj, Object obj2) {
        ((zzacf) obj).zzc = (zzaen) obj2;
    }
}
