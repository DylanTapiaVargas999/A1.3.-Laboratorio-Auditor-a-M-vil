package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
final class zzur implements zzuy {
    private final zzuy[] zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzur(zzuy... zzuyVarArr) {
        this.zza = zzuyVarArr;
    }

    @Override // com.google.android.gms.internal.cast.zzuy
    public final zzux zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzuy zzuyVar = this.zza[i];
            if (zzuyVar.zzc(cls)) {
                return zzuyVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.cast.zzuy
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.zza[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
