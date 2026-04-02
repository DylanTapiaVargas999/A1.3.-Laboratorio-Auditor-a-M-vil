package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzfz;
import com.google.android.gms.internal.measurement.zzgo;
import com.google.android.gms.measurement.internal.zzju;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;
/* loaded from: classes.dex */
public final class zzhz extends zzpf implements zzam {
    final LruCache zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;
    private final Map zze;
    private final Map zzf;
    private final Map zzh;
    private final com.google.android.gms.internal.measurement.zzv zzi;
    private final Map zzj;
    private final Map zzk;
    private final Map zzl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhz(zzpk zzpkVar) {
        super(zzpkVar);
        this.zzb = new ArrayMap();
        this.zzc = new ArrayMap();
        this.zzd = new ArrayMap();
        this.zze = new ArrayMap();
        this.zzf = new ArrayMap();
        this.zzj = new ArrayMap();
        this.zzk = new ArrayMap();
        this.zzl = new ArrayMap();
        this.zzh = new ArrayMap();
        this.zza = new zzic(this, 20);
        this.zzi = new zzif(this);
    }

    public static /* synthetic */ com.google.android.gms.internal.measurement.zzal zza(zzhz zzhzVar) {
        return new com.google.android.gms.internal.measurement.zzr(zzhzVar.zzi);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ com.google.android.gms.internal.measurement.zzb zza(zzhz zzhzVar, String str) {
        zzhzVar.zzam();
        Preconditions.checkNotEmpty(str);
        if (zzhzVar.zzk(str)) {
            if (!zzhzVar.zzf.containsKey(str) || zzhzVar.zzf.get(str) == null) {
                zzhzVar.zzu(str);
            } else {
                zzhzVar.zza(str, (zzfz.zzd) zzhzVar.zzf.get(str));
            }
            return (com.google.android.gms.internal.measurement.zzb) zzhzVar.zza.snapshot().get(str);
        }
        return null;
    }

    private final zzfz.zzd zza(String str, byte[] bArr) {
        if (bArr == null) {
            return zzfz.zzd.zzg();
        }
        try {
            zzfz.zzd zzdVar = (zzfz.zzd) ((com.google.android.gms.internal.measurement.zzki) ((zzfz.zzd.zza) zzpz.zza(zzfz.zzd.zze(), bArr)).zzaj());
            zzj().zzq().zza("Parsed config. version, gmp_app_id", zzdVar.zzr() ? Long.valueOf(zzdVar.zzc()) : null, zzdVar.zzp() ? zzdVar.zzi() : null);
            return zzdVar;
        } catch (com.google.android.gms.internal.measurement.zzkq e) {
            e = e;
            zzj().zzr().zza("Unable to merge remote config. appId", zzhc.zza(str), e);
            return zzfz.zzd.zzg();
        } catch (RuntimeException e2) {
            e = e2;
            zzj().zzr().zza("Unable to merge remote config. appId", zzhc.zza(str), e);
            return zzfz.zzd.zzg();
        }
    }

    private static zzju.zza zza(zzfz.zza.zze zzeVar) {
        int i = zzih.zzb[zzeVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return zzju.zza.AD_PERSONALIZATION;
                }
                return zzju.zza.AD_USER_DATA;
            }
            return zzju.zza.ANALYTICS_STORAGE;
        }
        return zzju.zza.AD_STORAGE;
    }

    private static Map zza(zzfz.zzd zzdVar) {
        ArrayMap arrayMap = new ArrayMap();
        if (zzdVar != null) {
            for (zzfz.zzh zzhVar : zzdVar.zzn()) {
                arrayMap.put(zzhVar.zzb(), zzhVar.zzc());
            }
        }
        return arrayMap;
    }

    private final void zza(String str, zzfz.zzd.zza zzaVar) {
        HashSet hashSet = new HashSet();
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        if (zzaVar != null) {
            for (zzfz.zzb zzbVar : zzaVar.zzf()) {
                hashSet.add(zzbVar.zzb());
            }
            for (int i = 0; i < zzaVar.zza(); i++) {
                zzfz.zzc.zza zzch = zzaVar.zza(i).zzch();
                if (zzch.zzb().isEmpty()) {
                    zzj().zzr().zza("EventConfig contained null event name");
                } else {
                    String zzb = zzch.zzb();
                    String zzb2 = zzka.zzb(zzch.zzb());
                    if (!TextUtils.isEmpty(zzb2)) {
                        zzch = zzch.zza(zzb2);
                        zzaVar.zza(i, zzch);
                    }
                    if (zzch.zze() && zzch.zzc()) {
                        arrayMap.put(zzb, Boolean.TRUE);
                    }
                    if (zzch.zzf() && zzch.zzd()) {
                        arrayMap2.put(zzch.zzb(), Boolean.TRUE);
                    }
                    if (zzch.zzg()) {
                        if (zzch.zza() < 2 || zzch.zza() > 65535) {
                            zzj().zzr().zza("Invalid sampling rate. Event name, sample rate", zzch.zzb(), Integer.valueOf(zzch.zza()));
                        } else {
                            arrayMap3.put(zzch.zzb(), Integer.valueOf(zzch.zza()));
                        }
                    }
                }
            }
        }
        this.zzc.put(str, hashSet);
        this.zzd.put(str, arrayMap);
        this.zze.put(str, arrayMap2);
        this.zzh.put(str, arrayMap3);
    }

    private final void zza(final String str, zzfz.zzd zzdVar) {
        if (zzdVar.zza() == 0) {
            this.zza.remove(str);
            return;
        }
        zzj().zzq().zza("EES programs found", Integer.valueOf(zzdVar.zza()));
        zzgo.zzc zzcVar = zzdVar.zzm().get(0);
        try {
            com.google.android.gms.internal.measurement.zzb zzbVar = new com.google.android.gms.internal.measurement.zzb();
            zzbVar.zza("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.zzhy
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new com.google.android.gms.internal.measurement.zzm("internal.remoteConfig", new zzie(zzhz.this, str));
                }
            });
            zzbVar.zza("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzib
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final zzhz zzhzVar = zzhz.this;
                    final String str2 = str;
                    return new com.google.android.gms.internal.measurement.zzx("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzid
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            zzhz zzhzVar2 = zzhz.this;
                            String str3 = str2;
                            zzg zzd = zzhzVar2.zzh().zzd(str3);
                            HashMap hashMap = new HashMap();
                            hashMap.put("platform", "android");
                            hashMap.put("package_name", str3);
                            hashMap.put("gmp_version", 118003L);
                            if (zzd != null) {
                                String zzaf = zzd.zzaf();
                                if (zzaf != null) {
                                    hashMap.put("app_version", zzaf);
                                }
                                hashMap.put("app_version_int", Long.valueOf(zzd.zze()));
                                hashMap.put("dynamite_version", Long.valueOf(zzd.zzo()));
                            }
                            return hashMap;
                        }
                    });
                }
            });
            zzbVar.zza("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.zzia
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return zzhz.zza(zzhz.this);
                }
            });
            zzbVar.zza(zzcVar);
            this.zza.put(str, zzbVar);
            zzj().zzq().zza("EES program loaded for appId, activities", str, Integer.valueOf(zzcVar.zza().zza()));
            for (zzgo.zzb zzbVar2 : zzcVar.zza().zzd()) {
                zzj().zzq().zza("EES program activity", zzbVar2.zzb());
            }
        } catch (com.google.android.gms.internal.measurement.zzc unused) {
            zzj().zzg().zza("Failed to load EES program. appId", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ com.google.android.gms.internal.measurement.zzb zzb(zzhz zzhzVar, String str) {
        zzhzVar.zzam();
        Preconditions.checkNotEmpty(str);
        zzar zze = zzhzVar.zzh().zze(str);
        if (zze == null) {
            return null;
        }
        zzhzVar.zzj().zzq().zza("Populate EES config from database on cache miss. appId", str);
        zzhzVar.zza(str, zzhzVar.zza(str, zze.zza));
        return (com.google.android.gms.internal.measurement.zzb) zzhzVar.zza.snapshot().get(str);
    }

    private final void zzu(String str) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        if (this.zzf.get(str) == null) {
            zzar zze = zzh().zze(str);
            if (zze != null) {
                zzfz.zzd.zza zzch = zza(str, zze.zza).zzch();
                zza(str, zzch);
                this.zzb.put(str, zza((zzfz.zzd) ((com.google.android.gms.internal.measurement.zzki) zzch.zzaj())));
                this.zzf.put(str, (zzfz.zzd) ((com.google.android.gms.internal.measurement.zzki) zzch.zzaj()));
                zza(str, (zzfz.zzd) ((com.google.android.gms.internal.measurement.zzki) zzch.zzaj()));
                this.zzj.put(str, zzch.zzd());
                this.zzk.put(str, zze.zzb);
                this.zzl.put(str, zze.zzc);
                return;
            }
            this.zzb.put(str, null);
            this.zzd.put(str, null);
            this.zzc.put(str, null);
            this.zze.put(str, null);
            this.zzf.put(str, null);
            this.zzj.put(str, null);
            this.zzk.put(str, null);
            this.zzl.put(str, null);
            this.zzh.put(str, null);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzpz h_() {
        return super.h_();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long zza(String str) {
        String zza = zza(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(zza)) {
            return 0L;
        }
        try {
            return Long.parseLong(zza);
        } catch (NumberFormatException e) {
            zzj().zzr().zza("Unable to parse timezone offset. appId", zzhc.zza(str), e);
            return 0L;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzjx zza(String str, zzju.zza zzaVar) {
        zzv();
        zzu(str);
        zzfz.zza zzb = zzb(str);
        if (zzb == null) {
            return zzjx.UNINITIALIZED;
        }
        for (zzfz.zza.C0002zza c0002zza : zzb.zzf()) {
            if (zza(c0002zza.zzc()) == zzaVar) {
                int i = zzih.zzc[c0002zza.zzb().ordinal()];
                return i != 1 ? i != 2 ? zzjx.UNINITIALIZED : zzjx.GRANTED : zzjx.DENIED;
            }
        }
        return zzjx.UNINITIALIZED;
    }

    @Override // com.google.android.gms.measurement.internal.zzam
    public final String zza(String str, String str2) {
        zzv();
        zzu(str);
        Map map = (Map) this.zzb.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zza(String str, byte[] bArr, String str2, String str3) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        zzfz.zzd.zza zzch = zza(str, bArr).zzch();
        if (zzch == null) {
            return false;
        }
        zza(str, zzch);
        zza(str, (zzfz.zzd) ((com.google.android.gms.internal.measurement.zzki) zzch.zzaj()));
        this.zzf.put(str, (zzfz.zzd) ((com.google.android.gms.internal.measurement.zzki) zzch.zzaj()));
        this.zzj.put(str, zzch.zzd());
        this.zzk.put(str, str2);
        this.zzl.put(str, str3);
        this.zzb.put(str, zza((zzfz.zzd) ((com.google.android.gms.internal.measurement.zzki) zzch.zzaj())));
        zzh().zza(str, new ArrayList(zzch.zze()));
        try {
            zzch.zzb();
            bArr = ((zzfz.zzd) ((com.google.android.gms.internal.measurement.zzki) zzch.zzaj())).zzce();
        } catch (RuntimeException e) {
            zzj().zzr().zza("Unable to serialize reduced-size config. Storing full config instead. appId", zzhc.zza(str), e);
        }
        zzap zzh = zzh();
        Preconditions.checkNotEmpty(str);
        zzh.zzv();
        zzh.zzam();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (zzh.f_().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                zzh.zzj().zzg().zza("Failed to update remote config (got 0). appId", zzhc.zza(str));
            }
        } catch (SQLiteException e2) {
            zzh.zzj().zzg().zza("Error storing remote config. appId", zzhc.zza(str), e2);
        }
        if (zze().zza(zzbl.zzdn)) {
            zzch.zzc();
        }
        this.zzf.put(str, (zzfz.zzd) ((com.google.android.gms.internal.measurement.zzki) zzch.zzaj()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzb(String str, String str2) {
        Integer num;
        zzv();
        zzu(str);
        Map map = (Map) this.zzh.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzfz.zza zzb(String str) {
        zzv();
        zzu(str);
        zzfz.zzd zzc = zzc(str);
        if (zzc == null || !zzc.zzo()) {
            return null;
        }
        return zzc.zzd();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzju.zza zzb(String str, zzju.zza zzaVar) {
        zzv();
        zzu(str);
        zzfz.zza zzb = zzb(str);
        if (zzb == null) {
            return null;
        }
        for (zzfz.zza.zzc zzcVar : zzb.zze()) {
            if (zzaVar == zza(zzcVar.zzc())) {
                return zza(zzcVar.zzb());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final zzfz.zzd zzc(String str) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        zzu(str);
        return (zzfz.zzd) this.zzf.get(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzpf
    protected final boolean zzc() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzc(String str, zzju.zza zzaVar) {
        zzv();
        zzu(str);
        zzfz.zza zzb = zzb(str);
        if (zzb == null) {
            return false;
        }
        Iterator<zzfz.zza.C0002zza> it = zzb.zzd().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zzfz.zza.C0002zza next = it.next();
            if (zzaVar == zza(next.zzc())) {
                if (next.zzb() == zzfz.zza.zzd.GRANTED) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzc(String str, String str2) {
        Boolean bool;
        zzv();
        zzu(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.zze.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzad zzd() {
        return super.zzd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String zzd(String str) {
        zzv();
        return (String) this.zzl.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzd(String str, String str2) {
        Boolean bool;
        zzv();
        zzu(str);
        if (zzl(str) && zzqd.zzf(str2)) {
            return true;
        }
        if (zzn(str) && zzqd.zzg(str2)) {
            return true;
        }
        Map map = (Map) this.zzd.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzak zze() {
        return super.zze();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String zze(String str) {
        zzv();
        return (String) this.zzk.get(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzbd zzf() {
        return super.zzf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzf(String str) {
        zzv();
        zzu(str);
        return (String) this.zzj.get(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzv zzg() {
        return super.zzg();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Set zzg(String str) {
        zzv();
        zzu(str);
        return (Set) this.zzc.get(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzap zzh() {
        return super.zzh();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SortedSet zzh(String str) {
        zzv();
        zzu(str);
        TreeSet treeSet = new TreeSet();
        zzfz.zza zzb = zzb(str);
        if (zzb == null) {
            return treeSet;
        }
        for (zzfz.zza.zzf zzfVar : zzb.zzc()) {
            treeSet.add(zzfVar.zzb());
        }
        return treeSet;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzgv zzi() {
        return super.zzi();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzi(String str) {
        zzv();
        this.zzk.put(str, null);
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzhc zzj() {
        return super.zzj();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzj(String str) {
        zzv();
        this.zzf.remove(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzho zzk() {
        return super.zzk();
    }

    public final boolean zzk(String str) {
        zzfz.zzd zzdVar;
        return (TextUtils.isEmpty(str) || (zzdVar = (zzfz.zzd) this.zzf.get(str)) == null || zzdVar.zza() == 0) ? false : true;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ zzij zzl() {
        return super.zzl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzl(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_internal"));
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzhz zzm() {
        return super.zzm();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzm(String str) {
        zzv();
        zzu(str);
        zzfz.zza zzb = zzb(str);
        return zzb == null || !zzb.zzh() || zzb.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzma zzn() {
        return super.zzn();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzn(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_public"));
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzoa zzo() {
        return super.zzo();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzo(String str) {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && ((Set) this.zzc.get(str)).contains("app_instance_id");
    }

    @Override // com.google.android.gms.measurement.internal.zzpa
    public final /* bridge */ /* synthetic */ zzpi zzp() {
        return super.zzp();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzp(String str) {
        zzv();
        zzu(str);
        if (this.zzc.get(str) != null) {
            return ((Set) this.zzc.get(str)).contains("device_model") || ((Set) this.zzc.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzq(String str) {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && ((Set) this.zzc.get(str)).contains("enhanced_user_id");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzr(String str) {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && ((Set) this.zzc.get(str)).contains("google_signals");
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ zzqd zzs() {
        return super.zzs();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzs(String str) {
        zzv();
        zzu(str);
        if (this.zzc.get(str) != null) {
            return ((Set) this.zzc.get(str)).contains("os_version") || ((Set) this.zzc.get(str)).contains("device_info");
        }
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzt(String str) {
        zzv();
        zzu(str);
        return this.zzc.get(str) != null && ((Set) this.zzc.get(str)).contains("user_id");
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
