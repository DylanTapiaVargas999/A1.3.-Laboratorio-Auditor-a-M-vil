package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzri;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzel implements zzem {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzel(zzep zzepVar) {
    }

    @Override // com.google.android.gms.tagmanager.zzem
    public final void zza(zzri zzriVar, Set set, Set set2, zzdj zzdjVar) {
        set.addAll(zzriVar.zzc());
        set2.addAll(zzriVar.zzh());
        zzriVar.zzc();
        zzriVar.zzb();
        zzriVar.zzh();
        zzriVar.zzg();
    }
}
