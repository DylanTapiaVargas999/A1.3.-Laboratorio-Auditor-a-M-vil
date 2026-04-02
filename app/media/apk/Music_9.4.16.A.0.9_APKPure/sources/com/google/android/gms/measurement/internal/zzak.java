package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.lang.reflect.InvocationTargetException;
/* loaded from: classes.dex */
public final class zzak extends zzjq {
    private Boolean zza;
    private String zzb;
    private zzam zzc;
    private Boolean zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzak(zzim zzimVar) {
        super(zzimVar);
        this.zzc = new zzam() { // from class: com.google.android.gms.measurement.internal.zzaj
            @Override // com.google.android.gms.measurement.internal.zzam
            public final String zza(String str, String str2) {
                return null;
            }
        };
    }

    private final String zza(String str, String str2) {
        zzhe zzg;
        String str3;
        try {
            String str4 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
            Preconditions.checkNotNull(str4);
            return str4;
        } catch (ClassNotFoundException e) {
            e = e;
            zzg = zzj().zzg();
            str3 = "Could not find SystemProperties class";
            zzg.zza(str3, e);
            return str2;
        } catch (IllegalAccessException e2) {
            e = e2;
            zzg = zzj().zzg();
            str3 = "Could not access SystemProperties.get()";
            zzg.zza(str3, e);
            return str2;
        } catch (NoSuchMethodException e3) {
            e = e3;
            zzg = zzj().zzg();
            str3 = "Could not find SystemProperties.get() method";
            zzg.zza(str3, e);
            return str2;
        } catch (InvocationTargetException e4) {
            e = e4;
            zzg = zzj().zzg();
            str3 = "SystemProperties.get() threw an exception";
            zzg.zza(str3, e);
            return str2;
        }
    }

    private final Bundle zzac() {
        try {
            if (zza().getPackageManager() == null) {
                zzj().zzg().zza("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfo = Wrappers.packageManager(zza()).getApplicationInfo(zza().getPackageName(), 128);
            if (applicationInfo == null) {
                zzj().zzg().zza("Failed to load metadata: ApplicationInfo is null");
                return null;
            }
            return applicationInfo.metaData;
        } catch (PackageManager.NameNotFoundException e) {
            zzj().zzg().zza("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    public static long zzg() {
        return ((Long) zzbl.zzd.zza(null)).longValue();
    }

    public static long zzh() {
        return ((Integer) zzbl.zzk.zza(null)).intValue();
    }

    public static long zzm() {
        return ((Long) zzbl.zzaq.zza(null)).longValue();
    }

    public static long zzo() {
        return ((Long) zzbl.zzal.zza(null)).longValue();
    }

    public final double zza(String str, zzgi zzgiVar) {
        if (!TextUtils.isEmpty(str)) {
            String zza = this.zzc.zza(str, zzgiVar.zza());
            if (!TextUtils.isEmpty(zza)) {
                try {
                    return ((Double) zzgiVar.zza(Double.valueOf(Double.parseDouble(zza)))).doubleValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return ((Double) zzgiVar.zza(null)).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zza(String str) {
        return zza(str, zzbl.zzav, 500, 2000);
    }

    public final int zza(String str, zzgi zzgiVar, int i, int i2) {
        return Math.max(Math.min(zzb(str, zzgiVar), i2), i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zza(String str, boolean z) {
        if (z) {
            return zza(str, zzbl.zzbf, 100, 500);
        }
        return 500;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(zzam zzamVar) {
        this.zzc = zzamVar;
    }

    public final boolean zza(zzgi zzgiVar) {
        return zzf(null, zzgiVar);
    }

    public final boolean zzaa() {
        if (this.zzd == null) {
            synchronized (this) {
                try {
                    if (this.zzd == null) {
                        ApplicationInfo applicationInfo = zza().getApplicationInfo();
                        String myProcessName = ProcessUtils.getMyProcessName();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            this.zzd = Boolean.valueOf(str != null && str.equals(myProcessName));
                        }
                        if (this.zzd == null) {
                            this.zzd = Boolean.TRUE;
                            zzj().zzg().zza("My process not in the list of running processes");
                        }
                    }
                } finally {
                }
            }
        }
        return this.zzd.booleanValue();
    }

    public final boolean zzab() {
        Boolean zze = zze("google_analytics_sgtm_upload_enabled");
        if (zze == null) {
            return false;
        }
        return zze.booleanValue();
    }

    public final int zzb(String str) {
        return zza(str, zzbl.zzaw, 25, 100);
    }

    public final int zzb(String str, zzgi zzgiVar) {
        if (!TextUtils.isEmpty(str)) {
            String zza = this.zzc.zza(str, zzgiVar.zza());
            if (!TextUtils.isEmpty(zza)) {
                try {
                    return ((Integer) zzgiVar.zza(Integer.valueOf(Integer.parseInt(zza)))).intValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return ((Integer) zzgiVar.zza(null)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzb(String str, boolean z) {
        return Math.max(zza(str, z), 256);
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    public final int zzc() {
        return zzs().zza(201500000, true) ? 100 : 25;
    }

    public final int zzc(String str) {
        return zzb(str, zzbl.zzo);
    }

    public final long zzc(String str, zzgi zzgiVar) {
        if (!TextUtils.isEmpty(str)) {
            String zza = this.zzc.zza(str, zzgiVar.zza());
            if (!TextUtils.isEmpty(zza)) {
                try {
                    return ((Long) zzgiVar.zza(Long.valueOf(Long.parseLong(zza)))).longValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return ((Long) zzgiVar.zza(null)).longValue();
    }

    public final zzjx zzc(String str, boolean z) {
        Object obj;
        Preconditions.checkNotEmpty(str);
        Bundle zzac = zzac();
        if (zzac == null) {
            zzj().zzg().zza("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = zzac.get(str);
        }
        if (obj == null) {
            return zzjx.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return zzjx.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return zzjx.DENIED;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return zzjx.POLICY;
        }
        zzj().zzr().zza("Invalid manifest metadata for", str);
        return zzjx.UNINITIALIZED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long zzd(String str) {
        return zzc(str, zzbl.zza);
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzad zzd() {
        return super.zzd();
    }

    public final String zzd(String str, zzgi zzgiVar) {
        return (String) zzgiVar.zza(TextUtils.isEmpty(str) ? null : this.zzc.zza(str, zzgiVar.zza()));
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzak zze() {
        return super.zze();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Boolean zze(String str) {
        Preconditions.checkNotEmpty(str);
        Bundle zzac = zzac();
        if (zzac == null) {
            zzj().zzg().zza("Failed to load metadata: Metadata bundle is null");
            return null;
        } else if (zzac.containsKey(str)) {
            return Boolean.valueOf(zzac.getBoolean(str));
        } else {
            return null;
        }
    }

    public final boolean zze(String str, zzgi zzgiVar) {
        return zzf(str, zzgiVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzbd zzf() {
        return super.zzf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzf(String str) {
        return zzd(str, zzbl.zzaz);
    }

    public final boolean zzf(String str, zzgi zzgiVar) {
        Object zza;
        if (!TextUtils.isEmpty(str)) {
            String zza2 = this.zzc.zza(str, zzgiVar.zza());
            if (!TextUtils.isEmpty(zza2)) {
                zza = zzgiVar.zza(Boolean.valueOf("1".equals(zza2)));
                return ((Boolean) zza).booleanValue();
            }
        }
        zza = zzgiVar.zza(null);
        return ((Boolean) zza).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List zzg(java.lang.String r4) {
        /*
            r3 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r4)
            android.os.Bundle r0 = r3.zzac()
            r1 = 0
            if (r0 != 0) goto L19
            com.google.android.gms.measurement.internal.zzhc r4 = r3.zzj()
            com.google.android.gms.measurement.internal.zzhe r4 = r4.zzg()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r4.zza(r0)
        L17:
            r4 = r1
            goto L28
        L19:
            boolean r2 = r0.containsKey(r4)
            if (r2 != 0) goto L20
            goto L17
        L20:
            int r4 = r0.getInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L28:
            if (r4 != 0) goto L2b
            return r1
        L2b:
            android.content.Context r0 = r3.zza()     // Catch: android.content.res.Resources.NotFoundException -> L43
            android.content.res.Resources r0 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L43
            int r4 = r4.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L43
            java.lang.String[] r4 = r0.getStringArray(r4)     // Catch: android.content.res.Resources.NotFoundException -> L43
            if (r4 != 0) goto L3e
            return r1
        L3e:
            java.util.List r4 = java.util.Arrays.asList(r4)     // Catch: android.content.res.Resources.NotFoundException -> L43
            return r4
        L43:
            r4 = move-exception
            com.google.android.gms.measurement.internal.zzhc r0 = r3.zzj()
            com.google.android.gms.measurement.internal.zzhe r0 = r0.zzg()
            java.lang.String r2 = "Failed to load string array from metadata: resource not found"
            r0.zza(r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzak.zzg(java.lang.String):java.util.List");
    }

    public final void zzh(String str) {
        this.zzb = str;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzgv zzi() {
        return super.zzi();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzi(String str) {
        return zzf(str, zzbl.zzay);
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzhc zzj() {
        return super.zzj();
    }

    public final boolean zzj(String str) {
        return "1".equals(this.zzc.zza(str, "gaia_collection_enabled"));
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzho zzk() {
        return super.zzk();
    }

    public final boolean zzk(String str) {
        return "1".equals(this.zzc.zza(str, "measurement.event_sampling_enabled"));
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzij zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzma zzn() {
        return super.zzn();
    }

    public final String zzp() {
        return zza("debug.firebase.analytics.app", GoogleAnalyticsConstants.EMPTY_LABEL);
    }

    public final String zzq() {
        return zza("debug.deferred.deeplink", GoogleAnalyticsConstants.EMPTY_LABEL);
    }

    public final String zzr() {
        return this.zzb;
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

    public final boolean zzw() {
        Boolean zze = zze("google_analytics_adid_collection_enabled");
        return zze == null || zze.booleanValue();
    }

    public final boolean zzx() {
        Boolean zze = zze("google_analytics_automatic_screen_reporting_enabled");
        return zze == null || zze.booleanValue();
    }

    public final boolean zzy() {
        Boolean zze = zze("firebase_analytics_collection_deactivated");
        return zze != null && zze.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzz() {
        if (this.zza == null) {
            Boolean zze = zze("app_measurement_lite");
            this.zza = zze;
            if (zze == null) {
                this.zza = Boolean.FALSE;
            }
        }
        return this.zza.booleanValue() || !this.zzu.zzai();
    }
}
