package o0;

import java.util.ArrayList;
import java.util.Iterator;
import u0.h;
/* loaded from: classes.dex */
public final class d extends o0.a {

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f1127a;

        /* renamed from: b  reason: collision with root package name */
        public long f1128b;

        /* renamed from: c  reason: collision with root package name */
        public long f1129c;

        /* renamed from: d  reason: collision with root package name */
        public int f1130d;

        /* renamed from: e  reason: collision with root package name */
        public String f1131e;

        /* renamed from: f  reason: collision with root package name */
        public String f1132f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f1133g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f1134h;

        /* renamed from: i  reason: collision with root package name */
        public String f1135i;
    }

    public static int c(String str) {
        int i2;
        int i3;
        try {
            int i4 = 4;
            if (str.charAt(1) == 'r') {
                i2 = 4;
            } else {
                i2 = 0;
            }
            if (str.charAt(2) == 'w') {
                i2 += 2;
            }
            if (str.charAt(3) == 'x') {
                i2++;
            }
            int i5 = (i2 * 100) + 0;
            if (str.charAt(4) == 'r') {
                i3 = 4;
            } else {
                i3 = 0;
            }
            if (str.charAt(5) == 'w') {
                i3 += 2;
            }
            if (str.charAt(6) == 'x') {
                i3++;
            }
            int i6 = (i3 * 10) + i5;
            if (str.charAt(7) != 'r') {
                i4 = 0;
            }
            if (str.charAt(8) == 'w') {
                i4 += 2;
            }
            if (str.charAt(9) == 'x') {
                i4++;
            }
            return i6 + i4;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static boolean d(n0.a aVar, ArrayList arrayList, String str, int i2, boolean z2) {
        String[] h2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (!o0.a.b()) {
            return f(aVar, arrayList, str, i2, z2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(o0.a.a());
        sb.append(" ls -l");
        if ((i2 & 1) == 1) {
            sb.append("d");
        }
        if ((i2 & 2) == 2) {
            sb.append("L");
        }
        if ((i2 & 4) == 4) {
            sb.append("A");
        }
        sb.append(" '");
        if ((i2 & 16) == 16) {
            sb.append(str);
        } else {
            sb.append(str.replace("'", "'\\''"));
        }
        sb.append("'");
        if (!aVar.b(sb.toString())) {
            return false;
        }
        while (true) {
            String k2 = aVar.k(true);
            if (k2 == null) {
                break;
            }
            try {
                h2 = h.h(k2, '\t');
            } catch (Exception unused) {
            }
            if (h2.length >= 6) {
                String str2 = h2[0];
                if (str2 != null && str2.length() >= 10 && h2[5] != null) {
                    a aVar2 = new a();
                    if (h2[0].charAt(0) == 'd') {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    aVar2.f1133g = z3;
                    if (h2[0].charAt(0) == 'l') {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    aVar2.f1134h = z4;
                    if (!aVar2.f1133g && !z4) {
                        aVar2.f1128b = b.d.j0(0L, h2[3]);
                    } else {
                        aVar2.f1128b = 0L;
                    }
                    aVar2.f1129c = b.d.j0(0L, h2[4]) * 1000;
                    aVar2.f1127a = h2[5];
                    if (z2) {
                        aVar2.f1130d = c(h2[0]);
                        aVar2.f1131e = h2[1];
                        aVar2.f1132f = h2[2];
                    }
                    if (aVar2.f1134h && h2.length > 6) {
                        aVar2.f1135i = h2[6].substring(2);
                        if (h2[6].charAt(0) == 'd') {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        aVar2.f1133g = z5;
                    } else {
                        aVar2.f1135i = null;
                    }
                    try {
                        arrayList.add(aVar2);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (aVar.f1098h == 0) {
            return true;
        }
        return false;
    }

    public static boolean e(n0.a aVar, ArrayList arrayList, String str, String[] strArr, int i2, boolean z2) {
        String d2 = b.d.d(str.replace("'", "'\\''"));
        StringBuilder sb = new StringBuilder();
        boolean z3 = true;
        for (String str2 : strArr) {
            if (z3) {
                z3 = false;
            } else {
                sb.append("' '");
            }
            sb.append(d2);
            sb.append(str2.replace("'", "'\\''"));
        }
        if (!d(aVar, arrayList, sb.toString(), i2 | 1 | 16, z2)) {
            return false;
        }
        int length = d2.length();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            if (aVar2.f1127a.length() > length) {
                aVar2.f1127a = aVar2.f1127a.substring(length);
            }
        }
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:40|(18:45|46|(1:48)(1:106)|49|(1:51)(1:105)|52|(1:54)|55|(2:100|(1:102)(1:(1:104)))(1:60)|61|62|63|64|65|(6:68|(3:70|(2:72|73)(2:75|(2:77|78))|74)|79|(2:81|82)(2:83|84)|74|66)|85|86|(5:92|93|94|96|31))|107|46|(0)(0)|49|(0)(0)|52|(0)|55|(1:57)|100|(0)(0)|61|62|63|64|65|(1:66)|85|86|(7:88|90|92|93|94|96|31)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd A[Catch: Exception -> 0x0196, TryCatch #2 {Exception -> 0x0196, blocks: (B:28:0x0078, B:31:0x0082, B:33:0x0086, B:36:0x0090, B:46:0x00a6, B:50:0x00b0, B:54:0x00b9, B:56:0x00bd, B:57:0x00c5, B:59:0x00d7, B:62:0x00dd, B:68:0x00f4, B:71:0x011b, B:72:0x011f, B:74:0x0122, B:76:0x0126, B:78:0x012a, B:86:0x0177, B:79:0x0145, B:81:0x014f, B:82:0x0156, B:84:0x015a, B:85:0x0173, B:87:0x0179, B:89:0x017d, B:91:0x0185, B:63:0x00e9, B:65:0x00ed, B:67:0x00f2), top: B:131:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ed A[Catch: Exception -> 0x0196, TryCatch #2 {Exception -> 0x0196, blocks: (B:28:0x0078, B:31:0x0082, B:33:0x0086, B:36:0x0090, B:46:0x00a6, B:50:0x00b0, B:54:0x00b9, B:56:0x00bd, B:57:0x00c5, B:59:0x00d7, B:62:0x00dd, B:68:0x00f4, B:71:0x011b, B:72:0x011f, B:74:0x0122, B:76:0x0126, B:78:0x012a, B:86:0x0177, B:79:0x0145, B:81:0x014f, B:82:0x0156, B:84:0x015a, B:85:0x0173, B:87:0x0179, B:89:0x017d, B:91:0x0185, B:63:0x00e9, B:65:0x00ed, B:67:0x00f2), top: B:131:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0122 A[Catch: Exception -> 0x0196, TryCatch #2 {Exception -> 0x0196, blocks: (B:28:0x0078, B:31:0x0082, B:33:0x0086, B:36:0x0090, B:46:0x00a6, B:50:0x00b0, B:54:0x00b9, B:56:0x00bd, B:57:0x00c5, B:59:0x00d7, B:62:0x00dd, B:68:0x00f4, B:71:0x011b, B:72:0x011f, B:74:0x0122, B:76:0x0126, B:78:0x012a, B:86:0x0177, B:79:0x0145, B:81:0x014f, B:82:0x0156, B:84:0x015a, B:85:0x0173, B:87:0x0179, B:89:0x017d, B:91:0x0185, B:63:0x00e9, B:65:0x00ed, B:67:0x00f2), top: B:131:0x0078 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean f(n0.a r16, java.util.ArrayList r17, java.lang.String r18, int r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.d.f(n0.a, java.util.ArrayList, java.lang.String, int, boolean):boolean");
    }
}
