package com.google.android.gms.analytics;

import com.google.android.gms.internal.gtm.zzbr;
import com.google.android.gms.internal.gtm.zzbu;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzv extends zzbr {
    final /* synthetic */ Tracker zza;
    private long zzd;
    private boolean zze;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzv(Tracker tracker, zzbu zzbuVar) {
        super(zzbuVar);
        this.zza = tracker;
        this.zzd = -1L;
    }

    @Override // com.google.android.gms.internal.gtm.zzbr
    protected final void zzd() {
    }

    public final synchronized boolean zzf() {
        boolean z;
        z = this.zze;
        this.zze = false;
        return z;
    }
}
