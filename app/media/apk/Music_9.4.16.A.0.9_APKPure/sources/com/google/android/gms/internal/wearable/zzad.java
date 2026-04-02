package com.google.android.gms.internal.wearable;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.List;
/* loaded from: classes.dex */
public final class zzad extends zzco implements zzdt {
    private static final zzad zzb;
    private int zzd;
    private double zzg;
    private float zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private long zzr;
    private byte zzs = 2;
    private zzbp zze = zzbp.zzb;
    private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
    private zzcu zzm = zzco.zzU();
    private zzcu zzn = zzco.zzU();
    private zzcu zzo = zzco.zzU();
    private zzct zzp = zzco.zzT();
    private zzcs zzq = zzco.zzS();

    static {
        zzad zzadVar = new zzad();
        zzb = zzadVar;
        zzco.zzaa(zzad.class, zzadVar);
    }

    private zzad() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzA(zzad zzadVar, double d) {
        zzadVar.zzd |= 4;
        zzadVar.zzg = d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzB(zzad zzadVar, float f) {
        zzadVar.zzd |= 8;
        zzadVar.zzh = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzC(zzad zzadVar, int i) {
        zzadVar.zzd |= 32;
        zzadVar.zzj = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzD(zzad zzadVar, long j) {
        zzadVar.zzd |= 16;
        zzadVar.zzi = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzE(zzad zzadVar, String str) {
        zzadVar.zzd |= 2;
        zzadVar.zzf = str;
    }

    public static zzac zzh() {
        return (zzac) zzb.zzN();
    }

    public static zzad zzj() {
        return zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzr(zzad zzadVar, Iterable iterable) {
        zzcu zzcuVar = zzadVar.zzm;
        if (!zzcuVar.zzc()) {
            zzadVar.zzm = zzco.zzV(zzcuVar);
        }
        zzba.zzJ(iterable, zzadVar.zzm);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzs(zzad zzadVar, Iterable iterable) {
        zzcs zzcsVar = zzadVar.zzq;
        if (!zzcsVar.zzc()) {
            int size = zzcsVar.size();
            zzadVar.zzq = zzcsVar.zzg(size + size);
        }
        zzba.zzJ(iterable, zzadVar.zzq);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzt(zzad zzadVar, Iterable iterable) {
        zzct zzctVar = zzadVar.zzp;
        if (!zzctVar.zzc()) {
            int size = zzctVar.size();
            zzadVar.zzp = zzctVar.zza(size + size);
        }
        zzba.zzJ(iterable, zzadVar.zzp);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzu(zzad zzadVar, Iterable iterable) {
        zzcu zzcuVar = zzadVar.zzo;
        if (!zzcuVar.zzc()) {
            zzadVar.zzo = zzco.zzV(zzcuVar);
        }
        zzba.zzJ(iterable, zzadVar.zzo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzv(zzad zzadVar, zzae zzaeVar) {
        zzaeVar.getClass();
        zzcu zzcuVar = zzadVar.zzn;
        if (!zzcuVar.zzc()) {
            zzadVar.zzn = zzco.zzV(zzcuVar);
        }
        zzadVar.zzn.add(zzaeVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzw(zzad zzadVar, long j) {
        zzadVar.zzd |= 256;
        zzadVar.zzr = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzx(zzad zzadVar, boolean z) {
        zzadVar.zzd |= 128;
        zzadVar.zzl = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzy(zzad zzadVar, int i) {
        zzadVar.zzd |= 64;
        zzadVar.zzk = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzz(zzad zzadVar, zzbp zzbpVar) {
        zzadVar.zzd |= 1;
        zzadVar.zze = zzbpVar;
    }

    public final boolean zzF() {
        return this.zzl;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.wearable.zzco
    public final Object zzG(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzco.zzX(zzb, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0005\u0002\u0001ည\u0000\u0002ဈ\u0001\u0003က\u0002\u0004ခ\u0003\u0005ဂ\u0004\u0006င\u0005\u0007ဏ\u0006\bဇ\u0007\tЛ\nЛ\u000b\u001a\f\u0014\rဂ\b\u000e\u0013", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzaf.class, "zzn", zzae.class, "zzo", "zzp", "zzr", "zzq"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzs = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zzb;
                }
                return new zzac(null);
            } else {
                return new zzad();
            }
        }
        return Byte.valueOf(this.zzs);
    }

    public final double zza() {
        return this.zzg;
    }

    public final float zzb() {
        return this.zzh;
    }

    public final int zzc() {
        return this.zzn.size();
    }

    public final int zzd() {
        return this.zzk;
    }

    public final int zze() {
        return this.zzj;
    }

    public final long zzf() {
        return this.zzr;
    }

    public final long zzg() {
        return this.zzi;
    }

    public final zzbp zzk() {
        return this.zze;
    }

    public final String zzl() {
        return this.zzf;
    }

    public final List zzm() {
        return this.zzn;
    }

    public final List zzn() {
        return this.zzm;
    }

    public final List zzo() {
        return this.zzq;
    }

    public final List zzp() {
        return this.zzp;
    }

    public final List zzq() {
        return this.zzo;
    }
}
