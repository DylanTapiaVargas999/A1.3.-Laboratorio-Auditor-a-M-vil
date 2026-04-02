package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class zzve implements zzvk {
    private final zzva zza;
    private final zzvw zzb;
    private final boolean zzc;
    private final zztm zzd;

    private zzve(zzvw zzvwVar, zztm zztmVar, zzva zzvaVar) {
        this.zzb = zzvwVar;
        this.zzc = zzvaVar instanceof zztv;
        this.zzd = zztmVar;
        this.zza = zzvaVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzve zzi(zzvw zzvwVar, zztm zztmVar, zzva zzvaVar) {
        return new zzve(zzvwVar, zztmVar, zzvaVar);
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final int zza(Object obj) {
        int zzb = ((zztx) obj).zzc.zzb();
        return this.zzc ? zzb + ((zztv) obj).zzb.zzc() : zzb;
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final int zzb(Object obj) {
        int hashCode = ((zztx) obj).zzc.hashCode();
        return this.zzc ? (hashCode * 53) + ((zztv) obj).zzb.zza.hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final Object zzc() {
        zzva zzvaVar = this.zza;
        return zzvaVar instanceof zztx ? ((zztx) zzvaVar).zzA() : zzvaVar.zzN().zzt();
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final void zzd(Object obj) {
        this.zzb.zza(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final void zze(Object obj, Object obj2) {
        zzvm.zzo(this.zzb, obj, obj2);
        if (this.zzc) {
            zzvm.zzn(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final void zzf(Object obj, zzwi zzwiVar) throws IOException {
        Iterator zze = ((zztv) obj).zzb.zze();
        while (zze.hasNext()) {
            Map.Entry entry = (Map.Entry) zze.next();
            zztp zztpVar = (zztp) entry.getKey();
            if (zztpVar.zzc() != zzwh.MESSAGE || zztpVar.zze() || zztpVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzwiVar.zzv(zztpVar.zza(), entry instanceof zzuh ? ((zzuh) entry).zza().zzb() : entry.getValue());
        }
        ((zztx) obj).zzc.zzh(zzwiVar);
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final boolean zzg(Object obj, Object obj2) {
        if (((zztx) obj).zzc.equals(((zztx) obj2).zzc)) {
            if (this.zzc) {
                return ((zztv) obj).zzb.equals(((zztv) obj2).zzb);
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.zzvk
    public final boolean zzh(Object obj) {
        return ((zztv) obj).zzb.zzh();
    }
}
