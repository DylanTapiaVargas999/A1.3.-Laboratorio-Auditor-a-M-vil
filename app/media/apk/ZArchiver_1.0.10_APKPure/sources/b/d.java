package b;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import android.webkit.MimeTypeMap;
import c0.i;
import g0.h;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.archiver.C2JBridge;
/* loaded from: classes.dex */
public final class d implements g0.d {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f95a;

    /* renamed from: b  reason: collision with root package name */
    public static HashMap f96b;

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f97c = {"/data/data/ru.zdevs.zarchiver/lib/libp7zbin.so", "/system/lib/ru.zdevs.zarchiver/libp7zbin.so", "/system/lib/libp7zbin.so"};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f98d = new int[5];

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f99e = new byte[5];

    /* renamed from: f  reason: collision with root package name */
    public static final String[] f100f = new String[5];

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f101g = {R.attr.colorNMask};

    /* renamed from: h  reason: collision with root package name */
    public static final int[] f102h = {16842948, R.attr.layout_constraintBaseline_creator, R.attr.layout_constraintBaseline_toBaselineOf, R.attr.layout_constraintBottom_creator, R.attr.layout_constraintBottom_toBottomOf, R.attr.layout_constraintBottom_toTopOf, R.attr.layout_constraintDimensionRatio, R.attr.layout_constraintEnd_toEndOf, R.attr.layout_constraintEnd_toStartOf, R.attr.layout_constraintGuide_begin, R.attr.layout_constraintGuide_end, R.attr.layout_constraintGuide_percent, R.attr.layout_constraintHorizontal_bias, R.attr.layout_constraintHorizontal_chainStyle, R.attr.layout_constraintHorizontal_weight, R.attr.layout_constraintLeft_creator, R.attr.layout_constraintLeft_toLeftOf, R.attr.layout_constraintLeft_toRightOf, R.attr.layout_constraintRight_creator, R.attr.layout_constraintRight_toLeftOf, R.attr.layout_constraintRight_toRightOf, R.attr.layout_constraintStart_toEndOf, R.attr.layout_constraintStart_toStartOf, R.attr.layout_constraintTop_creator, R.attr.layout_constraintTop_toBottomOf, R.attr.layout_constraintTop_toTopOf, R.attr.layout_constraintVertical_bias, R.attr.layout_constraintVertical_chainStyle, R.attr.layout_constraintVertical_weight, R.attr.layout_editor_absoluteX, R.attr.layout_editor_absoluteY, R.attr.layout_goneMarginBottom, R.attr.layout_goneMarginEnd, R.attr.layout_goneMarginLeft, R.attr.layout_goneMarginRight, R.attr.layout_goneMarginStart, R.attr.layout_goneMarginTop};

    /* renamed from: i  reason: collision with root package name */
    public static final int[] f103i = {16843245, R.attr.folderSelect};

    /* renamed from: j  reason: collision with root package name */
    public static final int[] f104j = {R.attr.srcCompat};

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f105k = {16843245, R.attr.maxValue, R.attr.minValue};

    /* renamed from: l  reason: collision with root package name */
    public static final int[] f106l = {R.attr.umanoAnchorOffset, R.attr.umanoDragView, R.attr.umanoFadeColor, R.attr.umanoFlingVelocity, R.attr.umanoPanelHeight};

    public static String A(String str) {
        int lastIndexOf = str.lastIndexOf(47, str.length() - 2);
        if (lastIndexOf < 1) {
            return "";
        }
        return str.substring(0, lastIndexOf);
    }

    public static h B(h hVar) {
        String str;
        if (hVar.g()) {
            return new h(hVar.f921a, hVar.f923c, "/");
        }
        if (hVar.l()) {
            str = "rarch";
        } else {
            str = "arch";
        }
        return new h(str, hVar.f923c, "/");
    }

    public static int C(int i2) {
        synchronized (f98d) {
            for (int i3 = 0; i3 < 5; i3++) {
                if (i3 != i2) {
                    if (!K(f98d[i3], 1048576)) {
                        return i3;
                    }
                }
            }
            return -1;
        }
    }

    public static String D(String str) {
        String s2 = s(str);
        if ("001".equals(s2)) {
            String s3 = s(Z(str));
            if (!u0.h.e(s3)) {
                return s3 + '.' + s2;
            }
        } else if ("png".equals(s2)) {
            String s4 = s(Z(str));
            if ("9".equals(s4)) {
                return s4 + '.' + s2;
            }
        }
        return s2;
    }

    public static byte E(String str) {
        if (str == null) {
            return (byte) 0;
        }
        if (f96b == null) {
            Q();
        }
        Byte b2 = (Byte) f96b.get(s(str));
        if (b2 == null) {
            return (byte) 0;
        }
        if (b2.byteValue() == 28) {
            b2 = (Byte) f96b.get(s(Z(str)));
            if (b2 == null || !G(b2.byteValue())) {
                return (byte) 0;
            }
        }
        return b2.byteValue();
    }

    public static boolean F(String str) {
        HashMap hashMap = y.d.f2124a;
        IBinder iBinder = (IBinder) hashMap.get("activity");
        IBinder iBinder2 = null;
        if (iBinder == null) {
            try {
                iBinder = (IBinder) y.d.f2125b.invoke(null, "activity");
            } catch (IllegalAccessException | InvocationTargetException e2) {
                Log.w("SystemServiceHelper", Log.getStackTraceString(e2));
            }
            hashMap.put("activity", iBinder);
        }
        if (iBinder != null) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("android.app.IActivityManager");
                obtain.writeInt(2);
                iBinder.transact(1599296841, obtain, obtain2, 0);
                obtain2.readException();
                IBinder readStrongBinder = obtain2.readStrongBinder();
                if (readStrongBinder != null) {
                    obtain.recycle();
                    obtain2.recycle();
                    iBinder2 = readStrongBinder;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        if (iBinder2 != null) {
            y.a.d(iBinder2, str);
            f95a = true;
            return true;
        }
        f95a = false;
        return false;
    }

    public static boolean G(byte b2) {
        return b2 == 1 || b2 == 17 || b2 == 18 || b2 == 19;
    }

    public static boolean H(byte b2) {
        return b2 == 1 || b2 == 17 || b2 == 18 || b2 == 19 || b2 == 6 || b2 == 20 || b2 == 2 || b2 == 27;
    }

    public static boolean I(String str) {
        String s2 = s(str);
        if (!"jpg".equals(s2) && !"jpeg".equals(s2)) {
            return false;
        }
        return true;
    }

    public static boolean J(int i2) {
        boolean z2;
        int[] iArr = f98d;
        synchronized (iArr) {
            if (!K(iArr[i2], 1048576)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    public static boolean K(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    public static boolean L(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    public static boolean M(String str, String str2) {
        int length = str.length();
        int length2 = str2.length() - length;
        if (length2 < -1) {
            return false;
        }
        if (length == 0 && length2 != 0) {
            return false;
        }
        int min = Math.min(length, str2.length());
        int i2 = 0;
        char c2 = 0;
        while (true) {
            min--;
            if (min >= 0) {
                c2 = str2.charAt(i2);
                int i3 = i2 + 1;
                if (str.charAt(i2) != c2) {
                    return false;
                }
                i2 = i3;
            } else if (length2 == 0) {
                return true;
            } else {
                if (length2 < 0) {
                    if (str.charAt(i2) != '/') {
                        return false;
                    }
                    return true;
                } else if (c2 != '/' && (i2 >= str2.length() || str2.charAt(i2) != '/')) {
                    return false;
                } else {
                    return true;
                }
            }
        }
    }

    public static boolean N(int i2, String str) {
        String str2;
        if (str == null || m0.d.k(str) || str.startsWith("/uri/")) {
            return false;
        }
        if (e0.a.m().n(str)) {
            if (L(e0.a.m().h(), 48)) {
                return false;
            }
            str2 = e0.a.m().i();
        } else {
            str2 = null;
        }
        if (u0.h.e(str2)) {
            str2 = s(str);
        }
        if (i2 == 2) {
            if (!str2.equals("apk") && !str2.equals("zip") && !str2.equals("jar")) {
                return false;
            }
            return true;
        } else if (i2 == 4) {
            if (!str2.equals("apk") && !str2.equals("zip") && !str2.equals("mtz") && !str2.equals("tar") && !str2.equals("7z") && !str2.equals("jar")) {
                return false;
            }
            return true;
        } else if (!str2.equals("apk") && !str2.equals("zip") && !str2.equals("7z") && !str2.equals("tar") && !str2.equals("jar") && !str2.equals("wim")) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean O(String str, boolean z2) {
        if (str == null) {
            return false;
        }
        String u2 = u(str);
        if (!u2.equals("zip") && !u2.equals("apk") && !u2.equals("mtz") && !u2.equals("7z") && !u2.equals("bz") && !u2.equals("rar") && !u2.equals("bz2") && (!u2.equals("xz") || !z2)) {
            return false;
        }
        return true;
    }

    public static boolean P(String str) {
        String s2 = s(str);
        if (!"webp".equals(s2) && !"webm".equals(s2)) {
            return false;
        }
        return true;
    }

    public static void Q() {
        HashMap hashMap = new HashMap();
        f96b = hashMap;
        hashMap.put("7z", (byte) 19);
        f96b.put("jar", (byte) 1);
        f96b.put("zip", (byte) 18);
        f96b.put("rar", (byte) 17);
        f96b.put("gz", (byte) 1);
        f96b.put("tar", (byte) 1);
        f96b.put("cab", (byte) 1);
        f96b.put("tgz", (byte) 1);
        f96b.put("tbz", (byte) 1);
        f96b.put("txz", (byte) 1);
        f96b.put("bz", (byte) 1);
        f96b.put("bz2", (byte) 1);
        f96b.put("xz", (byte) 1);
        f96b.put("arj", (byte) 1);
        f96b.put("lzh", (byte) 1);
        f96b.put("lzo", (byte) 1);
        f96b.put("lha", (byte) 1);
        f96b.put("lzx", (byte) 1);
        f96b.put("lzma", (byte) 1);
        f96b.put("xar", (byte) 1);
        f96b.put("bzip2", (byte) 1);
        f96b.put("zipx", (byte) 18);
        f96b.put("deb", (byte) 1);
        f96b.put("wim", (byte) 1);
        f96b.put("mslz", (byte) 1);
        f96b.put("lz", (byte) 1);
        f96b.put("tlz", (byte) 1);
        f96b.put("tbz2", (byte) 1);
        f96b.put("lz4", (byte) 1);
        f96b.put("egg", (byte) 1);
        f96b.put("alz", (byte) 1);
        f96b.put("zstd", (byte) 1);
        f96b.put("tzstd", (byte) 1);
        f96b.put("zst", (byte) 1);
        f96b.put("rpm", (byte) 1);
        f96b.put("iso", (byte) 2);
        f96b.put("dmg", (byte) 2);
        f96b.put("img", (byte) 2);
        f96b.put("cpio", (byte) 2);
        f96b.put("cramfs", (byte) 2);
        f96b.put("ecm", (byte) 2);
        f96b.put("fat", (byte) 2);
        f96b.put("hfs", (byte) 2);
        f96b.put("squashfs", (byte) 2);
        f96b.put("vhd", (byte) 2);
        f96b.put("vdi", (byte) 2);
        f96b.put("vmdk", (byte) 2);
        f96b.put("udf", (byte) 2);
        f96b.put("png", (byte) 9);
        f96b.put("gif", (byte) 9);
        f96b.put("jpg", (byte) 9);
        f96b.put("jpeg", (byte) 9);
        f96b.put("bmp", (byte) 9);
        f96b.put("ico", (byte) 9);
        f96b.put("jp2", (byte) 9);
        f96b.put("pcx", (byte) 9);
        f96b.put("tga", (byte) 9);
        f96b.put("tiff", (byte) 9);
        f96b.put("webp", (byte) 9);
        f96b.put("webm", (byte) 9);
        f96b.put("heif", (byte) 9);
        f96b.put("heic", (byte) 9);
        f96b.put("htm", (byte) 12);
        f96b.put("html", (byte) 12);
        f96b.put("php", (byte) 12);
        f96b.put("mht", (byte) 12);
        f96b.put("mhtml", (byte) 12);
        f96b.put("doc", (byte) 5);
        f96b.put("docm", (byte) 5);
        f96b.put("docx", (byte) 5);
        f96b.put("dot", (byte) 5);
        f96b.put("dotm", (byte) 5);
        f96b.put("dotx", (byte) 5);
        f96b.put("rtf", (byte) 5);
        f96b.put("odt", (byte) 5);
        f96b.put("wps", (byte) 5);
        f96b.put("xls", (byte) 8);
        f96b.put("xlsx", (byte) 8);
        f96b.put("xmls", (byte) 8);
        f96b.put("ods", (byte) 8);
        f96b.put("csv", (byte) 8);
        f96b.put("pps", (byte) 10);
        f96b.put("ppsx", (byte) 10);
        f96b.put("ppt", (byte) 10);
        f96b.put("pptm", (byte) 10);
        f96b.put("pptx", (byte) 10);
        f96b.put("odp", (byte) 10);
        f96b.put("apk", (byte) 6);
        f96b.put("mp3", (byte) 7);
        f96b.put("wav", (byte) 7);
        f96b.put("ogg", (byte) 7);
        f96b.put("midi", (byte) 7);
        f96b.put("flac", (byte) 7);
        f96b.put("aac", (byte) 7);
        f96b.put("amr", (byte) 7);
        f96b.put("wma", (byte) 7);
        f96b.put("mpa", (byte) 7);
        f96b.put("ape", (byte) 7);
        f96b.put("mid", (byte) 7);
        f96b.put("m4a", (byte) 7);
        f96b.put("3gpp", (byte) 7);
        f96b.put("awb", (byte) 7);
        f96b.put("opus", (byte) 7);
        f96b.put("mpga", (byte) 7);
        f96b.put("pdf", (byte) 13);
        f96b.put("txt", (byte) 11);
        f96b.put("cfg", (byte) 11);
        f96b.put("ini", (byte) 11);
        f96b.put("log", (byte) 11);
        f96b.put("inf", (byte) 11);
        f96b.put("conf", (byte) 11);
        f96b.put("avi", (byte) 14);
        f96b.put("mpg", (byte) 14);
        f96b.put("3gp", (byte) 14);
        f96b.put("wmv", (byte) 14);
        f96b.put("mp4", (byte) 14);
        f96b.put("mkv", (byte) 14);
        f96b.put("m4v", (byte) 14);
        f96b.put("flv", (byte) 14);
        f96b.put("mov", (byte) 14);
        f96b.put("mpeg", (byte) 14);
        f96b.put("xml", (byte) 16);
        f96b.put("json", (byte) 16);
        f96b.put("fb2", (byte) 15);
        f96b.put("epub", (byte) 15);
        f96b.put("mobi", (byte) 15);
        f96b.put("prc", (byte) 15);
        f96b.put("azw", (byte) 15);
        f96b.put("cbz", (byte) 15);
        f96b.put("cbr", (byte) 15);
        f96b.put("djvu", (byte) 15);
        f96b.put("001", (byte) 28);
        f96b.put("apks", (byte) 20);
        f96b.put("xapk", (byte) 20);
        f96b.put("apkm", (byte) 20);
        f96b.put("so", (byte) 21);
        f96b.put("dex", (byte) 22);
        f96b.put("vdex", (byte) 22);
        f96b.put("obb", (byte) 23);
        f96b.put("nes", (byte) 24);
        f96b.put("nez", (byte) 24);
        f96b.put("nds", (byte) 24);
        f96b.put("fds", (byte) 24);
        f96b.put("gen", (byte) 24);
        f96b.put("n64", (byte) 24);
        f96b.put("z64", (byte) 24);
        f96b.put("gba", (byte) 24);
        f96b.put("sfc", (byte) 24);
        f96b.put("smc", (byte) 24);
        f96b.put("win", (byte) 25);
        f96b.put("win000", (byte) 25);
        f96b.put("win001", (byte) 25);
        f96b.put("ttf", (byte) 26);
        f96b.put("ttc", (byte) 26);
        f96b.put("otf", (byte) 26);
        f96b.put("mtz", (byte) 27);
        f96b.put("hwt", (byte) 27);
    }

    public static void R(ByteBuffer byteBuffer, long j2) {
        byteBuffer.position(m(j2));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x019e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0004 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int S(n0.a r24) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.d.S(n0.a):int");
    }

    public static byte[] T(InputStream inputStream) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            while (true) {
                try {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream2.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream2.toByteArray();
                        byteArrayOutputStream2.close();
                        return byteArray;
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static short U(ByteBuffer byteBuffer) {
        return (short) (byteBuffer.get() & 255);
    }

    public static long V(ByteBuffer byteBuffer) {
        return byteBuffer.getInt() & 4294967295L;
    }

    public static int W(ByteBuffer byteBuffer) {
        return byteBuffer.getShort() & 65535;
    }

    public static String X(String str) {
        String str2 = str;
        while (true) {
            try {
                int lastIndexOf = str2.lastIndexOf(46);
                if (lastIndexOf <= 0) {
                    break;
                }
                byte E = E(str2);
                if (!H(E) && E != 25 && !str2.endsWith(".part1")) {
                    break;
                }
                str2 = str2.substring(0, lastIndexOf);
            } catch (Exception unused) {
                return str;
            }
        }
        return str2;
    }

    public static String Y(String str) {
        int length = str.length();
        if (length > 1) {
            int i2 = length - 1;
            if (str.charAt(i2) == '/') {
                return str.substring(0, i2);
            }
            return str;
        }
        return str;
    }

    public static String Z(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf > 0) {
            return str.substring(0, lastIndexOf);
        }
        return str;
    }

    public static String a0(String str) {
        return Y(b0(str));
    }

    public static String b0(String str) {
        if (str.length() > 0 && str.charAt(0) == '/') {
            return str.substring(1);
        }
        return str;
    }

    public static void c0(n0.a aVar, h hVar, String str) {
        String concat;
        ZApp zApp;
        String str2;
        int indexOf;
        StringBuilder sb = new StringBuilder();
        sb.append(u0.c.b(hVar.f923c));
        if (str == null) {
            concat = "";
        } else {
            concat = "/".concat(str);
        }
        sb.append(concat);
        String sb2 = sb.toString();
        int i2 = 0;
        try {
            zApp = ZApp.f1281c;
        } catch (Exception unused) {
        }
        if (zApp == null) {
            return;
        }
        int indexOf2 = sb2.indexOf("/Android/data");
        if (indexOf2 < 0) {
            indexOf2 = sb2.indexOf("/Android/obb");
        }
        if (indexOf2 > 0 && (indexOf = sb2.indexOf("/", indexOf2 + 10)) > 0) {
            int i3 = indexOf + 1;
            int indexOf3 = sb2.indexOf("/", i3);
            if (indexOf3 < 0) {
                indexOf3 = sb2.length();
            }
            str2 = sb2.substring(i3, indexOf3);
        } else {
            str2 = null;
        }
        if (str2 != null) {
            try {
                i2 = zApp.getPackageManager().getApplicationInfo(str2, 0).uid;
            } catch (Exception unused2) {
            }
        }
        if (i2 == 0) {
            i2 = zApp.getApplicationInfo().uid;
        }
        if (i2 == 0) {
            return;
        }
        e0(aVar, sb2, "" + i2, null, true);
    }

    public static String d(String str) {
        int length = str.length();
        if (length > 0 && str.charAt(length - 1) != '/') {
            return str.concat("/");
        }
        return str;
    }

    public static void d0(n0.a aVar, h hVar, String str) {
        String concat;
        if (!aVar.f()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(u0.c.b(hVar.f923c));
        if (str == null) {
            concat = "";
        } else {
            concat = "/".concat(str);
        }
        sb.append(concat);
        String sb2 = sb.toString();
        if (aVar.b("restorecon -R '" + sb2.replace("'", "'\\''") + "'")) {
            aVar.k(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(java.lang.StringBuilder r6, java.lang.String r7, g0.h r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.d.e(java.lang.StringBuilder, java.lang.String, g0.h, boolean):void");
    }

    public static boolean e0(n0.a aVar, String str, String str2, String str3, boolean z2) {
        StringBuilder sb = new StringBuilder("chown ");
        if (z2) {
            sb.append("-R ");
        }
        sb.append(str2);
        if (str3 != null) {
            sb.append(".");
            sb.append(str3);
        }
        sb.append(" '");
        sb.append(str.replace("'", "'\\''"));
        sb.append('\'');
        if (!aVar.b(sb.toString())) {
            return false;
        }
        aVar.k(false);
        if (aVar.f1098h != 0) {
            return false;
        }
        return true;
    }

    public static void f(StringBuilder sb, int i2, boolean z2) {
        boolean z3;
        int a2;
        int i3 = 256;
        if (i2 > 0) {
            int i4 = s0.b.f1885f & 4080;
            if (i4 == 16) {
                sb.append("\\-m0=LZMA");
            } else if (i4 == 32) {
                sb.append("\\-m0=LZMA2");
            } else if (i4 == 64) {
                sb.append("\\-m0=FLZMA2");
            } else if (i4 == 128) {
                sb.append("\\-m0=ZSTD");
            } else if (i4 == 256) {
                sb.append("\\-m0=PPMD");
            } else if (i4 == 512) {
                sb.append("\\-m0=BZIP2");
            }
            if ((s0.b.f1885f & 112) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && (a2 = d0.b.a(i4, i2)) > 0) {
                sb.append("\\-md=");
                sb.append(a2);
                sb.append("m");
            }
        }
        if (z2) {
            sb.append("\\-mqs=on");
            sb.append("\\-ms=");
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 != 7) {
                        if (i2 == 9) {
                            i3 = 1024;
                        }
                    } else {
                        i3 = 512;
                    }
                } else {
                    i3 = 16;
                }
            } else {
                i3 = 8;
            }
            sb.append(i3);
            sb.append('m');
        } else {
            sb.append("\\-ms=off");
        }
        sb.append("\\-mf=off");
    }

    public static boolean f0(String str, String str2, n0.a aVar, boolean z2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(r());
        if (z2) {
            str3 = " lp '";
        } else {
            str3 = " l '";
        }
        sb.append(str3);
        sb.append(str.replace("'", "'\\''"));
        sb.append("' ");
        sb.append(str2);
        if (!aVar.b(sb.toString()) || S(aVar) != 2) {
            return false;
        }
        return true;
    }

    public static int g(CharSequence charSequence, CharSequence charSequence2) {
        boolean z2;
        boolean z3;
        boolean z4;
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int min = Math.min(length2, length);
        int i2 = 0;
        for (int i3 = 0; i3 < min; i3++) {
            char charAt = charSequence.charAt(i3);
            char charAt2 = charSequence2.charAt(i3);
            int i4 = charAt - charAt2;
            if (i4 != 0) {
                charAt = k0(charAt);
                charAt2 = k0(charAt2);
                i4 = charAt - charAt2;
            }
            if (charAt <= '9' && charAt2 <= '9' && charAt >= '0' && charAt2 >= '0') {
                if (i2 == 0) {
                    i2 = i4;
                }
                if (length2 - i3 < 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (length - i3 < 2) {
                    if (!z2) {
                        return -1;
                    }
                    return i2;
                } else if (z2) {
                    return 1;
                } else {
                    int i5 = i3 + 1;
                    char charAt3 = charSequence2.charAt(i5);
                    if (charAt3 <= '9' && charAt3 >= '0') {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    char charAt4 = charSequence.charAt(i5);
                    if (charAt4 <= '9' && charAt4 >= '0') {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        if (z3 && i2 != 0) {
                            return i2;
                        }
                        if (!z3) {
                            return -1;
                        }
                    } else if (z3) {
                        return 1;
                    }
                }
            } else if (i4 != 0) {
                return i4;
            } else {
                i2 = 0;
            }
        }
        return length - length2;
    }

    public static boolean g0(String str, String str2, String str3, String str4, n0.a aVar, boolean z2) {
        String str5;
        if (!aVar.b("cd '" + str4.replace("'", "'\\''") + "'")) {
            return false;
        }
        aVar.k(false);
        StringBuilder sb = new StringBuilder();
        sb.append(r());
        if (z2) {
            str5 = " a '";
        } else {
            str5 = " d '";
        }
        sb.append(str5);
        sb.append(str.replace("'", "'\\''"));
        sb.append("' ");
        sb.append(str2);
        sb.append(" -- ");
        sb.append(str3);
        if (!aVar.b(sb.toString()) || S(aVar) != 2) {
            return false;
        }
        return true;
    }

    public static void h(Context context, String str, boolean z2) {
        int i2;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (str.startsWith(".")) {
                str = "ru.zdevs.zarchiver".concat(str);
            }
            ComponentName componentName = new ComponentName("ru.zdevs.zarchiver", str);
            if (z2) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i2, 1);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h0(ru.zdevs.zarchiver.service.ZArchiverService r5, int r6, int r7) {
        /*
            int[] r0 = b.d.f98d
            monitor-enter(r0)
            r1 = r0[r6]     // Catch: java.lang.Throwable -> Laf
            r2 = 2097152(0x200000, float:2.938736E-39)
            r3 = r1 & r2
            r4 = 15
            if (r3 != r2) goto L1d
            r3 = 2162688(0x210000, float:3.030571E-39)
            if (r7 == r3) goto L13
            if (r7 != r4) goto L19
        L13:
            r3 = -2097153(0xffffffffffdfffff, float:NaN)
            r1 = r1 & r3
            r0[r6] = r1     // Catch: java.lang.Throwable -> Laf
        L19:
            if (r7 == r4) goto L1d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Laf
            return
        L1d:
            if (r7 != r2) goto L26
            r5 = r0[r6]     // Catch: java.lang.Throwable -> Laf
            r5 = r5 | r2
            r0[r6] = r5     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Laf
            return
        L26:
            r1 = r0[r6]     // Catch: java.lang.Throwable -> Laf
            r2 = r1 & 15
            if (r2 != r4) goto L32
            if (r7 == 0) goto L32
            r1 = r1 | r7
            r0[r6] = r1     // Catch: java.lang.Throwable -> Laf
            goto L34
        L32:
            r0[r6] = r7     // Catch: java.lang.Throwable -> Laf
        L34:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Laf
            r0 = 255(0xff, float:3.57E-43)
            r1 = 18
            r2 = 0
            if (r7 >= r0) goto L8c
            byte[] r5 = b.d.f99e
            r5 = r5[r6]
            r0 = -127(0xffffffffffffff81, float:NaN)
            if (r5 == r0) goto L6c
            r0 = -121(0xffffffffffffff87, float:NaN)
            if (r5 == r0) goto L6c
            r0 = -117(0xffffffffffffff8b, float:NaN)
            if (r5 == r0) goto L6c
            r0 = 1
            if (r5 == r0) goto L6c
            r0 = 13
            if (r5 == r0) goto L74
            r0 = 3
            if (r5 == r0) goto L6c
            r0 = 4
            if (r5 == r0) goto L74
            r0 = 5
            if (r5 == r0) goto L6c
            r0 = 7
            if (r5 == r0) goto L6c
            r0 = 8
            if (r5 == r0) goto L6c
            r0 = 10
            if (r5 == r0) goto L74
            r0 = 11
            if (r5 == r0) goto L6c
            goto Lae
        L6c:
            boolean r5 = ru.zdevs.zarchiver.archiver.C2JBridge.f1460c
            if (r5 == 0) goto L74
            byte r5 = (byte) r7
            ru.zdevs.zarchiver.archiver.C2JBridge.cSetStatus(r6, r5)
        L74:
            if (r7 != r4) goto Lae
            java.lang.Object[] r5 = ru.zdevs.zarchiver.archiver.C2JBridge.f1471n
            r5 = r5[r6]
            if (r5 == 0) goto L7f
            ru.zdevs.zarchiver.archiver.C2JBridge.b(r6, r2)
        L7f:
            java.lang.Object[] r5 = ru.zdevs.zarchiver.archiver.C2JBridge.f1470m
            r5 = r5[r6]
            if (r5 == 0) goto L88
            ru.zdevs.zarchiver.archiver.C2JBridge.a(r6, r1)
        L88:
            q0.a.h(r6)
            goto Lae
        L8c:
            r0 = 1048576(0x100000, float:1.469368E-39)
            r7 = r7 & r0
            if (r7 != r0) goto Lae
            java.lang.Object[] r7 = ru.zdevs.zarchiver.archiver.C2JBridge.f1471n     // Catch: java.lang.Exception -> La3
            r7 = r7[r6]     // Catch: java.lang.Exception -> La3
            if (r7 == 0) goto L9a
            ru.zdevs.zarchiver.archiver.C2JBridge.b(r6, r2)     // Catch: java.lang.Exception -> La3
        L9a:
            java.lang.Object[] r7 = ru.zdevs.zarchiver.archiver.C2JBridge.f1470m     // Catch: java.lang.Exception -> La3
            r7 = r7[r6]     // Catch: java.lang.Exception -> La3
            if (r7 == 0) goto La3
            ru.zdevs.zarchiver.archiver.C2JBridge.a(r6, r1)     // Catch: java.lang.Exception -> La3
        La3:
            if (r5 == 0) goto Lae
            r7 = 100
            r5.d(r6, r7)     // Catch: java.lang.Exception -> Lae
            r7 = 0
            r5.g(r6, r7)     // Catch: java.lang.Exception -> Lae
        Lae:
            return
        Laf:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Laf
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: b.d.h0(ru.zdevs.zarchiver.service.ZArchiverService, int, int):void");
    }

    public static String i(String str, String str2) {
        boolean z2;
        if (str == null) {
            return b0(str2);
        }
        if (str2.isEmpty()) {
            return str;
        }
        boolean z3 = false;
        if (str2.charAt(0) == '/') {
            z2 = true;
        } else {
            z2 = false;
        }
        int length = str.length();
        if (length > 0 && str.charAt(length - 1) == '/') {
            z3 = true;
        }
        if (z3 == z2) {
            if (z2) {
                return str + str2.substring(1);
            }
            return str + "/" + str2;
        }
        return str.concat(str2);
    }

    public static int i0(int i2, String str) {
        if (str != null) {
            try {
            } catch (Exception unused) {
                return i2;
            }
        }
        return Integer.parseInt(str);
    }

    public static b j(e eVar, g gVar, g gVar2, int i2, float f2, g gVar3, g gVar4, int i3, boolean z2) {
        b k2 = eVar.k();
        k2.a(gVar, gVar2, i2, f2, gVar3, gVar4, i3);
        if (z2) {
            g i4 = eVar.i();
            g i5 = eVar.i();
            a aVar = k2.f88c;
            aVar.c(i4, 1.0f);
            aVar.c(i5, -1.0f);
        }
        return k2;
    }

    public static long j0(long j2, String str) {
        if (str != null) {
            try {
            } catch (Exception unused) {
                return j2;
            }
        }
        return Long.parseLong(str);
    }

    public static b k(e eVar, g gVar, g gVar2, int i2, boolean z2) {
        b k2 = eVar.k();
        k2.d(gVar, gVar2, i2);
        if (z2) {
            k2.f88c.c(eVar.i(), 1);
        }
        return k2;
    }

    public static char k0(char c2) {
        if (c2 == '.') {
            return ' ';
        }
        if (c2 == ' ') {
            return '.';
        }
        return c2 < 128 ? ('A' > c2 || c2 > 'Z') ? c2 : (char) (c2 + ' ') : Character.toLowerCase(c2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
        switch(((r6.charAt(0) * 256) + r6.charAt(1))) {
            case 24933: goto L80;
            case 25209: goto L79;
            case 25454: goto L78;
            case 25701: goto L77;
            case 25971: goto L76;
            case 26226: goto L75;
            case 26731: goto L78;
            case 26988: goto L80;
            case 27248: goto L74;
            case 27504: goto L73;
            case 27506: goto L73;
            case 27514: goto L79;
            case 29301: goto L79;
            case 29537: goto L80;
            case 29561: goto L80;
            case 29815: goto L71;
            case 30049: goto L79;
            default: goto L65;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
        r0 = "zh_TW";
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
        r0 = "ko";
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ac, code lost:
        r0 = "ja";
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
        r0 = "fr";
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
        r0 = "es";
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b5, code lost:
        r0 = "de";
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b8, code lost:
        r0 = "zh_CN";
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bb, code lost:
        r0 = "ru";
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00be, code lost:
        r0 = "ar";
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c6, code lost:
        if (r2.startsWith("Europe") == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c8, code lost:
        r1 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int l(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.d.l(android.content.Context):int");
    }

    public static int m(long j2) {
        if (j2 < 0 || j2 > 2147483647L) {
            throw new ArithmeticException("unsigned integer overflow");
        }
        return (int) j2;
    }

    public static boolean n(String str, String str2) {
        int length = str.length() - str2.length();
        if (length != 0 && length != -1) {
            if (length != 1) {
                return false;
            }
            str2 = str;
            str = str2;
        }
        int length2 = str.length();
        int i2 = 0;
        while (true) {
            int i3 = length2 - 1;
            if (length2 != 0) {
                if (str.charAt(i2) != str2.charAt(i2)) {
                    return false;
                }
                i2++;
                length2 = i3;
            } else if (length == 0 || str2.charAt(i2) == '/') {
                return true;
            } else {
                return false;
            }
        }
    }

    public static List o() {
        Context c2 = ZApp.c(null);
        if (c2 == null) {
            return null;
        }
        PackageManager packageManager = c2.getPackageManager();
        List<PackageInfo> installedPackages = packageManager.getInstalledPackages(0);
        if (installedPackages != null && installedPackages.size() > 1) {
            return installedPackages;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Process exec = Runtime.getRuntime().exec("pm list packages");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()), 16384);
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(readLine.substring(readLine.indexOf(58) + 1), 0);
                    if (packageInfo != null) {
                        arrayList.add(packageInfo);
                    }
                } catch (Throwable unused) {
                }
            }
            exec.waitFor();
            m0.d.d(bufferedReader);
        } catch (Throwable unused2) {
        }
        return arrayList;
    }

    public static t0.b p(int i2, String str) {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        Cursor query;
        Cursor cursor = null;
        t0.b bVar = null;
        try {
            sQLiteDatabase = new t0.a(ZApp.f1281c).getReadableDatabase();
        } catch (SQLiteCantOpenDatabaseException unused) {
            sQLiteDatabase = null;
        }
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            if (i2 == 1000) {
                query = sQLiteDatabase.query("FA", null, "EXT = ?", new String[]{str}, null, null, "TYPE DESC");
            } else {
                query = sQLiteDatabase.query("FA", null, "EXT = ? AND TYPE = ?", new String[]{str, String.valueOf(i2)}, null, null, null);
            }
            try {
                if (query.moveToNext()) {
                    bVar = new t0.b();
                    query.getInt(0);
                    bVar.f1974a = query.getString(1);
                    bVar.f1975b = query.getString(2);
                    bVar.f1976c = query.getString(3);
                    bVar.f1977d = query.getInt(4);
                    bVar.f1978e = query.getInt(5);
                }
                m0.d.b(query);
                m0.d.d(sQLiteDatabase);
                return bVar;
            } catch (Throwable th2) {
                th = th2;
                cursor = query;
                m0.d.b(cursor);
                m0.d.d(sQLiteDatabase);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static h q(h hVar) {
        String str;
        if (hVar.g()) {
            if (hVar.h()) {
                str = "root";
            } else {
                str = "file";
            }
            return new h(str, hVar.f923c);
        }
        return hVar;
    }

    public static String r() {
        File file = null;
        String str = null;
        int i2 = -2;
        while (true) {
            if (i2 >= 3) {
                break;
            }
            if (i2 == -2) {
                str = "/data/data/ru.zdevs.zarchiver/bin/p7zbin";
            } else if (i2 != -1) {
                str = f97c[i2];
            } else {
                StringBuilder sb = new StringBuilder();
                if (C2JBridge.f1461d == null) {
                    C2JBridge.c(null);
                }
                sb.append(C2JBridge.f1461d);
                sb.append("/libp7zbin.so");
                str = sb.toString();
            }
            File file2 = new File(str);
            if (file2.exists()) {
                file = file2;
                break;
            }
            i2++;
        }
        if (file != null && file.exists() && !file.canExecute()) {
            File file3 = new File("/data/data/ru.zdevs.zarchiver/bin/p7zbin");
            if (file3.exists() && file3.length() == file.length()) {
                return "/data/data/ru.zdevs.zarchiver/bin/p7zbin";
            }
            if (file3.getParentFile() != null) {
                file3.getParentFile().mkdirs();
            }
            n0.b bVar = new n0.b();
            bVar.b("cp " + str + " /data/data/ru.zdevs.zarchiver/bin/p7zbin; chmod 755 '/data/data/ru.zdevs.zarchiver/bin/p7zbin'");
            bVar.close();
            return "/data/data/ru.zdevs.zarchiver/bin/p7zbin";
        }
        return str;
    }

    public static String s(String str) {
        int i2;
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf >= 0 && str.length() > (i2 = lastIndexOf + 1)) {
            return u0.h.i(str.substring(i2));
        }
        return "";
    }

    public static Field t(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException | SecurityException unused) {
            return null;
        }
    }

    public static String u(String str) {
        if (e0.a.m().n(str)) {
            String i2 = e0.a.m().i();
            if (!u0.h.e(i2)) {
                return i2;
            }
        }
        return s(str);
    }

    public static int v() {
        synchronized (f98d) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (K(f98d[i2], 1048576)) {
                    return i2;
                }
            }
            return -1;
        }
    }

    public static Method w(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException | SecurityException unused) {
            return null;
        }
    }

    public static String x(String str) {
        byte byteValue;
        if (u0.h.e(str)) {
            return "application/octet-stream";
        }
        String i2 = u0.h.i(str);
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(i2);
        if (mimeTypeFromExtension != null) {
            return mimeTypeFromExtension;
        }
        if (i2.equals("7z")) {
            return "application/x-7z-compressed";
        }
        if (i2.equals("bz2")) {
            return "application/x-bzip2";
        }
        if (i2.equals("gz")) {
            return "application/x-gzip";
        }
        if (i2.equals("xz")) {
            return "application/x-xz";
        }
        if (i2.equals("lz4")) {
            return "application/x-lz4";
        }
        if (!i2.equals("zst") && !i2.equals("zstd")) {
            if (i2.equals("mobi")) {
                return "application/x-mobipocket-ebook";
            }
            if (i2.equals("fb2")) {
                return "application/x-fictionbook+xml";
            }
            if (f96b == null) {
                Q();
            }
            Byte b2 = (Byte) f96b.get(i2);
            if (b2 == null) {
                byteValue = 0;
            } else {
                byteValue = b2.byteValue();
            }
            if (byteValue == 11) {
                return "text/".concat(i2);
            }
            if (byteValue == 5) {
                return "application/msword";
            }
            if (byteValue == 8) {
                return "application/msexcel";
            }
            if (byteValue == 10) {
                return "application/mspowerpoint";
            }
            if (byteValue == 9) {
                return "image/".concat(i2);
            }
            if (byteValue == 7) {
                return "audio/".concat(i2);
            }
            if (byteValue == 14) {
                return "video/".concat(i2);
            }
            return "application/x-".concat(i2);
        }
        return "application/zstd";
    }

    public static String y(String str) {
        int lastIndexOf = str.lastIndexOf(47, str.length() - 2);
        if (lastIndexOf != -1 && str.length() > 1) {
            return Y(str.substring(lastIndexOf + 1));
        }
        return str;
    }

    public static int z(OutputStream outputStream) {
        Method w2;
        if (!(outputStream instanceof FileOutputStream)) {
            return -1;
        }
        try {
            FileDescriptor fd = ((FileOutputStream) outputStream).getFD();
            if (fd == null || (w2 = w(FileDescriptor.class, "getInt$", new Class[0])) == null) {
                return -1;
            }
            return ((Integer) w2.invoke(fd, new Object[0])).intValue();
        } catch (Exception unused) {
            return -1;
        }
    }

    @Override // g0.d
    public boolean a(g0.g gVar, h hVar, byte b2, int[] iArr, i iVar, boolean z2) {
        if (!hVar.k()) {
            return false;
        }
        int d2 = k0.c.d(hVar);
        if (iArr.length == 1 && (!z2 || s0.b.l(4096))) {
            gVar.a(3);
        }
        gVar.a(22);
        if (z2) {
            gVar.a(24);
            if (!K(d2, 256)) {
                gVar.a(25);
                gVar.a(23);
            }
        }
        return true;
    }

    @Override // g0.d
    public boolean b(g0.g gVar, h hVar, byte b2, int[] iArr, c0.b bVar) {
        if (!hVar.k()) {
            return false;
        }
        int d2 = k0.c.d(hVar);
        gVar.a(22);
        gVar.a(24);
        if (!K(d2, 256)) {
            gVar.a(25);
            gVar.a(23);
            if (iArr.length == 1) {
                gVar.a(27);
            }
        }
        return true;
    }

    @Override // g0.d
    public boolean c(g0.g gVar, h hVar, byte b2, int[] iArr, c0.b bVar) {
        if (!hVar.k()) {
            return false;
        }
        if (iArr.length > 1) {
            gVar.a(24);
        } else {
            gVar.a(3);
        }
        gVar.a(22);
        return true;
    }
}
