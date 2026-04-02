package com.google.android.gms.measurement.internal;

import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzku extends zzaz {
    private final /* synthetic */ zzkf zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzku(zzkf zzkfVar, zzjs zzjsVar) {
        super(zzjsVar);
        this.zza = zzkfVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaz
    public final void zzb() {
        final zzkf zzm = this.zza.zzm();
        Objects.requireNonNull(zzm);
        new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkt
            @Override // java.lang.Runnable
            public final void run() {
                zzkf.this.zzas();
            }
        }).start();
    }
}
