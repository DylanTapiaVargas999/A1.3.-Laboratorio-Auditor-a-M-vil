package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzpp implements zzqc {
    final /* synthetic */ zzpk zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpp(zzpk zzpkVar) {
        this.zza = zzpkVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzqc
    public final void zza(String str, String str2, Bundle bundle) {
        zzim zzimVar;
        zzim zzimVar2;
        if (!TextUtils.isEmpty(str)) {
            this.zza.zzl().zzb(new zzps(this, str, str2, bundle));
            return;
        }
        zzimVar = this.zza.zzm;
        if (zzimVar != null) {
            zzimVar2 = this.zza.zzm;
            zzimVar2.zzj().zzg().zza("AppId not known when logging event", str2);
        }
    }
}
