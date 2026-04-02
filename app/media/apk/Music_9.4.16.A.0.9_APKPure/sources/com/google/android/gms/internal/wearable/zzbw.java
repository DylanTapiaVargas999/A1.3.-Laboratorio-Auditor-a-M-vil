package com.google.android.gms.internal.wearable;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public abstract class zzbw extends zzbh {
    private static final Logger zzb = Logger.getLogger(zzbw.class.getName());
    private static final boolean zzc = zzew.zzx();
    zzbx zza;

    private zzbw() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzbw(zzbv zzbvVar) {
    }

    public static int zzA(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public static int zzw(int i, zzds zzdsVar, zzed zzedVar) {
        int zzz = zzz(i << 3);
        return zzz + zzz + ((zzba) zzdsVar).zzH(zzedVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzx(zzds zzdsVar, zzed zzedVar) {
        int zzH = ((zzba) zzdsVar).zzH(zzedVar);
        return zzz(zzH) + zzH;
    }

    public static int zzy(String str) {
        int length;
        try {
            length = zzez.zzc(str);
        } catch (zzey unused) {
            length = str.getBytes(zzcv.zza).length;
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
    public final void zzC(String str, zzey zzeyVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzeyVar);
        byte[] bytes = str.getBytes(zzcv.zza);
        try {
            int length = bytes.length;
            zzt(length);
            zzl(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzbu(e);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b) throws IOException;

    public abstract void zzd(int i, boolean z) throws IOException;

    public abstract void zze(int i, zzbp zzbpVar) throws IOException;

    public abstract void zzf(int i, int i2) throws IOException;

    public abstract void zzg(int i) throws IOException;

    public abstract void zzh(int i, long j) throws IOException;

    public abstract void zzi(long j) throws IOException;

    public abstract void zzj(int i, int i2) throws IOException;

    public abstract void zzk(int i) throws IOException;

    public abstract void zzl(byte[] bArr, int i, int i2) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzm(int i, zzds zzdsVar, zzed zzedVar) throws IOException;

    public abstract void zzn(int i, zzds zzdsVar) throws IOException;

    public abstract void zzo(int i, zzbp zzbpVar) throws IOException;

    public abstract void zzp(int i, String str) throws IOException;

    public abstract void zzr(int i, int i2) throws IOException;

    public abstract void zzs(int i, int i2) throws IOException;

    public abstract void zzt(int i) throws IOException;

    public abstract void zzu(int i, long j) throws IOException;

    public abstract void zzv(long j) throws IOException;
}
