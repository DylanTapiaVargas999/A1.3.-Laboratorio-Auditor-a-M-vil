package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.io.OutputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzzg extends zzzd {
    private final OutputStream zzg;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzzg(OutputStream outputStream, int i) {
        super(i);
        this.zzg = outputStream;
    }

    private final void zzG() throws IOException {
        this.zzg.write(this.zza, 0, this.zzc);
        this.zzc = 0;
    }

    private final void zzH(int i) throws IOException {
        if (this.zzb - this.zzc < i) {
            zzG();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzI() throws IOException {
        if (this.zzc > 0) {
            zzG();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzJ(byte b) throws IOException {
        if (this.zzc == this.zzb) {
            zzG();
        }
        zzc(b);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzK(int i, boolean z) throws IOException {
        zzH(11);
        zzf(i << 3);
        zzc(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzL(int i, zzyx zzyxVar) throws IOException {
        zzu((i << 3) | 2);
        zzu(zzyxVar.zzd());
        zzyxVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi, com.google.android.gms.internal.gtm.zzyp
    public final void zza(byte[] bArr, int i, int i2) throws IOException {
        zzr(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzh(int i, int i2) throws IOException {
        zzH(14);
        zzf((i << 3) | 5);
        zzd(i2);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzi(int i) throws IOException {
        zzH(4);
        zzd(i);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzj(int i, long j) throws IOException {
        zzH(18);
        zzf((i << 3) | 1);
        zze(j);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzk(long j) throws IOException {
        zzH(8);
        zze(j);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzl(int i, int i2) throws IOException {
        zzH(20);
        zzf(i << 3);
        if (i2 >= 0) {
            zzf(i2);
        } else {
            zzg(i2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzm(int i) throws IOException {
        if (i >= 0) {
            zzu(i);
        } else {
            zzw(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzn(int i, zzadl zzadlVar, zzadx zzadxVar) throws IOException {
        zzu((i << 3) | 2);
        zzu(((zzyh) zzadlVar).zzQ(zzadxVar));
        zzadxVar.zzj(zzadlVar, this.zze);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzo(int i, zzadl zzadlVar) throws IOException {
        zzu(11);
        zzt(2, i);
        zzu(26);
        zzu(zzadlVar.zzY());
        zzadlVar.zzax(this);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzp(int i, zzyx zzyxVar) throws IOException {
        zzu(11);
        zzt(2, i);
        zzL(3, zzyxVar);
        zzu(12);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzq(int i, String str) throws IOException {
        zzu((i << 3) | 2);
        zzx(str);
    }

    public final void zzr(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.zzb;
        int i4 = this.zzc;
        int i5 = i3 - i4;
        if (i5 >= i2) {
            System.arraycopy(bArr, 0, this.zza, i4, i2);
            this.zzc += i2;
        } else {
            System.arraycopy(bArr, 0, this.zza, i4, i5);
            this.zzc = this.zzb;
            this.zzd += i5;
            zzG();
            i2 -= i5;
            if (i2 <= this.zzb) {
                System.arraycopy(bArr, i5, this.zza, 0, i2);
                this.zzc = i2;
            } else {
                this.zzg.write(bArr, i5, i2);
            }
        }
        this.zzd += i2;
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzs(int i, int i2) throws IOException {
        zzu((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzt(int i, int i2) throws IOException {
        zzH(20);
        zzf(i << 3);
        zzf(i2);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzu(int i) throws IOException {
        zzH(5);
        zzf(i);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzv(int i, long j) throws IOException {
        zzH(20);
        zzf(i << 3);
        zzg(j);
    }

    @Override // com.google.android.gms.internal.gtm.zzzi
    public final void zzw(long j) throws IOException {
        zzH(10);
        zzg(j);
    }

    public final void zzx(String str) throws IOException {
        int zzc;
        try {
            int length = str.length() * 3;
            int zzC = zzzi.zzC(length);
            int i = zzC + length;
            int i2 = this.zzb;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int zzb = zzaew.zzb(str, bArr, 0, length);
                zzu(zzb);
                zzr(bArr, 0, zzb);
                return;
            }
            if (i > i2 - this.zzc) {
                zzG();
            }
            int zzC2 = zzzi.zzC(str.length());
            int i3 = this.zzc;
            try {
                if (zzC2 == zzC) {
                    int i4 = i3 + zzC2;
                    this.zzc = i4;
                    int zzb2 = zzaew.zzb(str, this.zza, i4, this.zzb - i4);
                    this.zzc = i3;
                    zzc = (zzb2 - i3) - zzC2;
                    zzf(zzc);
                    this.zzc = zzb2;
                } else {
                    zzc = zzaew.zzc(str);
                    zzf(zzc);
                    this.zzc = zzaew.zzb(str, this.zza, this.zzc, zzc);
                }
                this.zzd += zzc;
            } catch (zzaev e) {
                this.zzd -= this.zzc - i3;
                this.zzc = i3;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new zzzf(e2);
            }
        } catch (zzaev e3) {
            zzE(str, e3);
        }
    }
}
