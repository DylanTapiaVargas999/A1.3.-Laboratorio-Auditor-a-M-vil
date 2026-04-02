package com.google.android.gms.tagmanager;

import android.content.Context;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbw implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzbx zzc;
    final /* synthetic */ zzbx zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbw(zzbx zzbxVar, zzbx zzbxVar2, long j, String str) {
        this.zzd = zzbxVar2;
        this.zza = j;
        this.zzb = str;
        this.zzc = zzbxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzby zzbyVar;
        zzby zzbyVar2;
        Context context;
        zzbyVar = this.zzc.zze;
        if (zzbyVar == null) {
            zzbx zzbxVar = this.zzc;
            zzbx zzbxVar2 = this.zzd;
            zzfa zzg = zzfa.zzg();
            context = zzbxVar.zzf;
            zzg.zzl(context, zzbxVar2);
            this.zzc.zze = zzg.zzf();
        }
        zzbx zzbxVar3 = this.zzc;
        long j = this.zza;
        String str = this.zzb;
        zzbyVar2 = zzbxVar3.zze;
        zzbyVar2.zzb(j, str);
    }
}
