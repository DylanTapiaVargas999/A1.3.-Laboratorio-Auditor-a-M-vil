package com.google.android.gms.measurement.internal;

import java.util.List;
/* loaded from: classes.dex */
final class zzif implements com.google.android.gms.internal.measurement.zzv {
    private final /* synthetic */ zzhz zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzif(zzhz zzhzVar) {
        this.zza = zzhzVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void zza(com.google.android.gms.internal.measurement.zzs zzsVar, String str, List list, boolean z, boolean z2) {
        zzhe zzc;
        int i = zzih.zza[zzsVar.ordinal()];
        if (i == 1) {
            zzc = this.zza.zzj().zzc();
        } else if (i == 2) {
            zzhc zzj = this.zza.zzj();
            zzc = z ? zzj.zzo() : !z2 ? zzj.zzm() : zzj.zzg();
        } else if (i != 3) {
            zzc = i != 4 ? this.zza.zzj().zzp() : this.zza.zzj().zzq();
        } else {
            zzhc zzj2 = this.zza.zzj();
            zzc = z ? zzj2.zzx() : !z2 ? zzj2.zzw() : zzj2.zzr();
        }
        int size = list.size();
        if (size == 1) {
            zzc.zza(str, list.get(0));
        } else if (size == 2) {
            zzc.zza(str, list.get(0), list.get(1));
        } else if (size != 3) {
            zzc.zza(str);
        } else {
            zzc.zza(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
