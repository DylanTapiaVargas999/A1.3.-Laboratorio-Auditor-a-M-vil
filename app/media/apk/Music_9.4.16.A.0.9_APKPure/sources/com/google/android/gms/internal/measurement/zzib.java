package com.google.android.gms.internal.measurement;

import android.util.Log;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzib extends zzhu<Boolean> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzib(zzic zzicVar, String str, Boolean bool, boolean z) {
        super(zzicVar, str, bool);
    }

    @Override // com.google.android.gms.internal.measurement.zzhu
    final /* synthetic */ Boolean zza(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (zzgt.zzc.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (zzgt.zzd.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String zzb = super.zzb();
        String valueOf = String.valueOf(obj);
        Log.e("PhenotypeFlag", "Invalid boolean value for " + zzb + ": " + valueOf);
        return null;
    }
}
