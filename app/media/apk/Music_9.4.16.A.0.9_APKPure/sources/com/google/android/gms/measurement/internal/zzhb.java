package com.google.android.gms.measurement.internal;

import com.sonyericsson.music.common.IntentConstants;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzhb implements Runnable {
    private final /* synthetic */ int zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ Object zzc;
    private final /* synthetic */ Object zzd;
    private final /* synthetic */ Object zze;
    private final /* synthetic */ zzhc zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhb(zzhc zzhcVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.zza = i;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        this.zze = obj3;
        this.zzf = zzhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        long j;
        char c2;
        long j2;
        zzhc zzhcVar;
        char c3;
        zzho zzn = this.zzf.zzu.zzn();
        if (!zzn.zzah()) {
            this.zzf.zza(6, "Persisted config not initialized. Not logging error/warn");
            return;
        }
        c = this.zzf.zza;
        if (c == 0) {
            if (this.zzf.zze().zzaa()) {
                zzhcVar = this.zzf;
                c3 = 'C';
            } else {
                zzhcVar = this.zzf;
                c3 = 'c';
            }
            zzhcVar.zza = c3;
        }
        j = this.zzf.zzb;
        if (j < 0) {
            this.zzf.zzb = 118003L;
        }
        char charAt = "01VDIWEA?".charAt(this.zza);
        c2 = this.zzf.zza;
        j2 = this.zzf.zzb;
        String str = "2" + charAt + c2 + j2 + ":" + zzhc.zza(true, this.zzb, this.zzc, this.zzd, this.zze);
        if (str.length() > 1024) {
            str = this.zzb.substring(0, IntentConstants.KEYCODE_VENDOR_1);
        }
        zzhs zzhsVar = zzn.zzb;
        if (zzhsVar != null) {
            zzhsVar.zza(str, 1L);
        }
    }
}
