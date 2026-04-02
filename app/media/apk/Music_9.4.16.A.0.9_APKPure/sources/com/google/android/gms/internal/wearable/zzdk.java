package com.google.android.gms.internal.wearable;
/* loaded from: classes.dex */
final class zzdk implements zzee {
    private static final zzdq zza = new zzdi();
    private final zzdq zzb;

    public zzdk() {
        zzcj zza2 = zzcj.zza();
        int i = zzea.zza;
        zzdj zzdjVar = new zzdj(zza2, zza);
        byte[] bArr = zzcv.zzb;
        this.zzb = zzdjVar;
    }

    @Override // com.google.android.gms.internal.wearable.zzee
    public final zzed zza(Class cls) {
        int i = zzef.zza;
        if (!zzco.class.isAssignableFrom(cls)) {
            int i2 = zzea.zza;
        }
        zzdp zzb = this.zzb.zzb(cls);
        if (zzb.zzb()) {
            int i3 = zzea.zza;
            return zzdw.zzc(zzef.zzm(), zzce.zza(), zzb.zza());
        }
        int i4 = zzea.zza;
        return zzdv.zzl(cls, zzb, zzdy.zza(), zzdg.zza(), zzef.zzm(), zzb.zzc() + (-1) != 1 ? zzce.zza() : null, zzdo.zza());
    }
}
