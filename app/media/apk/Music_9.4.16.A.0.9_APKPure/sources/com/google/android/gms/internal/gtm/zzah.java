package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.List;
/* loaded from: classes.dex */
public final class zzah extends zzacf implements zzadm {
    private static final zzah zza;
    private int zzd;
    private zzz zzf;
    private byte zzh = 2;
    private zzacn zze = zzacf.zzai();
    private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;

    static {
        zzah zzahVar = new zzah();
        zza = zzahVar;
        zzacf.zzao(zzah.class, zzahVar);
    }

    private zzah() {
    }

    public static zzag zzd() {
        return (zzag) zza.zzZ();
    }

    public static zzah zzf() {
        return zza;
    }

    public static zzah zzg(byte[] bArr, zzabq zzabqVar) throws zzacq {
        return (zzah) zzacf.zzag(zza, bArr, zzabqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzk(zzah zzahVar, String str) {
        str.getClass();
        zzahVar.zzd |= 2;
        zzahVar.zzg = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void zzl(zzah zzahVar, zzz zzzVar) {
        zzzVar.getClass();
        zzahVar.zzf = zzzVar;
        zzahVar.zzd |= 1;
    }

    public final int zza() {
        return this.zze.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.gtm.zzacf
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zzacf.zzal(zza, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001Л\u0002ᐉ\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", zzaf.class, "zzf", "zzg"});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        this.zzh = obj == null ? (byte) 0 : (byte) 1;
                        return null;
                    }
                    return zza;
                }
                return new zzag(null);
            } else {
                return new zzah();
            }
        }
        return Byte.valueOf(this.zzh);
    }

    public final zzz zzc() {
        zzz zzzVar = this.zzf;
        return zzzVar == null ? zzz.zzk() : zzzVar;
    }

    public final String zzh() {
        return this.zzg;
    }

    public final List zzi() {
        return this.zze;
    }

    public final boolean zzm() {
        return (this.zzd & 1) != 0;
    }
}
