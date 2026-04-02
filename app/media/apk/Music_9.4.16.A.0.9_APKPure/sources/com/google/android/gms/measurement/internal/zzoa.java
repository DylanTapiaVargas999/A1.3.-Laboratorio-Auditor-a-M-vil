package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.util.Clock;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
/* loaded from: classes.dex */
public final class zzoa extends zzpf {
    public final zzhp zza;
    public final zzhp zzb;
    public final zzhp zzc;
    public final zzhp zzd;
    public final zzhp zze;
    public final zzhp zzf;
    private final Map zzh;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzoa(zzpk zzpkVar) {
        super(zzpkVar);
        this.zzh = new HashMap();
        zzho zzk = zzk();
        Objects.requireNonNull(zzk);
        this.zza = new zzhp(zzk, "last_delete_stale", 0L);
        zzho zzk2 = zzk();
        Objects.requireNonNull(zzk2);
        this.zzb = new zzhp(zzk2, "last_delete_stale_batch", 0L);
        zzho zzk3 = zzk();
        Objects.requireNonNull(zzk3);
        this.zzc = new zzhp(zzk3, "backoff", 0L);
        zzho zzk4 = zzk();
        Objects.requireNonNull(zzk4);
        this.zzd = new zzhp(zzk4, "last_upload", 0L);
        zzho zzk5 = zzk();
        Objects.requireNonNull(zzk5);
        this.zze = new zzhp(zzk5, "last_upload_attempt", 0L);
        zzho zzk6 = zzk();
        Objects.requireNonNull(zzk6);
        this.zzf = new zzhp(zzk6, "midnight_offset", 0L);
    }

    private final Pair zza(String str) {
        zznz zznzVar;
        AdvertisingIdClient.Info info;
        zzv();
        long elapsedRealtime = zzb().elapsedRealtime();
        zznz zznzVar2 = (zznz) this.zzh.get(str);
        if (zznzVar2 == null || elapsedRealtime >= zznzVar2.zzc) {
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
            long zzd = zze().zzd(str) + elapsedRealtime;
            try {
                try {
                    info = AdvertisingIdClient.getAdvertisingIdInfo(zza());
                } catch (PackageManager.NameNotFoundException unused) {
                    if (zznzVar2 != null && elapsedRealtime < zznzVar2.zzc + zze().zzc(str, zzbl.zzb)) {
                        return new Pair(zznzVar2.zza, Boolean.valueOf(zznzVar2.zzb));
                    }
                    info = null;
                }
            } catch (Exception e) {
                zzj().zzc().zza("Unable to get advertising id", e);
                zznzVar = new zznz(GoogleAnalyticsConstants.EMPTY_LABEL, false, zzd);
            }
            if (info == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String id = info.getId();
            zznzVar = id != null ? new zznz(id, info.isLimitAdTrackingEnabled(), zzd) : new zznz(GoogleAnalyticsConstants.EMPTY_LABEL, info.isLimitAdTrackingEnabled(), zzd);
            this.zzh.put(str, zznzVar);
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
            return new Pair(zznzVar.zza, Boolean.valueOf(zznzVar.zzb));
        }
        return new Pair(zznzVar2.zza, Boolean.valueOf(zznzVar2.zzb));
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzpz h_() {
        return super.h_();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Pair zza(String str, zzju zzjuVar) {
        return zzjuVar.zzg() ? zza(str) : new Pair(GoogleAnalyticsConstants.EMPTY_LABEL, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zza(String str, boolean z) {
        zzv();
        String str2 = z ? (String) zza(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest zzr = zzqd.zzr();
        if (zzr == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, zzr.digest(str2.getBytes())));
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzpf
    protected final boolean zzc() {
        return false;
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

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzv zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzap zzh() {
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

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzhz zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzma zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzoa zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzpi zzp() {
        return super.zzp();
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
}
