package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zznr implements Runnable {
    private final /* synthetic */ AtomicReference zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ zzq zze;
    private final /* synthetic */ boolean zzf;
    private final /* synthetic */ zzmp zzg;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zznr(zzmp zzmpVar, AtomicReference atomicReference, String str, String str2, String str3, zzq zzqVar, boolean z) {
        this.zza = atomicReference;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = zzqVar;
        this.zzf = z;
        this.zzg = zzmpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzgk zzgkVar;
        AtomicReference atomicReference2;
        List zza;
        synchronized (this.zza) {
            try {
                zzgkVar = this.zzg.zzb;
            } catch (RemoteException e) {
                this.zzg.zzj().zzg().zza("(legacy) Failed to get user properties; remote exception", zzhc.zza(this.zzb), this.zzc, e);
                this.zza.set(Collections.emptyList());
                atomicReference = this.zza;
            }
            if (zzgkVar == null) {
                this.zzg.zzj().zzg().zza("(legacy) Failed to get user properties; not connected to service", zzhc.zza(this.zzb), this.zzc, this.zzd);
                this.zza.set(Collections.emptyList());
                this.zza.notify();
                return;
            }
            if (TextUtils.isEmpty(this.zzb)) {
                Preconditions.checkNotNull(this.zze);
                atomicReference2 = this.zza;
                zza = zzgkVar.zza(this.zzc, this.zzd, this.zzf, this.zze);
            } else {
                atomicReference2 = this.zza;
                zza = zzgkVar.zza(this.zzb, this.zzc, this.zzd, this.zzf);
            }
            atomicReference2.set(zza);
            this.zzg.zzar();
            atomicReference = this.zza;
            atomicReference.notify();
        }
    }
}
