package com.google.android.gms.internal.wearable;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class zzdw implements zzed {
    private final zzds zza;
    private final zzep zzb;
    private final boolean zzc;
    private final zzcc zzd;

    private zzdw(zzep zzepVar, zzcc zzccVar, zzds zzdsVar) {
        this.zzb = zzepVar;
        this.zzc = zzdsVar instanceof zzcl;
        this.zzd = zzccVar;
        this.zza = zzdsVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzdw zzc(zzep zzepVar, zzcc zzccVar, zzds zzdsVar) {
        return new zzdw(zzepVar, zzccVar, zzdsVar);
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final int zza(Object obj) {
        int zzb = ((zzco) obj).zzc.zzb();
        return this.zzc ? zzb + ((zzcl) obj).zzb.zzc() : zzb;
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final int zzb(Object obj) {
        int hashCode = ((zzco) obj).zzc.hashCode();
        return this.zzc ? (hashCode * 53) + ((zzcl) obj).zzb.zza.hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final Object zze() {
        zzds zzdsVar = this.zza;
        return zzdsVar instanceof zzco ? ((zzco) zzdsVar).zzP() : zzdsVar.zzae().zzt();
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final void zzf(Object obj) {
        this.zzb.zza(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final void zzg(Object obj, Object obj2) {
        zzef.zzp(this.zzb, obj, obj2);
        if (this.zzc) {
            zzef.zzo(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzbe zzbeVar) throws IOException {
        zzco zzcoVar = (zzco) obj;
        if (zzcoVar.zzc == zzeq.zzc()) {
            zzcoVar.zzc = zzeq.zzf();
        }
        zzcl zzclVar = (zzcl) obj;
        throw null;
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final void zzi(Object obj, zzfc zzfcVar) throws IOException {
        Iterator zze = ((zzcl) obj).zzb.zze();
        while (zze.hasNext()) {
            Map.Entry entry = (Map.Entry) zze.next();
            zzcf zzcfVar = (zzcf) entry.getKey();
            if (zzcfVar.zzc() != zzfb.MESSAGE || zzcfVar.zze() || zzcfVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzfcVar.zzw(zzcfVar.zza(), entry instanceof zzcz ? ((zzcz) entry).zza().zzb() : entry.getValue());
        }
        ((zzco) obj).zzc.zzk(zzfcVar);
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final boolean zzj(Object obj, Object obj2) {
        if (((zzco) obj).zzc.equals(((zzco) obj2).zzc)) {
            if (this.zzc) {
                return ((zzcl) obj).zzb.equals(((zzcl) obj2).zzb);
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wearable.zzed
    public final boolean zzk(Object obj) {
        return ((zzcl) obj).zzb.zzh();
    }
}
