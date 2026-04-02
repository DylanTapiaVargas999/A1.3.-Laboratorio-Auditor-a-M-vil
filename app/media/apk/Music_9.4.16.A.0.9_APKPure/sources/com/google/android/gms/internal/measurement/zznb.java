package com.google.android.gms.internal.measurement;

import java.io.IOException;
/* loaded from: classes.dex */
final class zznb extends zzmz<zzmy, zzmy> {
    private static void zza(Object obj, zzmy zzmyVar) {
        ((zzki) obj).zzb = zzmyVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ int zza(zzmy zzmyVar) {
        return zzmyVar.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzmz
    final /* synthetic */ zzmy zza() {
        return zzmy.zzd();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ zzmy zza(zzmy zzmyVar, zzmy zzmyVar2) {
        zzmy zzmyVar3 = zzmyVar;
        zzmy zzmyVar4 = zzmyVar2;
        return zzmy.zzc().equals(zzmyVar4) ? zzmyVar3 : zzmy.zzc().equals(zzmyVar3) ? zzmy.zza(zzmyVar3, zzmyVar4) : zzmyVar3.zza(zzmyVar4);
    }

    @Override // com.google.android.gms.internal.measurement.zzmz
    final /* synthetic */ void zza(zzmy zzmyVar, int i, int i2) {
        zzmyVar.zza((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.measurement.zzmz
    final /* synthetic */ void zza(zzmy zzmyVar, int i, long j) {
        zzmyVar.zza((i << 3) | 1, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ void zza(zzmy zzmyVar, int i, zziz zzizVar) {
        zzmyVar.zza((i << 3) | 2, zzizVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmz
    final /* synthetic */ void zza(zzmy zzmyVar, int i, zzmy zzmyVar2) {
        zzmyVar.zza((i << 3) | 3, zzmyVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ void zza(zzmy zzmyVar, zznq zznqVar) throws IOException {
        zzmyVar.zza(zznqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final boolean zza(zzmg zzmgVar) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ int zzb(zzmy zzmyVar) {
        return zzmyVar.zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ void zzb(zzmy zzmyVar, int i, long j) {
        zzmyVar.zza(i << 3, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ void zzb(zzmy zzmyVar, zznq zznqVar) throws IOException {
        zzmyVar.zzb(zznqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ void zzb(Object obj, zzmy zzmyVar) {
        zza(obj, zzmyVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ zzmy zzc(Object obj) {
        zzmy zzmyVar = ((zzki) obj).zzb;
        if (zzmyVar == zzmy.zzc()) {
            zzmy zzd = zzmy.zzd();
            zza(obj, zzd);
            return zzd;
        }
        return zzmyVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ void zzc(Object obj, zzmy zzmyVar) {
        zza(obj, zzmyVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final /* synthetic */ zzmy zzd(Object obj) {
        return ((zzki) obj).zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzmz
    final /* synthetic */ zzmy zze(zzmy zzmyVar) {
        zzmy zzmyVar2 = zzmyVar;
        zzmyVar2.zze();
        return zzmyVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzmz
    public final void zzf(Object obj) {
        ((zzki) obj).zzb.zze();
    }
}
