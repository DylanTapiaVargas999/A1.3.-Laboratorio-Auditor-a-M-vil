package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class zzjr extends zzja {
    private static final Logger zzb = Logger.getLogger(zzjr.class.getName());
    private static final boolean zzc = zzna.zzc();
    zzju zza;

    /* loaded from: classes.dex */
    private static class zza extends zzjr {
        private final byte[] zzb;
        private final int zzc;
        private int zzd;

        zza(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i2) | i2) < 0) {
                throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            this.zzb = bArr;
            this.zzd = 0;
            this.zzc = i2;
        }

        private final void zzc(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.zzb, this.zzd, i2);
                this.zzd += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zzb(this.zzd, this.zzc, i2, (Throwable) e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final int zza() {
            return this.zzc - this.zzd;
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(byte b) throws IOException {
            int i = this.zzd;
            try {
                int i2 = i + 1;
                try {
                    this.zzb[i] = b;
                    this.zzd = i2;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    i = i2;
                    throw new zzb(i, this.zzc, 1, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(int i) throws IOException {
            int i2 = this.zzd;
            try {
                byte[] bArr = this.zzb;
                bArr[i2] = (byte) i;
                bArr[i2 + 1] = (byte) (i >> 8);
                bArr[i2 + 2] = (byte) (i >> 16);
                bArr[i2 + 3] = i >> 24;
                this.zzd = i2 + 4;
            } catch (IndexOutOfBoundsException e) {
                throw new zzb(i2, this.zzc, 4, (Throwable) e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(int i, int i2) throws IOException {
            zzc(i, 5);
            zza(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(int i, long j) throws IOException {
            zzc(i, 1);
            zza(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(int i, zziz zzizVar) throws IOException {
            zzc(i, 2);
            zza(zzizVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(int i, zzlr zzlrVar) throws IOException {
            zzc(1, 3);
            zzd(2, i);
            zzc(3, 2);
            zza(zzlrVar);
            zzc(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        final void zza(int i, zzlr zzlrVar, zzmj zzmjVar) throws IOException {
            zzc(i, 2);
            zzc(((zziq) zzlrVar).zza(zzmjVar));
            zzmjVar.zza((zzmj) zzlrVar, (zznq) this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(int i, String str) throws IOException {
            zzc(i, 2);
            zza(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(int i, boolean z) throws IOException {
            zzc(i, 0);
            zza(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(long j) throws IOException {
            int i = this.zzd;
            try {
                byte[] bArr = this.zzb;
                bArr[i] = (byte) j;
                bArr[i + 1] = (byte) (j >> 8);
                bArr[i + 2] = (byte) (j >> 16);
                bArr[i + 3] = (byte) (j >> 24);
                bArr[i + 4] = (byte) (j >> 32);
                bArr[i + 5] = (byte) (j >> 40);
                bArr[i + 6] = (byte) (j >> 48);
                bArr[i + 7] = (byte) (j >> 56);
                this.zzd = i + 8;
            } catch (IndexOutOfBoundsException e) {
                throw new zzb(i, this.zzc, 8, (Throwable) e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(zziz zzizVar) throws IOException {
            zzc(zzizVar.zzb());
            zzizVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(zzlr zzlrVar) throws IOException {
            zzc(zzlrVar.zzcf());
            zzlrVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zza(String str) throws IOException {
            int i = this.zzd;
            try {
                int zzj = zzjr.zzj(str.length() * 3);
                int zzj2 = zzjr.zzj(str.length());
                if (zzj2 != zzj) {
                    zzc(zzne.zza(str));
                    this.zzd = zzne.zza(str, this.zzb, this.zzd, zza());
                    return;
                }
                int i2 = i + zzj2;
                this.zzd = i2;
                int zza = zzne.zza(str, this.zzb, i2, zza());
                this.zzd = i;
                zzc((zza - i) - zzj2);
                this.zzd = zza;
            } catch (zzni e) {
                this.zzd = i;
                zza(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzja
        public final void zza(byte[] bArr, int i, int i2) throws IOException {
            zzc(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zzb(int i) throws IOException {
            if (i >= 0) {
                zzc(i);
            } else {
                zzb(i);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zzb(int i, int i2) throws IOException {
            zzc(i, 0);
            zzb(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zzb(int i, long j) throws IOException {
            zzc(i, 0);
            zzb(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zzb(int i, zziz zzizVar) throws IOException {
            zzc(1, 3);
            zzd(2, i);
            zza(3, zzizVar);
            zzc(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zzb(long j) throws IOException {
            int i;
            int i2;
            int i3 = this.zzd;
            if (!zzjr.zzc || zza() < 10) {
                while ((j & (-128)) != 0) {
                    try {
                        i2 = i3 + 1;
                    } catch (IndexOutOfBoundsException e) {
                        e = e;
                    }
                    try {
                        this.zzb[i3] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i3 = i2;
                    } catch (IndexOutOfBoundsException e2) {
                        e = e2;
                        i3 = i2;
                        throw new zzb(i3, this.zzc, 1, (Throwable) e);
                    }
                }
                i = i3 + 1;
                try {
                    this.zzb[i3] = (byte) j;
                } catch (IndexOutOfBoundsException e3) {
                    e = e3;
                    i3 = i;
                    throw new zzb(i3, this.zzc, 1, (Throwable) e);
                }
            } else {
                while ((j & (-128)) != 0) {
                    zzna.zza(this.zzb, i3, (byte) (((int) j) | 128));
                    j >>>= 7;
                    i3++;
                }
                i = i3 + 1;
                zzna.zza(this.zzb, i3, (byte) j);
            }
            this.zzd = i;
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zzb(byte[] bArr, int i, int i2) throws IOException {
            zzc(i2);
            zzc(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zzc(int i) throws IOException {
            int i2;
            int i3 = this.zzd;
            while ((i & (-128)) != 0) {
                try {
                    i2 = i3 + 1;
                    try {
                        this.zzb[i3] = (byte) (i | 128);
                        i >>>= 7;
                        i3 = i2;
                    } catch (IndexOutOfBoundsException e) {
                        e = e;
                        i3 = i2;
                        throw new zzb(i3, this.zzc, 1, (Throwable) e);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    throw new zzb(i3, this.zzc, 1, (Throwable) e);
                }
            }
            i2 = i3 + 1;
            this.zzb[i3] = (byte) i;
            this.zzd = i2;
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zzc(int i, int i2) throws IOException {
            zzc((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzjr
        public final void zzd(int i, int i2) throws IOException {
            zzc(i, 0);
            zzc(i2);
        }
    }

    /* loaded from: classes.dex */
    public static class zzb extends IOException {
        zzb() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        zzb(int i, int i2, int i3, Throwable th) {
            this(i, i2, i3, th);
        }

        private zzb(long j, long j2, int i, Throwable th) {
            this(String.format(Locale.US, "Pos: %d, limit: %d, len: %d", Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i)), th);
        }

        private zzb(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }

        zzb(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    private zzjr() {
    }

    public static int zza(double d) {
        return 8;
    }

    public static int zza(float f) {
        return 4;
    }

    public static int zza(int i, double d) {
        return zzj(i << 3) + 8;
    }

    public static int zza(int i, float f) {
        return zzj(i << 3) + 4;
    }

    public static int zza(int i, zzkz zzkzVar) {
        return (zzj(8) << 1) + zzj(2, i) + zzb(3, zzkzVar);
    }

    public static int zza(zzkz zzkzVar) {
        int zza2 = zzkzVar.zza();
        return zzj(zza2) + zza2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(zzlr zzlrVar, zzmj zzmjVar) {
        int zza2 = ((zziq) zzlrVar).zza(zzmjVar);
        return zzj(zza2) + zza2;
    }

    public static int zza(boolean z) {
        return 1;
    }

    public static int zza(byte[] bArr) {
        int length = bArr.length;
        return zzj(length) + length;
    }

    public static int zzb(int i, zzkz zzkzVar) {
        int zzj = zzj(i << 3);
        int zza2 = zzkzVar.zza();
        return zzj + zzj(zza2) + zza2;
    }

    public static int zzb(int i, zzlr zzlrVar) {
        return (zzj(8) << 1) + zzj(2, i) + zzj(24) + zzc(zzlrVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public static int zzb(int i, zzlr zzlrVar, zzmj zzmjVar) {
        return (zzj(i << 3) << 1) + ((zziq) zzlrVar).zza(zzmjVar);
    }

    public static int zzb(int i, String str) {
        return zzj(i << 3) + zzb(str);
    }

    public static int zzb(int i, boolean z) {
        return zzj(i << 3) + 1;
    }

    public static int zzb(zziz zzizVar) {
        int zzb2 = zzizVar.zzb();
        return zzj(zzb2) + zzb2;
    }

    @Deprecated
    public static int zzb(zzlr zzlrVar) {
        return zzlrVar.zzcf();
    }

    public static int zzb(String str) {
        int length;
        try {
            length = zzne.zza(str);
        } catch (zzni unused) {
            length = str.getBytes(zzkk.zza).length;
        }
        return zzj(length) + length;
    }

    public static zzjr zzb(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public static int zzc(int i, long j) {
        return zzj(i << 3) + 8;
    }

    public static int zzc(int i, zziz zzizVar) {
        int zzj = zzj(i << 3);
        int zzb2 = zzizVar.zzb();
        return zzj + zzj(zzb2) + zzb2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzc(int i, zzlr zzlrVar, zzmj zzmjVar) {
        return zzj(i << 3) + zza(zzlrVar, zzmjVar);
    }

    public static int zzc(long j) {
        return 8;
    }

    public static int zzc(zzlr zzlrVar) {
        int zzcf = zzlrVar.zzcf();
        return zzj(zzcf) + zzcf;
    }

    public static int zzd(int i) {
        return zzg(i);
    }

    public static int zzd(int i, long j) {
        return zzj(i << 3) + zzg(j);
    }

    public static int zzd(int i, zziz zzizVar) {
        return (zzj(8) << 1) + zzj(2, i) + zzc(3, zzizVar);
    }

    public static int zzd(long j) {
        return zzg(j);
    }

    public static int zze(int i) {
        return 4;
    }

    public static int zze(int i, int i2) {
        return zzj(i << 3) + zzg(i2);
    }

    public static int zze(int i, long j) {
        return zzj(i << 3) + 8;
    }

    public static int zze(long j) {
        return 8;
    }

    public static int zzf(int i) {
        return zzg(i);
    }

    public static int zzf(int i, int i2) {
        return zzj(i << 3) + 4;
    }

    public static int zzf(int i, long j) {
        return zzj(i << 3) + zzg(zzi(j));
    }

    public static int zzf(long j) {
        return zzg(zzi(j));
    }

    public static int zzg(int i) {
        return 4;
    }

    public static int zzg(int i, int i2) {
        return zzj(i << 3) + zzg(i2);
    }

    public static int zzg(int i, long j) {
        return zzj(i << 3) + zzg(j);
    }

    public static int zzg(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int zzh(int i) {
        return zzj(zzl(i));
    }

    public static int zzh(int i, int i2) {
        return zzj(i << 3) + 4;
    }

    public static int zzi(int i) {
        return zzj(i << 3);
    }

    public static int zzi(int i, int i2) {
        return zzj(i << 3) + zzj(zzl(i2));
    }

    private static long zzi(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int zzj(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int zzj(int i, int i2) {
        return zzj(i << 3) + zzj(i2);
    }

    private static int zzl(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public abstract int zza();

    public abstract void zza(byte b) throws IOException;

    public abstract void zza(int i) throws IOException;

    public abstract void zza(int i, int i2) throws IOException;

    public abstract void zza(int i, long j) throws IOException;

    public abstract void zza(int i, zziz zzizVar) throws IOException;

    public abstract void zza(int i, zzlr zzlrVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zza(int i, zzlr zzlrVar, zzmj zzmjVar) throws IOException;

    public abstract void zza(int i, String str) throws IOException;

    public abstract void zza(int i, boolean z) throws IOException;

    public abstract void zza(long j) throws IOException;

    public abstract void zza(zziz zzizVar) throws IOException;

    public abstract void zza(zzlr zzlrVar) throws IOException;

    public abstract void zza(String str) throws IOException;

    final void zza(String str, zzni zzniVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzniVar);
        byte[] bytes = str.getBytes(zzkk.zza);
        try {
            zzc(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzb(e);
        }
    }

    public final void zzb() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzb(double d) throws IOException {
        zza(Double.doubleToRawLongBits(d));
    }

    public final void zzb(float f) throws IOException {
        zza(Float.floatToRawIntBits(f));
    }

    public abstract void zzb(int i) throws IOException;

    public final void zzb(int i, double d) throws IOException {
        zza(i, Double.doubleToRawLongBits(d));
    }

    public final void zzb(int i, float f) throws IOException {
        zza(i, Float.floatToRawIntBits(f));
    }

    public abstract void zzb(int i, int i2) throws IOException;

    public abstract void zzb(int i, long j) throws IOException;

    public abstract void zzb(int i, zziz zzizVar) throws IOException;

    public abstract void zzb(long j) throws IOException;

    public final void zzb(boolean z) throws IOException {
        zza(z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzb(byte[] bArr, int i, int i2) throws IOException;

    public abstract void zzc(int i) throws IOException;

    public abstract void zzc(int i, int i2) throws IOException;

    public abstract void zzd(int i, int i2) throws IOException;

    public final void zzh(int i, long j) throws IOException {
        zzb(i, zzi(j));
    }

    public final void zzh(long j) throws IOException {
        zzb(zzi(j));
    }

    public final void zzk(int i) throws IOException {
        zzc(zzl(i));
    }

    public final void zzk(int i, int i2) throws IOException {
        zzd(i, zzl(i2));
    }
}
