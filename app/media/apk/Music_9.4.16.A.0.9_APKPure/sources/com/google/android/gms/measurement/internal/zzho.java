package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzju;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzho extends zzjt {
    static final Pair zza = new Pair(GoogleAnalyticsConstants.EMPTY_LABEL, 0L);
    private long zzaa;
    public zzhs zzb;
    public final zzhp zzc;
    public final zzhp zzd;
    public final zzhr zze;
    public final zzhp zzf;
    public final zzhn zzg;
    public final zzhr zzh;
    public final zzhq zzi;
    public final zzhn zzj;
    public final zzhp zzk;
    public final zzhp zzl;
    public boolean zzm;
    public zzhn zzn;
    public zzhn zzo;
    public zzhp zzp;
    public final zzhr zzq;
    public final zzhr zzr;
    public final zzhp zzs;
    public final zzhq zzt;
    private SharedPreferences zzv;
    private Object zzw;
    private SharedPreferences zzx;
    private String zzy;
    private boolean zzz;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzho(zzim zzimVar) {
        super(zzimVar);
        this.zzw = new Object();
        this.zzf = new zzhp(this, "session_timeout", 1800000L);
        this.zzg = new zzhn(this, "start_new_session", true);
        this.zzk = new zzhp(this, "last_pause_time", 0L);
        this.zzl = new zzhp(this, "session_id", 0L);
        this.zzh = new zzhr(this, "non_personalized_ads", null);
        this.zzi = new zzhq(this, "last_received_uri_timestamps_by_source", null);
        this.zzj = new zzhn(this, "allow_remote_dynamite", false);
        this.zzc = new zzhp(this, "first_open_time", 0L);
        this.zzd = new zzhp(this, "app_install_time", 0L);
        this.zze = new zzhr(this, "app_instance_id", null);
        this.zzn = new zzhn(this, "app_backgrounded", false);
        this.zzo = new zzhn(this, "deep_link_retrieval_complete", false);
        this.zzp = new zzhp(this, "deep_link_retrieval_attempts", 0L);
        this.zzq = new zzhr(this, "firebase_feature_rollouts", null);
        this.zzr = new zzhr(this, "deferred_attribution_cache", null);
        this.zzs = new zzhp(this, "deferred_attribution_cache_timestamp", 0L);
        this.zzt = new zzhq(this, "default_event_parameters", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Pair zza(String str) {
        zzv();
        if (zzp().zza(zzju.zza.AD_STORAGE)) {
            long elapsedRealtime = zzb().elapsedRealtime();
            if (this.zzy == null || elapsedRealtime >= this.zzaa) {
                this.zzaa = elapsedRealtime + zze().zzd(str);
                AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(zza());
                    this.zzy = GoogleAnalyticsConstants.EMPTY_LABEL;
                    String id = advertisingIdInfo.getId();
                    if (id != null) {
                        this.zzy = id;
                    }
                    this.zzz = advertisingIdInfo.isLimitAdTrackingEnabled();
                } catch (Exception e) {
                    zzj().zzc().zza("Unable to get advertising id", e);
                    this.zzy = GoogleAnalyticsConstants.EMPTY_LABEL;
                }
                AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
                return new Pair(this.zzy, Boolean.valueOf(this.zzz));
            }
            return new Pair(this.zzy, Boolean.valueOf(this.zzz));
        }
        return new Pair(GoogleAnalyticsConstants.EMPTY_LABEL, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(Boolean bool) {
        zzv();
        SharedPreferences.Editor edit = zzg().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(boolean z) {
        zzv();
        SharedPreferences.Editor edit = zzg().edit();
        edit.putBoolean("use_service", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(int i) {
        return zzju.zza(i, zzg().getInt("consent_source", 100));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(long j) {
        return j - this.zzf.zza() > this.zzk.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(zzbb zzbbVar) {
        zzv();
        if (zzju.zza(zzbbVar.zza(), zzo().zza())) {
            SharedPreferences.Editor edit = zzg().edit();
            edit.putString("dma_consent_settings", zzbbVar.zzf());
            edit.apply();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(zzju zzjuVar) {
        zzv();
        int zza2 = zzjuVar.zza();
        if (zza(zza2)) {
            SharedPreferences.Editor edit = zzg().edit();
            edit.putString("consent_settings", zzjuVar.zzf());
            edit.putInt("consent_source", zza2);
            edit.apply();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zza(zzop zzopVar) {
        zzv();
        String string = zzg().getString("stored_tcf_param", GoogleAnalyticsConstants.EMPTY_LABEL);
        String zzd = zzopVar.zzd();
        if (zzd.equals(string)) {
            return false;
        }
        SharedPreferences.Editor edit = zzg().edit();
        edit.putString("stored_tcf_param", zzd);
        edit.apply();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String zzaa() {
        zzv();
        return zzg().getString("stored_tcf_param", GoogleAnalyticsConstants.EMPTY_LABEL);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzab() {
        zzv();
        Boolean zzw = zzw();
        SharedPreferences.Editor edit = zzg().edit();
        edit.clear();
        edit.apply();
        if (zzw != null) {
            zza(zzw);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjt
    protected final void zzac() {
        SharedPreferences sharedPreferences = zza().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.zzv = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.zzm = z;
        if (!z) {
            SharedPreferences.Editor edit = this.zzv.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.zzb = new zzhs(this, "health_monitor", Math.max(0L, ((Long) zzbl.zzc.zza(null)).longValue()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzad() {
        SharedPreferences sharedPreferences = this.zzv;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(Boolean bool) {
        zzv();
        SharedPreferences.Editor edit = zzg().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled_from_api");
        }
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(String str) {
        zzv();
        SharedPreferences.Editor edit = zzg().edit();
        edit.putString("admob_app_id", str);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(boolean z) {
        zzv();
        zzj().zzq().zza("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor edit = zzg().edit();
        edit.putBoolean("deferred_analytics_collection", z);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final SharedPreferences zzc() {
        zzv();
        zzae();
        if (this.zzx == null) {
            synchronized (this.zzw) {
                try {
                    if (this.zzx == null) {
                        String str = zza().getPackageName() + "_preferences";
                        zzj().zzq().zza("Default prefs file", str);
                        this.zzx = zza().getSharedPreferences(str, 0);
                    }
                } finally {
                }
            }
        }
        return this.zzx;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzc(String str) {
        zzv();
        SharedPreferences.Editor edit = zzg().edit();
        edit.putString("gmp_app_id", str);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final SharedPreferences zzg() {
        zzv();
        zzae();
        Preconditions.checkNotNull(this.zzv);
        return this.zzv;
    }

    @Override // com.google.android.gms.measurement.internal.zzjt
    protected final boolean zzh() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SparseArray zzm() {
        Bundle zza2 = this.zzi.zza();
        if (zza2 == null) {
            return new SparseArray();
        }
        int[] intArray = zza2.getIntArray("uriSources");
        long[] longArray = zza2.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            zzj().zzg().zza("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i = 0; i < intArray.length; i++) {
            sparseArray.put(intArray[i], Long.valueOf(longArray[i]));
        }
        return sparseArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzbb zzo() {
        zzv();
        return zzbb.zza(zzg().getString("dma_consent_settings", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzju zzp() {
        zzv();
        return zzju.zza(zzg().getString("consent_settings", "G1"), zzg().getInt("consent_source", 100));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Boolean zzq() {
        zzv();
        if (zzg().contains("use_service")) {
            return Boolean.valueOf(zzg().getBoolean("use_service", false));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Boolean zzr() {
        zzv();
        if (zzg().contains("measurement_enabled_from_api")) {
            return Boolean.valueOf(zzg().getBoolean("measurement_enabled_from_api", true));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Boolean zzw() {
        zzv();
        if (zzg().contains("measurement_enabled")) {
            return Boolean.valueOf(zzg().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String zzx() {
        zzv();
        String string = zzg().getString("previous_os_version", null);
        zzf().zzae();
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str) && !str.equals(string)) {
            SharedPreferences.Editor edit = zzg().edit();
            edit.putString("previous_os_version", str);
            edit.apply();
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzy() {
        zzv();
        return zzg().getString("admob_app_id", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzz() {
        zzv();
        return zzg().getString("gmp_app_id", null);
    }
}
