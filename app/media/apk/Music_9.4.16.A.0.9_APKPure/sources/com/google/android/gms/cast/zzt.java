package com.google.android.gms.cast;

import java.util.Collection;
/* loaded from: classes.dex */
final class zzt {
    private String zza = "com.google.android.gms.cast.CATEGORY_CAST";
    private String zzb;
    private Collection zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzt(zzv zzvVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzt zza(zzt zztVar, String str) {
        zztVar.zzb = str;
        return zztVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ zzu zzd(zzt zztVar) {
        return new zzu(zztVar.zza, zztVar.zzb, zztVar.zzc, false, true, null);
    }
}
