package com.google.android.gms.internal.measurement;

import java.io.IOException;
/* loaded from: classes.dex */
abstract class zzmz<T, B> {
    private static volatile int zza = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int zza(T t);

    abstract B zza();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract T zza(T t, T t2);

    abstract void zza(B b, int i, int i2);

    abstract void zza(B b, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zza(B b, int i, zziz zzizVar);

    abstract void zza(B b, int i, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zza(T t, zznq zznqVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean zza(zzmg zzmgVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(B b, zzmg zzmgVar, int i) throws IOException {
        int zzd = zzmgVar.zzd();
        int i2 = zzd >>> 3;
        int i3 = zzd & 7;
        if (i3 == 0) {
            zzb(b, i2, zzmgVar.zzl());
            return true;
        } else if (i3 == 1) {
            zza((zzmz<T, B>) b, i2, zzmgVar.zzk());
            return true;
        } else if (i3 == 2) {
            zza((zzmz<T, B>) b, i2, zzmgVar.zzp());
            return true;
        } else if (i3 != 3) {
            if (i3 == 4) {
                if (i != 0) {
                    return false;
                }
                throw zzkq.zzb();
            } else if (i3 == 5) {
                zza((zzmz<T, B>) b, i2, zzmgVar.zzf());
                return true;
            } else {
                throw zzkq.zza();
            }
        } else {
            B zza2 = zza();
            int i4 = 4 | (i2 << 3);
            int i5 = i + 1;
            if (i5 < zza) {
                while (zzmgVar.zzc() != Integer.MAX_VALUE && zza((zzmz<T, B>) zza2, zzmgVar, i5)) {
                }
                if (i4 == zzmgVar.zzd()) {
                    zza((zzmz<T, B>) b, i2, (int) zze(zza2));
                    return true;
                }
                throw zzkq.zzb();
            }
            throw zzkq.zzh();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int zzb(T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzb(B b, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzb(T t, zznq zznqVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzb(Object obj, B b);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract B zzc(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzc(Object obj, T t);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract T zzd(Object obj);

    abstract T zze(B b);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzf(Object obj);
}
