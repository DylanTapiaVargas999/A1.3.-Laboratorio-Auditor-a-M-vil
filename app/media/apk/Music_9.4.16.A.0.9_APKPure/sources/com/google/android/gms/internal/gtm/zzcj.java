package com.google.android.gms.internal.gtm;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.analytics.CampaignTrackingReceiver;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import com.sonyericsson.music.landingpage.provider.RecentlyPlayedStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzcj extends zzbr {
    private boolean zza;
    private final zzcd zzb;
    private final zzer zzc;
    private final zzep zzd;
    private final zzcb zze;
    private long zzf;
    private final zzcv zzg;
    private final zzcv zzh;
    private final zzfb zzi;
    private long zzj;
    private boolean zzk;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzcj(zzbu zzbuVar, zzbv zzbvVar) {
        super(zzbuVar);
        Preconditions.checkNotNull(zzbvVar);
        this.zzf = Long.MIN_VALUE;
        this.zzd = new zzep(zzbuVar);
        this.zzb = new zzcd(zzbuVar);
        this.zzc = new zzer(zzbuVar);
        this.zze = new zzcb(zzbuVar);
        this.zzi = new zzfb(zzC());
        this.zzg = new zzcf(this, zzbuVar);
        this.zzh = new zzcg(this, zzbuVar);
    }

    private final void zzaf() {
        zzcx zzy = zzy();
        if (zzy.zze()) {
            zzy.zza();
        }
    }

    private final void zzag() {
        if (this.zzg.zzh()) {
            zzN("All hits dispatched or no network/service. Going to power save mode");
        }
        this.zzg.zzf();
    }

    private final void zzah() {
        long j;
        zzcx zzy = zzy();
        if (zzy.zzc() && !zzy.zze()) {
            com.google.android.gms.analytics.zzr.zzh();
            zzV();
            try {
                j = this.zzb.zzc();
            } catch (SQLiteException e) {
                zzJ("Failed to get min/max hit times from local store", e);
                j = 0;
            }
            if (j != 0) {
                long abs = Math.abs(zzC().currentTimeMillis() - j);
                zzw();
                if (abs <= ((Long) zzeh.zzh.zzb()).longValue()) {
                    zzw();
                    zzO("Dispatch alarm scheduled (ms)", Long.valueOf(zzcs.zzd()));
                    zzy.zzb();
                }
            }
        }
    }

    private final void zzai(zzbw zzbwVar, zzav zzavVar) {
        Preconditions.checkNotNull(zzbwVar);
        Preconditions.checkNotNull(zzavVar);
        com.google.android.gms.analytics.zza zzaVar = new com.google.android.gms.analytics.zza(zzt());
        zzaVar.zzc(zzbwVar.zzc());
        zzaVar.zzd(zzbwVar.zzf());
        com.google.android.gms.analytics.zzh zza = zzaVar.zza();
        zzbd zzbdVar = (zzbd) zza.zzb(zzbd.class);
        zzbdVar.zzk(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA);
        zzbdVar.zzl(true);
        zza.zzg(zzavVar);
        zzay zzayVar = (zzay) zza.zzb(zzay.class);
        zzau zzauVar = (zzau) zza.zzb(zzau.class);
        for (Map.Entry entry : zzbwVar.zzd().entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if ("an".equals(str)) {
                zzauVar.zzk(str2);
            } else if ("av".equals(str)) {
                zzauVar.zzl(str2);
            } else if ("aid".equals(str)) {
                zzauVar.zzi(str2);
            } else if ("aiid".equals(str)) {
                zzauVar.zzj(str2);
            } else if ("uid".equals(str)) {
                zzbdVar.zzm(str2);
            } else {
                zzayVar.zze(str, str2);
            }
        }
        zzG("Sending installation campaign to", zzbwVar.zzc(), zzavVar);
        zza.zzj(zzA().zza());
        zza.zzk();
    }

    private final boolean zzaj(String str) {
        return Wrappers.packageManager(zzo()).checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzc(zzcj zzcjVar) {
        try {
            zzcjVar.zzb.zza();
            zzcjVar.zzad();
        } catch (SQLiteException e) {
            zzcjVar.zzR("Failed to delete stale hits", e);
        }
        zzcv zzcvVar = zzcjVar.zzh;
        zzcjVar.zzw();
        zzcvVar.zzg(86400000L);
    }

    public final void zzY(long j) {
        com.google.android.gms.analytics.zzr.zzh();
        zzV();
        if (j < 0) {
            j = 0;
        }
        this.zzf = j;
        zzad();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzZ() {
        zzV();
        Preconditions.checkState(!this.zza, "Analytics backend already started");
        this.zza = true;
        zzq().zzi(new zzch(this));
    }

    public final long zza() {
        long j = this.zzf;
        if (j != Long.MIN_VALUE) {
            return j;
        }
        zzw();
        long longValue = ((Long) zzeh.zze.zzb()).longValue();
        zzfg zzB = zzB();
        zzB.zzV();
        if (zzB.zzc) {
            zzfg zzB2 = zzB();
            zzB2.zzV();
            return zzB2.zzd * 1000;
        }
        return longValue;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzaa() {
        zzV();
        zzw();
        com.google.android.gms.analytics.zzr.zzh();
        Context zza = zzt().zza();
        if (!zzev.zzb(zza)) {
            zzQ("AnalyticsReceiver is not registered or is disabled. Register the receiver for reliable dispatching on non-Google Play devices. See http://goo.gl/8Rd3yj for instructions.");
        } else if (!zzfa.zzh(zza)) {
            zzI("AnalyticsService is not registered or is disabled. Analytics service at risk of not starting. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!CampaignTrackingReceiver.zzb(zza)) {
            zzQ("CampaignTrackingReceiver is not registered, not exported or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.");
        }
        zzA().zza();
        if (!zzaj("android.permission.ACCESS_NETWORK_STATE")) {
            zzI("Missing required android.permission.ACCESS_NETWORK_STATE. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzac();
        }
        if (!zzaj("android.permission.INTERNET")) {
            zzI("Missing required android.permission.INTERNET. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzac();
        }
        if (zzfa.zzh(zzo())) {
            zzN("AnalyticsService registered in the app manifest and enabled");
        } else {
            zzw();
            zzQ("AnalyticsService not registered in the app manifest. Hits might not be delivered reliably. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!this.zzk) {
            zzw();
            if (!this.zzb.zzab()) {
                zzi();
            }
        }
        zzad();
    }

    public final void zzab() {
        com.google.android.gms.analytics.zzr.zzh();
        zzV();
        zzE("Sync dispatching local hits");
        long j = this.zzj;
        zzw();
        zzi();
        try {
            zzae();
            zzA().zzi();
            zzad();
            if (this.zzj != j) {
                this.zzd.zzb();
            }
        } catch (Exception e) {
            zzJ("Sync local dispatch failed", e);
            zzad();
        }
    }

    public final void zzac() {
        zzV();
        com.google.android.gms.analytics.zzr.zzh();
        this.zzk = true;
        this.zze.zzc();
        zzad();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
        if (r4 <= 0) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzad() {
        /*
            r8 = this;
            com.google.android.gms.analytics.zzr.zzh()
            r8.zzV()
            boolean r0 = r8.zzk
            if (r0 == 0) goto Lc
            goto Lae
        Lc:
            r8.zzw()
            long r0 = r8.zza()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto Lae
            com.google.android.gms.internal.gtm.zzcd r0 = r8.zzb
            boolean r0 = r0.zzab()
            if (r0 == 0) goto L2d
            com.google.android.gms.internal.gtm.zzep r0 = r8.zzd
            r0.zzc()
            r8.zzag()
            r8.zzaf()
            return
        L2d:
            com.google.android.gms.internal.gtm.zzeg r0 = com.google.android.gms.internal.gtm.zzeh.zzz
            java.lang.Object r0 = r0.zzb()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L53
            com.google.android.gms.internal.gtm.zzep r0 = r8.zzd
            r0.zza()
            com.google.android.gms.internal.gtm.zzep r0 = r8.zzd
            boolean r0 = r0.zzd()
            if (r0 == 0) goto L49
            goto L53
        L49:
            r8.zzag()
            r8.zzaf()
            r8.zzah()
            return
        L53:
            r8.zzah()
            long r0 = r8.zza()
            com.google.android.gms.internal.gtm.zzeu r4 = r8.zzA()
            long r4 = r4.zzb()
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L79
            com.google.android.gms.common.util.Clock r6 = r8.zzC()
            long r6 = r6.currentTimeMillis()
            long r6 = r6 - r4
            long r4 = java.lang.Math.abs(r6)
            long r4 = r0 - r4
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L84
        L79:
            r8.zzw()
            long r2 = com.google.android.gms.internal.gtm.zzcs.zze()
            long r4 = java.lang.Math.min(r2, r0)
        L84:
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            java.lang.String r1 = "Dispatch scheduled (ms)"
            r8.zzO(r1, r0)
            com.google.android.gms.internal.gtm.zzcv r0 = r8.zzg
            boolean r0 = r0.zzh()
            if (r0 == 0) goto La8
            com.google.android.gms.internal.gtm.zzcv r0 = r8.zzg
            long r0 = r0.zzb()
            long r4 = r4 + r0
            com.google.android.gms.internal.gtm.zzcv r0 = r8.zzg
            r1 = 1
            long r1 = java.lang.Math.max(r1, r4)
            r0.zze(r1)
            return
        La8:
            com.google.android.gms.internal.gtm.zzcv r0 = r8.zzg
            r0.zzg(r4)
            return
        Lae:
            com.google.android.gms.internal.gtm.zzep r0 = r8.zzd
            r0.zzc()
            r8.zzag()
            r8.zzaf()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcj.zzad():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
        zzN("Store is empty, nothing to dispatch");
        zzag();
        zzaf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a7, code lost:
        zzaf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b2, code lost:
        if (r11.zze.zzg() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b4, code lost:
        zzw();
        zzN("Service connected, sending hits to the service");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c0, code lost:
        if (r6.isEmpty() != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c2, code lost:
        r7 = (com.google.android.gms.internal.gtm.zzek) r6.get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ce, code lost:
        if (r11.zze.zzh(r7) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d1, code lost:
        r4 = java.lang.Math.max(r4, r7.zzb());
        r6.remove(r7);
        zzF("Hit sent do device AnalyticsService for delivery", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e1, code lost:
        r11.zzb.zzn(r7.zzb());
        r3.add(java.lang.Long.valueOf(r7.zzb()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f6, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f7, code lost:
        zzJ("Failed to remove hit that was send for delivery", r0);
        zzag();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0106, code lost:
        if (r11.zzc.zze() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
        r6 = r11.zzc.zzc(r6);
        r7 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0116, code lost:
        if (r7.hasNext() == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0118, code lost:
        r4 = java.lang.Math.max(r4, ((java.lang.Long) r7.next()).longValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0127, code lost:
        r11.zzb.zzY(r6);
        r3.addAll(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0130, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0131, code lost:
        zzJ("Failed to remove successfully uploaded hits", r0);
        zzag();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013f, code lost:
        if (r3.isEmpty() != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x014d, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016f, code lost:
        zzJ("Failed to commit local dispatch transaction", r0);
        zzag();
        zzaf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x017a, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final boolean zzae() {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcj.zzae():boolean");
    }

    public final long zzb(zzbw zzbwVar, boolean z) {
        Preconditions.checkNotNull(zzbwVar);
        zzV();
        com.google.android.gms.analytics.zzr.zzh();
        long j = -1;
        try {
            try {
                this.zzb.zzm();
                zzcd zzcdVar = this.zzb;
                String zzb = zzbwVar.zzb();
                Preconditions.checkNotEmpty(zzb);
                zzcdVar.zzV();
                com.google.android.gms.analytics.zzr.zzh();
                int delete = zzcdVar.zzf().delete("properties", "app_uid=? AND cid<>?", new String[]{"0", zzb});
                if (delete > 0) {
                    zzcdVar.zzO("Deleted property records", Integer.valueOf(delete));
                }
                long zze = this.zzb.zze(0L, zzbwVar.zzb(), zzbwVar.zzc());
                zzbwVar.zze(1 + zze);
                zzcd zzcdVar2 = this.zzb;
                Preconditions.checkNotNull(zzbwVar);
                zzcdVar2.zzV();
                com.google.android.gms.analytics.zzr.zzh();
                SQLiteDatabase zzf = zzcdVar2.zzf();
                Map zzd = zzbwVar.zzd();
                Preconditions.checkNotNull(zzd);
                Uri.Builder builder = new Uri.Builder();
                for (Map.Entry entry : zzd.entrySet()) {
                    builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                String encodedQuery = builder.build().getEncodedQuery();
                if (encodedQuery == null) {
                    encodedQuery = GoogleAnalyticsConstants.EMPTY_LABEL;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_uid", (Long) 0L);
                contentValues.put("cid", zzbwVar.zzb());
                contentValues.put("tid", zzbwVar.zzc());
                contentValues.put("adid", Integer.valueOf(zzbwVar.zzf() ? 1 : 0));
                contentValues.put("hits_count", Long.valueOf(zzbwVar.zza()));
                contentValues.put("params", encodedQuery);
                try {
                    if (zzf.insertWithOnConflict("properties", null, contentValues, 5) == -1) {
                        zzcdVar2.zzI("Failed to insert/update a property (got -1)");
                    }
                } catch (SQLiteException e) {
                    zzcdVar2.zzJ("Error storing a property", e);
                }
                this.zzb.zzaa();
                j = zze;
            } catch (SQLiteException e2) {
                zzJ("Failed to update Analytics property", e2);
            }
            try {
                this.zzb.zzZ();
            } catch (SQLiteException e3) {
                zzJ("Failed to end transaction", e3);
            }
            return j;
        } catch (Throwable th) {
            try {
                this.zzb.zzZ();
            } catch (SQLiteException e4) {
                zzJ("Failed to end transaction", e4);
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzbr
    protected final void zzd() {
        this.zzb.zzW();
        this.zzc.zzW();
        this.zze.zzW();
    }

    public final void zzf(zzcy zzcyVar) {
        zzg(zzcyVar, this.zzj);
    }

    public final void zzg(zzcy zzcyVar, long j) {
        com.google.android.gms.analytics.zzr.zzh();
        zzV();
        long zzb = zzA().zzb();
        zzF("Dispatching local hits. Elapsed time since last dispatch (ms)", Long.valueOf(zzb != 0 ? Math.abs(zzC().currentTimeMillis() - zzb) : -1L));
        zzw();
        zzi();
        try {
            zzae();
            zzA().zzi();
            zzad();
            if (zzcyVar != null) {
                zzcyVar.zza(null);
            }
            if (this.zzj != j) {
                this.zzd.zzb();
            }
        } catch (Exception e) {
            zzJ("Local dispatch failed", e);
            zzA().zzi();
            zzad();
            if (zzcyVar != null) {
                zzcyVar.zza(e);
            }
        }
    }

    public final void zzh() {
        com.google.android.gms.analytics.zzr.zzh();
        zzV();
        zzw();
        zzN("Delete all hits from local store");
        try {
            zzcd zzcdVar = this.zzb;
            com.google.android.gms.analytics.zzr.zzh();
            zzcdVar.zzV();
            zzcdVar.zzf().delete("hits2", null, null);
            zzcd zzcdVar2 = this.zzb;
            com.google.android.gms.analytics.zzr.zzh();
            zzcdVar2.zzV();
            zzcdVar2.zzf().delete("properties", null, null);
            zzad();
        } catch (SQLiteException e) {
            zzR("Failed to delete hits from store", e);
        }
        zzi();
        if (this.zze.zze()) {
            zzN("Device service unavailable. Can't clear hits stored on the device service.");
        }
    }

    protected final void zzi() {
        if (this.zzk) {
            return;
        }
        zzw();
        if (!zzcs.zzl() || this.zze.zzg()) {
            return;
        }
        zzw();
        if (this.zzi.zzc(((Long) zzeh.zzC.zzb()).longValue())) {
            this.zzi.zzb();
            zzN("Connecting to service");
            if (this.zze.zzf()) {
                zzN("Connected to service");
                this.zzi.zza();
                zzm();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0175, code lost:
        if (r6 == 0) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v8, types: [long] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzj(com.google.android.gms.internal.gtm.zzek r20) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcj.zzj(com.google.android.gms.internal.gtm.zzek):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzk(zzbw zzbwVar) {
        com.google.android.gms.analytics.zzr.zzh();
        zzF("Sending first hit to property", zzbwVar.zzc());
        zzfb zzf = zzA().zzf();
        zzw();
        if (zzf.zzc(zzcs.zzc())) {
            return;
        }
        String zzg = zzA().zzg();
        if (TextUtils.isEmpty(zzg)) {
            return;
        }
        zzav zzb = zzff.zzb(zzz(), zzg);
        zzF("Found relevant installation campaign", zzb);
        zzai(zzbwVar, zzb);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzl() {
        com.google.android.gms.analytics.zzr.zzh();
        this.zzj = zzC().currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d A[LOOP:1: B:15:0x004d->B:22:0x0069, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzm() {
        /*
            r5 = this;
            com.google.android.gms.analytics.zzr.zzh()
            r5.zzw()
            com.google.android.gms.analytics.zzr.zzh()
            r5.zzV()
            r5.zzw()
            r5.zzw()
            boolean r0 = com.google.android.gms.internal.gtm.zzcs.zzl()
            if (r0 != 0) goto L1d
            java.lang.String r0 = "Service client disabled. Can't dispatch local hits to device AnalyticsService"
            r5.zzQ(r0)
        L1d:
            com.google.android.gms.internal.gtm.zzcb r0 = r5.zze
            boolean r0 = r0.zzg()
            if (r0 != 0) goto L2b
            java.lang.String r0 = "Service not connected"
            r5.zzN(r0)
            return
        L2b:
            com.google.android.gms.internal.gtm.zzcd r0 = r5.zzb
            boolean r0 = r0.zzab()
            if (r0 == 0) goto L34
            return
        L34:
            java.lang.String r0 = "Dispatching local hits to device AnalyticsService"
            r5.zzN(r0)
        L39:
            com.google.android.gms.internal.gtm.zzcd r0 = r5.zzb     // Catch: android.database.sqlite.SQLiteException -> L84
            r5.zzw()     // Catch: android.database.sqlite.SQLiteException -> L84
            int r1 = com.google.android.gms.internal.gtm.zzcs.zzh()     // Catch: android.database.sqlite.SQLiteException -> L84
            long r1 = (long) r1     // Catch: android.database.sqlite.SQLiteException -> L84
            java.util.List r0 = r0.zzj(r1)     // Catch: android.database.sqlite.SQLiteException -> L84
            boolean r1 = r0.isEmpty()     // Catch: android.database.sqlite.SQLiteException -> L84
            if (r1 != 0) goto L80
        L4d:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L39
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            com.google.android.gms.internal.gtm.zzek r1 = (com.google.android.gms.internal.gtm.zzek) r1
            com.google.android.gms.internal.gtm.zzcb r2 = r5.zze
            boolean r2 = r2.zzh(r1)
            if (r2 != 0) goto L66
            r5.zzad()
            return
        L66:
            r0.remove(r1)
            com.google.android.gms.internal.gtm.zzcd r2 = r5.zzb     // Catch: android.database.sqlite.SQLiteException -> L73
            long r3 = r1.zzb()     // Catch: android.database.sqlite.SQLiteException -> L73
            r2.zzn(r3)     // Catch: android.database.sqlite.SQLiteException -> L73
            goto L4d
        L73:
            r0 = move-exception
            java.lang.String r1 = "Failed to remove hit that was send for delivery"
            r5.zzJ(r1, r0)
            r5.zzag()
            r5.zzaf()
            return
        L80:
            r5.zzad()     // Catch: android.database.sqlite.SQLiteException -> L84
            return
        L84:
            r0 = move-exception
            java.lang.String r1 = "Failed to read hits from store"
            r5.zzJ(r1, r0)
            r5.zzag()
            r5.zzaf()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcj.zzm():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0120 A[Catch: all -> 0x010b, SQLiteException -> 0x010d, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x010d, all -> 0x010b, blocks: (B:20:0x00bd, B:22:0x00c8, B:27:0x00dd, B:29:0x00f1, B:32:0x00f8, B:38:0x0114, B:37:0x010f, B:40:0x011a, B:42:0x0120), top: B:66:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0132 A[LOOP:1: B:44:0x012c->B:46:0x0132, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzn(java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcj.zzn(java.lang.String):void");
    }
}
