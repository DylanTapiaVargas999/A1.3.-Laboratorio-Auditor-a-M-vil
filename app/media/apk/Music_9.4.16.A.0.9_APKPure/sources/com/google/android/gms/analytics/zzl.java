package com.google.android.gms.analytics;

import android.net.Uri;
import android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21$$ExternalSyntheticThrowCCEIfNotNull0;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzl implements Runnable {
    final /* synthetic */ zzh zza;
    final /* synthetic */ zzr zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzl(zzr zzrVar, zzh zzhVar) {
        this.zza = zzhVar;
        this.zzb = zzrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        zzh zzhVar = this.zza;
        zzhVar.zzd().zze(zzhVar);
        list = this.zzb.zzc;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            MediaBrowserCompat$MediaBrowserImplApi21$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
        zzh zzhVar2 = this.zza;
        Preconditions.checkNotMainThread("deliver should be called from worker thread");
        Preconditions.checkArgument(zzhVar2.zzm(), "Measurement must be submitted");
        List<zzt> zzf = zzhVar2.zzf();
        if (zzf.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (zzt zztVar : zzf) {
            Uri zzb = zztVar.zzb();
            if (!hashSet.contains(zzb)) {
                hashSet.add(zzb);
                zztVar.zze(zzhVar2);
            }
        }
    }
}
