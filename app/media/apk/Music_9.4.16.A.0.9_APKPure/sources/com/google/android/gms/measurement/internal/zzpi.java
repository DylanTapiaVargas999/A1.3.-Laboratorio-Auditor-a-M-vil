package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzfz;
import com.google.android.gms.internal.measurement.zzgg;
import java.util.Collections;
import java.util.HashMap;
/* loaded from: classes.dex */
public final class zzpi extends zzpa {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpi(zzpk zzpkVar) {
        super(zzpkVar);
    }

    private final boolean zza(String str, String str2) {
        zzg zzd;
        zzfz.zzd zzc = zzm().zzc(str);
        if (zzc == null || (zzd = zzh().zzd(str)) == null) {
            return false;
        }
        if ((zzc.zzq() && zzc.zzh().zza() == 100) || zzs().zzd(str, zzd.zzam())) {
            return true;
        }
        return !TextUtils.isEmpty(str2) && Math.abs(str2.hashCode() % 100) < zzc.zzh().zza();
    }

    private final String zzb(String str) {
        String zzf = zzm().zzf(str);
        if (TextUtils.isEmpty(zzf)) {
            return (String) zzbl.zzq.zza(null);
        }
        Uri parse = Uri.parse((String) zzbl.zzq.zza(null));
        Uri.Builder buildUpon = parse.buildUpon();
        String authority = parse.getAuthority();
        buildUpon.authority(zzf + "." + authority);
        return buildUpon.build().toString();
    }

    private static boolean zzc(String str) {
        String str2 = (String) zzbl.zzs.zza(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzpz h_() {
        return super.h_();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public final zzph zza(String str) {
        zzgg.zzo.zzb zzbVar;
        zzak zze = zze();
        zzgi zzgiVar = zzbl.zzco;
        zzph zzphVar = null;
        if (!zze.zza(zzgiVar)) {
            zzg zzd = zzh().zzd(str);
            if (zzd != null && zza(str, zzd.zzad())) {
                if (zzd.zzat()) {
                    zzj().zzq().zza("sgtm upload enabled in manifest.");
                    zzfz.zzd zzc = zzm().zzc(zzd.zzac());
                    if (zzc != null && zzc.zzq()) {
                        String zzf = zzc.zzh().zzf();
                        if (!TextUtils.isEmpty(zzf)) {
                            String zzd2 = zzc.zzh().zzd();
                            zzj().zzq().zza("sgtm configured with upload_url, server_info", zzf, TextUtils.isEmpty(zzd2) ? "Y" : "N");
                            if (TextUtils.isEmpty(zzd2)) {
                                zzphVar = new zzph(zzf, zzmf.SGTM);
                            } else {
                                HashMap hashMap = new HashMap();
                                hashMap.put("x-sgtm-server-info", zzd2);
                                if (!TextUtils.isEmpty(zzd.zzam())) {
                                    hashMap.put("x-gtm-server-preview", zzd.zzam());
                                }
                                zzphVar = new zzph(zzf, hashMap, zzmf.SGTM);
                            }
                        }
                    }
                }
                return zzphVar != null ? zzphVar : new zzph(zzb(str), zzmf.GOOGLE_ANALYTICS);
            }
            return new zzph(zzb(str), zzmf.GOOGLE_ANALYTICS);
        }
        zzg zzd3 = zzh().zzd(str);
        if (zzd3 == null || !zzd3.zzat()) {
            return new zzph(zzb(str), zzmf.GOOGLE_ANALYTICS);
        }
        zzgg.zzo.zza zza = zzgg.zzo.zza();
        zzgg.zzo.zzd zzdVar = zzgg.zzo.zzd.GA_UPLOAD;
        zzgg.zzo.zza zza2 = zza.zza(zzdVar).zza((zzgg.zzo.zzb) Preconditions.checkNotNull(zzgg.zzo.zzb.zza(zzd3.zzb())));
        if (!zza(str, zzd3.zzad())) {
            zza2.zza(zzgg.zzo.zzc.NOT_IN_ROLLOUT);
            return new zzph(zzb(str), Collections.emptyMap(), zzmf.GOOGLE_ANALYTICS, (zzgg.zzo) ((com.google.android.gms.internal.measurement.zzki) zza2.zzaj()));
        }
        String zzac = zzd3.zzac();
        zza2.zza(zzdVar);
        zzfz.zzd zzc2 = zzm().zzc(zzd3.zzac());
        if (zzc2 == null || !zzc2.zzq()) {
            zzj().zzq().zza("[sgtm] Missing sgtm_setting in remote config. appId", zzac);
            zza2.zza(zzgg.zzo.zzc.MISSING_SGTM_SETTINGS);
        } else {
            HashMap hashMap2 = new HashMap();
            if (!TextUtils.isEmpty(zzd3.zzam())) {
                hashMap2.put("x-gtm-server-preview", zzd3.zzam());
            }
            String zze2 = zzc2.zzh().zze();
            zzgg.zzo.zzb zza3 = zzgg.zzo.zzb.zza(zzd3.zzb());
            if (zza3 == null || zza3 == zzgg.zzo.zzb.CLIENT_UPLOAD_ELIGIBLE) {
                if (!zze().zza(zzgiVar)) {
                    zzbVar = zzgg.zzo.zzb.SERVICE_FLAG_OFF;
                } else if (zzc(zzd3.zzac())) {
                    zzbVar = zzgg.zzo.zzb.PINNED_TO_SERVICE_UPLOAD;
                } else if (TextUtils.isEmpty(zze2)) {
                    zzbVar = zzgg.zzo.zzb.MISSING_SGTM_SERVER_URL;
                } else {
                    zzj().zzq().zza("[sgtm] Eligible for client side upload. appId", zzac);
                    zza2.zza(zzgg.zzo.zzd.SDK_CLIENT_UPLOAD).zza(zzgg.zzo.zzb.CLIENT_UPLOAD_ELIGIBLE);
                    zzphVar = new zzph(zze2, hashMap2, zzmf.SGTM_CLIENT, (zzgg.zzo) ((com.google.android.gms.internal.measurement.zzki) zza2.zzaj()));
                }
                zza2.zza(zzbVar);
            } else {
                zza2.zza(zza3);
            }
            zzc2.zzh().zzf();
            zzc2.zzh().zzd();
            if (TextUtils.isEmpty(zze2)) {
                zza2.zza(zzgg.zzo.zzc.NON_PLAY_MISSING_SGTM_SERVER_URL);
                zzj().zzq().zza("[sgtm] Local service, missing sgtm_server_url", zzd3.zzac());
            } else {
                zzj().zzq().zza("[sgtm] Eligible for local service direct upload. appId", zzac);
                zza2.zza(zzgg.zzo.zzd.SDK_SERVICE_UPLOAD).zza(zzgg.zzo.zzc.SERVICE_UPLOAD_ELIGIBLE);
                zzphVar = new zzph(zze2, hashMap2, zzmf.SGTM, (zzgg.zzo) ((com.google.android.gms.internal.measurement.zzki) zza2.zzaj()));
            }
        }
        return zzphVar != null ? zzphVar : new zzph(zzb(str), Collections.emptyMap(), zzmf.GOOGLE_ANALYTICS, (zzgg.zzo) ((com.google.android.gms.internal.measurement.zzki) zza2.zzaj()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(String str, zzgg.zzo.zzb zzbVar) {
        zzfz.zzd zzc;
        zzv();
        return zze().zza(zzbl.zzco) && zzbVar == zzgg.zzo.zzb.CLIENT_UPLOAD_ELIGIBLE && !zzc(str) && (zzc = zzm().zzc(str)) != null && zzc.zzq() && !zzc.zzh().zze().isEmpty();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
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
