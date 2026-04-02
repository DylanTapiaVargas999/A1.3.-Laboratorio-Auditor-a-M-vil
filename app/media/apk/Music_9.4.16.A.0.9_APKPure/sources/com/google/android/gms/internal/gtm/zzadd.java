package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
final class zzadd implements zzady {
    private static final zzadj zza = new zzadb();
    private final zzadj zzb;

    public zzadd() {
        zzabz zza2 = zzabz.zza();
        int i = zzadt.zza;
        zzadc zzadcVar = new zzadc(zza2, zza);
        byte[] bArr = zzaco.zzb;
        this.zzb = zzadcVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzady
    public final zzadx zza(Class cls) {
        int i = zzadz.zza;
        if (!zzacf.class.isAssignableFrom(cls)) {
            int i2 = zzadt.zza;
        }
        zzadi zzb = this.zzb.zzb(cls);
        if (zzb.zzb()) {
            int i3 = zzadt.zza;
            return zzadp.zzc(zzadz.zzm(), zzabt.zza(), zzb.zza());
        }
        int i4 = zzadt.zza;
        return zzado.zzm(cls, zzb, zzads.zza(), zzacz.zza(), zzadz.zzm(), zzb.zzc() + (-1) != 1 ? zzabt.zza() : null, zzadh.zza());
    }
}
