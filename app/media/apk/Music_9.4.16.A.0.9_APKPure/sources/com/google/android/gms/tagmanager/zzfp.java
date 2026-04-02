package com.google.android.gms.tagmanager;

import android.util.Log;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class zzfp {
    private static final Long zza = new Long(0);
    private static final Double zzb = new Double(0.0d);
    private static final zzfo zzc = zzfo.zzd(0);
    private static final String zzd;
    private static final Boolean zze;
    private static final com.google.android.gms.internal.gtm.zzap zzf;

    static {
        String str = new String(GoogleAnalyticsConstants.EMPTY_LABEL);
        zzd = str;
        zze = new Boolean(false);
        new ArrayList(0);
        new HashMap();
        zzf = zzb(str);
    }

    public static com.google.android.gms.internal.gtm.zzap zza() {
        return zzf;
    }

    public static com.google.android.gms.internal.gtm.zzap zzb(Object obj) {
        String obj2;
        com.google.android.gms.internal.gtm.zzak zzg = com.google.android.gms.internal.gtm.zzap.zzg();
        zzg.zzt(1);
        if (obj instanceof com.google.android.gms.internal.gtm.zzap) {
            return (com.google.android.gms.internal.gtm.zzap) obj;
        }
        boolean z = false;
        if (!(obj instanceof String)) {
            if (obj instanceof List) {
                zzg.zzt(2);
                List<Object> list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                boolean z2 = false;
                for (Object obj3 : list) {
                    com.google.android.gms.internal.gtm.zzap zzb2 = zzb(obj3);
                    com.google.android.gms.internal.gtm.zzap zzapVar = zzf;
                    if (zzb2 == zzapVar) {
                        return zzapVar;
                    }
                    z2 = z2 || zzb2.zzN();
                    arrayList.add(zzb2);
                }
                zzg.zzj();
                zzg.zzb(arrayList);
                z = z2;
            } else if (obj instanceof Map) {
                zzg.zzt(3);
                Set<Map.Entry> entrySet = ((Map) obj).entrySet();
                ArrayList arrayList2 = new ArrayList(entrySet.size());
                ArrayList arrayList3 = new ArrayList(entrySet.size());
                boolean z3 = false;
                for (Map.Entry entry : entrySet) {
                    com.google.android.gms.internal.gtm.zzap zzb3 = zzb(entry.getKey());
                    com.google.android.gms.internal.gtm.zzap zzb4 = zzb(entry.getValue());
                    com.google.android.gms.internal.gtm.zzap zzapVar2 = zzf;
                    if (zzb3 == zzapVar2 || zzb4 == zzapVar2) {
                        return zzapVar2;
                    }
                    z3 = z3 || zzb3.zzN() || zzb4.zzN();
                    arrayList2.add(zzb3);
                    arrayList3.add(zzb4);
                }
                zzg.zzk();
                zzg.zzc(arrayList2);
                zzg.zzl();
                zzg.zzd(arrayList3);
                z = z3;
            } else if (zzq(obj)) {
                zzg.zzt(1);
                obj2 = obj.toString();
            } else if (zzr(obj)) {
                zzg.zzt(6);
                zzg.zzq(zzo(obj));
            } else if (!(obj instanceof Boolean)) {
                Log.e("GoogleTagManager", "Converting to Value from unknown object type: ".concat(String.valueOf(obj == null ? "null" : obj.getClass().toString())));
                return zzf;
            } else {
                zzg.zzt(8);
                zzg.zzn(((Boolean) obj).booleanValue());
            }
            zzg.zzo(z);
            return (com.google.android.gms.internal.gtm.zzap) zzg.zzD();
        }
        zzg.zzt(1);
        obj2 = (String) obj;
        zzg.zzs(obj2);
        zzg.zzo(z);
        return (com.google.android.gms.internal.gtm.zzap) zzg.zzD();
    }

    public static zzfo zzc() {
        return zzc;
    }

    public static zzfo zzd(Object obj) {
        return obj instanceof zzfo ? (zzfo) obj : zzr(obj) ? zzfo.zzd(zzo(obj)) : zzq(obj) ? zzfo.zzc(Double.valueOf(zzn(obj))) : zzp(zzm(obj));
    }

    public static Boolean zze() {
        return zze;
    }

    public static Boolean zzf(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        String zzm = zzm(obj);
        return "true".equalsIgnoreCase(zzm) ? Boolean.TRUE : "false".equalsIgnoreCase(zzm) ? Boolean.FALSE : zze;
    }

    public static Long zzi() {
        return zza;
    }

    public static Long zzj(Object obj) {
        long zzb2;
        if (zzr(obj)) {
            zzb2 = zzo(obj);
        } else {
            zzfo zzp = zzp(zzm(obj));
            if (zzp == zzc) {
                return zza;
            }
            zzb2 = zzp.zzb();
        }
        return Long.valueOf(zzb2);
    }

    public static Object zzk(com.google.android.gms.internal.gtm.zzap zzapVar) {
        String concat;
        if (zzapVar == null) {
            return null;
        }
        switch (zzapVar.zzO()) {
            case 1:
                return zzapVar.zzp();
            case 2:
                ArrayList arrayList = new ArrayList(zzapVar.zza());
                for (com.google.android.gms.internal.gtm.zzap zzapVar2 : zzapVar.zzr()) {
                    Object zzk = zzk(zzapVar2);
                    if (zzk == null) {
                        return null;
                    }
                    arrayList.add(zzk);
                }
                return arrayList;
            case 3:
                if (zzapVar.zzc() == zzapVar.zzd()) {
                    HashMap hashMap = new HashMap(zzapVar.zzd());
                    for (int i = 0; i < zzapVar.zzc(); i++) {
                        Object zzk2 = zzk(zzapVar.zzk(i));
                        Object zzk3 = zzk(zzapVar.zzl(i));
                        if (zzk2 == null || zzk3 == null) {
                            return null;
                        }
                        hashMap.put(zzk2, zzk3);
                    }
                    return hashMap;
                }
                concat = "Converting an invalid value to object: ".concat(zzapVar.toString());
                break;
            case 4:
                concat = "Trying to convert a macro reference to object";
                break;
            case 5:
                concat = "Trying to convert a function id to object";
                break;
            case 6:
                return Long.valueOf(zzapVar.zzf());
            case 7:
                StringBuilder sb = new StringBuilder();
                for (com.google.android.gms.internal.gtm.zzap zzapVar3 : zzapVar.zzs()) {
                    String zzm = zzm(zzk(zzapVar3));
                    if (zzm == zzd) {
                        return null;
                    }
                    sb.append(zzm);
                }
                return sb.toString();
            default:
                return Boolean.valueOf(zzapVar.zzM());
        }
        Log.e("GoogleTagManager", concat);
        return null;
    }

    public static String zzl() {
        return zzd;
    }

    public static String zzm(Object obj) {
        return obj == null ? zzd : obj.toString();
    }

    private static double zzn(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        Log.e("GoogleTagManager", "getDouble received non-Number");
        return 0.0d;
    }

    private static long zzo(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        Log.e("GoogleTagManager", "getInt64 received non-Number");
        return 0L;
    }

    private static zzfo zzp(String str) {
        try {
            return zzfo.zze(str);
        } catch (NumberFormatException unused) {
            Log.e("GoogleTagManager", "Failed to convert '" + str + "' to a number.");
            return zzc;
        }
    }

    private static boolean zzq(Object obj) {
        if ((obj instanceof Double) || (obj instanceof Float)) {
            return true;
        }
        return (obj instanceof zzfo) && ((zzfo) obj).zzf();
    }

    private static boolean zzr(Object obj) {
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return true;
        }
        return (obj instanceof zzfo) && ((zzfo) obj).zzg();
    }
}
