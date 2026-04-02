package com.google.android.gms.internal.measurement;
/* loaded from: classes.dex */
public final class zzqe implements zzqb {
    private static final zzhu<Boolean> zza;

    static {
        zzic zza2 = new zzic(zzhv.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = zza2.zza("measurement.tcf.consent_fix", false);
        zza2.zza("measurement.tcf.client", true);
        zza2.zza("measurement.tcf.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.zzqb
    public final boolean zza() {
        return zza.zza().booleanValue();
    }
}
