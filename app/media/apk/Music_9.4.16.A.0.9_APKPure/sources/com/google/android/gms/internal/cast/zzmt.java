package com.google.android.gms.internal.cast;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class zzmt extends zztx implements zzvb {
    private static final zzmt zzb;
    private int zzd;
    private zzmz zze;
    private zzph zzf;
    private zzuc zzg = zztx.zzD();
    private zzua zzh = zztx.zzB();

    static {
        zzmt zzmtVar = new zzmt();
        zzb = zzmtVar;
        zztx.zzJ(zzmt.class, zzmtVar);
    }

    private zzmt() {
    }

    public static zzms zza() {
        return (zzms) zzb.zzy();
    }

    public static /* synthetic */ void zzd(zzmt zzmtVar, Iterable iterable) {
        zzua zzuaVar = zzmtVar.zzh;
        if (!zzuaVar.zzc()) {
            int size = zzuaVar.size();
            zzmtVar.zzh = zzuaVar.zzg(size == 0 ? 10 : size + size);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzmtVar.zzh.zzh(((zzml) it.next()).zza());
        }
    }

    public static /* synthetic */ void zze(zzmt zzmtVar, zzmz zzmzVar) {
        zzmzVar.getClass();
        zzmtVar.zze = zzmzVar;
        zzmtVar.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.cast.zztx
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 == 2) {
                return zztx.zzG(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ࠞ", new Object[]{"zzd", "zze", "zzf", "zzg", zzpd.class, "zzh", zzml.zzb()});
            } else if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return null;
                    }
                    return zzb;
                }
                return new zzms(null);
            } else {
                return new zzmt();
            }
        }
        return (byte) 1;
    }
}
