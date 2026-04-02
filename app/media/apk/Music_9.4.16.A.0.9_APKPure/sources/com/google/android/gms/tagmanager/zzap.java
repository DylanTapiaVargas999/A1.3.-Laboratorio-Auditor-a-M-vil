package com.google.android.gms.tagmanager;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzap {
    public final String zza;
    public final Object zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzap(String str, Object obj) {
        this.zza = str;
        this.zzb = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzap) {
            zzap zzapVar = (zzap) obj;
            if (this.zza.equals(zzapVar.zza)) {
                Object obj2 = this.zzb;
                if (obj2 == null && zzapVar.zzb == null) {
                    return true;
                }
                return obj2 != null && obj2.equals(zzapVar.zzb);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        Preconditions.checkNotNull(this.zzb);
        return Arrays.hashCode(new Integer[]{Integer.valueOf(this.zza.hashCode()), Integer.valueOf(this.zzb.hashCode())});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzb);
        return "Key: " + this.zza + " value: " + valueOf;
    }
}
