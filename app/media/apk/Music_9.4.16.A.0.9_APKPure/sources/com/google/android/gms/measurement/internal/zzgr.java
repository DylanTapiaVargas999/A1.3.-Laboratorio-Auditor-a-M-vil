package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.measurement.internal.zzju;
import java.math.BigInteger;
import java.util.List;
import java.util.Locale;
/* loaded from: classes.dex */
public final class zzgr extends zzh {
    private String zza;
    private String zzb;
    private int zzc;
    private String zzd;
    private String zze;
    private long zzf;
    private long zzg;
    private List zzh;
    private String zzi;
    private int zzj;
    private String zzk;
    private String zzl;
    private String zzm;
    private long zzn;
    private String zzo;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgr(zzim zzimVar, long j) {
        super(zzimVar);
        this.zzn = 0L;
        this.zzo = null;
        this.zzg = j;
    }

    private final String zzak() {
        zzhe zzx;
        String str;
        if (com.google.android.gms.internal.measurement.zzqd.zza() && zze().zza(zzbl.zzcf)) {
            zzx = zzj().zzq();
            str = "Disabled IID for tests.";
        } else {
            try {
                Class<?> loadClass = zza().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                if (loadClass == null) {
                    return null;
                }
                try {
                    Object invoke = loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, zza());
                    if (invoke == null) {
                        return null;
                    }
                    try {
                        return (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(invoke, new Object[0]);
                    } catch (Exception unused) {
                        zzx = zzj().zzw();
                        str = "Failed to retrieve Firebase Instance Id";
                    }
                } catch (Exception unused2) {
                    zzx = zzj().zzx();
                    str = "Failed to obtain Firebase Analytics instance";
                }
            } catch (ClassNotFoundException unused3) {
                return null;
            }
        }
        zzx.zza(str);
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzq zza(String str) {
        long j;
        long j2;
        boolean z;
        boolean z2;
        String str2;
        int i;
        zzv();
        String zzaf = zzaf();
        String zzah = zzah();
        zzw();
        String str3 = this.zzb;
        long zzad = zzad();
        zzw();
        Preconditions.checkNotNull(this.zzd);
        String str4 = this.zzd;
        zzw();
        zzv();
        if (this.zzf == 0) {
            this.zzf = this.zzu.zzv().zza(zza(), zza().getPackageName());
        }
        long j3 = this.zzf;
        boolean zzae = this.zzu.zzae();
        boolean z3 = !zzk().zzm;
        zzv();
        String zzak = !this.zzu.zzae() ? null : zzak();
        zzim zzimVar = this.zzu;
        long zza = zzimVar.zzn().zzc.zza();
        long min = zza == 0 ? zzimVar.zza : Math.min(zzimVar.zza, zza);
        int zzac = zzac();
        boolean zzw = zze().zzw();
        zzho zzk = zzk();
        zzk.zzv();
        boolean z4 = zzk.zzg().getBoolean("deferred_analytics_collection", false);
        String zzae2 = zzae();
        Boolean valueOf = Boolean.valueOf(zze().zzc("google_analytics_default_allow_ad_personalization_signals", true) != zzjx.GRANTED);
        long j4 = this.zzg;
        List list = this.zzh;
        String zzf = zzk().zzp().zzf();
        if (this.zzi == null) {
            this.zzi = zzs().zzq();
        }
        String str5 = this.zzi;
        if (zzk().zzp().zza(zzju.zza.ANALYTICS_STORAGE)) {
            zzv();
            j = j4;
            j2 = 0;
            if (this.zzn != 0) {
                z = zzae;
                z2 = z3;
                long currentTimeMillis = zzb().currentTimeMillis() - this.zzn;
                if (this.zzm != null && currentTimeMillis > 86400000 && this.zzo == null) {
                    zzaj();
                }
            } else {
                z = zzae;
                z2 = z3;
            }
            if (this.zzm == null) {
                zzaj();
            }
            str2 = this.zzm;
        } else {
            j = j4;
            z = zzae;
            z2 = z3;
            j2 = 0;
            str2 = null;
        }
        boolean zzab = zze().zzab();
        long zzc = zzs().zzc(zzaf());
        int zza2 = zzk().zzp().zza();
        String zzf2 = zzk().zzo().zzf();
        if (com.google.android.gms.internal.measurement.zzpf.zza() && zze().zza(zzbl.zzcv)) {
            zzs();
            i = zzqd.zzc();
        } else {
            i = 0;
        }
        return new zzq(zzaf, zzah, str3, zzad, str4, 118003L, j3, str, z, z2, zzak, min, zzac, zzw, z4, zzae2, valueOf, j, list, (String) null, zzf, str5, str2, zzab, zzc, zza2, zzf2, i, (com.google.android.gms.internal.measurement.zzpf.zza() && zze().zza(zzbl.zzcv)) ? zzs().zzm() : j2, zze().zzr(), new zzf(zze().zzc("google_analytics_default_allow_ad_personalization_signals", true)).zzb(), this.zzu.zza, zze().zza(zzbl.zzcq) ? zzo().zzac().zza() : 0);
    }

    @Override // com.google.android.gms.measurement.internal.zzh
    protected final boolean zzab() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzac() {
        zzw();
        return this.zzj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzad() {
        zzw();
        return this.zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzae() {
        zzw();
        return this.zzl;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzaf() {
        zzw();
        Preconditions.checkNotNull(this.zza);
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzag() {
        zzw();
        Preconditions.checkNotNull(this.zze);
        return this.zze;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzah() {
        zzv();
        zzw();
        Preconditions.checkNotNull(this.zzk);
        return this.zzk;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List zzai() {
        return this.zzh;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzaj() {
        String format;
        zzv();
        if (zzk().zzp().zza(zzju.zza.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            zzs().zzw().nextBytes(bArr);
            format = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            zzj().zzc().zza("Analytics Storage consent is not granted");
            format = null;
        }
        zzhe zzc = zzj().zzc();
        Object[] objArr = new Object[1];
        objArr[0] = format == null ? "null" : "not null";
        zzc.zza(String.format("Resetting session stitching token to %s", objArr));
        this.zzm = format;
        this.zzn = zzb().currentTimeMillis();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzb(String str) {
        String str2 = this.zzo;
        boolean z = (str2 == null || str2.equals(str)) ? false : true;
        this.zzo = str;
        return z;
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzb zzc() {
        return super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzad zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzak zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzbd zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzgr zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzgu zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzgv zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzhc zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzho zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzij zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzkf zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzma zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzmd zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzmk zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzmp zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzoi zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzqd zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zze, com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zze, com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zze, com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:1|(1:3)(6:75|76|(1:78)(2:93|(1:95))|79|80|(22:82|(1:84)(1:91)|86|87|5|(1:74)(1:9)|10|(1:(2:13|(2:15|(2:17|(2:19|(2:21|(1:23)(1:67))(1:68))(1:69))(1:70))(1:71))(1:72))(1:73)|24|(1:26)|27|(1:29)|30|31|(1:33)(1:63)|34|(1:36)|(3:38|(1:40)(1:43)|41)|44|(3:46|(1:48)(3:55|(3:58|(1:60)|56)|61)|(2:50|51)(2:53|54))|62|(0)(0)))|4|5|(1:7)|74|10|(0)(0)|24|(0)|27|(0)|30|31|(0)(0)|34|(0)|(0)|44|(0)|62|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x018b, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01ac, code lost:
        zzj().zzg().zza("Fetching Google App Id failed with exception. appId", com.google.android.gms.measurement.internal.zzhc.zza(r0), r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0173 A[Catch: IllegalStateException -> 0x018b, TryCatch #3 {IllegalStateException -> 0x018b, blocks: (B:60:0x014e, B:64:0x016b, B:66:0x0173, B:70:0x018f, B:72:0x01a3, B:74:0x01a8, B:73:0x01a6), top: B:100:0x014e }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018f A[Catch: IllegalStateException -> 0x018b, TryCatch #3 {IllegalStateException -> 0x018b, blocks: (B:60:0x014e, B:64:0x016b, B:66:0x0173, B:70:0x018f, B:72:0x01a3, B:74:0x01a8, B:73:0x01a6), top: B:100:0x014e }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020c  */
    @Override // com.google.android.gms.measurement.internal.zzh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void zzz() {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzgr.zzz():void");
    }
}
