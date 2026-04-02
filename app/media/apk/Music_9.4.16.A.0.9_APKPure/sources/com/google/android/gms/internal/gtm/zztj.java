package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
final class zztj extends zztf {
    private final zztl zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zztj(zztl zztlVar, int i) {
        super(zztlVar.size(), i);
        this.zza = zztlVar;
    }

    @Override // com.google.android.gms.internal.gtm.zztf
    protected final Object zza(int i) {
        return this.zza.get(i);
    }
}
