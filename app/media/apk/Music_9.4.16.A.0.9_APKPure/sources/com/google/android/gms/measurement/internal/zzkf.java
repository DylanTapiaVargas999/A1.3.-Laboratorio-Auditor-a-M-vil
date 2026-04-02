package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.ArrayMap;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.Strings;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.sonyericsson.music.common.SettingsStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
/* loaded from: classes.dex */
public final class zzkf extends zzh {
    final zzw zza;
    private zzlv zzb;
    private zzkb zzc;
    private final Set zzd;
    private boolean zze;
    private final AtomicReference zzf;
    private final Object zzg;
    private boolean zzh;
    private int zzi;
    private zzaz zzj;
    private zzaz zzk;
    private PriorityQueue zzl;
    private boolean zzm;
    private zzju zzn;
    private final AtomicLong zzo;
    private long zzp;
    private boolean zzq;
    private zzaz zzr;
    private SharedPreferences.OnSharedPreferenceChangeListener zzs;
    private zzaz zzt;
    private final zzqc zzv;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzkf(zzim zzimVar) {
        super(zzimVar);
        this.zzd = new CopyOnWriteArraySet();
        this.zzg = new Object();
        this.zzh = false;
        this.zzi = 1;
        this.zzq = true;
        this.zzv = new zzlo(this);
        this.zzf = new AtomicReference();
        this.zzn = zzju.zza;
        this.zzp = -1L;
        this.zzo = new AtomicLong(0L);
        this.zza = new zzw(zzimVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int zza(zzkf zzkfVar, Throwable th) {
        String message = th.getMessage();
        zzkfVar.zzm = false;
        if (message != null) {
            if (!(th instanceof IllegalStateException) && !message.contains("garbage collected") && !th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                return (!(th instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
            }
            if (message.contains("Background")) {
                zzkfVar.zzm = true;
            }
            return 1;
        }
        return 2;
    }

    public static int zza(String str) {
        Preconditions.checkNotEmpty(str);
        return 25;
    }

    private final zzmg zza(final zzoz zzozVar) {
        try {
            URL url = new URI(zzozVar.zzc).toURL();
            final AtomicReference atomicReference = new AtomicReference();
            String zzag = zzg().zzag();
            zzj().zzq().zza("[sgtm] Uploading data from app. row_id, url, uncompressed size", Long.valueOf(zzozVar.zza), zzozVar.zzc, Integer.valueOf(zzozVar.zzb.length));
            if (!TextUtils.isEmpty(zzozVar.zzf)) {
                zzj().zzq().zza("[sgtm] Uploading data from app. row_id", Long.valueOf(zzozVar.zza), zzozVar.zzf);
            }
            HashMap hashMap = new HashMap();
            for (String str : zzozVar.zzd.keySet()) {
                String string = zzozVar.zzd.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    hashMap.put(str, string);
                }
            }
            zzma zzn = zzn();
            byte[] bArr = zzozVar.zzb;
            zzlz zzlzVar = new zzlz() { // from class: com.google.android.gms.measurement.internal.zzkq
                @Override // com.google.android.gms.measurement.internal.zzlz
                public final void zza(String str2, int i, Throwable th, byte[] bArr2, Map map) {
                    zzkf.zza(zzkf.this, atomicReference, zzozVar, str2, i, th, bArr2, map);
                }
            };
            zzn.zzae();
            Preconditions.checkNotNull(url);
            Preconditions.checkNotNull(bArr);
            Preconditions.checkNotNull(zzlzVar);
            zzn.zzl().zza(new zzmc(zzn, zzag, url, bArr, hashMap, zzlzVar));
            try {
                zzqd zzs = zzs();
                long currentTimeMillis = zzs.zzb().currentTimeMillis() + 60000;
                synchronized (atomicReference) {
                    for (long j = 60000; atomicReference.get() == null && j > 0; j = currentTimeMillis - zzs.zzb().currentTimeMillis()) {
                        atomicReference.wait(j);
                    }
                }
            } catch (InterruptedException unused) {
                zzj().zzr().zza("[sgtm] Interrupted waiting for uploading batch");
            }
            return atomicReference.get() == null ? zzmg.UNKNOWN : (zzmg) atomicReference.get();
        } catch (MalformedURLException | URISyntaxException e) {
            zzj().zzg().zza("[sgtm] Bad upload url for row_id", zzozVar.zzc, Long.valueOf(zzozVar.zza), e);
            return zzmg.FAILURE;
        }
    }

    private final void zza(Bundle bundle, int i, long j) {
        zzw();
        String zza = zzju.zza(bundle);
        if (zza != null) {
            zzj().zzw().zza("Ignoring invalid consent setting", zza);
            zzj().zzw().zza("Valid consent values are 'granted', 'denied'");
        }
        boolean zzm = zzl().zzm();
        zzju zza2 = zzju.zza(bundle, i);
        if (zza2.zzi()) {
            zza(zza2, zzm);
        }
        zzbb zza3 = zzbb.zza(bundle, i);
        if (zza3.zzg()) {
            zza(zza3, zzm);
        }
        Boolean zza4 = zzbb.zza(bundle);
        if (zza4 != null) {
            String str = i == -30 ? "tcf" : "app";
            if (zzm) {
                zza(str, "allow_personalized_ads", zza4.toString(), j);
            } else {
                zza(str, "allow_personalized_ads", (Object) zza4.toString(), false, j);
            }
        }
    }

    public static /* synthetic */ void zza(zzkf zzkfVar, SharedPreferences sharedPreferences, String str) {
        if (zzkfVar.zze().zza(zzbl.zzdk)) {
            if (!Objects.equals(str, "IABTCF_TCString") && !Objects.equals(str, "IABTCF_gdprApplies") && !Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
                return;
            }
        } else if (!Objects.equals(str, "IABTCF_TCString")) {
            return;
        }
        zzkfVar.zzj().zzq().zza("IABTCF_TCString change picked up in listener.");
        ((zzaz) Preconditions.checkNotNull(zzkfVar.zzt)).zza(500L);
    }

    public static /* synthetic */ void zza(zzkf zzkfVar, Bundle bundle) {
        Bundle bundle2;
        if (bundle.isEmpty()) {
            bundle2 = bundle;
        } else {
            bundle2 = new Bundle(zzkfVar.zzk().zzt.zza());
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    zzkfVar.zzs();
                    if (zzqd.zza(obj)) {
                        zzkfVar.zzs();
                        zzqd.zza(zzkfVar.zzv, 27, (String) null, (String) null, 0);
                    }
                    zzkfVar.zzj().zzw().zza("Invalid default event parameter type. Name, value", str, obj);
                } else if (zzqd.zzf(str)) {
                    zzkfVar.zzj().zzw().zza("Invalid default event parameter name. Name", str);
                } else if (obj == null) {
                    bundle2.remove(str);
                } else if (zzkfVar.zzs().zza("param", str, zzkfVar.zze().zza((String) null, false), obj)) {
                    zzkfVar.zzs().zza(bundle2, str, obj);
                }
            }
            zzkfVar.zzs();
            if (zzqd.zza(bundle2, zzkfVar.zze().zzc())) {
                zzkfVar.zzs();
                zzqd.zza(zzkfVar.zzv, 26, (String) null, (String) null, 0);
                zzkfVar.zzj().zzw().zza("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        zzkfVar.zzk().zzt.zza(bundle2);
        if (!bundle.isEmpty() || zzkfVar.zze().zza(zzbl.zzdd)) {
            zzkfVar.zzq().zza(bundle2);
        }
    }

    public static /* synthetic */ void zza(zzkf zzkfVar, Bundle bundle, long j) {
        if (TextUtils.isEmpty(zzkfVar.zzg().zzah())) {
            zzkfVar.zza(bundle, 0, j);
        } else {
            zzkfVar.zzj().zzw().zza("Using developer consent only; google app id found");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zza(zzkf zzkfVar, zzju zzjuVar, long j, boolean z, boolean z2) {
        zzkfVar.zzv();
        zzkfVar.zzw();
        zzju zzp = zzkfVar.zzk().zzp();
        if (j <= zzkfVar.zzp && zzju.zza(zzp.zza(), zzjuVar.zza())) {
            zzkfVar.zzj().zzp().zza("Dropped out-of-date consent setting, proposed settings", zzjuVar);
        } else if (!zzkfVar.zzk().zza(zzjuVar)) {
            zzkfVar.zzj().zzp().zza("Lower precedence consent source ignored, proposed source", Integer.valueOf(zzjuVar.zza()));
        } else {
            zzkfVar.zzj().zzq().zza("Setting storage consent(FE)", zzjuVar);
            zzkfVar.zzp = j;
            if (zzkfVar.zzq().zzao()) {
                zzkfVar.zzq().zzb(z);
            } else {
                zzkfVar.zzq().zza(z);
            }
            if (z2) {
                zzkfVar.zzq().zza(new AtomicReference());
            }
        }
    }

    public static /* synthetic */ void zza(zzkf zzkfVar, String str) {
        if (zzkfVar.zzg().zzb(str)) {
            zzkfVar.zzg().zzaj();
        }
    }

    public static /* synthetic */ void zza(zzkf zzkfVar, List list) {
        boolean contains;
        zzkfVar.zzv();
        if (Build.VERSION.SDK_INT >= 30) {
            SparseArray zzm = zzkfVar.zzk().zzm();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzow zzowVar = (zzow) it.next();
                contains = zzm.contains(zzowVar.zzc);
                if (!contains || ((Long) zzm.get(zzowVar.zzc)).longValue() < zzowVar.zzb) {
                    zzkfVar.zzan().add(zzowVar);
                }
            }
            zzkfVar.zzav();
        }
    }

    public static /* synthetic */ void zza(zzkf zzkfVar, AtomicReference atomicReference) {
        Bundle zza = zzkfVar.zzk().zzi.zza();
        zzmp zzq = zzkfVar.zzq();
        if (zza == null) {
            zza = new Bundle();
        }
        zzq.zza(atomicReference, zza);
    }

    public static /* synthetic */ void zza(zzkf zzkfVar, AtomicReference atomicReference, zzoz zzozVar, String str, int i, Throwable th, byte[] bArr, Map map) {
        zzmg zzmgVar;
        zzkfVar.zzv();
        if ((i == 200 || i == 204 || i == 304) && th == null) {
            zzkfVar.zzj().zzq().zza("[sgtm] Upload succeeded for row_id", Long.valueOf(zzozVar.zza));
            zzmgVar = zzmg.SUCCESS;
        } else {
            zzkfVar.zzj().zzr().zza("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(zzozVar.zza), Integer.valueOf(i), th);
            zzmgVar = Arrays.asList(((String) zzbl.zzt.zza(null)).split(",")).contains(String.valueOf(i)) ? zzmg.BACKOFF : zzmg.FAILURE;
        }
        zzkfVar.zzq().zza(new zzag(zzozVar.zza, zzmgVar.zza(), zzozVar.zze));
        zzkfVar.zzj().zzq().zza("[sgtm] Updated status for row_id", Long.valueOf(zzozVar.zza), zzmgVar);
        synchronized (atomicReference) {
            atomicReference.set(zzmgVar);
            atomicReference.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Boolean bool, boolean z) {
        zzv();
        zzw();
        zzj().zzc().zza("Setting app measurement enabled (FE)", bool);
        zzk().zza(bool);
        if (z) {
            zzk().zzb(bool);
        }
        if (this.zzu.zzaf() || !(bool == null || bool.booleanValue())) {
            zzay();
        }
    }

    private final void zza(String str, String str2, long j, Object obj) {
        zzl().zzb(new zzle(this, str, str2, obj, j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzay() {
        zzv();
        String zza = zzk().zzh.zza();
        if (zza != null) {
            if ("unset".equals(zza)) {
                zza("app", "_npa", (Object) null, zzb().currentTimeMillis());
            } else {
                zza("app", "_npa", Long.valueOf("true".equals(zza) ? 1L : 0L), zzb().currentTimeMillis());
            }
        }
        if (!this.zzu.zzae() || !this.zzq) {
            zzj().zzc().zza("Updating Scion state (FE)");
            zzq().zzak();
            return;
        }
        zzj().zzc().zza("Recording app launch after enabling measurement for the first time (FE)");
        zzap();
        zzr().zza.zza();
        zzl().zzb(new zzla(this));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzb(zzkf zzkfVar, int i) {
        if (zzkfVar.zzj == null) {
            zzkfVar.zzj = new zzky(zzkfVar, zzkfVar.zzu);
        }
        zzkfVar.zzj.zza(i * 1000);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzb(zzkf zzkfVar, Bundle bundle) {
        zzkfVar.zzv();
        zzkfVar.zzw();
        Preconditions.checkNotNull(bundle);
        String checkNotEmpty = Preconditions.checkNotEmpty(bundle.getString("name"));
        if (!zzkfVar.zzu.zzae()) {
            zzkfVar.zzj().zzq().zza("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            zzkfVar.zzq().zza(new zzai(bundle.getString("app_id"), GoogleAnalyticsConstants.EMPTY_LABEL, new zzpy(checkNotEmpty, 0L, null, GoogleAnalyticsConstants.EMPTY_LABEL), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), zzkfVar.zzs().zza(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), GoogleAnalyticsConstants.EMPTY_LABEL, bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    private final void zzb(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        zzl().zzb(new zzlb(this, str, str2, j, zzqd.zza(bundle), z, z2, z3, str3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzc(zzkf zzkfVar, Bundle bundle) {
        zzkfVar.zzv();
        zzkfVar.zzw();
        Preconditions.checkNotNull(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        Preconditions.checkNotEmpty(string);
        Preconditions.checkNotEmpty(string2);
        Preconditions.checkNotNull(bundle.get(SettingsStore.Preferences.Columns.VALUE));
        if (!zzkfVar.zzu.zzae()) {
            zzkfVar.zzj().zzq().zza("Conditional property not set since app measurement is disabled");
            return;
        }
        zzpy zzpyVar = new zzpy(string, bundle.getLong("triggered_timestamp"), bundle.get(SettingsStore.Preferences.Columns.VALUE), string2);
        try {
            zzbj zza = zzkfVar.zzs().zza(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            zzkfVar.zzq().zza(new zzai(bundle.getString("app_id"), string2, zzpyVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), zzkfVar.zzs().zza(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), zza, bundle.getLong("time_to_live"), zzkfVar.zzs().zza(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public final ArrayList zza(String str, String str2) {
        if (zzl().zzm()) {
            zzj().zzg().zza("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        } else if (zzad.zza()) {
            zzj().zzg().zza("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            this.zzu.zzl().zza(atomicReference, 5000L, "get conditional user properties", new zzlj(this, atomicReference, null, str, str2));
            List list = (List) atomicReference.get();
            if (list == null) {
                zzj().zzg().zza("Timed out waiting for get conditional user properties", null);
                return new ArrayList();
            }
            return zzqd.zzb(list);
        }
    }

    public final Map zza(String str, String str2, boolean z) {
        zzhe zzg;
        String str3;
        if (zzl().zzm()) {
            zzg = zzj().zzg();
            str3 = "Cannot get user properties from analytics worker thread";
        } else if (!zzad.zza()) {
            AtomicReference atomicReference = new AtomicReference();
            this.zzu.zzl().zza(atomicReference, 5000L, "get user properties", new zzlm(this, atomicReference, null, str, str2, z));
            List<zzpy> list = (List) atomicReference.get();
            if (list == null) {
                zzj().zzg().zza("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
                return Collections.emptyMap();
            }
            ArrayMap arrayMap = new ArrayMap(list.size());
            for (zzpy zzpyVar : list) {
                Object zza = zzpyVar.zza();
                if (zza != null) {
                    arrayMap.put(zzpyVar.zza, zza);
                }
            }
            return arrayMap;
        } else {
            zzg = zzj().zzg();
            str3 = "Cannot get user properties from main thread";
        }
        zzg.zza(str3);
        return Collections.emptyMap();
    }

    public final void zza(long j) {
        zzb((String) null);
        zzl().zzb(new zzli(this, j));
    }

    public final void zza(Intent intent) {
        Uri data = intent.getData();
        if (data == null) {
            zzj().zzp().zza("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            zzj().zzp().zza("[sgtm] Preview Mode was not enabled.");
            zze().zzh(null);
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        zzj().zzp().zza("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
        zze().zzh(queryParameter2);
    }

    public final void zza(Bundle bundle) {
        zza(bundle, zzb().currentTimeMillis());
    }

    public final void zza(Bundle bundle, long j) {
        Preconditions.checkNotNull(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            zzj().zzr().zza("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        Preconditions.checkNotNull(bundle2);
        zzjv.zza(bundle2, "app_id", String.class, null);
        zzjv.zza(bundle2, "origin", String.class, null);
        zzjv.zza(bundle2, "name", String.class, null);
        zzjv.zza(bundle2, SettingsStore.Preferences.Columns.VALUE, Object.class, null);
        zzjv.zza(bundle2, "trigger_event_name", String.class, null);
        zzjv.zza(bundle2, "trigger_timeout", Long.class, 0L);
        zzjv.zza(bundle2, "timed_out_event_name", String.class, null);
        zzjv.zza(bundle2, "timed_out_event_params", Bundle.class, null);
        zzjv.zza(bundle2, "triggered_event_name", String.class, null);
        zzjv.zza(bundle2, "triggered_event_params", Bundle.class, null);
        zzjv.zza(bundle2, "time_to_live", Long.class, 0L);
        zzjv.zza(bundle2, "expired_event_name", String.class, null);
        zzjv.zza(bundle2, "expired_event_params", Bundle.class, null);
        Preconditions.checkNotEmpty(bundle2.getString("name"));
        Preconditions.checkNotEmpty(bundle2.getString("origin"));
        Preconditions.checkNotNull(bundle2.get(SettingsStore.Preferences.Columns.VALUE));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get(SettingsStore.Preferences.Columns.VALUE);
        if (zzs().zzb(string) != 0) {
            zzj().zzg().zza("Invalid conditional user property name", zzi().zzc(string));
        } else if (zzs().zza(string, obj) != 0) {
            zzj().zzg().zza("Invalid conditional user property value", zzi().zzc(string), obj);
        } else {
            Object zzc = zzs().zzc(string, obj);
            if (zzc == null) {
                zzj().zzg().zza("Unable to normalize conditional user property value", zzi().zzc(string), obj);
                return;
            }
            zzjv.zza(bundle2, zzc);
            long j2 = bundle2.getLong("trigger_timeout");
            if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
                zzj().zzg().zza("Invalid conditional user property timeout", zzi().zzc(string), Long.valueOf(j2));
                return;
            }
            long j3 = bundle2.getLong("time_to_live");
            if (j3 > 15552000000L || j3 < 1) {
                zzj().zzg().zza("Invalid conditional user property time to live", zzi().zzc(string), Long.valueOf(j3));
            } else {
                zzl().zzb(new zzlh(this, bundle2));
            }
        }
    }

    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar) {
        zzl().zzb(new zzll(this, zzdqVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(zzbb zzbbVar, boolean z) {
        zzlr zzlrVar = new zzlr(this, zzbbVar);
        if (!z) {
            zzl().zzb(zzlrVar);
            return;
        }
        zzv();
        zzlrVar.run();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(zzju zzjuVar) {
        zzv();
        boolean z = (zzjuVar.zzh() && zzjuVar.zzg()) || zzq().zzan();
        if (z != this.zzu.zzaf()) {
            this.zzu.zzb(z);
            Boolean zzr = zzk().zzr();
            if (!z || zzr == null || zzr.booleanValue()) {
                zza(Boolean.valueOf(z), false);
            }
        }
    }

    public final void zza(zzju zzjuVar, boolean z) {
        boolean z2;
        zzju zzjuVar2;
        boolean z3;
        boolean z4;
        zzw();
        int zza = zzjuVar.zza();
        if (zza != -10) {
            zzjx zzc = zzjuVar.zzc();
            zzjx zzjxVar = zzjx.UNINITIALIZED;
            if (zzc == zzjxVar && zzjuVar.zzd() == zzjxVar) {
                zzj().zzw().zza("Ignoring empty consent settings");
                return;
            }
        }
        synchronized (this.zzg) {
            try {
                z2 = false;
                if (zzju.zza(zza, this.zzn.zza())) {
                    z3 = zzjuVar.zzc(this.zzn);
                    if (zzjuVar.zzh() && !this.zzn.zzh()) {
                        z2 = true;
                    }
                    zzju zzb = zzjuVar.zzb(this.zzn);
                    this.zzn = zzb;
                    zzjuVar2 = zzb;
                    z4 = z2;
                    z2 = true;
                } else {
                    zzjuVar2 = zzjuVar;
                    z3 = false;
                    z4 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            zzj().zzp().zza("Ignoring lower-priority consent settings, proposed settings", zzjuVar2);
            return;
        }
        long andIncrement = this.zzo.getAndIncrement();
        if (z3) {
            zzb((String) null);
            zzlu zzluVar = new zzlu(this, zzjuVar2, andIncrement, z4);
            if (!z) {
                zzl().zzc(zzluVar);
                return;
            }
            zzv();
            zzluVar.run();
            return;
        }
        zzlt zzltVar = new zzlt(this, zzjuVar2, andIncrement, z4);
        if (z) {
            zzv();
            zzltVar.run();
        } else if (zza == 30 || zza == -10) {
            zzl().zzc(zzltVar);
        } else {
            zzl().zzb(zzltVar);
        }
    }

    public final void zza(zzkb zzkbVar) {
        zzkb zzkbVar2;
        zzv();
        zzw();
        if (zzkbVar != null && zzkbVar != (zzkbVar2 = this.zzc)) {
            Preconditions.checkState(zzkbVar2 == null, "EventInterceptor already set.");
        }
        this.zzc = zzkbVar;
    }

    public final void zza(zzke zzkeVar) {
        zzw();
        Preconditions.checkNotNull(zzkeVar);
        if (this.zzd.add(zzkeVar)) {
            return;
        }
        zzj().zzr().zza("OnEventListener already registered");
    }

    public final void zza(Boolean bool) {
        zzw();
        zzl().zzb(new zzls(this, bool));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(Runnable runnable) {
        if (zze().zza(zzbl.zzcq)) {
            zzw();
            if (zzl().zzm()) {
                zzj().zzg().zza("Cannot retrieve and upload batches from analytics worker thread");
            } else if (zzl().zzg()) {
                zzj().zzg().zza("Cannot retrieve and upload batches from analytics network thread");
            } else if (zzad.zza()) {
                zzj().zzg().zza("Cannot retrieve and upload batches from main thread");
            } else {
                zzj().zzq().zza("[sgtm] Started client-side batch upload work.");
                boolean z = false;
                int i = 0;
                int i2 = 0;
                while (!z) {
                    zzj().zzq().zza("[sgtm] Getting upload batches from service (FE)");
                    final AtomicReference atomicReference = new AtomicReference();
                    zzl().zza(atomicReference, 10000L, "[sgtm] Getting upload batches", new Runnable() { // from class: com.google.android.gms.measurement.internal.zzko
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzkf.this.zzq().zza(atomicReference, zzpb.zza(zzmf.SGTM_CLIENT));
                        }
                    });
                    zzpd zzpdVar = (zzpd) atomicReference.get();
                    if (zzpdVar == null || zzpdVar.zza.isEmpty()) {
                        break;
                    }
                    zzj().zzq().zza("[sgtm] Retrieved upload batches. count", Integer.valueOf(zzpdVar.zza.size()));
                    i += zzpdVar.zza.size();
                    Iterator it = zzpdVar.zza.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        zzmg zza = zza((zzoz) it.next());
                        if (zza == zzmg.SUCCESS) {
                            i2++;
                        } else if (zza == zzmg.BACKOFF) {
                            z = true;
                            break;
                        }
                    }
                }
                zzj().zzq().zza("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(i), Integer.valueOf(i2));
                runnable.run();
            }
        }
    }

    public final void zza(final String str, long j) {
        if (str != null && TextUtils.isEmpty(str)) {
            this.zzu.zzj().zzr().zza("User ID must be non-empty or null");
            return;
        }
        zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkk
            @Override // java.lang.Runnable
            public final void run() {
                zzkf.zza(zzkf.this, str);
            }
        });
        zza((String) null, "_id", (Object) str, true, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(String str, String str2, long j, Bundle bundle) {
        zzv();
        zza(str, str2, j, bundle, true, this.zzc == null || zzqd.zzf(str2), true, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        String str4;
        long j2;
        String str5;
        String str6;
        int length;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(bundle);
        zzv();
        zzw();
        if (!this.zzu.zzae()) {
            zzj().zzc().zza("Event not sent since app measurement is disabled");
            return;
        }
        List zzai = zzg().zzai();
        if (zzai != null && !zzai.contains(str2)) {
            zzj().zzc().zza("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.zze) {
            this.zze = true;
            try {
                try {
                    (!this.zzu.zzai() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, zza().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, zza());
                } catch (Exception e) {
                    zzj().zzr().zza("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                zzj().zzp().zza("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            zza("auto", "_lgclid", bundle.getString("gclid"), zzb().currentTimeMillis());
        }
        if (z && zzqd.zzh(str2)) {
            zzs().zza(bundle, zzk().zzt.zza());
        }
        if (!z3 && !"_iap".equals(str2)) {
            zzqd zzv = this.zzu.zzv();
            int i = 2;
            if (zzv.zzc("event", str2)) {
                if (!zzv.zza("event", zzka.zza, zzka.zzb, str2)) {
                    i = 13;
                } else if (zzv.zza("event", 40, str2)) {
                    i = 0;
                }
            }
            if (i != 0) {
                zzj().zzm().zza("Invalid public event name. Event will not be logged (FE)", zzi().zza(str2));
                this.zzu.zzv();
                String zza = zzqd.zza(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                this.zzu.zzv();
                zzqd.zza(this.zzv, i, "_ev", zza, length);
                return;
            }
        }
        zzmh zza2 = zzp().zza(false);
        if (zza2 != null && !bundle.containsKey("_sc")) {
            zza2.zzd = true;
        }
        zzqd.zza(zza2, bundle, z && !z3);
        boolean equals = "am".equals(str);
        boolean zzf = zzqd.zzf(str2);
        if (z && this.zzc != null && !zzf && !equals) {
            zzj().zzc().zza("Passing event to registered event handler (FE)", zzi().zza(str2), zzi().zza(bundle));
            Preconditions.checkNotNull(this.zzc);
            this.zzc.interceptEvent(str, str2, bundle, j);
        } else if (this.zzu.zzah()) {
            int zza3 = zzs().zza(str2);
            if (zza3 != 0) {
                zzj().zzm().zza("Invalid event name. Event will not be logged (FE)", zzi().zza(str2));
                zzs();
                String zza4 = zzqd.zza(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                this.zzu.zzv();
                zzqd.zza(this.zzv, str3, zza3, "_ev", zza4, length);
                return;
            }
            Bundle zza5 = zzs().zza(str3, str2, bundle, CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"}), z3);
            Preconditions.checkNotNull(zza5);
            if (zzp().zza(false) != null && "_ae".equals(str2)) {
                zzoo zzooVar = zzr().zzb;
                long elapsedRealtime = zzooVar.zzb.zzb().elapsedRealtime();
                long j3 = elapsedRealtime - zzooVar.zza;
                zzooVar.zza = elapsedRealtime;
                if (j3 > 0) {
                    zzs().zza(zza5, j3);
                }
            }
            if (!"auto".equals(str) && "_ssr".equals(str2)) {
                zzqd zzs = zzs();
                String string = zza5.getString("_ffr");
                if (Strings.isEmptyOrWhitespace(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                if (Objects.equals(string, zzs.zzk().zzq.zza())) {
                    zzs.zzj().zzc().zza("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                zzs.zzk().zzq.zza(string);
            } else if ("_ae".equals(str2)) {
                String zza6 = zzs().zzk().zzq.zza();
                if (!TextUtils.isEmpty(zza6)) {
                    zza5.putString("_ffr", zza6);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(zza5);
            boolean zzac = zze().zza(zzbl.zzda) ? zzr().zzac() : zzk().zzn.zza();
            if (zzk().zzk.zza() > 0 && zzk().zza(j) && zzac) {
                zzj().zzq().zza("Current session is expired, remove the session number, ID, and engagement time");
                j2 = 0;
                str4 = "_ae";
                zza("auto", "_sid", (Object) null, zzb().currentTimeMillis());
                zza("auto", "_sno", (Object) null, zzb().currentTimeMillis());
                zza("auto", "_se", (Object) null, zzb().currentTimeMillis());
                zzk().zzl.zza(0L);
            } else {
                str4 = "_ae";
                j2 = 0;
            }
            if (zza5.getLong("extend_session", j2) == 1) {
                zzj().zzq().zza("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                this.zzu.zzu().zza.zza(j, true);
            }
            ArrayList arrayList2 = new ArrayList(zza5.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                String str7 = (String) obj;
                if (str7 != null) {
                    zzs();
                    Bundle[] zzb = zzqd.zzb(zza5.get(str7));
                    if (zzb != null) {
                        zza5.putParcelableArray(str7, zzb);
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                Bundle bundle2 = (Bundle) arrayList.get(i3);
                if (i3 != 0) {
                    str6 = "_ep";
                    str5 = str;
                } else {
                    str5 = str;
                    str6 = str2;
                }
                bundle2.putString("_o", str5);
                if (z2) {
                    bundle2 = zzs().zza(bundle2, (String) null);
                }
                Bundle bundle3 = bundle2;
                zzq().zza(new zzbj(str6, new zzbi(bundle3), str, j), str3);
                if (!equals) {
                    for (zzke zzkeVar : this.zzd) {
                        zzkeVar.onEvent(str, str2, new Bundle(bundle3), j);
                    }
                }
            }
            if (zzp().zza(false) == null || !str4.equals(str2)) {
                return;
            }
            zzr().zza(true, true, zzb().elapsedRealtime());
        }
    }

    public final void zza(String str, String str2, Bundle bundle) {
        long currentTimeMillis = zzb().currentTimeMillis();
        Preconditions.checkNotEmpty(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        zzl().zzb(new zzlk(this, bundle2));
    }

    public final void zza(String str, String str2, Bundle bundle, String str3) {
        zzu();
        zzb(str, str2, zzb().currentTimeMillis(), bundle, false, true, true, str3);
    }

    public final void zza(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (Objects.equals(str2, "screen_view")) {
            zzp().zza(bundle2, j);
        } else {
            zzb(str3, str2, j, bundle2, z2, !z2 || this.zzc == null || zzqd.zzf(str2), z, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(String str, String str2, Object obj, long j) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzw();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    Long valueOf = Long.valueOf("false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 1L : 0L);
                    zzk().zzh.zza(valueOf.longValue() == 1 ? "true" : "false");
                    obj = valueOf;
                    str2 = "_npa";
                    zzj().zzq().zza("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
                }
            }
            if (obj == null) {
                zzk().zzh.zza("unset");
                str2 = "_npa";
            }
            zzj().zzq().zza("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
        }
        String str4 = str2;
        Object obj2 = obj;
        if (!this.zzu.zzae()) {
            zzj().zzq().zza("User property not set since app measurement is disabled");
        } else if (this.zzu.zzah()) {
            zzq().zza(new zzpy(str4, j, obj2, str));
        }
    }

    public final void zza(String str, String str2, Object obj, boolean z) {
        zza(str, str2, obj, z, zzb().currentTimeMillis());
    }

    public final void zza(String str, String str2, Object obj, boolean z, long j) {
        int i;
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (z) {
            i = zzs().zzb(str2);
        } else {
            zzqd zzs = zzs();
            if (zzs.zzc("user property", str2)) {
                if (!zzs.zza("user property", zzkc.zza, str2)) {
                    i = 15;
                } else if (zzs.zza("user property", 24, str2)) {
                    i = 0;
                }
            }
            i = 6;
        }
        if (i != 0) {
            zzs();
            String zza = zzqd.zza(str2, 24, true);
            r7 = str2 != null ? str2.length() : 0;
            this.zzu.zzv();
            zzqd.zza(this.zzv, i, "_ev", zza, r7);
        } else if (obj == null) {
            zza(str3, str2, j, (Object) null);
        } else {
            int zza2 = zzs().zza(str2, obj);
            if (zza2 == 0) {
                Object zzc = zzs().zzc(str2, obj);
                if (zzc != null) {
                    zza(str3, str2, j, zzc);
                    return;
                }
                return;
            }
            zzs();
            String zza3 = zzqd.zza(str2, 24, true);
            if ((obj instanceof String) || (obj instanceof CharSequence)) {
                r7 = String.valueOf(obj).length();
            }
            this.zzu.zzv();
            zzqd.zza(this.zzv, zza2, "_ev", zza3, r7);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzh
    protected final boolean zzab() {
        return false;
    }

    public final zzan zzac() {
        zzv();
        return zzq().zzac();
    }

    public final zzlw zzad() {
        return this.zzb;
    }

    public final Boolean zzae() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) zzl().zza(atomicReference, 15000L, "boolean test flag value", new zzkr(this, atomicReference));
    }

    public final Double zzaf() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) zzl().zza(atomicReference, 15000L, "double test flag value", new zzlp(this, atomicReference));
    }

    public final Integer zzag() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) zzl().zza(atomicReference, 15000L, "int test flag value", new zzlq(this, atomicReference));
    }

    public final Long zzah() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) zzl().zza(atomicReference, 15000L, "long test flag value", new zzln(this, atomicReference));
    }

    public final String zzai() {
        return (String) this.zzf.get();
    }

    public final String zzaj() {
        zzmh zzac = this.zzu.zzs().zzac();
        if (zzac != null) {
            return zzac.zzb;
        }
        return null;
    }

    public final String zzak() {
        zzmh zzac = this.zzu.zzs().zzac();
        if (zzac != null) {
            return zzac.zza;
        }
        return null;
    }

    public final String zzal() {
        if (this.zzu.zzw() != null) {
            return this.zzu.zzw();
        }
        try {
            return new zzig(zza(), this.zzu.zzz()).zza("google_app_id");
        } catch (IllegalStateException e) {
            this.zzu.zzj().zzg().zza("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    public final String zzam() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) zzl().zza(atomicReference, 15000L, "String test flag value", new zzld(this, atomicReference));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final PriorityQueue zzan() {
        if (this.zzl == null) {
            this.zzl = new PriorityQueue(Comparator.comparing(new Function() { // from class: com.google.android.gms.measurement.internal.zzki
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    Long valueOf;
                    valueOf = Long.valueOf(((zzow) obj).zzb);
                    return valueOf;
                }
            }, new Comparator() { // from class: com.google.android.gms.measurement.internal.zzkh
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int compare;
                    compare = Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                    return compare;
                }
            }));
        }
        return this.zzl;
    }

    public final void zzao() {
        zzv();
        zzw();
        zzmp zzq = zzq();
        zzq.zzv();
        zzq.zzw();
        if (zzq.zzap() && zzq.zzs().zzg() < 242600) {
            return;
        }
        zzq().zzae();
    }

    public final void zzap() {
        zzv();
        zzw();
        if (this.zzu.zzah()) {
            Boolean zze = zze().zze("google_analytics_deferred_deep_link_enabled");
            if (zze != null && zze.booleanValue()) {
                zzj().zzc().zza("Deferred Deep Link feature enabled.");
                zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkp
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzkf.this.zzat();
                    }
                });
            }
            zzq().zzaf();
            this.zzq = false;
            String zzx = zzk().zzx();
            if (TextUtils.isEmpty(zzx)) {
                return;
            }
            zzf().zzae();
            if (zzx.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", zzx);
            zzc("auto", "_ou", bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzaq() {
        zzv();
        zzaz zzazVar = this.zzk;
        if (zzazVar != null) {
            zzazVar.zza();
        }
    }

    public final void zzar() {
        if (!(zza().getApplicationContext() instanceof Application) || this.zzb == null) {
            return;
        }
        ((Application) zza().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.zzb);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzas() {
        if (com.google.android.gms.internal.measurement.zzpf.zza() && zze().zza(zzbl.zzcv)) {
            if (zzl().zzm()) {
                zzj().zzg().zza("Cannot get trigger URIs from analytics worker thread");
            } else if (zzad.zza()) {
                zzj().zzg().zza("Cannot get trigger URIs from main thread");
            } else {
                zzw();
                zzj().zzq().zza("Getting trigger URIs (FE)");
                final AtomicReference atomicReference = new AtomicReference();
                zzl().zza(atomicReference, 10000L, "get trigger URIs", new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkj
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzkf.zza(zzkf.this, atomicReference);
                    }
                });
                final List list = (List) atomicReference.get();
                if (list == null) {
                    zzj().zzg().zza("Timed out waiting for get trigger URIs");
                } else {
                    zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkm
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzkf.zza(zzkf.this, list);
                        }
                    });
                }
            }
        }
    }

    public final void zzat() {
        zzv();
        if (zzk().zzo.zza()) {
            zzj().zzc().zza("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long zza = zzk().zzp.zza();
        zzk().zzp.zza(1 + zza);
        if (zza >= 5) {
            zzj().zzr().zza("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            zzk().zzo.zza(true);
            return;
        }
        if (this.zzr == null) {
            this.zzr = new zzlf(this, this.zzu);
        }
        this.zzr.zza(0L);
    }

    public final void zzau() {
        zzop zzopVar;
        zzop zzopVar2;
        zzv();
        zzj().zzc().zza("Handle tcf update.");
        SharedPreferences zzc = zzk().zzc();
        HashMap hashMap = new HashMap();
        zzgi zzgiVar = zzbl.zzdk;
        if (((Boolean) zzgiVar.zza(null)).booleanValue()) {
            zzopVar = new zzop(new zzos(zzc).zza());
        } else {
            String zzb = zzos.zzb(zzc, "IABTCF_VendorConsents");
            if (!GoogleAnalyticsConstants.EMPTY_LABEL.equals(zzb) && zzb.length() > 754) {
                hashMap.put("GoogleConsent", String.valueOf(zzb.charAt(754)));
            }
            int zza = zzos.zza(zzc, "IABTCF_gdprApplies");
            if (zza != -1) {
                hashMap.put("gdprApplies", String.valueOf(zza));
            }
            int zza2 = zzos.zza(zzc, "IABTCF_EnableAdvertiserConsentMode");
            if (zza2 != -1) {
                hashMap.put("EnableAdvertiserConsentMode", String.valueOf(zza2));
            }
            int zza3 = zzos.zza(zzc, "IABTCF_PolicyVersion");
            if (zza3 != -1) {
                hashMap.put("PolicyVersion", String.valueOf(zza3));
            }
            String zzb2 = zzos.zzb(zzc, "IABTCF_PurposeConsents");
            if (!GoogleAnalyticsConstants.EMPTY_LABEL.equals(zzb2)) {
                hashMap.put("PurposeConsents", zzb2);
            }
            int zza4 = zzos.zza(zzc, "IABTCF_CmpSdkID");
            if (zza4 != -1) {
                hashMap.put("CmpSdkID", String.valueOf(zza4));
            }
            zzopVar = new zzop(hashMap);
        }
        zzj().zzq().zza("Tcf preferences read", zzopVar);
        if (!zze().zza(zzgiVar)) {
            if (zzk().zza(zzopVar)) {
                Bundle zza5 = zzopVar.zza();
                zzj().zzq().zza("Consent generated from Tcf", zza5);
                if (zza5 != Bundle.EMPTY) {
                    zza(zza5, -30, zzb().currentTimeMillis());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", zzopVar.zzc());
                zzc("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        String zzaa = zzk().zzaa();
        HashMap hashMap2 = new HashMap();
        if (TextUtils.isEmpty(zzaa)) {
            zzopVar2 = new zzop(hashMap2);
        } else {
            for (String str : zzaa.split(";")) {
                String[] split = str.split("=");
                if (split.length >= 2 && zzos.zza.contains(split[0])) {
                    hashMap2.put(split[0], split[1]);
                }
            }
            zzopVar2 = new zzop(hashMap2);
        }
        if (zzk().zza(zzopVar)) {
            Bundle zza6 = zzopVar.zza();
            zzj().zzq().zza("Consent generated from Tcf", zza6);
            if (zza6 != Bundle.EMPTY) {
                zza(zza6, -30, zzb().currentTimeMillis());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfm", zzopVar.zza(zzopVar2));
            bundle2.putString("_tcfd2", zzopVar.zzb());
            bundle2.putString("_tcfd", zzopVar.zzc());
            zzc("auto", "_tcf", bundle2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzav() {
        zzow zzowVar;
        MeasurementManagerFutures zzp;
        zzv();
        this.zzm = false;
        if (zzan().isEmpty() || this.zzh || (zzowVar = (zzow) zzan().poll()) == null || (zzp = zzs().zzp()) == null) {
            return;
        }
        this.zzh = true;
        zzj().zzq().zza("Registering trigger URI", zzowVar.zza);
        ListenableFuture registerTriggerAsync = zzp.registerTriggerAsync(Uri.parse(zzowVar.zza));
        if (registerTriggerAsync != null) {
            Futures.addCallback(registerTriggerAsync, new zzkv(this, zzowVar), new zzkw(this));
            return;
        }
        this.zzh = false;
        zzan().add(zzowVar);
    }

    public final void zzaw() {
        zzv();
        zzj().zzc().zza("Register tcfPrefChangeListener.");
        if (this.zzs == null) {
            this.zzt = new zzlc(this, this.zzu);
            this.zzs = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.measurement.internal.zzks
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    zzkf.zza(zzkf.this, sharedPreferences, str);
                }
            };
        }
        zzk().zzc().registerOnSharedPreferenceChangeListener(this.zzs);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzax() {
        return this.zzm;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(long j) {
        zzv();
        zzw();
        zzj().zzc().zza("Resetting analytics data (FE)");
        zzoi zzr = zzr();
        zzr.zzv();
        zzr.zzb.zza();
        zzg().zzaj();
        boolean zzae = this.zzu.zzae();
        zzho zzk = zzk();
        zzk.zzc.zza(j);
        if (!TextUtils.isEmpty(zzk.zzk().zzq.zza())) {
            zzk.zzq.zza(null);
        }
        zzk.zzk.zza(0L);
        zzk.zzl.zza(0L);
        if (!zzk.zze().zzy()) {
            zzk.zzb(!zzae);
        }
        zzk.zzr.zza(null);
        zzk.zzs.zza(0L);
        zzk.zzt.zza(null);
        zzq().zzai();
        zzr().zza.zza();
        this.zzq = !zzae;
    }

    public final void zzb(Bundle bundle) {
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkl
            @Override // java.lang.Runnable
            public final void run() {
                zzkf.zza(zzkf.this, bundle2);
            }
        });
    }

    public final void zzb(final Bundle bundle, final long j) {
        zzl().zzc(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzkn
            @Override // java.lang.Runnable
            public final void run() {
                zzkf.zza(zzkf.this, bundle, j);
            }
        });
    }

    public final void zzb(zzke zzkeVar) {
        zzw();
        Preconditions.checkNotNull(zzkeVar);
        if (this.zzd.remove(zzkeVar)) {
            return;
        }
        zzj().zzr().zza("OnEventListener had not been registered");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(String str) {
        this.zzf.set(str);
    }

    public final void zzb(String str, String str2, Bundle bundle) {
        zza(str, str2, bundle, true, true, zzb().currentTimeMillis());
    }

    public final void zzb(boolean z) {
        if (zza().getApplicationContext() instanceof Application) {
            Application application = (Application) zza().getApplicationContext();
            if (this.zzb == null) {
                this.zzb = new zzlv(this);
            }
            if (z) {
                application.unregisterActivityLifecycleCallbacks(this.zzb);
                application.registerActivityLifecycleCallbacks(this.zzb);
                zzj().zzq().zza("Registered activity lifecycle callback");
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzb zzc() {
        return super.zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzc(long j) {
        zzv();
        if (this.zzk == null) {
            this.zzk = new zzku(this, this.zzu);
        }
        this.zzk.zza(j);
    }

    public final void zzc(Bundle bundle, long j) {
        zza(bundle, -20, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzc(String str, String str2, Bundle bundle) {
        zzv();
        zza(str, str2, zzb().currentTimeMillis(), bundle);
    }

    public final void zzc(boolean z) {
        zzw();
        zzl().zzb(new zzkx(this, z));
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzad zzd() {
        return super.zzd();
    }

    public final void zzd(long j) {
        zzl().zzb(new zzkz(this, j));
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
}
