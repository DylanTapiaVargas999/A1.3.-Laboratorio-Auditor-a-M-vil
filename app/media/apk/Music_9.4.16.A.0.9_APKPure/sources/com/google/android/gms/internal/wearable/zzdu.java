package com.google.android.gms.internal.wearable;

import com.sonyericsson.music.common.SettingsStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzdu {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zza(zzds zzdsVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        zzd(zzdsVar, sb, 0);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzb(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                zzb(sb, i, str, obj2);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                zzb(sb, i, str, entry);
            }
        } else {
            sb.append('\n');
            zzc(i, sb);
            if (!str.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Character.toLowerCase(str.charAt(0)));
                for (int i2 = 1; i2 < str.length(); i2++) {
                    char charAt = str.charAt(i2);
                    if (Character.isUpperCase(charAt)) {
                        sb2.append("_");
                    }
                    sb2.append(Character.toLowerCase(charAt));
                }
                str = sb2.toString();
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                sb.append(zzen.zza(new zzbn(((String) obj).getBytes(zzcv.zza))));
                sb.append('\"');
            } else if (obj instanceof zzbp) {
                sb.append(": \"");
                sb.append(zzen.zza((zzbp) obj));
                sb.append('\"');
            } else if (obj instanceof zzco) {
                sb.append(" {");
                zzd((zzco) obj, sb, i + 2);
                sb.append("\n");
                zzc(i, sb);
                sb.append("}");
            } else if (!(obj instanceof Map.Entry)) {
                sb.append(": ");
                sb.append(obj);
            } else {
                int i3 = i + 2;
                sb.append(" {");
                Map.Entry entry2 = (Map.Entry) obj;
                zzb(sb, i3, "key", entry2.getKey());
                zzb(sb, i3, SettingsStore.Preferences.Columns.VALUE, entry2.getValue());
                sb.append("\n");
                zzc(i, sb);
                sb.append("}");
            }
        }
    }

    private static void zzc(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(zza, 0, i2);
            i -= i2;
        }
    }

    private static void zzd(zzds zzdsVar, StringBuilder sb, int i) {
        int i2;
        Object obj;
        Method method;
        String substring;
        Object zzW;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzdsVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i3 = 0;
        while (true) {
            i2 = 3;
            if (i3 >= length) {
                break;
            }
            Method method3 = declaredMethods[i3];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i3++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring2 = ((String) entry.getKey()).substring(i2);
            if (substring2.endsWith("List") && !substring2.endsWith("OrBuilderList") && !substring2.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                substring = substring2.substring(0, substring2.length() - 4);
                zzW = zzco.zzW(method2, zzdsVar, new Object[0]);
            } else if (!substring2.endsWith("Map") || substring2.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set".concat(substring2)) && (!substring2.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring2.substring(0, substring2.length() - 5)))))) {
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has".concat(substring2));
                    if (method4 != null) {
                        Object zzW2 = zzco.zzW(method4, zzdsVar, new Object[0]);
                        if (method5 != null) {
                            if (!((Boolean) zzco.zzW(method5, zzdsVar, new Object[0])).booleanValue()) {
                            }
                            zzb(sb, i, substring2, zzW2);
                        } else if (zzW2 instanceof Boolean) {
                            if (!((Boolean) zzW2).booleanValue()) {
                            }
                            zzb(sb, i, substring2, zzW2);
                        } else if (zzW2 instanceof Integer) {
                            if (((Integer) zzW2).intValue() == 0) {
                            }
                            zzb(sb, i, substring2, zzW2);
                        } else if (zzW2 instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) zzW2).floatValue()) == 0) {
                            }
                            zzb(sb, i, substring2, zzW2);
                        } else if (zzW2 instanceof Double) {
                            if (Double.doubleToRawLongBits(((Double) zzW2).doubleValue()) == 0) {
                            }
                            zzb(sb, i, substring2, zzW2);
                        } else {
                            if (zzW2 instanceof String) {
                                obj = GoogleAnalyticsConstants.EMPTY_LABEL;
                            } else if (zzW2 instanceof zzbp) {
                                obj = zzbp.zzb;
                            } else if (zzW2 instanceof zzds) {
                                if (zzW2 == ((zzds) zzW2).zzaf()) {
                                }
                                zzb(sb, i, substring2, zzW2);
                            } else {
                                if ((zzW2 instanceof Enum) && ((Enum) zzW2).ordinal() == 0) {
                                }
                                zzb(sb, i, substring2, zzW2);
                            }
                            if (zzW2.equals(obj)) {
                            }
                            zzb(sb, i, substring2, zzW2);
                        }
                    }
                }
                i2 = 3;
            } else {
                substring = substring2.substring(0, substring2.length() - 3);
                zzW = zzco.zzW(method, zzdsVar, new Object[0]);
            }
            zzb(sb, i, substring, zzW);
            i2 = 3;
        }
        if (zzdsVar instanceof zzcl) {
            Iterator zze = ((zzcl) zzdsVar).zzb.zze();
            if (zze.hasNext()) {
                zzcm zzcmVar = (zzcm) ((Map.Entry) zze.next()).getKey();
                throw null;
            }
        }
        zzeq zzeqVar = ((zzco) zzdsVar).zzc;
        if (zzeqVar != null) {
            zzeqVar.zzi(sb, i);
        }
    }
}
