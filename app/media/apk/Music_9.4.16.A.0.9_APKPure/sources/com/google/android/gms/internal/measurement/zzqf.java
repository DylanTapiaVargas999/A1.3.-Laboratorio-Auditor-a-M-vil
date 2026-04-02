package com.google.android.gms.internal.measurement;
/* loaded from: classes.dex */
public final class zzqf implements zzqg {
    private static final zzhu<Boolean> zza = new zzic(zzhv.zza("com.google.android.gms.measurement")).zzb().zza().zza("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.zzqg
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzqg
    public final boolean zzb() {
        return zza.zza().booleanValue();
    }
}
