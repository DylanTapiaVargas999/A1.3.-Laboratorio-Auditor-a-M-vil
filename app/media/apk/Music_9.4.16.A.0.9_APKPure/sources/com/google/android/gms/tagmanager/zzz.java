package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.Clock;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzz {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzag zzb;
    private Long zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzz(zzag zzagVar, boolean z) {
        this.zza = z;
        this.zzb = zzagVar;
    }

    public final boolean zza(Container container) {
        Clock clock;
        zzah zzahVar;
        if (!this.zza) {
            return !container.isDefault();
        }
        long lastRefreshTime = container.getLastRefreshTime();
        if (this.zzc == null) {
            zzahVar = this.zzb.zzi;
            this.zzc = Long.valueOf(zzahVar.zza());
        }
        clock = this.zzb.zza;
        return lastRefreshTime + this.zzc.longValue() >= clock.currentTimeMillis();
    }
}
