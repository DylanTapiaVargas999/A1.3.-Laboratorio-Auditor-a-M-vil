package com.google.android.gms.internal.measurement;

import com.sonyericsson.music.common.SettingsStore;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzls {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zza(zzlr zzlrVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        zza(zzlrVar, sb, 0);
        return sb.toString();
    }

    private static void zza(int i, StringBuilder sb) {
        while (i > 0) {
            char[] cArr = zza;
            int length = i > cArr.length ? cArr.length : i;
            sb.append(cArr, 0, length);
            i -= length;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x020d, code lost:
        if (((java.lang.Boolean) com.google.android.gms.internal.measurement.zzki.zza(r13, r19, new java.lang.Object[0])).booleanValue() != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0164, code lost:
        if (r5.containsKey("get" + r9.substring(0, r9.length() - 5)) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0193, code lost:
        if (((java.lang.Boolean) r7).booleanValue() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a1, code lost:
        if (((java.lang.Integer) r7).intValue() == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b3, code lost:
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ca, code lost:
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01e0, code lost:
        if (r7.equals(r13) == false) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zza(com.google.android.gms.internal.measurement.zzlr r19, java.lang.StringBuilder r20, int r21) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzls.zza(com.google.android.gms.internal.measurement.zzlr, java.lang.StringBuilder, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                zza(sb, i, str, obj2);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                zza(sb, i, str, entry);
            }
        } else {
            sb.append('\n');
            zza(i, sb);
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
                sb.append(zzmv.zza(zziz.zza((String) obj)));
                sb.append('\"');
            } else if (obj instanceof zziz) {
                sb.append(": \"");
                sb.append(zzmv.zza((zziz) obj));
                sb.append('\"');
            } else if (obj instanceof zzki) {
                sb.append(" {");
                zza((zzki) obj, sb, i + 2);
                sb.append("\n");
                zza(i, sb);
                sb.append("}");
            } else if (!(obj instanceof Map.Entry)) {
                sb.append(": ");
                sb.append(obj);
            } else {
                sb.append(" {");
                Map.Entry entry2 = (Map.Entry) obj;
                int i3 = i + 2;
                zza(sb, i3, "key", entry2.getKey());
                zza(sb, i3, SettingsStore.Preferences.Columns.VALUE, entry2.getValue());
                sb.append("\n");
                zza(i, sb);
                sb.append("}");
            }
        }
    }
}
