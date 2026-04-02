package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class zzmp extends zzh {
    private final zznu zza;
    private zzgk zzb;
    private volatile Boolean zzc;
    private final zzaz zzd;
    private final zzot zze;
    private final List zzf;
    private final zzaz zzg;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzmp(zzim zzimVar) {
        super(zzimVar);
        this.zzf = new ArrayList();
        this.zze = new zzot(zzimVar.zzb());
        this.zza = new zznu(this);
        this.zzd = new zzmv(this, zzimVar);
        this.zzg = new zzni(this, zzimVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zza(zzmp zzmpVar, ComponentName componentName) {
        zzmpVar.zzv();
        if (zzmpVar.zzb != null) {
            zzmpVar.zzb = null;
            zzmpVar.zzj().zzq().zza("Disconnected from device MeasurementService", componentName);
            zzmpVar.zzv();
            zzmpVar.zzag();
        }
    }

    public static /* synthetic */ void zza(zzmp zzmpVar, zzq zzqVar, zzag zzagVar) {
        zzgk zzgkVar = zzmpVar.zzb;
        if (zzgkVar == null) {
            zzmpVar.zzj().zzg().zza("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            zzgkVar.zza(zzqVar, zzagVar);
            zzmpVar.zzar();
        } catch (RemoteException e) {
            zzmpVar.zzj().zzg().zza("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(zzagVar.zza), e);
        }
    }

    public static /* synthetic */ void zza(zzmp zzmpVar, AtomicReference atomicReference, zzq zzqVar, Bundle bundle) {
        zzgk zzgkVar;
        synchronized (atomicReference) {
            try {
                zzgkVar = zzmpVar.zzb;
            } catch (RemoteException e) {
                zzmpVar.zzj().zzg().zza("Failed to request trigger URIs; remote exception", e);
                atomicReference.notifyAll();
            }
            if (zzgkVar == null) {
                zzmpVar.zzj().zzg().zza("Failed to request trigger URIs; not connected to service");
                return;
            }
            Preconditions.checkNotNull(zzqVar);
            zzgkVar.zza(zzqVar, bundle, new zzna(zzmpVar, atomicReference));
            zzmpVar.zzar();
        }
    }

    public static /* synthetic */ void zza(zzmp zzmpVar, AtomicReference atomicReference, zzq zzqVar, zzpb zzpbVar) {
        zzgk zzgkVar;
        synchronized (atomicReference) {
            try {
                zzgkVar = zzmpVar.zzb;
            } catch (RemoteException e) {
                zzmpVar.zzj().zzg().zza("[sgtm] Failed to get upload batches; remote exception", e);
                atomicReference.notifyAll();
            }
            if (zzgkVar == null) {
                zzmpVar.zzj().zzg().zza("[sgtm] Failed to get upload batches; not connected to service");
                return;
            }
            Preconditions.checkNotNull(zzqVar);
            zzgkVar.zza(zzqVar, zzpbVar, new zznc(zzmpVar, atomicReference));
            zzmpVar.zzar();
        }
    }

    private final void zza(Runnable runnable) {
        zzv();
        if (zzal()) {
            runnable.run();
        } else if (this.zzf.size() >= 1000) {
            zzj().zzg().zza("Discarding data. Max runnable queue size reached");
        } else {
            this.zzf.add(runnable);
            this.zzg.zza(60000L);
            zzag();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaq() {
        zzv();
        zzj().zzq().zza("Processing queued up service tasks", Integer.valueOf(this.zzf.size()));
        for (Runnable runnable : this.zzf) {
            try {
                runnable.run();
            } catch (RuntimeException e) {
                zzj().zzg().zza("Task exception while flushing queue", e);
            }
        }
        this.zzf.clear();
        this.zzg.zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzar() {
        zzv();
        this.zze.zzb();
        this.zzd.zza(((Long) zzbl.zzax.zza(null)).longValue());
    }

    private final zzq zzc(boolean z) {
        return zzg().zza(z ? zzj().zzy() : null);
    }

    public static /* synthetic */ void zzc(zzmp zzmpVar) {
        zzgk zzgkVar = zzmpVar.zzb;
        if (zzgkVar == null) {
            zzmpVar.zzj().zzg().zza("Failed to send storage consent settings to service");
            return;
        }
        try {
            zzq zzc = zzmpVar.zzc(false);
            Preconditions.checkNotNull(zzc);
            zzgkVar.zzi(zzc);
            zzmpVar.zzar();
        } catch (RemoteException e) {
            zzmpVar.zzj().zzg().zza("Failed to send storage consent settings to the service", e);
        }
    }

    public static /* synthetic */ void zzd(zzmp zzmpVar) {
        zzgk zzgkVar = zzmpVar.zzb;
        if (zzgkVar == null) {
            zzmpVar.zzj().zzg().zza("Failed to send Dma consent settings to service");
            return;
        }
        try {
            zzq zzc = zzmpVar.zzc(false);
            Preconditions.checkNotNull(zzc);
            zzgkVar.zzg(zzc);
            zzmpVar.zzar();
        } catch (RemoteException e) {
            zzmpVar.zzj().zzg().zza("Failed to send Dma consent settings to the service", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzf(zzmp zzmpVar) {
        zzmpVar.zzv();
        if (zzmpVar.zzal()) {
            zzmpVar.zzj().zzq().zza("Inactivity, disconnecting from the service");
            zzmpVar.zzah();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public final void zza(Bundle bundle) {
        zzv();
        zzw();
        zzbi zzbiVar = new zzbi(bundle);
        zza(new zznj(this, true, zzc(false), zze().zza(zzbl.zzdm) && zzh().zza(zzbiVar), zzbiVar, bundle));
    }

    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar) {
        zzv();
        zzw();
        zza(new zzng(this, zzc(false), zzdqVar));
    }

    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar, zzbj zzbjVar, String str) {
        zzv();
        zzw();
        if (zzs().zza(GooglePlayServicesUtilLight.GOOGLE_PLAY_SERVICES_VERSION_CODE) == 0) {
            zza(new zznm(this, zzbjVar, str, zzdqVar));
            return;
        }
        zzj().zzr().zza("Not bundling data. Service unavailable or out of date");
        zzs().zza(zzdqVar, new byte[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar, String str, String str2) {
        zzv();
        zzw();
        zza(new zzns(this, str, str2, zzc(false), zzdqVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(com.google.android.gms.internal.measurement.zzdq zzdqVar, String str, String str2, boolean z) {
        zzv();
        zzw();
        zza(new zzmy(this, str, str2, zzc(false), z, zzdqVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(final zzag zzagVar) {
        zzv();
        zzw();
        final zzq zzc = zzc(true);
        Preconditions.checkNotNull(zzc);
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmu
            @Override // java.lang.Runnable
            public final void run() {
                zzmp.zza(zzmp.this, zzc, zzagVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(zzai zzaiVar) {
        Preconditions.checkNotNull(zzaiVar);
        zzv();
        zzw();
        zza(new zznq(this, true, zzc(true), zzh().zza(zzaiVar), new zzai(zzaiVar), zzaiVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(zzbj zzbjVar, String str) {
        Preconditions.checkNotNull(zzbjVar);
        zzv();
        zzw();
        zza(new zznn(this, true, zzc(true), zzh().zza(zzbjVar), zzbjVar, str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(zzgk zzgkVar) {
        zzv();
        Preconditions.checkNotNull(zzgkVar);
        this.zzb = zzgkVar;
        zzar();
        zzaq();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0165 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.measurement.internal.zzgk r37, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable r38, com.google.android.gms.measurement.internal.zzq r39) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzmp.zza(com.google.android.gms.measurement.internal.zzgk, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable, com.google.android.gms.measurement.internal.zzq):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(zzmh zzmhVar) {
        zzv();
        zzw();
        zza(new zznk(this, zzmhVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(zzpy zzpyVar) {
        zzv();
        zzw();
        zza(new zznb(this, zzc(true), zzh().zza(zzpyVar), zzpyVar));
    }

    public final void zza(AtomicReference atomicReference) {
        zzv();
        zzw();
        zza(new zznd(this, atomicReference, zzc(false)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(final AtomicReference atomicReference, final Bundle bundle) {
        zzv();
        zzw();
        final zzq zzc = zzc(false);
        zza(zze().zza(zzbl.zzdi) ? new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmt
            @Override // java.lang.Runnable
            public final void run() {
                zzmp.zza(zzmp.this, atomicReference, zzc, bundle);
            }
        } : new zzmz(this, atomicReference, zzc, bundle));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(final AtomicReference atomicReference, final zzpb zzpbVar) {
        zzv();
        zzw();
        final zzq zzc = zzc(false);
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmw
            @Override // java.lang.Runnable
            public final void run() {
                zzmp.zza(zzmp.this, atomicReference, zzc, zzpbVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(AtomicReference atomicReference, String str, String str2, String str3) {
        zzv();
        zzw();
        zza(new zznp(this, atomicReference, str, str2, str3, zzc(false)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        zzv();
        zzw();
        zza(new zznr(this, atomicReference, str, str2, str3, zzc(false), z));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(boolean z) {
        zzv();
        zzw();
        if (zzan()) {
            zza(new zzno(this, zzc(false)));
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzh
    protected final boolean zzab() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final zzan zzac() {
        zzv();
        zzw();
        zzgk zzgkVar = this.zzb;
        if (zzgkVar == null) {
            zzag();
            zzj().zzc().zza("Failed to get consents; not connected to service yet.");
            return null;
        }
        zzq zzc = zzc(false);
        Preconditions.checkNotNull(zzc);
        try {
            zzan zza = zzgkVar.zza(zzc);
            zzar();
            return zza;
        } catch (RemoteException e) {
            zzj().zzg().zza("Failed to get consents; remote exception", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Boolean zzad() {
        return this.zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzae() {
        zzv();
        zzw();
        zza(new zznh(this, zzc(true)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzaf() {
        zzv();
        zzw();
        zzq zzc = zzc(true);
        zzh().zzad();
        zza(new zznf(this, zzc));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzag() {
        zzv();
        zzw();
        if (zzal()) {
            return;
        }
        if (zzap()) {
            this.zza.zza();
        } else if (zze().zzz()) {
        } else {
            List<ResolveInfo> queryIntentServices = zza().getPackageManager().queryIntentServices(new Intent().setClassName(zza(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
            if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                zzj().zzg().zza("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
                return;
            }
            Intent intent = new Intent("com.google.android.gms.measurement.START");
            intent.setComponent(new ComponentName(zza(), "com.google.android.gms.measurement.AppMeasurementService"));
            this.zza.zza(intent);
        }
    }

    public final void zzah() {
        zzv();
        zzw();
        this.zza.zzb();
        try {
            ConnectionTracker.getInstance().unbindService(zza(), this.zza);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.zzb = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzai() {
        zzv();
        zzw();
        zzq zzc = zzc(false);
        zzh().zzac();
        zza(new zzne(this, zzc));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzaj() {
        zzv();
        zzw();
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmr
            @Override // java.lang.Runnable
            public final void run() {
                zzmp.zzd(zzmp.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzak() {
        zzv();
        zzw();
        zza(new zznl(this, zzc(true)));
    }

    public final boolean zzal() {
        zzv();
        zzw();
        return this.zzb != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzam() {
        zzv();
        zzw();
        return !zzap() || zzs().zzg() >= 200900;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzan() {
        zzv();
        zzw();
        return !zzap() || zzs().zzg() >= ((Integer) zzbl.zzch.zza(null)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzao() {
        zzv();
        zzw();
        return !zzap() || zzs().zzg() >= 241200;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
        if (r0 == null) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzap() {
        /*
            r6 = this;
            r6.zzv()
            r6.zzw()
            java.lang.Boolean r0 = r6.zzc
            if (r0 != 0) goto Lf7
            r6.zzv()
            r6.zzw()
            com.google.android.gms.measurement.internal.zzho r0 = r6.zzk()
            java.lang.Boolean r0 = r0.zzq()
            r1 = 1
            if (r0 == 0) goto L23
            boolean r2 = r0.booleanValue()
            if (r2 == 0) goto L23
            goto Lf1
        L23:
            com.google.android.gms.measurement.internal.zzgr r2 = r6.zzg()
            int r2 = r2.zzac()
            if (r2 != r1) goto L30
        L2d:
            r3 = r1
            goto Lce
        L30:
            com.google.android.gms.measurement.internal.zzhc r2 = r6.zzj()
            com.google.android.gms.measurement.internal.zzhe r2 = r2.zzq()
            java.lang.String r3 = "Checking service availability"
            r2.zza(r3)
            com.google.android.gms.measurement.internal.zzqd r2 = r6.zzs()
            r3 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r2 = r2.zza(r3)
            if (r2 == 0) goto Lc3
            r3 = 0
            if (r2 == r1) goto Lb5
            r4 = 2
            if (r2 == r4) goto L95
            r0 = 3
            if (r2 == r0) goto L8a
            r0 = 9
            if (r2 == r0) goto L7c
            r0 = 18
            if (r2 == r0) goto L6e
            com.google.android.gms.measurement.internal.zzhc r0 = r6.zzj()
            com.google.android.gms.measurement.internal.zzhe r0 = r0.zzr()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.String r2 = "Unexpected service status"
            r0.zza(r2, r1)
        L6c:
            r1 = r3
            goto Lce
        L6e:
            com.google.android.gms.measurement.internal.zzhc r0 = r6.zzj()
            com.google.android.gms.measurement.internal.zzhe r0 = r0.zzr()
            java.lang.String r2 = "Service updating"
        L78:
            r0.zza(r2)
            goto L2d
        L7c:
            com.google.android.gms.measurement.internal.zzhc r0 = r6.zzj()
            com.google.android.gms.measurement.internal.zzhe r0 = r0.zzr()
            java.lang.String r1 = "Service invalid"
        L86:
            r0.zza(r1)
            goto L6c
        L8a:
            com.google.android.gms.measurement.internal.zzhc r0 = r6.zzj()
            com.google.android.gms.measurement.internal.zzhe r0 = r0.zzr()
            java.lang.String r1 = "Service disabled"
            goto L86
        L95:
            com.google.android.gms.measurement.internal.zzhc r2 = r6.zzj()
            com.google.android.gms.measurement.internal.zzhe r2 = r2.zzc()
            java.lang.String r4 = "Service container out of date"
            r2.zza(r4)
            com.google.android.gms.measurement.internal.zzqd r2 = r6.zzs()
            int r2 = r2.zzg()
            r4 = 17443(0x4423, float:2.4443E-41)
            if (r2 >= r4) goto Lb2
        Lae:
            r5 = r3
            r3 = r1
            r1 = r5
            goto Lce
        Lb2:
            if (r0 != 0) goto L6c
            goto Lce
        Lb5:
            com.google.android.gms.measurement.internal.zzhc r0 = r6.zzj()
            com.google.android.gms.measurement.internal.zzhe r0 = r0.zzq()
            java.lang.String r2 = "Service missing"
            r0.zza(r2)
            goto Lae
        Lc3:
            com.google.android.gms.measurement.internal.zzhc r0 = r6.zzj()
            com.google.android.gms.measurement.internal.zzhe r0 = r0.zzq()
            java.lang.String r2 = "Service available"
            goto L78
        Lce:
            if (r1 != 0) goto Le8
            com.google.android.gms.measurement.internal.zzak r0 = r6.zze()
            boolean r0 = r0.zzz()
            if (r0 == 0) goto Le8
            com.google.android.gms.measurement.internal.zzhc r0 = r6.zzj()
            com.google.android.gms.measurement.internal.zzhe r0 = r0.zzg()
            java.lang.String r2 = "No way to upload. Consider using the full version of Analytics"
            r0.zza(r2)
            goto Lf1
        Le8:
            if (r3 == 0) goto Lf1
            com.google.android.gms.measurement.internal.zzho r0 = r6.zzk()
            r0.zza(r1)
        Lf1:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r6.zzc = r0
        Lf7:
            java.lang.Boolean r0 = r6.zzc
            boolean r0 = r0.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzmp.zzap():boolean");
    }

    @Override // com.google.android.gms.measurement.internal.zzjq, com.google.android.gms.measurement.internal.zzjs
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzb(boolean z) {
        zzv();
        zzw();
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzms
            @Override // java.lang.Runnable
            public final void run() {
                zzmp.zzc(zzmp.this);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zze
    public final /* bridge */ /* synthetic */ zzb zzc() {
        return super.zzc();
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
