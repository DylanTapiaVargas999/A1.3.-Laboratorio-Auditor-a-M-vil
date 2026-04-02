package com.google.android.gms.internal.gtm;

import java.util.List;
/* loaded from: classes.dex */
public abstract class zzacc extends zzacf implements zzadm {
    protected zzabv zza = zzabv.zze();

    private final void zzc(zzace zzaceVar) {
        if (zzaceVar.zza != ((zzacf) zzb(6, null, null))) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzabv zzU() {
        if (this.zza.zzl()) {
            this.zza = this.zza.clone();
        }
        return this.zza;
    }

    public final Object zzV(zzabo zzaboVar) {
        zzace zzaceVar = (zzace) zzaboVar;
        zzc(zzaceVar);
        Object zzf = this.zza.zzf(zzaceVar.zzd);
        if (zzf == null) {
            return zzaceVar.zzb;
        }
        zzacd zzacdVar = zzaceVar.zzd;
        if (zzacdVar.zzd) {
            if (zzacdVar.zzc.zza() == zzaey.ENUM) {
                zzadu zzaduVar = new zzadu();
                List<Object> list = (List) zzf;
                zzaduVar.zzf(list.size());
                for (Object obj : list) {
                    zzaduVar.add(zzaceVar.zza(obj));
                }
                zzaduVar.zzb();
                return zzaduVar;
            }
            return zzf;
        }
        return zzaceVar.zza(zzf);
    }

    public final boolean zzW(zzabo zzaboVar) {
        zzace zzaceVar = (zzace) zzaboVar;
        zzc(zzaceVar);
        zzabv zzabvVar = this.zza;
        zzacd zzacdVar = zzaceVar.zzd;
        if (zzacdVar.zzd) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return zzabvVar.zza.get(zzacdVar) != null;
    }
}
