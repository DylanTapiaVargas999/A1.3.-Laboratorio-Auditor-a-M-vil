package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
/* loaded from: classes.dex */
public final class zzoc {
    private final Context zza;

    public zzoc(Context context) {
        Preconditions.checkNotNull(context);
        this.zza = context;
    }

    public static /* synthetic */ void zza(zzoc zzocVar, int i, zzhc zzhcVar, Intent intent) {
        if (((zzof) zzocVar.zza).zza(i)) {
            zzhcVar.zzq().zza("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            zzocVar.zzc().zzq().zza("Completed wakeful intent.");
            ((zzof) zzocVar.zza).zza(intent);
        }
    }

    public static /* synthetic */ void zza(zzoc zzocVar, JobParameters jobParameters) {
        Log.v("FA", "AppMeasurementJobService processed last Scion upload request.");
        ((zzof) zzocVar.zza).zza(jobParameters, false);
    }

    public static /* synthetic */ void zza(zzoc zzocVar, zzhc zzhcVar, JobParameters jobParameters) {
        zzhcVar.zzq().zza("AppMeasurementJobService processed last upload request.");
        ((zzof) zzocVar.zza).zza(jobParameters, false);
    }

    private final void zza(zzpk zzpkVar, Runnable runnable) {
        zzpkVar.zzl().zzb(new zzog(this, zzpkVar, runnable));
    }

    private final zzhc zzc() {
        return zzim.zza(this.zza, null, null).zzj();
    }

    public final int zza(final Intent intent, int i, final int i2) {
        final zzhc zzj = zzim.zza(this.zza, null, null).zzj();
        if (intent == null) {
            zzj.zzr().zza("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        zzj.zzq().zza("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            zza(zzpk.zza(this.zza), new Runnable() { // from class: com.google.android.gms.measurement.internal.zzoe
                @Override // java.lang.Runnable
                public final void run() {
                    zzoc.zza(zzoc.this, i2, zzj, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder zza(Intent intent) {
        if (intent == null) {
            zzc().zzg().zza("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzir(zzpk.zza(this.zza));
        }
        zzc().zzr().zza("onBind received unknown action", action);
        return null;
    }

    public final void zza() {
        zzim.zza(this.zza, null, null).zzj().zzq().zza("Local AppMeasurementService is starting up");
    }

    public final boolean zza(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("action");
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            zzpk zza = zzpk.zza(this.zza);
            final zzhc zzj = zza.zzj();
            zzj.zzq().zza("Local AppMeasurementJobService called. action", (String) Preconditions.checkNotNull(string));
            zza(zza, new Runnable() { // from class: com.google.android.gms.measurement.internal.zzod
                @Override // java.lang.Runnable
                public final void run() {
                    zzoc.zza(zzoc.this, zzj, jobParameters);
                }
            });
        }
        if (Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            String str = (String) Preconditions.checkNotNull(string);
            com.google.android.gms.internal.measurement.zzed zza2 = com.google.android.gms.internal.measurement.zzed.zza(this.zza);
            if (((Boolean) zzbl.zzcs.zza(null)).booleanValue()) {
                zza2.zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzob
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzoc.zza(zzoc.this, jobParameters);
                    }
                });
                return true;
            }
            return true;
        }
        return true;
    }

    public final void zzb() {
        zzim.zza(this.zza, null, null).zzj().zzq().zza("Local AppMeasurementService is shutting down");
    }

    public final void zzb(Intent intent) {
        if (intent == null) {
            zzc().zzg().zza("onRebind called with null intent");
            return;
        }
        zzc().zzq().zza("onRebind called. action", intent.getAction());
    }

    public final boolean zzc(Intent intent) {
        if (intent == null) {
            zzc().zzg().zza("onUnbind called with null intent");
            return true;
        }
        zzc().zzq().zza("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
