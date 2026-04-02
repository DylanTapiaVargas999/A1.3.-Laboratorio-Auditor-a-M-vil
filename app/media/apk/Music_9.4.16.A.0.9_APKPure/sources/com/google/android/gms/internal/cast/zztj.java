package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class zztj extends zzsu {
    private static final Logger zzb = Logger.getLogger(zztj.class.getName());
    private static final boolean zzc = zzwd.zzx();
    zztk zza;

    private zztj() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zztj(zzti zztiVar) {
    }

    public static int zzA(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public static int zzw(int i, zzva zzvaVar, zzvk zzvkVar) {
        int zzz = zzz(i << 3);
        return zzz + zzz + ((zzsp) zzvaVar).zzr(zzvkVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzx(zzva zzvaVar, zzvk zzvkVar) {
        int zzr = ((zzsp) zzvaVar).zzr(zzvkVar);
        return zzz(zzr) + zzr;
    }

    public static int zzy(String str) {
        int length;
        try {
            length = zzwf.zzb(str);
        } catch (zzwe unused) {
            length = str.getBytes(zzud.zza).length;
        }
        return zzz(length) + length;
    }

    public static int zzz(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public final void zzB() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzC(String str, zzwe zzweVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzweVar);
        byte[] bytes = str.getBytes(zzud.zza);
        try {
            int length = bytes.length;
            zzt(length);
            zzl(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzth(e);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b) throws IOException;

    public abstract void zzd(int i, boolean z) throws IOException;

    public abstract void zze(int i, zztc zztcVar) throws IOException;

    public abstract void zzf(int i, int i2) throws IOException;

    public abstract void zzg(int i) throws IOException;

    public abstract void zzh(int i, long j) throws IOException;

    public abstract void zzi(long j) throws IOException;

    public abstract void zzj(int i, int i2) throws IOException;

    public abstract void zzk(int i) throws IOException;

    public abstract void zzl(byte[] bArr, int i, int i2) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzm(int i, zzva zzvaVar, zzvk zzvkVar) throws IOException;

    public abstract void zzn(int i, zzva zzvaVar) throws IOException;

    public abstract void zzo(int i, zztc zztcVar) throws IOException;

    public abstract void zzp(int i, String str) throws IOException;

    public abstract void zzr(int i, int i2) throws IOException;

    public abstract void zzs(int i, int i2) throws IOException;

    public abstract void zzt(int i) throws IOException;

    public abstract void zzu(int i, long j) throws IOException;

    public abstract void zzv(long j) throws IOException;
}
