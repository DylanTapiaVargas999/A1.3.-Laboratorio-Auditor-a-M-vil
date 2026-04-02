package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class zzvx {
    private static final zzvx zza = new zzvx(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzvx() {
        this(0, new int[8], new Object[8], true);
    }

    private zzvx(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = 0;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzvx zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzvx zze(zzvx zzvxVar, zzvx zzvxVar2) {
        int i = zzvxVar.zzb;
        int i2 = zzvxVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzvxVar.zzc, 0);
        System.arraycopy(zzvxVar2.zzc, 0, copyOf, 0, 0);
        Object[] copyOf2 = Arrays.copyOf(zzvxVar.zzd, 0);
        System.arraycopy(zzvxVar2.zzd, 0, copyOf2, 0, 0);
        return new zzvx(0, copyOf, copyOf2, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zzvx)) {
            zzvx zzvxVar = (zzvx) obj;
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return 506991;
    }

    public final int zza() {
        int i = this.zze;
        if (i == -1) {
            this.zze = 0;
            return 0;
        }
        return i;
    }

    public final int zzb() {
        int i = this.zze;
        if (i == -1) {
            this.zze = 0;
            return 0;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzvx zzd(zzvx zzvxVar) {
        if (zzvxVar.equals(zza)) {
            return this;
        }
        if (this.zzf) {
            int[] iArr = this.zzc;
            int length = iArr.length;
            System.arraycopy(zzvxVar.zzc, 0, iArr, 0, 0);
            System.arraycopy(zzvxVar.zzd, 0, this.zzd, 0, 0);
            this.zzb = 0;
            return this;
        }
        throw new UnsupportedOperationException();
    }

    public final void zzf() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzg(StringBuilder sb, int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzh(zzwi zzwiVar) throws IOException {
    }
}
