package com.google.android.gms.internal.measurement;
/* loaded from: classes.dex */
public final class zzoc implements zznz {
    private static final zzhu<Long> zza;

    static {
        zzic zza2 = new zzic(zzhv.zza("com.google.android.gms.measurement")).zzb().zza();
        zza2.zza("measurement.client.3p_consent_state_v1", true);
        zza2.zza("measurement.service.consent_state_v1_W36", true);
        zza = zza2.zza("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.zznz
    public final long zza() {
        return zza.zza().longValue();
    }
}
