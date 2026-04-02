package com.google.android.gms.internal.measurement;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public final class zznx implements zzny {
    private static final zzhu<Long> zza;
    private static final zzhu<Boolean> zzaa;
    private static final zzhu<String> zzab;
    private static final zzhu<Long> zzac;
    private static final zzhu<Long> zzad;
    private static final zzhu<Long> zzae;
    private static final zzhu<Long> zzaf;
    private static final zzhu<Long> zzag;
    private static final zzhu<Long> zzah;
    private static final zzhu<String> zzai;
    private static final zzhu<String> zzaj;
    private static final zzhu<Long> zzak;
    private static final zzhu<Long> zzal;
    private static final zzhu<Long> zzam;
    private static final zzhu<Long> zzan;
    private static final zzhu<Long> zzao;
    private static final zzhu<Long> zzap;
    private static final zzhu<Long> zzaq;
    private static final zzhu<Long> zzar;
    private static final zzhu<Long> zzas;
    private static final zzhu<Long> zzat;
    private static final zzhu<String> zzau;
    private static final zzhu<Long> zzav;
    private static final zzhu<String> zzaw;
    private static final zzhu<String> zzax;
    private static final zzhu<String> zzay;
    private static final zzhu<Long> zzaz;
    private static final zzhu<Long> zzb;
    private static final zzhu<Long> zzba;
    private static final zzhu<Long> zzbb;
    private static final zzhu<Long> zzbc;
    private static final zzhu<Long> zzbd;
    private static final zzhu<Long> zzbe;
    private static final zzhu<Long> zzbf;
    private static final zzhu<Long> zzbg;
    private static final zzhu<Long> zzbh;
    private static final zzhu<Long> zzbi;
    private static final zzhu<Long> zzbj;
    private static final zzhu<Long> zzbk;
    private static final zzhu<Long> zzbl;
    private static final zzhu<Long> zzbm;
    private static final zzhu<Long> zzbn;
    private static final zzhu<Long> zzbo;
    private static final zzhu<Long> zzbp;
    private static final zzhu<String> zzbq;
    private static final zzhu<Long> zzbr;
    private static final zzhu<String> zzbs;
    private static final zzhu<Boolean> zzc;
    private static final zzhu<Long> zzd;
    private static final zzhu<Long> zze;
    private static final zzhu<String> zzf;
    private static final zzhu<String> zzg;
    private static final zzhu<Long> zzh;
    private static final zzhu<Long> zzi;
    private static final zzhu<String> zzj;
    private static final zzhu<Long> zzk;
    private static final zzhu<String> zzl;
    private static final zzhu<Long> zzm;
    private static final zzhu<Long> zzn;
    private static final zzhu<Long> zzo;
    private static final zzhu<Long> zzp;
    private static final zzhu<Long> zzq;
    private static final zzhu<Long> zzr;
    private static final zzhu<Long> zzs;
    private static final zzhu<Long> zzt;
    private static final zzhu<Long> zzu;
    private static final zzhu<Long> zzv;
    private static final zzhu<Long> zzw;
    private static final zzhu<Long> zzx;
    private static final zzhu<Long> zzy;
    private static final zzhu<Long> zzz;

    static {
        zzic zza2 = new zzic(zzhv.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = zza2.zza("measurement.ad_id_cache_time", 10000L);
        zzb = zza2.zza("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L);
        zzc = zza2.zza("measurement.config.bundle_for_all_apps_on_backgrounded", true);
        zzd = zza2.zza("measurement.max_bundles_per_iteration", 100L);
        zze = zza2.zza("measurement.config.cache_time", 86400000L);
        zza2.zza("measurement.log_tag", "FA");
        zzf = zza2.zza("measurement.config.url_authority", "app-measurement.com");
        zzg = zza2.zza("measurement.config.url_scheme", "https");
        zzh = zza2.zza("measurement.upload.debug_upload_interval", 1000L);
        zzi = zza2.zza("measurement.session.engagement_interval", 3600000L);
        zzj = zza2.zza("measurement.rb.attribution.event_params", "value|currency");
        zzk = zza2.zza("measurement.upload.google_signal_max_queue_time", 605000L);
        zzl = zza2.zza("measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d");
        zzm = zza2.zza("measurement.lifetimevalue.max_currency_tracked", 4L);
        zzn = zza2.zza("measurement.dma_consent.max_daily_dcu_realtime_events", 1L);
        zzo = zza2.zza("measurement.upload.max_event_parameter_value_length", 500L);
        zzp = zza2.zza("measurement.store.max_stored_events_per_app", 100000L);
        zzq = zza2.zza("measurement.experiment.max_ids", 50L);
        zzr = zza2.zza("measurement.audience.filter_result_max_count", 200L);
        zzs = zza2.zza("measurement.upload.max_item_scoped_custom_parameters", 27L);
        zzt = zza2.zza("measurement.rb.max_trigger_registrations_per_day", 1000L);
        zzu = zza2.zza("measurement.rb.attribution.max_trigger_uris_queried_at_once", 0L);
        zzv = zza2.zza("measurement.rb.attribution.client.min_ad_services_version", 7L);
        zzw = zza2.zza("measurement.alarm_manager.minimum_interval", 60000L);
        zzx = zza2.zza("measurement.upload.minimum_delay", 500L);
        zzy = zza2.zza("measurement.monitoring.sample_period_millis", 86400000L);
        zzz = zza2.zza("measurement.rb.attribution.notify_app_delay_millis", 3000L);
        zzaa = zza2.zza("measurement.config.notify_trigger_uris_on_backgrounded", true);
        zzab = zza2.zza("measurement.rb.attribution.app_allowlist", "*");
        zzac = zza2.zza("measurement.upload.realtime_upload_interval", 10000L);
        zzad = zza2.zza("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        zza2.zza("measurement.config.cache_time.service", 3600000L);
        zzae = zza2.zza("measurement.service_client.idle_disconnect_millis", 5000L);
        zza2.zza("measurement.log_tag.service", "FA-SVC");
        zza2.zza("measurement.sgtm.app_allowlist", "*");
        zzaf = zza2.zza("measurement.sgtm.batch.retry_interval", 1800000L);
        zzag = zza2.zza("measurement.sgtm.batch.retry_max_count", 10L);
        zzah = zza2.zza("measurement.sgtm.batch.retry_max_wait", 21600000L);
        zzai = zza2.zza("measurement.sgtm.service_upload_apps_list", "de.zalando.mobile");
        zzaj = zza2.zza("measurement.sgtm.upload.backoff_http_codes", "404,429,503,504");
        zzak = zza2.zza("measurement.sgtm.upload.batches_retrieval_limit", 5L);
        zzal = zza2.zza("measurement.sgtm.upload.max_queued_batches", 5000L);
        zzam = zza2.zza("measurement.sgtm.upload.min_delay_after_background", 600000L);
        zzan = zza2.zza("measurement.sgtm.upload.min_delay_after_broadcast", 1000L);
        zzao = zza2.zza("measurement.sgtm.upload.min_delay_after_startup", 5000L);
        zzap = zza2.zza("measurement.sgtm.upload.retry_interval", 600000L);
        zzaq = zza2.zza("measurement.sgtm.upload.retry_max_wait", 21600000L);
        zzar = zza2.zza("measurement.upload.stale_data_deletion_interval", 86400000L);
        zzas = zza2.zza("measurement.rb.attribution.max_retry_delay_seconds", 16L);
        zzat = zza2.zza("measurement.rb.attribution.client.min_time_after_boot_seconds", 90L);
        zzau = zza2.zza("measurement.rb.attribution.uri_authority", "google-analytics.com");
        zzav = zza2.zza("measurement.rb.attribution.max_queue_time", 864000000L);
        zzaw = zza2.zza("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion");
        zzax = zza2.zza("measurement.rb.attribution.query_parameters_to_remove", GoogleAnalyticsConstants.EMPTY_LABEL);
        zzay = zza2.zza("measurement.rb.attribution.uri_scheme", "https");
        zzaz = zza2.zza("measurement.sdk.attribution.cache.ttl", 604800000L);
        zzba = zza2.zza("measurement.redaction.app_instance_id.ttl", 7200000L);
        zzbb = zza2.zza("measurement.upload.backoff_period", 43200000L);
        zzbc = zza2.zza("measurement.upload.initial_upload_delay_time", 15000L);
        zzbd = zza2.zza("measurement.upload.interval", 3600000L);
        zzbe = zza2.zza("measurement.upload.max_bundle_size", 65536L);
        zzbf = zza2.zza("measurement.upload.max_bundles", 100L);
        zzbg = zza2.zza("measurement.upload.max_conversions_per_day", 500L);
        zzbh = zza2.zza("measurement.upload.max_error_events_per_day", 1000L);
        zzbi = zza2.zza("measurement.upload.max_events_per_bundle", 1000L);
        zzbj = zza2.zza("measurement.upload.max_events_per_day", 100000L);
        zzbk = zza2.zza("measurement.upload.max_public_events_per_day", 50000L);
        zzbl = zza2.zza("measurement.upload.max_queue_time", 518400000L);
        zzbm = zza2.zza("measurement.upload.max_realtime_events_per_day", 10L);
        zzbn = zza2.zza("measurement.upload.max_batch_size", 65536L);
        zzbo = zza2.zza("measurement.upload.retry_count", 6L);
        zzbp = zza2.zza("measurement.upload.retry_time", 1800000L);
        zzbq = zza2.zza("measurement.upload.url", "https://app-measurement.com/a");
        zzbr = zza2.zza("measurement.upload.window_interval", 3600000L);
        zzbs = zza2.zza("measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot");
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zza() {
        return zza.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzaa() {
        return zzah.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzab() {
        return zzak.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzac() {
        return zzal.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzad() {
        return zzam.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzae() {
        return zzan.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzaf() {
        return zzao.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzag() {
        return zzap.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzah() {
        return zzaq.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzai() {
        return zzar.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzaj() {
        return zzas.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzak() {
        return zzat.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzal() {
        return zzav.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzam() {
        return zzaz.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzan() {
        return zzba.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzao() {
        return zzbb.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzap() {
        return zzbc.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzaq() {
        return zzbd.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzar() {
        return zzbe.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzas() {
        return zzbf.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzat() {
        return zzbg.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzau() {
        return zzbh.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzav() {
        return zzbi.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzaw() {
        return zzbj.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzax() {
        return zzbk.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzay() {
        return zzbl.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzaz() {
        return zzbm.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzb() {
        return zzb.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzba() {
        return zzbn.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzbb() {
        return zzbo.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzbc() {
        return zzbp.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzbd() {
        return zzbr.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbe() {
        return zzf.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbf() {
        return zzg.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbg() {
        return zzj.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbh() {
        return zzl.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbi() {
        return zzab.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbj() {
        return zzai.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbk() {
        return zzaj.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbl() {
        return zzau.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbm() {
        return zzaw.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbn() {
        return zzax.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbo() {
        return zzay.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbp() {
        return zzbq.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final String zzbq() {
        return zzbs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final boolean zzbr() {
        return zzc.zza().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final boolean zzbs() {
        return zzaa.zza().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzc() {
        return zzd.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzd() {
        return zze.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zze() {
        return zzh.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzf() {
        return zzi.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzg() {
        return zzk.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzh() {
        return zzm.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzi() {
        return zzn.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzj() {
        return zzo.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzk() {
        return zzp.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzl() {
        return zzq.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzm() {
        return zzr.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzn() {
        return zzs.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzo() {
        return zzt.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzp() {
        return zzu.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzq() {
        return zzv.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzr() {
        return zzw.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzs() {
        return zzx.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzt() {
        return zzy.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzu() {
        return zzz.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzv() {
        return zzac.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzw() {
        return zzad.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzx() {
        return zzae.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzy() {
        return zzaf.zza().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzny
    public final long zzz() {
        return zzag.zza().longValue();
    }
}
