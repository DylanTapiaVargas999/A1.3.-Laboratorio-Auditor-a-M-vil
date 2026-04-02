package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.ConnectionTracker;
/* loaded from: classes.dex */
final class zzhv implements Runnable {
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzbz zza;
    private final /* synthetic */ ServiceConnection zzb;
    private final /* synthetic */ zzhw zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhv(zzhw zzhwVar, com.google.android.gms.internal.measurement.zzbz zzbzVar, ServiceConnection serviceConnection) {
        this.zza = zzbzVar;
        this.zzb = serviceConnection;
        this.zzc = zzhwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        zzhe zzg;
        String str2;
        zzhw zzhwVar = this.zzc;
        zzht zzhtVar = zzhwVar.zza;
        str = zzhwVar.zzb;
        com.google.android.gms.internal.measurement.zzbz zzbzVar = this.zza;
        ServiceConnection serviceConnection = this.zzb;
        Bundle zza = zzhtVar.zza(str, zzbzVar);
        zzhtVar.zza.zzl().zzv();
        zzhtVar.zza.zzaa();
        if (zza != null) {
            long j = zza.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                zzg = zzhtVar.zza.zzj().zzr();
                str2 = "Service response is missing Install Referrer install timestamp";
            } else {
                String string = zza.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    zzg = zzhtVar.zza.zzj().zzg();
                    str2 = "No referrer defined in Install Referrer response";
                } else {
                    zzhtVar.zza.zzj().zzq().zza("InstallReferrer API result", string);
                    zzqd zzv = zzhtVar.zza.zzv();
                    Bundle zza2 = zzv.zza(Uri.parse("?" + string));
                    if (zza2 == null) {
                        zzg = zzhtVar.zza.zzj().zzg();
                        str2 = "No campaign params defined in Install Referrer result";
                    } else {
                        if (zza2.containsKey("gclid") || zza2.containsKey("gbraid")) {
                            long j2 = zza.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                            if (j2 > 0) {
                                zza2.putLong("click_timestamp", j2);
                            }
                        }
                        if (j == zzhtVar.zza.zzn().zzd.zza()) {
                            zzhtVar.zza.zzj().zzq().zza("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (zzhtVar.zza.zzae()) {
                            zzhtVar.zza.zzn().zzd.zza(j);
                            zzhtVar.zza.zzj().zzq().zza("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            zza2.putString("_cis", "referrer API v2");
                            zzhtVar.zza.zzp().zza("auto", "_cmp", zza2, str);
                        }
                    }
                }
            }
            zzg.zza(str2);
        }
        if (serviceConnection != null) {
            ConnectionTracker.getInstance().unbindService(zzhtVar.zza.zza(), serviceConnection);
        }
    }
}
