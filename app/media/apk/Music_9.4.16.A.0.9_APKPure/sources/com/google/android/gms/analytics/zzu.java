package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzau;
import com.google.android.gms.internal.gtm.zzbh;
import com.google.android.gms.internal.gtm.zzbp;
import com.google.android.gms.internal.gtm.zzbs;
import com.google.android.gms.internal.gtm.zzbw;
import com.google.android.gms.internal.gtm.zzce;
import com.google.android.gms.internal.gtm.zzcw;
import com.google.android.gms.internal.gtm.zzek;
import com.google.android.gms.internal.gtm.zzem;
import com.google.android.gms.internal.gtm.zzeo;
import com.google.android.gms.internal.gtm.zzff;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzu implements Runnable {
    final /* synthetic */ Map zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ boolean zzf;
    final /* synthetic */ String zzg;
    final /* synthetic */ Tracker zzh;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzu(Tracker tracker, Map map, boolean z, String str, long j, boolean z2, boolean z3, String str2) {
        this.zza = map;
        this.zzb = z;
        this.zzc = str;
        this.zzd = j;
        this.zze = z2;
        this.zzf = z3;
        this.zzg = str2;
        this.zzh = tracker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzv zzvVar;
        double d;
        zzbh zzr;
        zzce zzu;
        zzcw zzx;
        zzcw zzx2;
        zzbp zzs;
        zzbp zzs2;
        zzeo zzz;
        zzem zzemVar;
        zzeo zzz2;
        zzvVar = this.zzh.zze;
        if (zzvVar.zzf()) {
            this.zza.put("sc", "start");
        }
        Map map = this.zza;
        GoogleAnalytics zzp = this.zzh.zzp();
        Preconditions.checkNotMainThread("getClientId can not be called from the main thread");
        String zzb = zzp.zzb().zzi().zzb();
        if (zzb != null && TextUtils.isEmpty((CharSequence) map.get("cid"))) {
            map.put("cid", zzb);
        }
        String str = (String) this.zza.get("sf");
        if (str != null) {
            try {
                d = Double.parseDouble(str);
            } catch (NumberFormatException unused) {
                d = 100.0d;
            }
            if (zzff.zzj(d, (String) this.zza.get("cid"))) {
                this.zzh.zzF("Sampling enabled. Hit sampled out. sample rate", Double.valueOf(d));
                return;
            }
        }
        Tracker tracker = this.zzh;
        boolean z = this.zzb;
        zzr = tracker.zzr();
        if (z) {
            Map map2 = this.zza;
            boolean zzb2 = zzr.zzb();
            if (!map2.containsKey("ate")) {
                map2.put("ate", true != zzb2 ? "0" : "1");
            }
            zzff.zzg(this.zza, "adid", zzr.zza());
        } else {
            this.zza.remove("ate");
            this.zza.remove("adid");
        }
        zzu = this.zzh.zzu();
        zzau zza = zzu.zza();
        zzff.zzg(this.zza, "an", zza.zzf());
        zzff.zzg(this.zza, "av", zza.zzg());
        zzff.zzg(this.zza, "aid", zza.zzd());
        zzff.zzg(this.zza, "aiid", zza.zze());
        this.zza.put("v", "1");
        this.zza.put("_v", zzbs.zzb);
        Map map3 = this.zza;
        zzx = this.zzh.zzx();
        zzff.zzg(map3, "ul", zzx.zza().zzd());
        Map map4 = this.zza;
        zzx2 = this.zzh.zzx();
        zzff.zzg(map4, "sr", zzx2.zzb());
        if (!this.zzc.equals("transaction") && !this.zzc.equals("item")) {
            zzemVar = this.zzh.zzd;
            if (!zzemVar.zza()) {
                Tracker tracker2 = this.zzh;
                Map map5 = this.zza;
                zzz2 = tracker2.zzz();
                zzz2.zzc(map5, "Too many hits sent too quickly, rate limiting invoked");
                return;
            }
        }
        long zza2 = zzff.zza((String) this.zza.get("ht"));
        if (zza2 == 0) {
            zza2 = this.zzd;
        }
        long j = zza2;
        if (this.zze) {
            zzek zzekVar = new zzek(this.zzh, this.zza, j, this.zzf);
            zzz = this.zzh.zzz();
            zzz.zzM("Dry run enabled. Would have sent hit", zzekVar);
            return;
        }
        String str2 = (String) this.zza.get("cid");
        HashMap hashMap = new HashMap();
        zzff.zzh(hashMap, "uid", this.zza);
        zzff.zzh(hashMap, "an", this.zza);
        zzff.zzh(hashMap, "aid", this.zza);
        zzff.zzh(hashMap, "av", this.zza);
        zzff.zzh(hashMap, "aiid", this.zza);
        Preconditions.checkNotNull(str2);
        zzbw zzbwVar = new zzbw(0L, str2, this.zzg, !TextUtils.isEmpty((CharSequence) this.zza.get("adid")), 0L, hashMap);
        zzs = this.zzh.zzs();
        this.zza.put("_s", String.valueOf(zzs.zza(zzbwVar)));
        zzek zzekVar2 = new zzek(this.zzh, this.zza, j, this.zzf);
        zzs2 = this.zzh.zzs();
        zzs2.zzh(zzekVar2);
    }
}
