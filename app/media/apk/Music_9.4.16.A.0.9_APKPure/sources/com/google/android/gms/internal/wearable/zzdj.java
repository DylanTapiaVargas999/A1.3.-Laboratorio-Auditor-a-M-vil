package com.google.android.gms.internal.wearable;
/* loaded from: classes.dex */
final class zzdj implements zzdq {
    private final zzdq[] zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdj(zzdq... zzdqVarArr) {
        this.zza = zzdqVarArr;
    }

    @Override // com.google.android.gms.internal.wearable.zzdq
    public final zzdp zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            zzdq zzdqVar = this.zza[i];
            if (zzdqVar.zzc(cls)) {
                return zzdqVar.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.wearable.zzdq
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.zza[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
