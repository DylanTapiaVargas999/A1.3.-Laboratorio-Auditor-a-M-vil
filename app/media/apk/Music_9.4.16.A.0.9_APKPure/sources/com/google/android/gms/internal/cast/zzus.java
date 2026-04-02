package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
final class zzus implements zzvl {
    private static final zzuy zza = new zzuq();
    private final zzuy zzb;

    public zzus() {
        zztt zza2 = zztt.zza();
        int i = zzvh.zza;
        zzur zzurVar = new zzur(zza2, zza);
        byte[] bArr = zzud.zzb;
        this.zzb = zzurVar;
    }

    @Override // com.google.android.gms.internal.cast.zzvl
    public final zzvk zza(Class cls) {
        int i = zzvm.zza;
        if (!zztx.class.isAssignableFrom(cls)) {
            int i2 = zzvh.zza;
        }
        zzux zzb = this.zzb.zzb(cls);
        if (zzb.zzb()) {
            int i3 = zzvh.zza;
            return zzve.zzi(zzvm.zzm(), zzto.zza(), zzb.zza());
        }
        int i4 = zzvh.zza;
        return zzvd.zzi(cls, zzb, zzvg.zza(), zzuo.zza(), zzvm.zzm(), zzb.zzc() + (-1) != 1 ? zzto.zza() : null, zzuw.zza());
    }
}
