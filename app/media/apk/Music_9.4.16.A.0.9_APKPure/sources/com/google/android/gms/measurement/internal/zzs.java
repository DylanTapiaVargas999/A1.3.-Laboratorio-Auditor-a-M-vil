package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;
/* loaded from: classes.dex */
public final class zzs extends BroadcastReceiver {
    private final zzim zza;

    public zzs(zzim zzimVar) {
        this.zza = zzimVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            this.zza.zzj().zzr().zza("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            this.zza.zzj().zzr().zza("App receiver called with null action");
        } else if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            final zzim zzimVar = this.zza;
            if (com.google.android.gms.internal.measurement.zzpf.zza() && zzimVar.zzf().zzf(null, zzbl.zzcv)) {
                zzimVar.zzj().zzq().zza("App receiver notified triggers are available");
                zzimVar.zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzu
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzim zzimVar2 = zzim.this;
                        if (!zzimVar2.zzv().zzx()) {
                            zzimVar2.zzj().zzr().zza("registerTrigger called but app not eligible");
                            return;
                        }
                        zzimVar2.zzp().zzaq();
                        final zzkf zzp = zzimVar2.zzp();
                        Objects.requireNonNull(zzp);
                        new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzr
                            @Override // java.lang.Runnable
                            public final void run() {
                                zzkf.this.zzas();
                            }
                        }).start();
                    }
                });
            }
        } else if (!action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
            this.zza.zzj().zzr().zza("App receiver called with unknown action");
        } else if (this.zza.zzf().zzf(null, zzbl.zzcq)) {
            this.zza.zzj().zzq().zza("[sgtm] App Receiver notified batches are available");
            this.zza.zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzt
                @Override // java.lang.Runnable
                public final void run() {
                    zzs.this.zza.zzr().zza(((Long) zzbl.zzac.zza(null)).longValue());
                }
            });
        }
    }
}
