package com.google.android.gms.internal.gtm;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzaem {
    private static volatile int zza = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Object zza(Object obj);

    abstract Object zzb();

    abstract Object zzc(Object obj);

    abstract void zzd(Object obj, int i, int i2);

    abstract void zze(Object obj, int i, long j);

    abstract void zzf(Object obj, int i, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzg(Object obj, int i, zzyx zzyxVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzh(Object obj, int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzi(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzj(Object obj, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzk(Object obj, zzadw zzadwVar, int i) throws IOException {
        int zzd = zzadwVar.zzd();
        int i2 = zzd >>> 3;
        int i3 = zzd & 7;
        if (i3 == 0) {
            zzh(obj, i2, zzadwVar.zzl());
            return true;
        } else if (i3 == 1) {
            zze(obj, i2, zzadwVar.zzk());
            return true;
        } else if (i3 == 2) {
            zzg(obj, i2, zzadwVar.zzp());
            return true;
        } else if (i3 != 3) {
            if (i3 != 4) {
                if (i3 == 5) {
                    zzd(obj, i2, zzadwVar.zzf());
                    return true;
                }
                throw new zzacp("Protocol message tag had invalid wire type.");
            }
            return false;
        } else {
            Object zzb = zzb();
            int i4 = i2 << 3;
            int i5 = i + 1;
            if (i5 < zza) {
                while (zzadwVar.zzc() != Integer.MAX_VALUE && zzk(zzb, zzadwVar, i5)) {
                }
                if ((i4 | 4) == zzadwVar.zzd()) {
                    zzf(obj, i2, zzc(zzb));
                    return true;
                }
                throw new zzacq("Protocol message end-group tag did not match expected tag.");
            }
            throw new zzacq("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
