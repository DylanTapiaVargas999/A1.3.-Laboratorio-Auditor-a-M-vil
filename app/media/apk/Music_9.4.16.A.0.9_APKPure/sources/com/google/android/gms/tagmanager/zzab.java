package com.google.android.gms.tagmanager;

import com.google.android.gms.common.api.Status;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzab implements zzdb {
    final /* synthetic */ zzag zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzab(zzag zzagVar, zzaf zzafVar) {
        this.zza = zzagVar;
    }

    @Override // com.google.android.gms.tagmanager.zzdb
    public final void zza(int i) {
        zzah zzahVar;
        zzx zzxVar;
        zzag zzagVar;
        ContainerHolder createFailedResult;
        zzah zzahVar2;
        if (i == 4) {
            zzahVar2 = this.zza.zzi;
            zzahVar2.zzc();
        }
        synchronized (this.zza) {
            try {
                if (!this.zza.isReady()) {
                    zzxVar = this.zza.zzk;
                    if (zzxVar != null) {
                        zzagVar = this.zza;
                        createFailedResult = zzagVar.zzk;
                    } else {
                        zzagVar = this.zza;
                        createFailedResult = zzagVar.createFailedResult(Status.RESULT_TIMEOUT);
                    }
                    zzagVar.setResult(createFailedResult);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzahVar = this.zza.zzi;
        this.zza.zzr(zzahVar.zzb());
    }
}
