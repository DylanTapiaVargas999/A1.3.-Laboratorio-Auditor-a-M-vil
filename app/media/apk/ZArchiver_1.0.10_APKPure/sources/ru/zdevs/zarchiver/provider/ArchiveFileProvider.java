package ru.zdevs.zarchiver.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import b.d;
import g0.h;
import g1.c;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public class ArchiveFileProvider extends ContentProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f1551a = {"_display_name", "_size"};

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final h f1552a;

        /* renamed from: b  reason: collision with root package name */
        public final String f1553b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1554c;

        /* renamed from: d  reason: collision with root package name */
        public final long f1555d;

        public a(h hVar, String str, int i2, long j2) {
            this.f1552a = hVar;
            this.f1553b = str;
            this.f1554c = i2;
            this.f1555d = j2;
        }
    }

    public static a b(Context context, Uri uri) {
        String str;
        int i2;
        String str2;
        String a2;
        String path = uri.getPath();
        if (path != null) {
            int indexOf = path.indexOf("&FILE=");
            String str3 = null;
            if (indexOf > 0) {
                str = path.substring(indexOf + 6);
                path = path.substring(0, indexOf);
            } else {
                str = null;
            }
            int indexOf2 = path.indexOf("&L=");
            long j2 = -2;
            if (indexOf2 > 0) {
                j2 = d.j0(-2L, path.substring(indexOf2 + 3));
                path = path.substring(0, indexOf2);
            }
            long j3 = j2;
            int indexOf3 = path.indexOf("&S=");
            if (indexOf3 > 0) {
                int i02 = d.i0(0, path.substring(indexOf3 + 3));
                path = path.substring(0, indexOf3);
                i2 = i02;
            } else {
                i2 = 0;
            }
            int indexOf4 = path.indexOf("&ID=");
            if (indexOf4 > 0) {
                str2 = path.substring(indexOf4 + 4);
                path = path.substring(0, indexOf4);
            } else {
                str2 = null;
            }
            int indexOf5 = path.indexOf("&TYPE=");
            if (indexOf5 > 0) {
                str3 = path.substring(indexOf5 + 6);
                path = path.substring(0, indexOf5);
            }
            String fragment = uri.getFragment();
            if (fragment != null) {
                try {
                    a2 = c.a(context, path, fragment);
                } catch (c.a | ParseException unused) {
                    throw new IllegalStateException("Password expired");
                }
            } else {
                a2 = fragment;
            }
            if (str == null && str2 == null) {
                throw new IllegalStateException("Incorrect Uri");
            }
            if (str == null) {
                str = "";
            }
            h hVar = new h("arch", path, str);
            hVar.f924d = str2;
            hVar.f922b = str3;
            hVar.f926f = 0;
            return new a(hVar, a2, i2, j3);
        }
        throw new IllegalStateException("Incorrect Uri");
    }

    public static Uri d(Context context, h hVar, String str, long j2, String str2, int i2) {
        String sb;
        StringBuilder sb2 = new StringBuilder(hVar.f923c);
        if (str != null) {
            sb2.append("&TYPE=");
            sb2.append(str);
        }
        if (hVar.f924d != null) {
            sb2.append("&ID=");
            sb2.append(hVar.f924d);
        }
        sb2.append("&S=");
        sb2.append(i2);
        sb2.append("&L=");
        sb2.append(j2);
        sb2.append("&FILE=");
        sb2.append(hVar.f925e);
        Uri.Builder path = new Uri.Builder().scheme("content").authority("ru.zdevs.zarchiver.archive").path(sb2.toString());
        String str3 = hVar.f923c;
        if (str2 == null) {
            sb = null;
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmm", Locale.ENGLISH);
            Calendar calendar = Calendar.getInstance();
            i.a aVar = new i.a(context);
            String format = simpleDateFormat.format(calendar.getTime());
            StringBuilder sb3 = new StringBuilder("DP");
            sb3.append(aVar.b(format + aVar.b(str2, i.a.c(format)), i.a.c(str3)));
            sb = sb3.toString();
        }
        return path.fragment(sb).build();
    }

    public final Context a() {
        ZApp zApp = ZApp.f1281c;
        if (zApp != null) {
            return zApp;
        }
        if (getContext() != null) {
            Context applicationContext = getContext().getApplicationContext();
            if (applicationContext != null) {
                return applicationContext;
            }
            return getContext();
        }
        return null;
    }

    public final a c(Uri uri) {
        Context context = getContext();
        if (context != null) {
            return b(context, uri);
        }
        throw new IllegalStateException("No Context attached");
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("No support updates");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        String mimeTypeFromExtension;
        String s2 = d.s(c(uri).f1552a.f925e);
        if (u0.h.e(s2) && (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(s2)) != null) {
            return mimeTypeFromExtension;
        }
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No support inserts");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context a2 = a();
        if (a2 != null) {
            ZApp.b(a2);
        }
        w0.c.c(a2);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e0, code lost:
        if (r4 == false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009a  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.ParcelFileDescriptor openFile(android.net.Uri r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.provider.ArchiveFileProvider.openFile(android.net.Uri, java.lang.String):android.os.ParcelFileDescriptor");
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String[] strArr3;
        int i2;
        a c2 = c(uri);
        if (strArr == null) {
            strArr3 = f1551a;
        } else {
            strArr3 = strArr;
        }
        String e2 = c2.f1552a.e();
        int length = strArr3.length;
        String[] strArr4 = new String[length];
        int length2 = strArr3.length;
        Object[] objArr = new Object[length2];
        int i3 = 0;
        for (String str3 : strArr3) {
            strArr4[i3] = str3;
            if ("_display_name".equals(str3)) {
                i2 = i3 + 1;
                objArr[i3] = e2;
            } else if ("_size".equals(str3)) {
                i2 = i3 + 1;
                long j2 = c2.f1555d;
                if (j2 <= 0) {
                    j2 = 0;
                }
                objArr[i3] = Long.valueOf(j2);
            } else if ("mime_type".equals(str3)) {
                i2 = i3 + 1;
                objArr[i3] = d.x(e2);
            }
            i3 = i2;
        }
        if (length != i3) {
            String[] strArr5 = new String[i3];
            System.arraycopy(strArr4, 0, strArr5, 0, i3);
            strArr4 = strArr5;
        }
        if (length2 != i3) {
            Object[] objArr2 = new Object[i3];
            System.arraycopy(objArr, 0, objArr2, 0, i3);
            objArr = objArr2;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr4, 1);
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No support updates");
    }
}
