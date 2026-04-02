package com.google.android.gms.internal.measurement;

import java.io.IOException;
/* loaded from: classes.dex */
public final class zzlj<K, V> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> int zza(zzli<K, V> zzliVar, K k, V v) {
        return zzkb.zza(zzliVar.zza, 1, k) + zzkb.zza(zzliVar.zzc, 2, v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> void zza(zzjr zzjrVar, zzli<K, V> zzliVar, K k, V v) throws IOException {
        zzkb.zza(zzjrVar, zzliVar.zza, 1, k);
        zzkb.zza(zzjrVar, zzliVar.zzc, 2, v);
    }
}
