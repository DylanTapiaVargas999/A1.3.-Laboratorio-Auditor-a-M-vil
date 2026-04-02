package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.Supplier;
/* loaded from: classes.dex */
final class zzhg extends zzif {
    private final Context zza;
    private final Supplier zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhg(Context context, Supplier supplier) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.zza = context;
        this.zzb = supplier;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzif) {
            zzif zzifVar = (zzif) obj;
            if (this.zza.equals(zzifVar.zza())) {
                Supplier supplier = this.zzb;
                Supplier zzb = zzifVar.zzb();
                if (supplier != null ? supplier.equals(zzb) : zzb == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        Supplier supplier = this.zzb;
        return hashCode ^ (supplier == null ? 0 : supplier.hashCode());
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zza);
        String valueOf2 = String.valueOf(this.zzb);
        return "FlagsContext{context=" + valueOf + ", hermeticFileOverrides=" + valueOf2 + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzif
    public final Context zza() {
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzif
    public final Supplier zzb() {
        return this.zzb;
    }
}
