package com.google.android.gms.internal.measurement;
/* loaded from: classes.dex */
public final class zzpa implements zzox {
    private static final zzhu<Boolean> zza;

    static {
        zzic zza2 = new zzic(zzhv.zza("com.google.android.gms.measurement")).zzb().zza();
        zza2.zza("measurement.gmscore_feature_tracking", true);
        zza = zza2.zza("measurement.gmscore_client_telemetry", false);
    }

    @Override // com.google.android.gms.internal.measurement.zzox
    public final boolean zza() {
        return zza.zza().booleanValue();
    }
}
