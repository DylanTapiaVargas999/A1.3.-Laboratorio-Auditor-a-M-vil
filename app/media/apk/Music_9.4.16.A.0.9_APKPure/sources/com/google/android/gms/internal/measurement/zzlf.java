package com.google.android.gms.internal.measurement;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzlf implements zzmi {
    private static final zzlo zza = new zzle();
    private final zzlo zzb;

    public zzlf() {
        this(new zzlg(zzkj.zza(), zza));
    }

    private zzlf(zzlo zzloVar) {
        this.zzb = (zzlo) zzkk.zza(zzloVar, "messageInfoFactory");
    }

    @Override // com.google.android.gms.internal.measurement.zzmi
    public final <T> zzmj<T> zza(Class<T> cls) {
        zzml.zza((Class<?>) cls);
        zzlp zza2 = this.zzb.zza(cls);
        if (zza2.zzc()) {
            return zzlx.zza(zzml.zza(), zzjy.zza(), zza2.zza());
        }
        return zzlv.zza(cls, zza2, zzmb.zza(), zzld.zza(), zzml.zza(), zzlh.zza[zza2.zzb().ordinal()] != 1 ? zzjy.zza() : null, zzlm.zza());
    }
}
