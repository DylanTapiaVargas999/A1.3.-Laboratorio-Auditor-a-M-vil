package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.EnumMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzju {
    public static final zzju zza = new zzju(null, null, 100);
    private final EnumMap zzb;
    private final int zzc;

    /* loaded from: classes.dex */
    public enum zza {
        AD_STORAGE("ad_storage"),
        ANALYTICS_STORAGE("analytics_storage"),
        AD_USER_DATA("ad_user_data"),
        AD_PERSONALIZATION("ad_personalization");
        
        public final String zze;

        zza(String str) {
            this.zze = str;
        }
    }

    public zzju(Boolean bool, Boolean bool2, int i) {
        EnumMap enumMap = new EnumMap(zza.class);
        this.zzb = enumMap;
        enumMap.put((EnumMap) zza.AD_STORAGE, (zza) zza((Boolean) null));
        enumMap.put((EnumMap) zza.ANALYTICS_STORAGE, (zza) zza((Boolean) null));
        this.zzc = i;
    }

    private zzju(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(zza.class);
        this.zzb = enumMap2;
        enumMap2.putAll(enumMap);
        this.zzc = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static char zza(zzjx zzjxVar) {
        if (zzjxVar != null) {
            int ordinal = zzjxVar.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    return ordinal != 3 ? '-' : '1';
                }
                return '0';
            }
            return '+';
        }
        return '-';
    }

    public static zzju zza(Bundle bundle, int i) {
        zza[] zzaVarArr;
        if (bundle == null) {
            return new zzju(null, null, i);
        }
        EnumMap enumMap = new EnumMap(zza.class);
        zzaVarArr = zzjw.STORAGE.zzd;
        for (zza zzaVar : zzaVarArr) {
            enumMap.put((EnumMap) zzaVar, (zza) zza(bundle.getString(zzaVar.zze)));
        }
        return new zzju(enumMap, i);
    }

    public static zzju zza(zzjx zzjxVar, zzjx zzjxVar2, int i) {
        EnumMap enumMap = new EnumMap(zza.class);
        enumMap.put((EnumMap) zza.AD_STORAGE, (zza) zzjxVar);
        enumMap.put((EnumMap) zza.ANALYTICS_STORAGE, (zza) zzjxVar2);
        return new zzju(enumMap, -10);
    }

    public static zzju zza(String str, int i) {
        EnumMap enumMap = new EnumMap(zza.class);
        if (str == null) {
            str = GoogleAnalyticsConstants.EMPTY_LABEL;
        }
        zza[] zza2 = zzjw.STORAGE.zza();
        for (int i2 = 0; i2 < zza2.length; i2++) {
            int i3 = i2 + 2;
            enumMap.put((EnumMap) zza2[i2], (zza) (i3 < str.length() ? zza(str.charAt(i3)) : zzjx.UNINITIALIZED));
        }
        return new zzju(enumMap, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzjx zza(char c) {
        return c != '+' ? c != '0' ? c != '1' ? zzjx.UNINITIALIZED : zzjx.GRANTED : zzjx.DENIED : zzjx.POLICY;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzjx zza(Boolean bool) {
        return bool == null ? zzjx.UNINITIALIZED : bool.booleanValue() ? zzjx.GRANTED : zzjx.DENIED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzjx zza(String str) {
        return str == null ? zzjx.UNINITIALIZED : str.equals("granted") ? zzjx.GRANTED : str.equals("denied") ? zzjx.DENIED : zzjx.UNINITIALIZED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zza(int i) {
        return i != -30 ? i != -20 ? i != -10 ? i != 0 ? i != 30 ? i != 90 ? i != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    public static String zza(Bundle bundle) {
        zza[] zzaVarArr;
        String string;
        zzaVarArr = zzjw.STORAGE.zzd;
        int length = zzaVarArr.length;
        int i = 0;
        while (true) {
            Boolean bool = null;
            if (i >= length) {
                return null;
            }
            zza zzaVar = zzaVarArr[i];
            if (bundle.containsKey(zzaVar.zze) && (string = bundle.getString(zzaVar.zze)) != null) {
                if (string.equals("granted")) {
                    bool = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    bool = Boolean.FALSE;
                }
                if (bool == null) {
                    return string;
                }
            }
            i++;
        }
    }

    public static boolean zza(int i, int i2) {
        if (i == -20 && i2 == -30) {
            return true;
        }
        return (i == -30 && i2 == -20) || i == i2 || i < i2;
    }

    public static zzju zzb(String str) {
        return zza(str, 100);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzb(zzjx zzjxVar) {
        int ordinal = zzjxVar.ordinal();
        if (ordinal != 2) {
            if (ordinal != 3) {
                return null;
            }
            return "granted";
        }
        return "denied";
    }

    public final boolean equals(Object obj) {
        zza[] zzaVarArr;
        if (obj instanceof zzju) {
            zzju zzjuVar = (zzju) obj;
            zzaVarArr = zzjw.STORAGE.zzd;
            for (zza zzaVar : zzaVarArr) {
                if (this.zzb.get(zzaVar) != zzjuVar.zzb.get(zzaVar)) {
                    return false;
                }
            }
            return this.zzc == zzjuVar.zzc;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzc * 17;
        for (zzjx zzjxVar : this.zzb.values()) {
            i = (i * 31) + zzjxVar.hashCode();
        }
        return i;
    }

    public final String toString() {
        zza[] zzaVarArr;
        StringBuilder sb = new StringBuilder("source=");
        sb.append(zza(this.zzc));
        zzaVarArr = zzjw.STORAGE.zzd;
        for (zza zzaVar : zzaVarArr) {
            sb.append(",");
            sb.append(zzaVar.zze);
            sb.append("=");
            zzjx zzjxVar = (zzjx) this.zzb.get(zzaVar);
            if (zzjxVar == null) {
                zzjxVar = zzjx.UNINITIALIZED;
            }
            sb.append(zzjxVar);
        }
        return sb.toString();
    }

    public final int zza() {
        return this.zzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzju zza(com.google.android.gms.measurement.internal.zzju r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<com.google.android.gms.measurement.internal.zzju$zza> r1 = com.google.android.gms.measurement.internal.zzju.zza.class
            r0.<init>(r1)
            com.google.android.gms.measurement.internal.zzjw r1 = com.google.android.gms.measurement.internal.zzjw.STORAGE
            com.google.android.gms.measurement.internal.zzju$zza[] r1 = com.google.android.gms.measurement.internal.zzjw.zza(r1)
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L4d
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.zzb
            java.lang.Object r5 = r5.get(r4)
            com.google.android.gms.measurement.internal.zzjx r5 = (com.google.android.gms.measurement.internal.zzjx) r5
            java.util.EnumMap r6 = r9.zzb
            java.lang.Object r6 = r6.get(r4)
            com.google.android.gms.measurement.internal.zzjx r6 = (com.google.android.gms.measurement.internal.zzjx) r6
            if (r5 != 0) goto L26
            goto L35
        L26:
            if (r6 != 0) goto L29
            goto L45
        L29:
            com.google.android.gms.measurement.internal.zzjx r7 = com.google.android.gms.measurement.internal.zzjx.UNINITIALIZED
            if (r5 != r7) goto L2e
            goto L35
        L2e:
            if (r6 != r7) goto L31
            goto L45
        L31:
            com.google.android.gms.measurement.internal.zzjx r7 = com.google.android.gms.measurement.internal.zzjx.POLICY
            if (r5 != r7) goto L37
        L35:
            r5 = r6
            goto L45
        L37:
            if (r6 != r7) goto L3a
            goto L45
        L3a:
            com.google.android.gms.measurement.internal.zzjx r7 = com.google.android.gms.measurement.internal.zzjx.DENIED
            if (r5 == r7) goto L44
            if (r6 != r7) goto L41
            goto L44
        L41:
            com.google.android.gms.measurement.internal.zzjx r5 = com.google.android.gms.measurement.internal.zzjx.GRANTED
            goto L45
        L44:
            r5 = r7
        L45:
            if (r5 == 0) goto L4a
            r0.put(r4, r5)
        L4a:
            int r3 = r3 + 1
            goto Lf
        L4d:
            com.google.android.gms.measurement.internal.zzju r9 = new com.google.android.gms.measurement.internal.zzju
            r1 = 100
            r9.<init>(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzju.zza(com.google.android.gms.measurement.internal.zzju):com.google.android.gms.measurement.internal.zzju");
    }

    public final boolean zza(zza zzaVar) {
        return ((zzjx) this.zzb.get(zzaVar)) != zzjx.DENIED;
    }

    public final Bundle zzb() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.zzb.entrySet()) {
            String zzb = zzb((zzjx) entry.getValue());
            if (zzb != null) {
                bundle.putString(((zza) entry.getKey()).zze, zzb);
            }
        }
        return bundle;
    }

    public final zzju zzb(zzju zzjuVar) {
        zza[] zzaVarArr;
        EnumMap enumMap = new EnumMap(zza.class);
        zzaVarArr = zzjw.STORAGE.zzd;
        for (zza zzaVar : zzaVarArr) {
            zzjx zzjxVar = (zzjx) this.zzb.get(zzaVar);
            if (zzjxVar == zzjx.UNINITIALIZED) {
                zzjxVar = (zzjx) zzjuVar.zzb.get(zzaVar);
            }
            if (zzjxVar != null) {
                enumMap.put((EnumMap) zzaVar, (zza) zzjxVar);
            }
        }
        return new zzju(enumMap, this.zzc);
    }

    public final zzjx zzc() {
        zzjx zzjxVar = (zzjx) this.zzb.get(zza.AD_STORAGE);
        return zzjxVar == null ? zzjx.UNINITIALIZED : zzjxVar;
    }

    public final boolean zzc(zzju zzjuVar) {
        zza[] zzaVarArr;
        for (zza zzaVar : (zza[]) this.zzb.keySet().toArray(new zza[0])) {
            zzjx zzjxVar = (zzjx) this.zzb.get(zzaVar);
            zzjx zzjxVar2 = (zzjx) zzjuVar.zzb.get(zzaVar);
            zzjx zzjxVar3 = zzjx.DENIED;
            if (zzjxVar == zzjxVar3 && zzjxVar2 != zzjxVar3) {
                return true;
            }
        }
        return false;
    }

    public final zzjx zzd() {
        zzjx zzjxVar = (zzjx) this.zzb.get(zza.ANALYTICS_STORAGE);
        return zzjxVar == null ? zzjx.UNINITIALIZED : zzjxVar;
    }

    public final String zze() {
        int ordinal;
        StringBuilder sb = new StringBuilder("G1");
        for (zza zzaVar : zzjw.STORAGE.zza()) {
            zzjx zzjxVar = (zzjx) this.zzb.get(zzaVar);
            char c = '-';
            if (zzjxVar != null && (ordinal = zzjxVar.ordinal()) != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        c = '0';
                    } else if (ordinal != 3) {
                    }
                }
                c = '1';
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public final String zzf() {
        StringBuilder sb = new StringBuilder("G1");
        for (zza zzaVar : zzjw.STORAGE.zza()) {
            sb.append(zza((zzjx) this.zzb.get(zzaVar)));
        }
        return sb.toString();
    }

    public final boolean zzg() {
        return zza(zza.AD_STORAGE);
    }

    public final boolean zzh() {
        return zza(zza.ANALYTICS_STORAGE);
    }

    public final boolean zzi() {
        for (zzjx zzjxVar : this.zzb.values()) {
            if (zzjxVar != zzjx.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }
}
