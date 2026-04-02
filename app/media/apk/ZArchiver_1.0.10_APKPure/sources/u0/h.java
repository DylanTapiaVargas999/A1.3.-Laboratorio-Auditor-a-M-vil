package u0;

import android.content.Context;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static String f1989a = "GB";

    /* renamed from: b  reason: collision with root package name */
    public static String f1990b = "MB";

    /* renamed from: c  reason: collision with root package name */
    public static String f1991c = "KB";

    /* renamed from: d  reason: collision with root package name */
    public static String f1992d = "B";

    /* renamed from: e  reason: collision with root package name */
    public static String f1993e = "MB/s";

    /* renamed from: f  reason: collision with root package name */
    public static String f1994f = "KB/s";

    /* loaded from: classes.dex */
    public static class a implements Comparator<String> {
        @Override // java.util.Comparator
        public final int compare(String str, String str2) {
            return str2.length() - str.length();
        }
    }

    public static void a(StringBuilder sb, long j2, boolean z2) {
        long j3;
        String str;
        if (z2 && j2 >= 10000) {
            j3 = (j2 % 100) / 10;
        } else {
            j3 = j2 % 100;
        }
        sb.append(j2 / 100);
        if (j3 < 10) {
            str = ".0";
        } else {
            str = ".";
        }
        sb.append(str);
        sb.append(j3);
    }

    public static String b(long j2, int i2, String str) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append(str);
            sb.append(' ');
        }
        boolean z2 = false;
        if (j2 > 1073741824) {
            long j3 = (100 * j2) / 1073741824;
            if (i2 == 1) {
                z2 = true;
            }
            a(sb, j3, z2);
            sb.append(f1989a);
        } else if (j2 > 1048576) {
            long j4 = (100 * j2) / 1048576;
            if (i2 == 1) {
                z2 = true;
            }
            a(sb, j4, z2);
            sb.append(f1990b);
        } else if (j2 > 1024) {
            long j5 = (100 * j2) / 1024;
            if (i2 == 1) {
                z2 = true;
            }
            a(sb, j5, z2);
            sb.append(f1991c);
        } else {
            if (j2 != 0) {
                long j6 = 100 * j2;
                if (i2 == 1) {
                    z2 = true;
                }
                a(sb, j6, z2);
            } else {
                sb.append('0');
            }
            sb.append(f1992d);
        }
        if (i2 == 2) {
            sb.append(" (");
            sb.append(j2);
            sb.append(f1992d);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String[] c(String str, boolean z2) {
        int i2;
        String str2;
        String str3 = "*";
        boolean z3 = !str.contains("*");
        if (z3) {
            i2 = 3;
        } else {
            i2 = 1;
        }
        ArrayList arrayList = new ArrayList(i2);
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char charAt = str.charAt(i3);
            if (charAt != ' ') {
                if (charAt != '.' && charAt != '?' && charAt != '[' && charAt != ']') {
                    switch (charAt) {
                        case '(':
                        case ')':
                        case '+':
                            break;
                        case '*':
                            sb.append(".*");
                            break;
                        default:
                            switch (charAt) {
                                case '{':
                                case '|':
                                case '}':
                                    break;
                                default:
                                    sb.append(Character.toLowerCase(charAt));
                                    break;
                            }
                    }
                }
                sb.append('\\');
                sb.append(charAt);
            } else if (sb.length() != 0) {
                if (z3) {
                    arrayList.add(sb.toString());
                    sb = new StringBuilder();
                } else {
                    sb.append(charAt);
                }
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        int size = arrayList.size();
        if (size == 0) {
            String[] strArr = new String[1];
            if (!z2) {
                str3 = ".*";
            }
            strArr[0] = str3;
            return strArr;
        }
        if (z3) {
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb2.append("(?=.*");
                sb2.append((String) it.next());
                sb2.append(')');
            }
            sb2.append(".*");
            str2 = sb2.toString();
        } else {
            str2 = null;
        }
        if (z2) {
            if (size > 1) {
                Collections.sort(arrayList, new a());
            }
            String str4 = (String) arrayList.get(0);
            if (!str4.startsWith(".*")) {
                str4 = "*".concat(str4);
            }
            if (!str4.endsWith(".*")) {
                str4 = str4.concat("*");
            }
            return new String[]{str4, str2};
        } else if (z3) {
            return new String[]{str2};
        } else {
            String str5 = (String) arrayList.get(0);
            if (!str5.startsWith(".*")) {
                str5 = ".*".concat(str5);
            }
            if (!str5.endsWith(".*")) {
                str5 = str5.concat(".*");
            }
            return new String[]{str5};
        }
    }

    public static void d(Context context) {
        Resources resources = context.getResources();
        if (resources == null) {
            return;
        }
        f1989a = resources.getString(R.string.INFO_GB);
        f1990b = resources.getString(R.string.INFO_MB);
        f1991c = resources.getString(R.string.INFO_KB);
        f1992d = resources.getString(R.string.INFO_B);
        f1993e = resources.getString(R.string.INFO_MB_S);
        f1994f = resources.getString(R.string.INFO_KB_S);
    }

    public static boolean e(String str) {
        return str == null || str.isEmpty();
    }

    public static boolean f(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    public static String[] g(String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int indexOf = str.indexOf(";#;", i2);
            if (indexOf <= -1) {
                break;
            }
            if (i2 != indexOf) {
                arrayList.add(str.substring(i2, indexOf));
            }
            i2 = 3 + indexOf;
        }
        if (i2 < str.length()) {
            arrayList.add(str.substring(i2));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String[] h(String str, char c2) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int indexOf = str.indexOf(c2, i2);
            if (indexOf <= -1) {
                break;
            }
            if (i2 != indexOf) {
                arrayList.add(str.substring(i2, indexOf));
            }
            i2 = indexOf + 1;
        }
        if (i2 < str.length()) {
            arrayList.add(str.substring(i2));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String i(String str) {
        int length = str.length();
        char[] cArr = null;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt >= 'A' && charAt <= 'Z') {
                if (cArr == null) {
                    cArr = str.toCharArray();
                }
                cArr[i2] = (char) (charAt + ' ');
            }
        }
        if (cArr != null) {
            return new String(cArr);
        }
        return str;
    }
}
