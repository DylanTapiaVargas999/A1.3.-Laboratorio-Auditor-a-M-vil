package com.google.android.gms.internal.measurement;
/* loaded from: classes.dex */
public final class zznr implements zzns {
    private static final zzhu<Boolean> zza;

    static {
        zzic zza2 = new zzic(zzhv.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = zza2.zza("measurement.service.ad_impression.convert_value_to_double", true);
        zza2.zza("measurement.client.ad_impression", true);
        zza2.zza("measurement.service.separate_public_internal_event_blacklisting", true);
        zza2.zza("measurement.service.ad_impression", true);
    }

    @Override // com.google.android.gms.internal.measurement.zzns
    public final boolean zza() {
        return zza.zza().booleanValue();
    }
}
