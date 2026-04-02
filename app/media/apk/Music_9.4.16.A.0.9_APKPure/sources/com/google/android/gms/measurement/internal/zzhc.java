package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zzhc extends zzjt {
    private char zza;
    private long zzb;
    private String zzc;
    private final zzhe zzd;
    private final zzhe zze;
    private final zzhe zzf;
    private final zzhe zzg;
    private final zzhe zzh;
    private final zzhe zzi;
    private final zzhe zzj;
    private final zzhe zzk;
    private final zzhe zzl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhc(zzim zzimVar) {
        super(zzimVar);
        this.zza = (char) 0;
        this.zzb = -1L;
        this.zzd = new zzhe(this, 6, false, false);
        this.zze = new zzhe(this, 6, true, false);
        this.zzf = new zzhe(this, 6, false, true);
        this.zzg = new zzhe(this, 5, false, false);
        this.zzh = new zzhe(this, 5, true, false);
        this.zzi = new zzhe(this, 5, false, true);
        this.zzj = new zzhe(this, 4, false, false);
        this.zzk = new zzhe(this, 3, false, false);
        this.zzl = new zzhe(this, 2, false, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object zza(String str) {
        if (str == null) {
            return null;
        }
        return new zzhd(str);
    }

    private static String zza(boolean z, Object obj) {
        String str;
        String className;
        String str2 = GoogleAnalyticsConstants.EMPTY_LABEL;
        if (obj == null) {
            return GoogleAnalyticsConstants.EMPTY_LABEL;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i = 0;
        if (obj instanceof Long) {
            if (z) {
                Long l = (Long) obj;
                if (Math.abs(l.longValue()) < 100) {
                    return String.valueOf(obj);
                }
                if (String.valueOf(obj).charAt(0) == '-') {
                    str2 = "-";
                }
                String valueOf = String.valueOf(Math.abs(l.longValue()));
                long round = Math.round(Math.pow(10.0d, valueOf.length() - 1));
                long round2 = Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
                return str2 + round + "..." + str2 + round2;
            }
            return String.valueOf(obj);
        } else if (obj instanceof Boolean) {
            return String.valueOf(obj);
        } else {
            if (!(obj instanceof Throwable)) {
                if (!(obj instanceof zzhd)) {
                    return z ? "-" : String.valueOf(obj);
                }
                str = ((zzhd) obj).zza;
                return str;
            }
            Throwable th = (Throwable) obj;
            StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
            String zzb = zzb(zzim.class.getCanonicalName());
            StackTraceElement[] stackTrace = th.getStackTrace();
            int length = stackTrace.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i];
                if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && zzb(className).equals(zzb)) {
                    sb.append(": ");
                    sb.append(stackTraceElement);
                    break;
                }
                i++;
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zza(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = GoogleAnalyticsConstants.EMPTY_LABEL;
        if (str == null) {
            str = GoogleAnalyticsConstants.EMPTY_LABEL;
        }
        String zza = zza(z, obj);
        String zza2 = zza(z, obj2);
        String zza3 = zza(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(zza)) {
            sb.append(str2);
            sb.append(zza);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(zza2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(zza2);
        }
        if (!TextUtils.isEmpty(zza3)) {
            sb.append(str3);
            sb.append(zza3);
        }
        return sb.toString();
    }

    private static String zzb(String str) {
        int lastIndexOf;
        return (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(46)) == -1) ? GoogleAnalyticsConstants.EMPTY_LABEL : str.substring(0, lastIndexOf);
    }

    private final String zzz() {
        String str;
        synchronized (this) {
            try {
                if (this.zzc == null) {
                    this.zzc = this.zzu.zzy() != null ? this.zzu.zzy() : "FA";
                }
                Preconditions.checkNotNull(this.zzc);
                str = this.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(int i, String str) {
        Log.println(i, zzz(), str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        String str2;
        if (!z && zza(i)) {
            zza(i, zza(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        Preconditions.checkNotNull(str);
        zzij zzo = this.zzu.zzo();
        if (zzo == null) {
            str2 = "Scheduler not set. Not logging error/warn";
        } else if (zzo.zzah()) {
            if (i < 0) {
                i = 0;
            }
            if (i >= 9) {
                i = 8;
            }
            zzo.zzb(new zzhb(this, i, str, obj, obj2, obj3));
            return;
        } else {
            str2 = "Scheduler not initialized. Not logging error/warn";
        }
        zza(6, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zza(int i) {
        return Log.isLoggable(zzz(), i);
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    public final zzhe zzc() {
        return this.zzk;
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

    public final zzhe zzg() {
        return this.zzd;
    }

    @Override // com.google.android.gms.measurement.internal.zzjt
    protected final boolean zzh() {
        return false;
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

    public final zzhe zzm() {
        return this.zzf;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzma zzn() {
        return super.zzn();
    }

    public final zzhe zzo() {
        return this.zze;
    }

    public final zzhe zzp() {
        return this.zzj;
    }

    public final zzhe zzq() {
        return this.zzl;
    }

    public final zzhe zzr() {
        return this.zzg;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzqd zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    public final zzhe zzw() {
        return this.zzi;
    }

    public final zzhe zzx() {
        return this.zzh;
    }

    public final String zzy() {
        Pair zza;
        if (zzk().zzb == null || (zza = zzk().zzb.zza()) == null || zza == zzho.zza) {
            return null;
        }
        String valueOf = String.valueOf(zza.second);
        return valueOf + ":" + ((String) zza.first);
    }
}
