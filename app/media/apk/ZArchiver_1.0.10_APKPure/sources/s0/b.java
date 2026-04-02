package s0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import m0.d;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import u0.h;
import w0.c;
import w0.f;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f1880a = null;

    /* renamed from: c  reason: collision with root package name */
    public static int f1882c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static int f1883d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static String f1884e = null;

    /* renamed from: f  reason: collision with root package name */
    public static int f1885f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static int f1886g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static int f1887h = 0;

    /* renamed from: i  reason: collision with root package name */
    public static int f1888i = 2131558610;

    /* renamed from: j  reason: collision with root package name */
    public static int f1889j = 0;

    /* renamed from: k  reason: collision with root package name */
    public static int f1890k = 70;

    /* renamed from: l  reason: collision with root package name */
    public static int f1891l = 22;

    /* renamed from: m  reason: collision with root package name */
    public static int f1892m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static int f1893n = 0;

    /* renamed from: o  reason: collision with root package name */
    public static int f1894o = 14;

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f1881b = new String[2];

    /* renamed from: p  reason: collision with root package name */
    public static final int[] f1895p = {2131558401, 2131558472, 2131558446, 2131558447, 2131558438, 2131558441, 2131558427, 2131558442, 2131558435, 2131558448, 2131558439, 2131558443, 2131558444, 2131558449, 2131558426, 2131558445, 2131558437, 2131558429, 2131558440, 2131558428, 2131558436};

    /* renamed from: q  reason: collision with root package name */
    public static final int[] f1896q = {R.style.FolderTheme, 2131558619, 2131558627, 2131558628, 2131558618, 2131558622, 2131558612, 2131558623, 2131558615, 2131558630, 2131558620, 2131558624, 2131558625, 2131558631, 2131558611, 2131558626, 2131558617, 2131558614, 2131558621, 2131558613, 2131558616, 2131558629};

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: e  reason: collision with root package name */
        public boolean f1901e = false;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1900d = false;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1899c = false;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1898b = false;

        /* renamed from: a  reason: collision with root package name */
        public boolean f1897a = false;
    }

    public static int a() {
        return (f1885f & 15728640) >> 20;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int b() {
        boolean l2 = l(512);
        boolean z2 = l2;
        if (f(4)) {
            z2 = (l2 ? 1 : 0) | true;
        }
        boolean z3 = z2;
        if (f(33554432)) {
            z3 = (z2 ? 1 : 0) | true;
        }
        return z3 | (f1892m << 24);
    }

    public static int c() {
        int i2 = f1887h & 255;
        if (i2 != 0 && i2 < 21) {
            return f1895p[i2];
        }
        return 2131558401;
    }

    public static int d() {
        return f1887h & 61440;
    }

    public static String e(String str) {
        if (str.startsWith("/SAF")) {
            return str;
        }
        if (d.j(str)) {
            return str;
        }
        return c.i().f2054b;
    }

    public static boolean f(int i2) {
        return (f1885f & i2) == i2;
    }

    public static boolean g(int i2) {
        return (f1889j & i2) == i2;
    }

    public static boolean h(int i2) {
        return (f1882c & i2) == i2;
    }

    public static boolean i(String str) {
        if (str != null && Build.VERSION.SDK_INT >= 30 && f.e(str)) {
            if (f(67108864) && n0.a.g(f1892m)) {
                return true;
            }
            return false;
        } else if (f(16777216) && n0.a.g(f1892m)) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean j() {
        if ((f(16777216) || f(67108864)) && n0.a.g(f1892m)) {
            return true;
        }
        return false;
    }

    public static boolean k(int i2) {
        return (f1887h & 3840) == i2;
    }

    public static boolean l(int i2) {
        return (f1883d & i2) == i2;
    }

    public static synchronized void m(Context context, boolean z2, a aVar) {
        int i2;
        int a2;
        int i3;
        int i4;
        synchronized (b.class) {
            int i5 = 1;
            if (!z2) {
                if (!h(1)) {
                    return;
                }
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            String string = defaultSharedPreferences.getString("iHomePath", null);
            if (string != null) {
                String[] strArr = f1881b;
                strArr[0] = null;
                if (string.contains(";#;")) {
                    String[] g2 = h.g(string);
                    if (g2.length > 1) {
                        strArr[0] = e(g2[0]);
                        strArr[1] = e(g2[1]);
                    }
                }
                if (strArr[0] == null) {
                    String e2 = e(string);
                    strArr[1] = e2;
                    strArr[0] = e2;
                }
            } else {
                String[] strArr2 = f1881b;
                String str = c.i().f2054b;
                strArr2[1] = str;
                strArr2[0] = str;
            }
            if (defaultSharedPreferences.getBoolean("iUseArcPath", false)) {
                String string2 = defaultSharedPreferences.getString("iArcPath", null);
                f1880a = string2;
                if (string2 != null && !d.h(string2)) {
                    f1880a = null;
                }
                if (f1880a == null) {
                    f1880a = c.i().f2054b + "/archives";
                }
            } else {
                f1880a = null;
            }
            int i6 = f1883d;
            f1883d = 0;
            int i7 = Build.VERSION.SDK_INT;
            if (defaultSharedPreferences.getBoolean("iFavoBar", true)) {
                f1883d |= 2;
            }
            if (defaultSharedPreferences.getBoolean("iFloatButon", true)) {
                f1883d |= 8;
            }
            if (defaultSharedPreferences.getBoolean("iTransparentFAB", false)) {
                f1883d |= 16;
            }
            if (defaultSharedPreferences.getBoolean("iTwoTab", false)) {
                f1883d |= 128;
            }
            if (defaultSharedPreferences.getBoolean("iFMASquareThumb", false)) {
                f1883d |= 4;
            }
            if (defaultSharedPreferences.getBoolean("iGUIAnimation", true)) {
                f1883d |= 32;
            }
            if (defaultSharedPreferences.getBoolean("iGUIConfirmCancel", true)) {
                f1883d |= 256;
            }
            if (defaultSharedPreferences.getBoolean("iGUIConfirmRewrite", true)) {
                f1883d |= 512;
            }
            if (defaultSharedPreferences.getBoolean("iGUIRemoveAfterCompress", false)) {
                f1883d |= 1024;
            }
            if (defaultSharedPreferences.getBoolean("iGUIFastScroll", true)) {
                f1883d |= 32768;
            }
            if (defaultSharedPreferences.getBoolean("iGUIInterectivPast", true)) {
                f1883d |= 64;
            }
            if ("0".equals(defaultSharedPreferences.getString("iOpenArchive", null))) {
                f1883d |= 2048;
            }
            if ("0".equals(defaultSharedPreferences.getString("iOpenFile", null))) {
                f1883d |= 4096;
            }
            int i02 = f1883d | ((b.d.i0(3, defaultSharedPreferences.getString("iGUIBackground", null)) << 16) & 983040);
            f1883d = i02;
            f1883d = i02 | ((b.d.i0(0, defaultSharedPreferences.getString("iActionOpenArc", null)) << 20) & 3145728);
            int i03 = b.d.i0(2, defaultSharedPreferences.getString("iBackType", null));
            if (i03 == 2) {
                f1883d |= 16384;
            } else if (i03 == 0) {
                f1883d |= 8192;
            }
            if (aVar != null && !aVar.f1897a) {
                if ((i6 & 1015963) != (f1883d & 1015963)) {
                    aVar.f1897a = true;
                }
            }
            String str2 = f1884e;
            String string3 = defaultSharedPreferences.getString("iLanguage", null);
            f1884e = string3;
            if (aVar != null && !aVar.f1897a && !h.f(str2, string3)) {
                aVar.f1897a = true;
            }
            int i8 = f1887h;
            f1887h = defaultSharedPreferences.getInt("iActionbarColorN", 0);
            f1887h = (((b.d.i0(2, defaultSharedPreferences.getString("iFSIconTheme", null)) + 1) << 12) & 61440) | f1887h;
            int i04 = b.d.i0(0, defaultSharedPreferences.getString("iTheme", null)) + 1;
            if (i04 != 6) {
                i04 = 1;
            }
            int i9 = ((i04 << 8) & 3840) | f1887h;
            f1887h = i9;
            if (aVar != null && !aVar.f1897a && i8 != i9) {
                aVar.f1897a = true;
            }
            int i10 = f1888i;
            int i11 = f1896q[defaultSharedPreferences.getInt("iFolderColorN", 0)];
            f1888i = i11;
            if (aVar != null && i10 != i11) {
                aVar.f1897a = true;
            }
            int i12 = f1885f;
            f1885f = 0;
            if (defaultSharedPreferences.getBoolean("iExtIgnoreRAMLimit", false)) {
                f1885f |= 1;
            }
            if (defaultSharedPreferences.getBoolean("i7ZUseSolidMode", false)) {
                f1885f |= 2;
            }
            if (defaultSharedPreferences.getBoolean("i7ZUsePipe", true)) {
                f1885f |= 4;
            }
            if (defaultSharedPreferences.getBoolean("i7ZUseDirectOpen", false)) {
                f1885f |= 8;
            }
            String string4 = defaultSharedPreferences.getString("i7ZCompressionMethod", null);
            int i05 = (string4 == null ? 64 : (1 << b.d.i0(2, string4)) << 4) | f1885f;
            f1885f = i05;
            int i06 = i05 | ((b.d.i0(3, defaultSharedPreferences.getString("iLavel7z", null)) << 12) & 61440);
            f1885f = i06;
            int i07 = i06 | ((b.d.i0(3, defaultSharedPreferences.getString("iLavelZIP", null)) << 16) & 983040);
            f1885f = i07;
            f1885f = i07 | ((b.d.i0(0, defaultSharedPreferences.getString("iCPUCoreN", null)) << 20) & 15728640);
            if (defaultSharedPreferences.getBoolean("bRoot", false)) {
                f1885f |= 16777216;
                if (defaultSharedPreferences.getBoolean("bFixSEContext", true)) {
                    f1885f |= 33554432;
                }
            }
            if (i7 >= 30 && defaultSharedPreferences.getBoolean("bRootAndroidDir", false)) {
                f1885f |= 67108864;
            }
            f1892m = b.d.i0(0, defaultSharedPreferences.getString("iRootType", null)) + 1;
            if (aVar != null) {
                if ((i12 & 16777216) != (f1885f & 16777216)) {
                    aVar.f1900d = true;
                }
            }
            if (aVar != null) {
                if ((i12 & 4) != (f1885f & 4)) {
                    aVar.f1901e = true;
                }
            }
            int i08 = b.d.i0(0, defaultSharedPreferences.getString("iOEMCP", null));
            if (i08 <= 700) {
                i08 = b.d.l(context);
            }
            if (f1886g != i08) {
                f1886g = i08;
                if (aVar != null) {
                    aVar.f1901e = true;
                }
            }
            int i13 = f1889j;
            f1889j = 0;
            if (defaultSharedPreferences.getBoolean("iFMFolderUpItem", true)) {
                f1889j |= 1;
            }
            if (defaultSharedPreferences.getBoolean("iFMHidenFile", false)) {
                f1889j |= 4;
            }
            if (defaultSharedPreferences.getBoolean("iFMSortDesc", false)) {
                f1889j |= 8;
            }
            int i09 = f1889j | ((b.d.i0(0, defaultSharedPreferences.getString("iFMSortType", null)) << 4) & 240);
            f1889j = i09;
            f1889j = (((b.d.i0(0, defaultSharedPreferences.getString("iListMode", null)) + 1) << 8) & 3840) | i09;
            if (defaultSharedPreferences.getBoolean("iFMFileSize", true)) {
                f1889j |= 4096;
            }
            if (defaultSharedPreferences.getBoolean("iFMFileLastMod", false)) {
                f1889j |= 8192;
            }
            if (defaultSharedPreferences.getBoolean("iFMFileLastModTime", false)) {
                f1889j |= 16384;
            }
            if (defaultSharedPreferences.getBoolean("iFMImgThumd", true)) {
                f1889j |= 65536;
            }
            if (defaultSharedPreferences.getBoolean("iFMPdfThumb", false)) {
                f1889j |= 262144;
            }
            if (defaultSharedPreferences.getBoolean("iFMVideoThumb", false)) {
                f1889j |= 524288;
            }
            if (defaultSharedPreferences.getBoolean("iFMAudioThumb", true)) {
                f1889j |= 1048576;
            }
            if (defaultSharedPreferences.getBoolean("iFMApkIcon", true)) {
                f1889j |= 131072;
            }
            if (defaultSharedPreferences.getBoolean("iFMShowArchiveThumb", false)) {
                f1889j |= 2097152;
            }
            if (aVar != null && i13 != (i4 = f1889j)) {
                aVar.f1898b = true;
                if ((i13 & 4092) != (i4 & 4092)) {
                    aVar.f1899c = true;
                }
            }
            int i14 = f1891l;
            int i15 = f1890k;
            try {
                i2 = defaultSharedPreferences.getInt("iFMItemFontSize", -1);
                if (i2 < 0) {
                    i2 = context.getResources().getDimensionPixelSize(R.dimen.list_item_text_size);
                }
            } catch (Exception unused) {
                i2 = 16;
            }
            f1891l = i2;
            try {
                a2 = defaultSharedPreferences.getInt("iFMItemSize2", -1);
                if (a2 < 0) {
                    a2 = context.getResources().getDimensionPixelSize(R.dimen.list_item_size);
                }
            } catch (Exception unused2) {
                a2 = y0.c.a(48);
            }
            f1890k = a2;
            if (aVar != null && (i15 != a2 || i14 != f1891l)) {
                aVar.f1898b = true;
            }
            f1882c = 64;
            if (defaultSharedPreferences.getInt("iShowHelp", 0) < 3) {
                f1882c |= 16;
            }
            if (defaultSharedPreferences.getBoolean("bShowPrivatePolicy", true)) {
                f1882c |= 128;
            }
            if (defaultSharedPreferences.getBoolean("bShowAndroidSub", true)) {
                f1882c |= 256;
            }
            if (defaultSharedPreferences.getBoolean("bShowRootWarning", true)) {
                f1882c |= 32;
            } else if (!f(16777216)) {
                defaultSharedPreferences.edit().putBoolean("bShowRootWarning", true).apply();
            }
            f1893n = defaultSharedPreferences.getInt("iEditorStyle", 0);
            f1894o = defaultSharedPreferences.getInt("iEditorFontSize", 14);
            int i16 = defaultSharedPreferences.getInt("iAppVersion", 0);
            if (i16 < 101036) {
                SharedPreferences.Editor edit = defaultSharedPreferences.edit();
                if (i16 == 0) {
                    if (i7 >= 28) {
                        edit.putBoolean("i7ZUseDirectOpen", true);
                        f1885f |= 8;
                    }
                    boolean d2 = u0.b.d();
                    if (i7 < 24 || d2) {
                        edit.putBoolean("iFMAudioThumb", false);
                        f1889j &= -1048577;
                        edit.putBoolean("iGUIAnimation", false);
                        f1883d &= -33;
                    }
                    if (d2) {
                        edit.putString("iTheme", "5");
                        edit.putString("iFSIconTheme", "1");
                        f1887h = (f1887h & (-65281)) | 9728;
                        edit.putBoolean("iGUIAnimation", false);
                        f1883d &= -33;
                    }
                }
                if (i16 < 10000 && i7 < 29 && i7 < 24) {
                    edit.putBoolean("iGUIFastScroll", false);
                    f1883d &= -32769;
                }
                if (i16 < 10500 && !b.d.K(f1882c, 16) && b.d.K(f1882c, 128)) {
                    edit.putBoolean("bShowPrivatePolicy", false);
                    f1882c &= -129;
                }
                if (i16 < 10700 && f(16777216) && !n0.a.g(1)) {
                    edit.putBoolean("bRoot", false);
                    f1885f &= -16777217;
                }
                if (i16 < 10800 && i7 >= 31) {
                    if (defaultSharedPreferences.getInt("iActionbarColorN", 1000) != 1000) {
                        i5 = (i16 <= 0 || i16 >= 10600 || (i3 = f1887h & 255) <= 0) ? -1 : 1 + i3;
                    }
                    if (i5 != -1) {
                        edit.putInt("iActionbarColorN", i5);
                        f1887h = (f1887h & (-256)) | i5;
                    }
                }
                edit.putInt("iAppVersion", 101036);
                edit.apply();
            }
        }
    }

    public static void n(Context context, int i2, int i3, boolean z2, boolean z3) {
        Context c2 = ZApp.c(context);
        int i4 = f1893n;
        if (i2 >= 0) {
            f1893n = i2;
        } else {
            f1893n = i4 & 15;
        }
        if (z2) {
            f1893n |= 16;
        }
        if (z3) {
            f1893n |= 32;
        }
        f1893n |= i4 & 64;
        if (i3 >= 0) {
            f1894o = i3;
        }
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(c2).edit();
        edit.putInt("iEditorStyle", f1893n);
        edit.putInt("iEditorFontSize", f1894o);
        edit.apply();
    }

    public static void o(Context context, int i2) {
        if (i2 != 64 && context != null) {
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
            if (i2 == 16) {
                edit.putInt("iShowHelp", 3);
            } else if (i2 == 128) {
                edit.putBoolean("bShowPrivatePolicy", false);
            } else if (i2 == 32) {
                edit.putBoolean("bShowRootWarning", false);
            } else if (i2 == 256) {
                edit.putBoolean("bShowAndroidSub", false);
            }
            edit.apply();
        }
        f1882c &= ~i2;
    }
}
