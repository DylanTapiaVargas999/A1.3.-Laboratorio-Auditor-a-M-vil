package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.internal.measurement.zzqi;
import com.sonyericsson.music.proxyservice.aidl.MediaPlaybackConstants;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class zzbl {
    public static final zzgi zza;
    public static final zzgi zzaa;
    public static final zzgi zzab;
    public static final zzgi zzac;
    public static final zzgi zzad;
    public static final zzgi zzae;
    public static final zzgi zzaf;
    public static final zzgi zzag;
    public static final zzgi zzah;
    public static final zzgi zzai;
    public static final zzgi zzaj;
    public static final zzgi zzak;
    public static final zzgi zzal;
    public static final zzgi zzam;
    public static final zzgi zzan;
    public static final zzgi zzao;
    public static final zzgi zzap;
    public static final zzgi zzaq;
    public static final zzgi zzar;
    public static final zzgi zzas;
    public static final zzgi zzat;
    public static final zzgi zzau;
    public static final zzgi zzav;
    public static final zzgi zzaw;
    public static final zzgi zzax;
    public static final zzgi zzay;
    public static final zzgi zzaz;
    public static final zzgi zzb;
    public static final zzgi zzba;
    public static final zzgi zzbb;
    public static final zzgi zzbc;
    public static final zzgi zzbd;
    public static final zzgi zzbe;
    public static final zzgi zzbf;
    public static final zzgi zzbg;
    public static final zzgi zzbh;
    public static final zzgi zzbi;
    public static final zzgi zzbj;
    public static final zzgi zzbk;
    public static final zzgi zzbl;
    public static final zzgi zzbm;
    public static final zzgi zzbn;
    public static final zzgi zzbo;
    public static final zzgi zzbp;
    public static final zzgi zzbq;
    public static final zzgi zzbr;
    public static final zzgi zzbs;
    public static final zzgi zzbt;
    public static final zzgi zzbu;
    public static final zzgi zzbv;
    public static final zzgi zzbw;
    public static final zzgi zzbx;
    public static final zzgi zzby;
    public static final zzgi zzbz;
    public static final zzgi zzc;
    public static final zzgi zzca;
    public static final zzgi zzcb;
    public static final zzgi zzcc;
    public static final zzgi zzcd;
    public static final zzgi zzce;
    public static final zzgi zzcf;
    public static final zzgi zzcg;
    public static final zzgi zzch;
    public static final zzgi zzci;
    public static final zzgi zzcj;
    public static final zzgi zzck;
    public static final zzgi zzcl;
    public static final zzgi zzcm;
    public static final zzgi zzcn;
    public static final zzgi zzco;
    public static final zzgi zzcp;
    public static final zzgi zzcq;
    public static final zzgi zzcr;
    public static final zzgi zzcs;
    public static final zzgi zzct;
    public static final zzgi zzcu;
    public static final zzgi zzcv;
    public static final zzgi zzcw;
    public static final zzgi zzcx;
    public static final zzgi zzcy;
    public static final zzgi zzcz;
    public static final zzgi zzd;
    public static final zzgi zzda;
    public static final zzgi zzdb;
    public static final zzgi zzdc;
    public static final zzgi zzdd;
    public static final zzgi zzde;
    public static final zzgi zzdf;
    public static final zzgi zzdg;
    public static final zzgi zzdh;
    public static final zzgi zzdi;
    public static final zzgi zzdj;
    public static final zzgi zzdk;
    public static final zzgi zzdl;
    public static final zzgi zzdm;
    public static final zzgi zzdn;
    public static final zzgi zzdo;
    private static final List zzdp = Collections.synchronizedList(new ArrayList());
    public static final zzgi zze;
    public static final zzgi zzf;
    public static final zzgi zzg;
    public static final zzgi zzh;
    public static final zzgi zzi;
    public static final zzgi zzj;
    public static final zzgi zzk;
    public static final zzgi zzl;
    public static final zzgi zzm;
    public static final zzgi zzn;
    public static final zzgi zzo;
    public static final zzgi zzp;
    public static final zzgi zzq;
    public static final zzgi zzr;
    public static final zzgi zzs;
    public static final zzgi zzt;
    public static final zzgi zzu;
    public static final zzgi zzv;
    public static final zzgi zzw;
    public static final zzgi zzx;
    public static final zzgi zzy;
    public static final zzgi zzz;

    static {
        Collections.synchronizedSet(new HashSet());
        zza = zzb("measurement.ad_id_cache_time", 10000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbn
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zza());
                return valueOf;
            }
        });
        zzb = zzb("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdj
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzb());
                return valueOf;
            }
        });
        zzc = zzb("measurement.monitoring.sample_period_millis", 86400000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdv
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzt());
                return valueOf;
            }
        });
        zzd = zza("measurement.config.cache_time", 86400000L, 3600000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzeh
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzd());
                return valueOf;
            }
        }, false);
        zze = zzb("measurement.config.url_scheme", "https", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzet
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbf2;
                zzbf2 = com.google.android.gms.internal.measurement.zznv.zzbf();
                return zzbf2;
            }
        });
        zzf = zzb("measurement.config.url_authority", "app-measurement.com", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzff
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbe2;
                zzbe2 = com.google.android.gms.internal.measurement.zznv.zzbe();
                return zzbe2;
            }
        });
        zzg = zzb("measurement.upload.max_bundles", 100, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfr
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzas());
                return valueOf;
            }
        });
        zzh = zzb("measurement.upload.max_batch_size", 65536, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzgd
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzba());
                return valueOf;
            }
        });
        zzi = zzb("measurement.upload.max_bundle_size", 65536, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcc
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzar());
                return valueOf;
            }
        });
        zzj = zzb("measurement.upload.max_events_per_bundle", 1000, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzco
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzav());
                return valueOf;
            }
        });
        zzk = zzb("measurement.upload.max_events_per_day", 100000, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcm
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzaw());
                return valueOf;
            }
        });
        zzl = zzb("measurement.upload.max_error_events_per_day", 1000, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzda
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzau());
                return valueOf;
            }
        });
        zzm = zzb("measurement.upload.max_public_events_per_day", 50000, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdc
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzax());
                return valueOf;
            }
        });
        zzn = zzb("measurement.upload.max_conversions_per_day", 10000, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdb
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzat());
                return valueOf;
            }
        });
        zzo = zzb("measurement.upload.max_realtime_events_per_day", 10, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzde
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzaz());
                return valueOf;
            }
        });
        zzp = zzb("measurement.store.max_stored_events_per_app", 100000, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdd
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzk());
                return valueOf;
            }
        });
        zzq = zzb("measurement.upload.url", "https://app-measurement.com/a", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdg
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbp2;
                zzbp2 = com.google.android.gms.internal.measurement.zznv.zzbp();
                return zzbp2;
            }
        });
        zzr = zzb("measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdi
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbh2;
                zzbh2 = com.google.android.gms.internal.measurement.zznv.zzbh();
                return zzbh2;
            }
        });
        zzs = zzb("measurement.sgtm.service_upload_apps_list", "de.zalando.mobile", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdh
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbj2;
                zzbj2 = com.google.android.gms.internal.measurement.zznv.zzbj();
                return zzbj2;
            }
        });
        zzt = zzb("measurement.sgtm.upload.backoff_http_codes", "404,429,503,504", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdk
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbk2;
                zzbk2 = com.google.android.gms.internal.measurement.zznv.zzbk();
                return zzbk2;
            }
        });
        zzu = zzb("measurement.sgtm.upload.retry_interval", 600000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdm
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzag());
                return valueOf;
            }
        });
        zzv = zzb("measurement.sgtm.upload.retry_max_wait", 21600000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdl
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzah());
                return valueOf;
            }
        });
        zzw = zzb("measurement.sgtm.batch.retry_interval", 1800000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdo
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzy());
                return valueOf;
            }
        });
        zzx = zzb("measurement.sgtm.batch.retry_max_wait", 21600000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdn
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzaa());
                return valueOf;
            }
        });
        zzy = zzb("measurement.sgtm.batch.retry_max_count", 10, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdq
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzz());
                return valueOf;
            }
        });
        zzz = zzb("measurement.sgtm.upload.max_queued_batches", Integer.valueOf((int) MediaPlaybackConstants.RESTART_ON_PREVIOUS_MIN), new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdp
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzac());
                return valueOf;
            }
        });
        zzaa = zzb("measurement.sgtm.upload.batches_retrieval_limit", 5, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdr
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzab());
                return valueOf;
            }
        });
        zzab = zzb("measurement.sgtm.upload.min_delay_after_startup", 5000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdu
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzaf());
                return valueOf;
            }
        });
        zzac = zzb("measurement.sgtm.upload.min_delay_after_broadcast", 1000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdt
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzae());
                return valueOf;
            }
        });
        zzad = zzb("measurement.sgtm.upload.min_delay_after_background", 600000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdw
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzad());
                return valueOf;
            }
        });
        zzae = zzb("measurement.upload.backoff_period", 43200000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdy
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzao());
                return valueOf;
            }
        });
        zzaf = zzb("measurement.upload.window_interval", 3600000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdx
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzbd());
                return valueOf;
            }
        });
        zzag = zzb("measurement.upload.interval", 3600000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzea
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzaq());
                return valueOf;
            }
        });
        zzah = zzb("measurement.upload.realtime_upload_interval", 10000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdz
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzv());
                return valueOf;
            }
        });
        zzai = zzb("measurement.upload.debug_upload_interval", 1000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzec
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zze());
                return valueOf;
            }
        });
        zzaj = zzb("measurement.upload.minimum_delay", 500L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzee
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzs());
                return valueOf;
            }
        });
        zzak = zzb("measurement.alarm_manager.minimum_interval", 60000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzed
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzr());
                return valueOf;
            }
        });
        zzal = zzb("measurement.upload.stale_data_deletion_interval", 86400000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzeg
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzai());
                return valueOf;
            }
        });
        zzam = zzb("measurement.upload.refresh_blacklisted_config_interval", 604800000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzef
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzw());
                return valueOf;
            }
        });
        zzan = zzb("measurement.upload.initial_upload_delay_time", 15000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzei
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzap());
                return valueOf;
            }
        });
        zzao = zzb("measurement.upload.retry_time", 1800000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzek
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzbc());
                return valueOf;
            }
        });
        zzap = zzb("measurement.upload.retry_count", 6, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzej
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzbb());
                return valueOf;
            }
        });
        zzaq = zzb("measurement.upload.max_queue_time", 518400000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzem
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzay());
                return valueOf;
            }
        });
        zzar = zzb("measurement.upload.google_signal_max_queue_time", 300000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzel
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzg());
                return valueOf;
            }
        });
        zzas = zzb("measurement.lifetimevalue.max_currency_tracked", 4, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzen
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzh());
                return valueOf;
            }
        });
        zzat = zzb("measurement.audience.filter_result_max_count", 200, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzeq
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzm());
                return valueOf;
            }
        });
        zzau = zza("measurement.upload.max_public_user_properties", 100);
        zzav = zza("measurement.upload.max_event_name_cardinality", 2000);
        zzaw = zza("measurement.upload.max_public_event_params", 100);
        zzax = zzb("measurement.service_client.idle_disconnect_millis", 5000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzep
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzx());
                return valueOf;
            }
        });
        Boolean bool = Boolean.FALSE;
        zzay = zzb("measurement.test.boolean_flag", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzes
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpe.zzf());
                return valueOf;
            }
        });
        zzaz = zzb("measurement.test.string_flag", "---", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzer
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zze2;
                zze2 = com.google.android.gms.internal.measurement.zzpe.zze();
                return zze2;
            }
        });
        zzba = zzb("measurement.test.long_flag", -1L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzeu
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zzpe.zzd());
                return valueOf;
            }
        });
        zza("measurement.test.cached_long_flag", -1L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzew
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zzpe.zzb());
                return valueOf;
            }
        });
        zzbb = zzb("measurement.test.int_flag", -2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzev
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zzpe.zzc());
                return valueOf;
            }
        });
        zzbc = zzb("measurement.test.double_flag", Double.valueOf(-3.0d), new zzgg() { // from class: com.google.android.gms.measurement.internal.zzey
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Double valueOf;
                valueOf = Double.valueOf(com.google.android.gms.internal.measurement.zzpe.zza());
                return valueOf;
            }
        });
        zzbd = zzb("measurement.experiment.max_ids", 50, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfa
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzl());
                return valueOf;
            }
        });
        zzbe = zzb("measurement.upload.max_item_scoped_custom_parameters", 27, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzez
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzn());
                return valueOf;
            }
        });
        zzbf = zza("measurement.upload.max_event_parameter_value_length", 500, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfc
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzj());
                return valueOf;
            }
        });
        zzbg = zzb("measurement.max_bundles_per_iteration", 100, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfb
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzc());
                return valueOf;
            }
        });
        zzbh = zzb("measurement.sdk.attribution.cache.ttl", 604800000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfe
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzam());
                return valueOf;
            }
        });
        zzbi = zzb("measurement.redaction.app_instance_id.ttl", 7200000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfd
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzan());
                return valueOf;
            }
        });
        zzbj = zzb("measurement.rb.attribution.client.min_ad_services_version", 7, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfg
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzq());
                return valueOf;
            }
        });
        zzbk = zzb("measurement.dma_consent.max_daily_dcu_realtime_events", 1, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfi
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzi());
                return valueOf;
            }
        });
        zzbl = zzb("measurement.rb.attribution.uri_scheme", "https", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfh
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbo2;
                zzbo2 = com.google.android.gms.internal.measurement.zznv.zzbo();
                return zzbo2;
            }
        });
        zzbm = zzb("measurement.rb.attribution.uri_authority", "google-analytics.com", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfj
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbl2;
                zzbl2 = com.google.android.gms.internal.measurement.zznv.zzbl();
                return zzbl2;
            }
        });
        zzbn = zzb("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfm
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbm2;
                zzbm2 = com.google.android.gms.internal.measurement.zznv.zzbm();
                return zzbm2;
            }
        });
        zzbo = zzb("measurement.session.engagement_interval", 3600000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfl
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzf());
                return valueOf;
            }
        });
        zzbp = zzb("measurement.rb.attribution.app_allowlist", "*", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfo
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbi2;
                zzbi2 = com.google.android.gms.internal.measurement.zznv.zzbi();
                return zzbi2;
            }
        });
        zzbq = zzb("measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfn
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbq2;
                zzbq2 = com.google.android.gms.internal.measurement.zznv.zzbq();
                return zzbq2;
            }
        });
        zzbr = zzb("measurement.rb.attribution.event_params", "value|currency", new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfq
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbg2;
                zzbg2 = com.google.android.gms.internal.measurement.zznv.zzbg();
                return zzbg2;
            }
        });
        zzbs = zzb("measurement.rb.attribution.query_parameters_to_remove", GoogleAnalyticsConstants.EMPTY_LABEL, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfp
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                String zzbn2;
                zzbn2 = com.google.android.gms.internal.measurement.zznv.zzbn();
                return zzbn2;
            }
        });
        zzbt = zzb("measurement.rb.attribution.max_queue_time", 864000000L, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfs
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Long valueOf;
                valueOf = Long.valueOf(com.google.android.gms.internal.measurement.zznv.zzal());
                return valueOf;
            }
        });
        zzbu = zzb("measurement.rb.attribution.max_retry_delay_seconds", 16, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfu
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzaj());
                return valueOf;
            }
        });
        zzbv = zzb("measurement.rb.attribution.client.min_time_after_boot_seconds", 90, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfw
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzak());
                return valueOf;
            }
        });
        zzb("measurement.rb.attribution.max_trigger_uris_queried_at_once", 0, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfv
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzp());
                return valueOf;
            }
        });
        zzbw = zzb("measurement.rb.max_trigger_registrations_per_day", 1000, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfy
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzo());
                return valueOf;
            }
        });
        Boolean bool2 = Boolean.TRUE;
        zzbx = zzb("measurement.config.bundle_for_all_apps_on_backgrounded", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfx
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zznv.zzbr());
                return valueOf;
            }
        });
        zzby = zzb("measurement.config.notify_trigger_uris_on_backgrounded", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzga
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zznv.zzbs());
                return valueOf;
            }
        });
        zzbz = zzb("measurement.rb.attribution.notify_app_delay_millis", 3000, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfz
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zznv.zzu());
                return valueOf;
            }
        });
        zzca = zza("measurement.quality.checksum", bool);
        zzcb = zzb("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzgc
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzom.zzc());
                return valueOf;
            }
        });
        zzcc = zzb("measurement.audience.refresh_event_count_filters_timestamp", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzgb
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzom.zzb());
                return valueOf;
            }
        });
        zzcd = zza("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzge
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzom.zzd());
                return valueOf;
            }
        });
        zzce = zzb("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbp
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzoz.zza());
                return valueOf;
            }
        });
        zzcf = zzb("measurement.integration.disable_firebase_instance_id", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbs
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzqd.zzb());
                return valueOf;
            }
        });
        zzcg = zzb("measurement.collection.service.update_with_analytics_fix", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbr
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(zzqi.zza());
                return valueOf;
            }
        });
        zzch = zzb("measurement.service.storage_consent_support_version", 203600, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbu
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Integer valueOf;
                valueOf = Integer.valueOf((int) com.google.android.gms.internal.measurement.zzoa.zza());
                return valueOf;
            }
        });
        zzci = zzb("measurement.service.store_null_safelist", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbt
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzoh.zzb());
                return valueOf;
            }
        });
        zzcj = zzb("measurement.service.store_safelist", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbw
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzoh.zzc());
                return valueOf;
            }
        });
        zzck = zzb("measurement.session_stitching_token_enabled", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbv
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpr.zzb());
                return valueOf;
            }
        });
        zzcl = zzb("measurement.sgtm.upload_queue", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzby
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpx.zzg());
                return valueOf;
            }
        });
        zzcm = zzb("measurement.sgtm.google_signal.enable", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbx
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpx.zzc());
                return valueOf;
            }
        });
        zzcn = zzb("measurement.sgtm.upload_on_uninstall", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzca
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpx.zzh());
                return valueOf;
            }
        });
        zzco = zzb("measurement.sgtm.no_proxy.service", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcb
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpx.zze());
                return valueOf;
            }
        });
        zzcp = zzb("measurement.sgtm.service.batching_on_backgrounded", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzce
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpx.zzf());
                return valueOf;
            }
        });
        zzcq = zza("measurement.sgtm.no_proxy.client", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcd
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpx.zzd());
                return valueOf;
            }
        });
        zzcr = zza("measurement.sgtm.client.upload_on_backgrounded.dev", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcg
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpx.zzb());
                return valueOf;
            }
        });
        zzcs = zza("measurement.sgtm.client.scion_upload_action", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcf
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpx.zza());
                return valueOf;
            }
        });
        zzct = zzb("measurement.gmscore_client_telemetry", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzci
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzoy.zza());
            }
        });
        zzcu = zza("measurement.rb.attribution.service", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzch
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzi());
                return valueOf;
            }
        });
        zzcv = zza("measurement.rb.attribution.client2", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzck
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzc());
                return valueOf;
            }
        });
        zzcw = zzb("measurement.rb.attribution.uuid_generation", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcj
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzk());
                return valueOf;
            }
        });
        zzcx = zzb("measurement.rb.attribution.enable_trigger_redaction", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcl
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzj());
                return valueOf;
            }
        });
        zzb("measurement.rb.attribution.followup1.service", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcw
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzd());
                return valueOf;
            }
        });
        zzcy = zzb("measurement.rb.attribution.retry_disposition", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzdf
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzh());
                return valueOf;
            }
        });
        zzcz = zzb("measurement.rb.attribution.ad_campaign_info", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzds
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzb());
                return valueOf;
            }
        });
        zzda = zzb("measurement.client.sessions.enable_fix_background_engagement", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzeb
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpw.zza());
            }
        });
        zzdb = zzb("measurement.fix_engagement_on_reset_analytics_data", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzeo
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzon.zza());
                return valueOf;
            }
        });
        zzdc = zzb("measurement.set_default_event_parameters_propagate_clear.service.dev", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzex
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzog.zzb());
                return valueOf;
            }
        });
        zzdd = zzb("measurement.set_default_event_parameters_propagate_clear.client.dev", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzfk
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzog.zza());
                return valueOf;
            }
        });
        zzde = zzb("measurement.set_default_event_parameters.fix_deferred_analytics_collection", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzft
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzob.zzb());
                return valueOf;
            }
        });
        zzdf = zzb("measurement.chimera.parameter.service", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbq
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zznu.zzb());
                return valueOf;
            }
        });
        zzdg = zzb("measurement.service.ad_impression.convert_value_to_double", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzbz
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zznp.zza());
                return valueOf;
            }
        });
        zzb("measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcn
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzg());
                return valueOf;
            }
        });
        zzb("measurement.remove_conflicting_first_party_apis.dev", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcq
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpk.zza());
                return valueOf;
            }
        });
        zzdh = zzb("measurement.rb.attribution.service.trigger_uris_high_priority", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcp
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zzf());
                return valueOf;
            }
        });
        zzdi = zzb("measurement.rb.attribution.client.get_trigger_uris_async", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcs
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpf.zze());
            }
        });
        zzdj = zzb("measurement.backfill_session_ids.service", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcr
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzpq.zzb());
            }
        });
        zzdk = zzb("measurement.tcf.consent_fix", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcu
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzqc.zza());
                return valueOf;
            }
        });
        zzdl = zzb("measurement.experiment.enable_phenotype_experiment_reporting", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzct
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(com.google.android.gms.internal.measurement.zzpl.zza());
                return valueOf;
            }
        });
        zzdm = zzb("measurement.set_default_event_parameters.fix_service_request_ordering", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcv
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzob.zzc());
            }
        });
        zzb("measurement.set_default_event_parameters.fix_app_update_logging", bool2, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcy
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzob.zza());
            }
        });
        zzdn = zzb("measurement.fix_high_memory.prune_ees_config", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcx
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzos.zza());
            }
        });
        zzdo = zza("measurement.upload_controller.wait_initialization", bool, new zzgg() { // from class: com.google.android.gms.measurement.internal.zzcz
            @Override // com.google.android.gms.measurement.internal.zzgg
            public final Object zza() {
                return Boolean.valueOf(com.google.android.gms.internal.measurement.zzot.zza());
            }
        });
    }

    private static zzgi zza(String str, Object obj) {
        return zza(str, obj, obj, null, false);
    }

    private static zzgi zza(String str, Object obj, zzgg zzggVar) {
        return zza(str, obj, obj, zzggVar, true);
    }

    private static zzgi zza(String str, Object obj, Object obj2, zzgg zzggVar, boolean z) {
        zzgi zzgiVar = new zzgi(str, obj, obj2, zzggVar);
        if (z) {
            zzdp.add(zzgiVar);
        }
        return zzgiVar;
    }

    public static Map zza(Context context) {
        com.google.android.gms.internal.measurement.zzhf zza2 = com.google.android.gms.internal.measurement.zzhf.zza(context.getContentResolver(), com.google.android.gms.internal.measurement.zzhv.zza("com.google.android.gms.measurement"), new Runnable() { // from class: com.google.android.gms.measurement.internal.zzbo
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.gms.internal.measurement.zzhu.zzc();
            }
        });
        return zza2 == null ? Collections.emptyMap() : zza2.zza();
    }

    private static zzgi zzb(String str, Object obj, zzgg zzggVar) {
        return zza(str, obj, obj, zzggVar, false);
    }
}
