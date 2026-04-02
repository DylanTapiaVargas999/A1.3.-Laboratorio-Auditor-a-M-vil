package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgg;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzab extends zzac {
    private zzfw.zze zzg;
    private final /* synthetic */ zzv zzh;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzab(zzv zzvVar, String str, int i, zzfw.zze zzeVar) {
        super(str, i);
        this.zzh = zzvVar;
        this.zzg = zzeVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzac
    public final int zza() {
        return this.zzg.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(Long l, Long l2, zzgg.zzp zzpVar, boolean z) {
        zzhe zzr;
        String zzc;
        String str;
        Boolean zza;
        Object[] objArr = (com.google.android.gms.internal.measurement.zzom.zza() && this.zzh.zze().zzf(this.zza, zzbl.zzcb)) ? 1 : null;
        boolean zzf = this.zzg.zzf();
        boolean zzg = this.zzg.zzg();
        boolean zzh = this.zzg.zzh();
        Object[] objArr2 = (zzf || zzg || zzh) ? 1 : null;
        Boolean bool = null;
        bool = null;
        if (z && objArr2 == null) {
            this.zzh.zzj().zzq().zza("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzb), this.zzg.zzi() ? Integer.valueOf(this.zzg.zza()) : null);
            return true;
        }
        zzfw.zzc zzb = this.zzg.zzb();
        boolean zzf2 = zzb.zzf();
        if (zzpVar.zzk()) {
            if (zzb.zzh()) {
                zza = zzac.zza(zzpVar.zzc(), zzb.zzc());
                bool = zzac.zza(zza, zzf2);
            } else {
                zzr = this.zzh.zzj().zzr();
                zzc = this.zzh.zzi().zzc(zzpVar.zzg());
                str = "No number filter for long property. property";
                zzr.zza(str, zzc);
            }
        } else if (!zzpVar.zzi()) {
            if (zzpVar.zzm()) {
                if (zzb.zzj()) {
                    zza = zzac.zza(zzpVar.zzh(), zzb.zzd(), this.zzh.zzj());
                } else if (!zzb.zzh()) {
                    zzr = this.zzh.zzj().zzr();
                    zzc = this.zzh.zzi().zzc(zzpVar.zzg());
                    str = "No string or number filter defined. property";
                } else if (zzpz.zzb(zzpVar.zzh())) {
                    zza = zzac.zza(zzpVar.zzh(), zzb.zzc());
                } else {
                    this.zzh.zzj().zzr().zza("Invalid user property value for Numeric number filter. property, value", this.zzh.zzi().zzc(zzpVar.zzg()), zzpVar.zzh());
                }
                bool = zzac.zza(zza, zzf2);
            } else {
                zzr = this.zzh.zzj().zzr();
                zzc = this.zzh.zzi().zzc(zzpVar.zzg());
                str = "User property has no value, property";
            }
            zzr.zza(str, zzc);
        } else if (zzb.zzh()) {
            zza = zzac.zza(zzpVar.zza(), zzb.zzc());
            bool = zzac.zza(zza, zzf2);
        } else {
            zzr = this.zzh.zzj().zzr();
            zzc = this.zzh.zzi().zzc(zzpVar.zzg());
            str = "No number filter for double property. property";
            zzr.zza(str, zzc);
        }
        this.zzh.zzj().zzq().zza("Property filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        this.zzc = Boolean.TRUE;
        if (!zzh || bool.booleanValue()) {
            if (!z || this.zzg.zzf()) {
                this.zzd = bool;
            }
            if (bool.booleanValue() && objArr2 != null && zzpVar.zzl()) {
                long zzd = zzpVar.zzd();
                if (l != null) {
                    zzd = l.longValue();
                }
                if (objArr != null && this.zzg.zzf() && !this.zzg.zzg() && l2 != null) {
                    zzd = l2.longValue();
                }
                if (this.zzg.zzg()) {
                    this.zzf = Long.valueOf(zzd);
                } else {
                    this.zze = Long.valueOf(zzd);
                }
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzac
    public final boolean zzb() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.zzac
    public final boolean zzc() {
        return true;
    }
}
