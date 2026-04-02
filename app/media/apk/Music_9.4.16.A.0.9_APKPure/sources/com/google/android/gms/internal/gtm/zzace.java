package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzace extends zzabo {
    final zzadl zza;
    final Object zzb;
    final zzadl zzc;
    final zzacd zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzace(zzadl zzadlVar, Object obj, zzadl zzadlVar2, zzacd zzacdVar, Class cls) {
        if (zzadlVar == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if (zzacdVar.zzc == zzaex.zzk && zzadlVar2 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.zza = zzadlVar;
        this.zzb = obj;
        this.zzc = zzadlVar2;
        this.zzd = zzacdVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object zza(Object obj) {
        if (this.zzd.zzc.zza() == zzaey.ENUM) {
            zzacd zzacdVar = this.zzd;
            return zzacdVar.zza.zza(((Integer) obj).intValue());
        }
        return obj;
    }
}
