package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.UidVerifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* loaded from: classes.dex */
public final class zzir extends zzgj {
    private final zzpk zza;
    private Boolean zzb;
    private String zzc;

    public zzir(zzpk zzpkVar) {
        this(zzpkVar, null);
    }

    private zzir(zzpk zzpkVar, String str) {
        Preconditions.checkNotNull(zzpkVar);
        this.zza = zzpkVar;
        this.zzc = null;
    }

    public static /* synthetic */ void zza(zzir zzirVar, Bundle bundle, String str, zzq zzqVar) {
        boolean zza = zzirVar.zza.zze().zza(zzbl.zzdc);
        boolean zza2 = zzirVar.zza.zze().zza(zzbl.zzde);
        if (bundle.isEmpty() && zza) {
            zzap zzf = zzirVar.zza.zzf();
            zzf.zzv();
            zzf.zzam();
            try {
                zzf.f_().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e) {
                zzf.zzj().zzg().zza("Error clearing default event params", e);
                return;
            }
        }
        zzirVar.zza.zzf().zza(str, bundle);
        if (zzirVar.zza.zzf().zza(str, zzqVar.zzae)) {
            zzap zzf2 = zzirVar.zza.zzf();
            if (zza2) {
                zzf2.zza(str, Long.valueOf(zzqVar.zzae), (String) null, bundle);
            } else {
                zzf2.zza(str, (Long) null, (String) null, bundle);
            }
        }
    }

    public static /* synthetic */ void zza(zzir zzirVar, zzq zzqVar) {
        zzirVar.zza.zzs();
        zzirVar.zza.zzg(zzqVar);
    }

    public static /* synthetic */ void zza(zzir zzirVar, zzq zzqVar, Bundle bundle, zzgl zzglVar, String str) {
        zzirVar.zza.zzs();
        try {
            zzglVar.zza(zzirVar.zza.zza(zzqVar, bundle));
        } catch (RemoteException e) {
            zzirVar.zza.zzj().zzg().zza("Failed to return trigger URIs for app", str, e);
        }
    }

    public static /* synthetic */ void zza(zzir zzirVar, zzq zzqVar, zzag zzagVar) {
        zzirVar.zza.zzs();
        zzirVar.zza.zza((String) Preconditions.checkNotNull(zzqVar.zza), zzagVar);
    }

    public static /* synthetic */ void zza(zzir zzirVar, String str, zzpb zzpbVar, zzgq zzgqVar) {
        zzirVar.zza.zzs();
        zzpd zza = zzirVar.zza.zza(str, zzpbVar);
        try {
            zzgqVar.zza(zza);
            zzirVar.zza.zzj().zzq().zza("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(zza.zza.size()));
        } catch (RemoteException e) {
            zzirVar.zza.zzj().zzg().zza("[sgtm] Failed to return upload batches for app", str, e);
        }
    }

    private final void zza(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        if (this.zza.zzl().zzm()) {
            runnable.run();
        } else {
            this.zza.zzl().zzc(runnable);
        }
    }

    private final void zza(String str, boolean z) {
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            this.zza.zzj().zzg().zza("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.zzb == null) {
                    if (!"com.google.android.gms".equals(this.zzc) && !UidVerifier.isGooglePlayServicesUid(this.zza.zza(), Binder.getCallingUid()) && !GoogleSignatureVerifier.getInstance(this.zza.zza()).isUidGoogleSigned(Binder.getCallingUid())) {
                        z2 = false;
                        this.zzb = Boolean.valueOf(z2);
                    }
                    z2 = true;
                    this.zzb = Boolean.valueOf(z2);
                }
                if (this.zzb.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                this.zza.zzj().zzg().zza("Measurement Service called with invalid calling package. appId", zzhc.zza(str));
                throw e;
            }
        }
        if (this.zzc == null && GooglePlayServicesUtilLight.uidHasPackageName(this.zza.zza(), Binder.getCallingUid(), str)) {
            this.zzc = str;
        }
        if (str.equals(this.zzc)) {
            return;
        }
        throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
    }

    public static /* synthetic */ void zzb(zzir zzirVar, zzq zzqVar) {
        zzirVar.zza.zzs();
        zzirVar.zza.zzf(zzqVar);
    }

    private final void zzb(zzq zzqVar, boolean z) {
        Preconditions.checkNotNull(zzqVar);
        Preconditions.checkNotEmpty(zzqVar.zza);
        zza(zzqVar.zza, false);
        this.zza.zzq().zza(zzqVar.zzb, zzqVar.zzp);
    }

    private final void zzb(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        if (this.zza.zzl().zzm()) {
            runnable.run();
        } else {
            this.zza.zzl().zzb(runnable);
        }
    }

    private final void zzd(zzbj zzbjVar, zzq zzqVar) {
        this.zza.zzs();
        this.zza.zza(zzbjVar, zzqVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final zzan zza(zzq zzqVar) {
        zzb(zzqVar, false);
        Preconditions.checkNotEmpty(zzqVar.zza);
        try {
            return (zzan) this.zza.zzl().zzb(new zzjl(this, zzqVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.zza.zzj().zzg().zza("Failed to get consent. appId", zzhc.zza(zzqVar.zza), e);
            return new zzan(null);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(zzq zzqVar, Bundle bundle) {
        zzb(zzqVar, false);
        Preconditions.checkNotNull(zzqVar.zza);
        try {
            if (this.zza.zze().zza(zzbl.zzdh)) {
                try {
                    return (List) this.zza.zzl().zzb(new zzjo(this, zzqVar, bundle)).get(10000L, TimeUnit.MILLISECONDS);
                } catch (TimeoutException e) {
                    e = e;
                    this.zza.zzj().zzg().zza("Failed to get trigger URIs. appId", zzhc.zza(zzqVar.zza), e);
                    return Collections.emptyList();
                }
            }
            return (List) this.zza.zzl().zza(new zzjr(this, zzqVar, bundle)).get();
        } catch (InterruptedException e2) {
            e = e2;
        } catch (ExecutionException e3) {
            e = e3;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(zzq zzqVar, boolean z) {
        zzb(zzqVar, false);
        String str = zzqVar.zza;
        Preconditions.checkNotNull(str);
        try {
            List<zzqa> list = (List) this.zza.zzl().zza(new zziz(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzqa zzqaVar : list) {
                if (!z && zzqd.zzf(zzqaVar.zzc)) {
                }
                arrayList.add(new zzpy(zzqaVar));
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.zza.zzj().zzg().zza("Failed to get user properties. appId", zzhc.zza(zzqVar.zza), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            this.zza.zzj().zzg().zza("Failed to get user properties. appId", zzhc.zza(zzqVar.zza), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(String str, String str2, zzq zzqVar) {
        zzb(zzqVar, false);
        String str3 = zzqVar.zza;
        Preconditions.checkNotNull(str3);
        try {
            return (List) this.zza.zzl().zza(new zzjh(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.zza.zzj().zzg().zza("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(String str, String str2, String str3) {
        zza(str, true);
        try {
            return (List) this.zza.zzl().zza(new zzjg(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.zza.zzj().zzg().zza("Failed to get conditional user properties as", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(String str, String str2, String str3, boolean z) {
        zza(str, true);
        try {
            List<zzqa> list = (List) this.zza.zzl().zza(new zzje(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzqa zzqaVar : list) {
                if (!z && zzqd.zzf(zzqaVar.zzc)) {
                }
                arrayList.add(new zzpy(zzqaVar));
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.zza.zzj().zzg().zza("Failed to get user properties as. appId", zzhc.zza(str), e);
            return Collections.emptyList();
        } catch (ExecutionException e2) {
            e = e2;
            this.zza.zzj().zzg().zza("Failed to get user properties as. appId", zzhc.zza(str), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final List zza(String str, String str2, boolean z, zzq zzqVar) {
        zzb(zzqVar, false);
        String str3 = zzqVar.zza;
        Preconditions.checkNotNull(str3);
        try {
            List<zzqa> list = (List) this.zza.zzl().zza(new zzjf(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzqa zzqaVar : list) {
                if (!z && zzqd.zzf(zzqaVar.zzc)) {
                }
                arrayList.add(new zzpy(zzqaVar));
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.zza.zzj().zzg().zza("Failed to query user properties. appId", zzhc.zza(zzqVar.zza), e);
            return Collections.emptyList();
        } catch (ExecutionException e2) {
            e = e2;
            this.zza.zzj().zzg().zza("Failed to query user properties. appId", zzhc.zza(zzqVar.zza), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(long j, String str, String str2, String str3) {
        zzb(new zzja(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(final Bundle bundle, final zzq zzqVar) {
        zzb(zzqVar, false);
        final String str = zzqVar.zza;
        Preconditions.checkNotNull(str);
        zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzix
            @Override // java.lang.Runnable
            public final void run() {
                zzir.zza(zzir.this, bundle, str, zzqVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzai zzaiVar) {
        Preconditions.checkNotNull(zzaiVar);
        Preconditions.checkNotNull(zzaiVar.zzc);
        Preconditions.checkNotEmpty(zzaiVar.zza);
        zza(zzaiVar.zza, true);
        zzb(new zzjc(this, new zzai(zzaiVar)));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzai zzaiVar, zzq zzqVar) {
        Preconditions.checkNotNull(zzaiVar);
        Preconditions.checkNotNull(zzaiVar.zzc);
        zzb(zzqVar, false);
        zzai zzaiVar2 = new zzai(zzaiVar);
        zzaiVar2.zza = zzqVar.zza;
        zzb(new zzjd(this, zzaiVar2, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzbj zzbjVar, zzq zzqVar) {
        Preconditions.checkNotNull(zzbjVar);
        zzb(zzqVar, false);
        zzb(new zzjk(this, zzbjVar, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzbj zzbjVar, String str, String str2) {
        Preconditions.checkNotNull(zzbjVar);
        Preconditions.checkNotEmpty(str);
        zza(str, true);
        zzb(new zzjn(this, zzbjVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzpy zzpyVar, zzq zzqVar) {
        Preconditions.checkNotNull(zzpyVar);
        zzb(zzqVar, false);
        zzb(new zzjp(this, zzpyVar, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(final zzq zzqVar, final Bundle bundle, final zzgl zzglVar) {
        zzb(zzqVar, false);
        final String str = (String) Preconditions.checkNotNull(zzqVar.zza);
        this.zza.zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzit
            @Override // java.lang.Runnable
            public final void run() {
                zzir.zza(zzir.this, zzqVar, bundle, zzglVar, str);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(final zzq zzqVar, final zzag zzagVar) {
        if (this.zza.zze().zza(zzbl.zzco)) {
            zzb(zzqVar, false);
            zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zziq
                @Override // java.lang.Runnable
                public final void run() {
                    zzir.zza(zzir.this, zzqVar, zzagVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zza(zzq zzqVar, final zzpb zzpbVar, final zzgq zzgqVar) {
        if (this.zza.zze().zza(zzbl.zzco)) {
            zzb(zzqVar, false);
            final String str = (String) Preconditions.checkNotNull(zzqVar.zza);
            this.zza.zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zziv
                @Override // java.lang.Runnable
                public final void run() {
                    zzir.zza(zzir.this, str, zzpbVar, zzgqVar);
                }
            });
            return;
        }
        try {
            zzgqVar.zza(new zzpd(Collections.emptyList()));
            this.zza.zzj().zzq().zza("[sgtm] Client upload is not enabled on the service side.");
        } catch (RemoteException e) {
            this.zza.zzj().zzr().zza("[sgtm] UploadBatchesCallback failed.", e);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final byte[] zza(zzbj zzbjVar, String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzbjVar);
        zza(str, true);
        this.zza.zzj().zzc().zza("Log and bundle. event", this.zza.zzg().zza(zzbjVar.zza));
        long nanoTime = this.zza.zzb().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) this.zza.zzl().zzb(new zzjm(this, zzbjVar, str)).get();
            if (bArr == null) {
                this.zza.zzj().zzg().zza("Log and bundle returned null. appId", zzhc.zza(str));
                bArr = new byte[0];
            }
            this.zza.zzj().zzc().zza("Log and bundle processed. event, size, time_ms", this.zza.zzg().zza(zzbjVar.zza), Integer.valueOf(bArr.length), Long.valueOf((this.zza.zzb().nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException e) {
            e = e;
            this.zza.zzj().zzg().zza("Failed to log and bundle. appId, event, error", zzhc.zza(str), this.zza.zzg().zza(zzbjVar.zza), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            this.zza.zzj().zzg().zza("Failed to log and bundle. appId, event, error", zzhc.zza(str), this.zza.zzg().zza(zzbjVar.zza), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzbj zzb(zzbj zzbjVar, zzq zzqVar) {
        zzbi zzbiVar;
        if ("_cmp".equals(zzbjVar.zza) && (zzbiVar = zzbjVar.zzb) != null && zzbiVar.zza() != 0) {
            String zzd = zzbjVar.zzb.zzd("_cis");
            if ("referrer broadcast".equals(zzd) || "referrer API".equals(zzd)) {
                this.zza.zzj().zzp().zza("Event has been filtered ", zzbjVar.toString());
                return new zzbj("_cmpx", zzbjVar.zzb, zzbjVar.zzc, zzbjVar.zzd);
            }
        }
        return zzbjVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final String zzb(zzq zzqVar) {
        zzb(zzqVar, false);
        return this.zza.zzb(zzqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzc(zzbj zzbjVar, zzq zzqVar) {
        if (!this.zza.zzi().zzk(zzqVar.zza)) {
            zzd(zzbjVar, zzqVar);
            return;
        }
        this.zza.zzj().zzq().zza("EES config found for", zzqVar.zza);
        zzhz zzi = this.zza.zzi();
        String str = zzqVar.zza;
        com.google.android.gms.internal.measurement.zzb zzbVar = TextUtils.isEmpty(str) ? null : (com.google.android.gms.internal.measurement.zzb) zzi.zza.get(str);
        if (zzbVar == null) {
            this.zza.zzj().zzq().zza("EES not loaded for", zzqVar.zza);
        } else {
            try {
                Map zza = this.zza.zzp().zza(zzbjVar.zzb.zzb(), true);
                String zza2 = zzka.zza(zzbjVar.zza);
                if (zza2 == null) {
                    zza2 = zzbjVar.zza;
                }
                if (zzbVar.zza(new com.google.android.gms.internal.measurement.zzad(zza2, zzbjVar.zzd, zza))) {
                    if (zzbVar.zzc()) {
                        this.zza.zzj().zzq().zza("EES edited event", zzbjVar.zza);
                        zzbjVar = this.zza.zzp().zza(zzbVar.zza().zzb());
                    }
                    zzd(zzbjVar, zzqVar);
                    if (zzbVar.zzb()) {
                        for (com.google.android.gms.internal.measurement.zzad zzadVar : zzbVar.zza().zzc()) {
                            this.zza.zzj().zzq().zza("EES logging created event", zzadVar.zzb());
                            zzd(this.zza.zzp().zza(zzadVar), zzqVar);
                        }
                        return;
                    }
                    return;
                }
            } catch (com.google.android.gms.internal.measurement.zzc unused) {
                this.zza.zzj().zzg().zza("EES error. appId, eventName", zzqVar.zzb, zzbjVar.zza);
            }
            this.zza.zzj().zzq().zza("EES was not applied to event", zzbjVar.zza);
        }
        zzd(zzbjVar, zzqVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzc(zzq zzqVar) {
        zzb(zzqVar, false);
        zzb(new zzjb(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzd(zzq zzqVar) {
        zzb(zzqVar, false);
        zzb(new zziy(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zze(zzq zzqVar) {
        Preconditions.checkNotEmpty(zzqVar.zza);
        zza(zzqVar.zza, false);
        zzb(new zzji(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzf(zzq zzqVar) {
        Preconditions.checkNotEmpty(zzqVar.zza);
        Preconditions.checkNotNull(zzqVar.zzt);
        zza(new zzjj(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzg(final zzq zzqVar) {
        Preconditions.checkNotEmpty(zzqVar.zza);
        Preconditions.checkNotNull(zzqVar.zzt);
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zziu
            @Override // java.lang.Runnable
            public final void run() {
                zzir.zzb(zzir.this, zzqVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzh(zzq zzqVar) {
        zzb(zzqVar, false);
        zzb(new zziw(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzgk
    public final void zzi(final zzq zzqVar) {
        Preconditions.checkNotEmpty(zzqVar.zza);
        Preconditions.checkNotNull(zzqVar.zzt);
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzis
            @Override // java.lang.Runnable
            public final void run() {
                zzir.zza(zzir.this, zzqVar);
            }
        });
    }
}
