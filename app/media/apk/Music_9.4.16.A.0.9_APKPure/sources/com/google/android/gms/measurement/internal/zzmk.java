package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public final class zzmk extends zzh {
    protected zzmh zza;
    private volatile zzmh zzb;
    private volatile zzmh zzc;
    private final Map zzd;
    private com.google.android.gms.internal.measurement.zzeb zze;
    private volatile boolean zzf;
    private volatile zzmh zzg;
    private zzmh zzh;
    private boolean zzi;
    private final Object zzj;

    public zzmk(zzim zzimVar) {
        super(zzimVar);
        this.zzj = new Object();
        this.zzd = new ConcurrentHashMap();
    }

    private final String zza(String str, String str2) {
        if (str == null) {
            return str2;
        }
        String[] split = str.split("\\.");
        String str3 = split.length > 0 ? split[split.length - 1] : GoogleAnalyticsConstants.EMPTY_LABEL;
        return str3.length() > zze().zza((String) null, false) ? str3.substring(0, zze().zza((String) null, false)) : str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v6, types: [long, android.os.BaseBundle] */
    public final void zza(zzmh zzmhVar, zzmh zzmhVar2, long j, boolean z, Bundle bundle) {
        long j2;
        zzv();
        boolean z2 = false;
        boolean z3 = (zzmhVar2 != null && zzmhVar2.zzc == zzmhVar.zzc && Objects.equals(zzmhVar2.zzb, zzmhVar.zzb) && Objects.equals(zzmhVar2.zza, zzmhVar.zza)) ? false : true;
        if (z && this.zza != null) {
            z2 = true;
        }
        if (z3) {
            zzqd.zza(zzmhVar, bundle != null ? new Bundle(bundle) : new Bundle(), true);
            if (zzmhVar2 != null) {
                String str = zzmhVar2.zza;
                if (str != null) {
                    "_pn".putString("_pn", str);
                }
                String str2 = zzmhVar2.zzb;
                if (str2 != null) {
                    "_pc".putString("_pc", str2);
                }
                ?? r8 = zzmhVar2.zzc;
                r8.putLong("_pi", r8);
            }
            ?? r82 = 0;
            if (z2) {
                long zza = zzr().zzb.zza(j);
                if (zza > 0) {
                    zzs().zza((Bundle) null, zza);
                }
            }
            if (!zze().zzx()) {
                r82.putLong("_mst", 1L);
            }
            String str3 = zzmhVar.zze ? "app" : "auto";
            long currentTimeMillis = zzb().currentTimeMillis();
            if (zzmhVar.zze) {
                currentTimeMillis = zzmhVar.zzf;
                if (currentTimeMillis != 0) {
                    j2 = currentTimeMillis;
                    zzm().zza(str3, "_vs", j2, (Bundle) null);
                }
            }
            j2 = currentTimeMillis;
            zzm().zza(str3, "_vs", j2, (Bundle) null);
        }
        if (z2) {
            zza(this.zza, true, j);
        }
        this.zza = zzmhVar;
        if (zzmhVar.zze) {
            this.zzh = zzmhVar;
        }
        zzq().zza(zzmhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzmh zzmhVar, boolean z, long j) {
        zzc().zza(zzb().elapsedRealtime());
        if (!zzr().zza(zzmhVar != null && zzmhVar.zzd, z, j) || zzmhVar == null) {
            return;
        }
        zzmhVar.zzd = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zza(zzmk zzmkVar, Bundle bundle, zzmh zzmhVar, zzmh zzmhVar2, long j) {
        if (bundle != null) {
            bundle.remove("screen_name");
            bundle.remove("screen_class");
        }
        zzmkVar.zza(zzmhVar, zzmhVar2, j, true, zzmkVar.zzs().zza((String) null, "screen_view", bundle, (List) null, false));
    }

    private final void zza(String str, zzmh zzmhVar, boolean z) {
        zzmh zzmhVar2;
        zzmh zzmhVar3 = this.zzb == null ? this.zzc : this.zzb;
        if (zzmhVar.zzb == null) {
            zzmhVar2 = new zzmh(zzmhVar.zza, str != null ? zza(str, "Activity") : null, zzmhVar.zzc, zzmhVar.zze, zzmhVar.zzf);
        } else {
            zzmhVar2 = zzmhVar;
        }
        this.zzc = this.zzb;
        this.zzb = zzmhVar2;
        zzl().zzb(new zzmm(this, zzmhVar2, zzmhVar3, zzb().elapsedRealtime(), z));
    }

    private final zzmh zzd(com.google.android.gms.internal.measurement.zzeb zzebVar) {
        Preconditions.checkNotNull(zzebVar);
        zzmh zzmhVar = (zzmh) this.zzd.get(Integer.valueOf(zzebVar.zza));
        if (zzmhVar == null) {
            zzmh zzmhVar2 = new zzmh(null, zza(zzebVar.zzb, "Activity"), zzs().zzo());
            this.zzd.put(Integer.valueOf(zzebVar.zza), zzmhVar2);
            zzmhVar = zzmhVar2;
        }
        return this.zzg != null ? this.zzg : zzmhVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public final zzmh zza(boolean z) {
        zzw();
        zzv();
        if (z) {
            zzmh zzmhVar = this.zza;
            return zzmhVar != null ? zzmhVar : this.zzh;
        }
        return this.zza;
    }

    public final void zza(Bundle bundle, long j) {
        String str;
        synchronized (this.zzj) {
            try {
                if (!this.zzi) {
                    zzj().zzw().zza("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String str2 = null;
                if (bundle != null) {
                    String string = bundle.getString("screen_name");
                    if (string != null && (string.length() <= 0 || string.length() > zze().zza((String) null, false))) {
                        zzj().zzw().zza("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                        return;
                    }
                    String string2 = bundle.getString("screen_class");
                    if (string2 != null && (string2.length() <= 0 || string2.length() > zze().zza((String) null, false))) {
                        zzj().zzw().zza("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                        return;
                    } else {
                        str = string;
                        str2 = string2;
                    }
                } else {
                    str = null;
                }
                if (str2 == null) {
                    com.google.android.gms.internal.measurement.zzeb zzebVar = this.zze;
                    str2 = zzebVar != null ? zza(zzebVar.zzb, "Activity") : "Activity";
                }
                String str3 = str2;
                zzmh zzmhVar = this.zzb;
                if (this.zzf && zzmhVar != null) {
                    this.zzf = false;
                    boolean equals = Objects.equals(zzmhVar.zzb, str3);
                    boolean equals2 = Objects.equals(zzmhVar.zza, str);
                    if (equals && equals2) {
                        zzj().zzw().zza("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                zzj().zzq().zza("Logging screen view with name, class", str == null ? "null" : str, str3 == null ? "null" : str3);
                zzmh zzmhVar2 = this.zzb == null ? this.zzc : this.zzb;
                zzmh zzmhVar3 = new zzmh(str, str3, zzs().zzo(), true, j);
                this.zzb = zzmhVar3;
                this.zzc = zzmhVar2;
                this.zzg = zzmhVar3;
                zzl().zzb(new zzmj(this, bundle, zzmhVar3, zzmhVar2, zzb().elapsedRealtime()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zza(com.google.android.gms.internal.measurement.zzeb zzebVar) {
        synchronized (this.zzj) {
            try {
                if (Objects.equals(this.zze, zzebVar)) {
                    this.zze = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zze().zzx()) {
            this.zzd.remove(Integer.valueOf(zzebVar.zza));
        }
    }

    public final void zza(com.google.android.gms.internal.measurement.zzeb zzebVar, Bundle bundle) {
        Bundle bundle2;
        if (!zze().zzx() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.zzd.put(Integer.valueOf(zzebVar.zza), new zzmh(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void zza(com.google.android.gms.internal.measurement.zzeb zzebVar, String str, String str2) {
        if (!zze().zzx()) {
            zzj().zzw().zza("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        zzmh zzmhVar = this.zzb;
        if (zzmhVar == null) {
            zzj().zzw().zza("setCurrentScreen cannot be called while no activity active");
        } else if (this.zzd.get(Integer.valueOf(zzebVar.zza)) == null) {
            zzj().zzw().zza("setCurrentScreen must be called with an activity in the activity lifecycle");
        } else {
            if (str2 == null) {
                str2 = zza(zzebVar.zzb, "Activity");
            }
            boolean equals = Objects.equals(zzmhVar.zzb, str2);
            boolean equals2 = Objects.equals(zzmhVar.zza, str);
            if (equals && equals2) {
                zzj().zzw().zza("setCurrentScreen cannot be called with the same class and name");
            } else if (str != null && (str.length() <= 0 || str.length() > zze().zza((String) null, false))) {
                zzj().zzw().zza("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            } else if (str2 != null && (str2.length() <= 0 || str2.length() > zze().zza((String) null, false))) {
                zzj().zzw().zza("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            } else {
                zzj().zzq().zza("Setting current screen to name, class", str == null ? "null" : str, str2);
                zzmh zzmhVar2 = new zzmh(str, str2, zzs().zzo());
                this.zzd.put(Integer.valueOf(zzebVar.zza), zzmhVar2);
                zza(zzebVar.zzb, zzmhVar2, true);
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzh
    protected final boolean zzab() {
        return false;
    }

    public final zzmh zzac() {
        return this.zzb;
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    public final void zzb(com.google.android.gms.internal.measurement.zzeb zzebVar) {
        synchronized (this.zzj) {
            this.zzi = false;
            this.zzf = true;
        }
        long elapsedRealtime = zzb().elapsedRealtime();
        if (!zze().zzx()) {
            this.zzb = null;
            zzl().zzb(new zzmo(this, elapsedRealtime));
            return;
        }
        zzmh zzd = zzd(zzebVar);
        this.zzc = this.zzb;
        this.zzb = null;
        zzl().zzb(new zzmn(this, zzd, elapsedRealtime));
    }

    public final void zzb(com.google.android.gms.internal.measurement.zzeb zzebVar, Bundle bundle) {
        zzmh zzmhVar;
        if (!zze().zzx() || bundle == null || (zzmhVar = (zzmh) this.zzd.get(Integer.valueOf(zzebVar.zza))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", zzmhVar.zzc);
        bundle2.putString("name", zzmhVar.zza);
        bundle2.putString("referrer_name", zzmhVar.zzb);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzb zzc() {
        return super.zzc();
    }

    public final void zzc(com.google.android.gms.internal.measurement.zzeb zzebVar) {
        synchronized (this.zzj) {
            this.zzi = true;
            if (!Objects.equals(zzebVar, this.zze)) {
                synchronized (this.zzj) {
                    this.zze = zzebVar;
                    this.zzf = false;
                }
                if (zze().zzx()) {
                    this.zzg = null;
                    zzl().zzb(new zzmq(this));
                }
            }
        }
        if (!zze().zzx()) {
            this.zzb = this.zzg;
            zzl().zzb(new zzml(this));
            return;
        }
        zza(zzebVar.zzb, zzd(zzebVar), false);
        zzb zzc = zzc();
        zzc.zzl().zzb(new zzc(zzc, zzc.zzb().elapsedRealtime()));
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
