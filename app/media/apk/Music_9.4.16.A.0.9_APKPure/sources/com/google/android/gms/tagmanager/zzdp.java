package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.Clock;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzdp implements zzfc {
    final /* synthetic */ zzdr zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdp(zzdr zzdrVar) {
        this.zza = zzdrVar;
    }

    @Override // com.google.android.gms.tagmanager.zzfc
    public final void zza(zzbv zzbvVar) {
        Clock clock;
        Clock clock2;
        long zza = zzbvVar.zza();
        if (zza == 0) {
            zzdr zzdrVar = this.zza;
            long zzb = zzbvVar.zzb();
            clock2 = this.zza.zzg;
            zzdr.zzi(zzdrVar, zzb, clock2.currentTimeMillis());
            return;
        }
        clock = this.zza.zzg;
        if (zza + 14400000 < clock.currentTimeMillis()) {
            this.zza.zzl(zzbvVar.zzb());
            long zzb2 = zzbvVar.zzb();
            zzdc.zzb.zzd("Giving up on failed hitId: " + zzb2);
        }
    }
}
