package com.google.android.gms.internal.cast;
/* loaded from: classes.dex */
final class zzhf extends zzgx {
    private final zzhh zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhf(zzhh zzhhVar, int i) {
        super(zzhhVar.size(), i);
        this.zza = zzhhVar;
    }

    @Override // com.google.android.gms.internal.cast.zzgx
    protected final Object zza(int i) {
        return this.zza.get(i);
    }
}
