package com.google.android.gms.tagmanager;

import android.content.Context;
import android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21$$ExternalSyntheticThrowCCEIfNotNull0;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzrg;
import com.google.android.gms.internal.gtm.zzrk;
import com.google.android.gms.internal.gtm.zzrm;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class Container {
    private final Context zza;
    private final String zzb;
    private final DataLayer zzc;
    private zzep zzd;
    private Map zze;
    private Map zzf;
    private volatile long zzg;
    private volatile String zzh;

    /* loaded from: classes.dex */
    public interface FunctionCallMacroCallback {
    }

    /* loaded from: classes.dex */
    public interface FunctionCallTagCallback {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Container(Context context, DataLayer dataLayer, String str, long j, com.google.android.gms.internal.gtm.zzah zzahVar) {
        this.zze = new HashMap();
        this.zzf = new HashMap();
        this.zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
        this.zza = context;
        this.zzc = dataLayer;
        this.zzb = str;
        this.zzg = j;
        com.google.android.gms.internal.gtm.zzz zzc = zzahVar.zzc();
        zzc.getClass();
        try {
            zzg(zzrm.zzb(zzc));
        } catch (zzrk e) {
            Log.e("GoogleTagManager", "Not loading resource: " + zzc.toString() + " because it is invalid: " + e.toString());
        }
        if (zzahVar.zza() != 0) {
            com.google.android.gms.internal.gtm.zzaf[] zzafVarArr = (com.google.android.gms.internal.gtm.zzaf[]) zzahVar.zzi().toArray(new com.google.android.gms.internal.gtm.zzaf[0]);
            zzep zzf = zzf();
            if (zzf == null) {
                Log.e("GoogleTagManager", "evaluateTags called for closed container.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.gtm.zzaf zzafVar : zzafVarArr) {
                arrayList.add(zzafVar);
            }
            zzf.zze(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Container(Context context, DataLayer dataLayer, String str, long j, zzrg zzrgVar) {
        this.zze = new HashMap();
        this.zzf = new HashMap();
        this.zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
        this.zza = context;
        this.zzc = dataLayer;
        this.zzb = str;
        this.zzg = 0L;
        zzg(zzrgVar);
    }

    private final synchronized zzep zzf() {
        return this.zzd;
    }

    private final void zzg(zzrg zzrgVar) {
        this.zzh = zzrgVar.zzb();
        zzh(new zzep((Context) Preconditions.checkNotNull(this.zza), zzrgVar, (DataLayer) Preconditions.checkNotNull(this.zzc), new zzs(this, null), new zzt(this, null), new zzdg()));
        if (getBoolean("_gtm.loadEventEnabled")) {
            this.zzc.pushEvent("gtm.load", DataLayer.mapOf("gtm.id", Preconditions.checkNotNull(this.zzb)));
        }
    }

    private final synchronized void zzh(zzep zzepVar) {
        this.zzd = zzepVar;
    }

    public boolean getBoolean(String str) {
        String str2;
        zzep zzf = zzf();
        if (zzf == null) {
            str2 = "getBoolean called for closed container.";
        } else {
            try {
                return zzfp.zzf(zzfp.zzk((com.google.android.gms.internal.gtm.zzap) zzf.zza(str).zza())).booleanValue();
            } catch (Exception e) {
                str2 = "Calling getBoolean() threw an exception: " + e.getMessage() + " Returning default value.";
            }
        }
        Log.e("GoogleTagManager", str2);
        zzfp.zze().booleanValue();
        return false;
    }

    public String getContainerId() {
        return this.zzb;
    }

    public long getLastRefreshTime() {
        return this.zzg;
    }

    public long getLong(String str) {
        String str2;
        zzep zzf = zzf();
        if (zzf == null) {
            str2 = "getLong called for closed container.";
        } else {
            try {
                return zzfp.zzj(zzfp.zzk((com.google.android.gms.internal.gtm.zzap) zzf.zza(str).zza())).longValue();
            } catch (Exception e) {
                str2 = "Calling getLong() threw an exception: " + e.getMessage() + " Returning default value.";
            }
        }
        Log.e("GoogleTagManager", str2);
        zzfp.zzi().longValue();
        return 0L;
    }

    public String getString(String str) {
        String str2;
        zzep zzf = zzf();
        if (zzf == null) {
            str2 = "getString called for closed container.";
        } else {
            try {
                return zzfp.zzm(zzfp.zzk((com.google.android.gms.internal.gtm.zzap) zzf.zza(str).zza()));
            } catch (Exception e) {
                str2 = "Calling getString() threw an exception: " + e.getMessage() + " Returning default value.";
            }
        }
        Log.e("GoogleTagManager", str2);
        return zzfp.zzl();
    }

    public boolean isDefault() {
        return getLastRefreshTime() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final FunctionCallMacroCallback zza(String str) {
        synchronized (this.zze) {
            MediaBrowserCompat$MediaBrowserImplApi21$$ExternalSyntheticThrowCCEIfNotNull0.m(this.zze.get(str));
        }
        return null;
    }

    public final FunctionCallTagCallback zzb(String str) {
        synchronized (this.zzf) {
            MediaBrowserCompat$MediaBrowserImplApi21$$ExternalSyntheticThrowCCEIfNotNull0.m(this.zzf.get(str));
        }
        return null;
    }

    public final void zzd(String str) {
        zzep zzf = zzf();
        if (zzf == null) {
            Log.e("GoogleTagManager", "evaluateTags called for closed container.");
        } else {
            zzf.zzc(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zze() {
        this.zzd = null;
    }
}
