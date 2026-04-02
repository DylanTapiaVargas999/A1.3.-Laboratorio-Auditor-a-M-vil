package com.google.android.gms.internal.measurement;
/* loaded from: classes.dex */
public final class zzov implements zzow {
    private static final zzhu<Boolean> zza;

    static {
        zzic zza2 = new zzic(zzhv.zza("com.google.android.gms.measurement")).zzb().zza();
        zza2.zza("measurement.id.upload_controller_wait_initialization", 0L);
        zza = zza2.zza("measurement.upload_controller.wait_initialization", false);
    }

    @Override // com.google.android.gms.internal.measurement.zzow
    public final boolean zza() {
        return zza.zza().booleanValue();
    }
}
