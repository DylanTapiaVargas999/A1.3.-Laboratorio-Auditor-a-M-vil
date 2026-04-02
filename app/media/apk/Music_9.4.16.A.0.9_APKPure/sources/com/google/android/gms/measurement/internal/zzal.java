package com.google.android.gms.measurement.internal;

import com.google.android.gms.measurement.internal.zzju;
import java.util.EnumMap;
/* loaded from: classes.dex */
final class zzal {
    private final EnumMap zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzal() {
        this.zza = new EnumMap(zzju.zza.class);
    }

    private zzal(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(zzju.zza.class);
        this.zza = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public static zzal zza(String str) {
        EnumMap enumMap = new EnumMap(zzju.zza.class);
        if (str.length() >= zzju.zza.values().length) {
            int i = 0;
            if (str.charAt(0) == '1') {
                zzju.zza[] values = zzju.zza.values();
                int length = values.length;
                int i2 = 1;
                while (i < length) {
                    enumMap.put((EnumMap) values[i], (zzju.zza) zzao.zza(str.charAt(i2)));
                    i++;
                    i2++;
                }
                return new zzal(enumMap);
            }
        }
        return new zzal();
    }

    public final String toString() {
        char c;
        StringBuilder sb = new StringBuilder("1");
        for (zzju.zza zzaVar : zzju.zza.values()) {
            zzao zzaoVar = (zzao) this.zza.get(zzaVar);
            if (zzaoVar == null) {
                zzaoVar = zzao.UNSET;
            }
            c = zzaoVar.zzl;
            sb.append(c);
        }
        return sb.toString();
    }

    public final zzao zza(zzju.zza zzaVar) {
        zzao zzaoVar = (zzao) this.zza.get(zzaVar);
        return zzaoVar == null ? zzao.UNSET : zzaoVar;
    }

    public final void zza(zzju.zza zzaVar, int i) {
        zzao zzaoVar = zzao.UNSET;
        if (i != -30) {
            if (i != -20) {
                if (i == -10) {
                    zzaoVar = zzao.MANIFEST;
                } else if (i != 0) {
                    if (i == 30) {
                        zzaoVar = zzao.INITIALIZATION;
                    }
                }
            }
            zzaoVar = zzao.API;
        } else {
            zzaoVar = zzao.TCF;
        }
        this.zza.put((EnumMap) zzaVar, (zzju.zza) zzaoVar);
    }

    public final void zza(zzju.zza zzaVar, zzao zzaoVar) {
        this.zza.put((EnumMap) zzaVar, (zzju.zza) zzaoVar);
    }
}
