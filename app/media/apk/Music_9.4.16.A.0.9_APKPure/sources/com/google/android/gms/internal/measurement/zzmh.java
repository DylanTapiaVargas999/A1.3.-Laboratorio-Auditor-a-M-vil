package com.google.android.gms.internal.measurement;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzmh implements zzlp {
    private final zzlr zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmh(zzlr zzlrVar, String str, Object[] objArr) {
        this.zza = zzlrVar;
        this.zzb = str;
        this.zzc = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.zzd = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char charAt2 = str.charAt(i3);
            if (charAt2 < 55296) {
                this.zzd = i | (charAt2 << i2);
                return;
            }
            i |= (charAt2 & 8191) << i2;
            i2 += 13;
            i3 = i4;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlp
    public final zzlr zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzlp
    public final zzmc zzb() {
        int i = this.zzd;
        return (i & 1) != 0 ? zzmc.PROTO2 : (i & 4) == 4 ? zzmc.EDITIONS : zzmc.PROTO3;
    }

    @Override // com.google.android.gms.internal.measurement.zzlp
    public final boolean zzc() {
        return (this.zzd & 2) == 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzd() {
        return this.zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object[] zze() {
        return this.zzc;
    }
}
