package ru.zdevs.zarchiver.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileNotFoundException;
import k0.c;
import m0.d;
import ru.zdevs.zarchiver.ZApp;
import u0.h;
/* loaded from: classes.dex */
public class PluginFileProvider extends ContentProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f1557a = {"_display_name", "_size"};

    public static String a(Uri uri) {
        return d.g() + '/' + uri.getFragment();
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("No support updates");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        String mimeTypeFromExtension;
        String s2 = b.d.s(uri.getFragment());
        if (h.e(s2) && (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(s2)) != null) {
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
        Context context = ZApp.f1281c;
        if (context == null) {
            if (getContext() != null) {
                context = getContext().getApplicationContext();
                if (context == null) {
                    context = getContext();
                }
            } else {
                context = null;
            }
        }
        if (context != null) {
            c.h(context);
            return true;
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        boolean z2;
        String str2;
        int indexOf;
        String substring;
        String str3;
        String str4;
        String str5;
        String a2 = a(uri);
        int b2 = g1.c.b(str);
        if (b.d.K(b2, 268435456) && !b.d.K(b2, 536870912)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return ParcelFileDescriptor.open(new File(a2), b2);
        }
        if (b.d.K(b2, 536870912)) {
            String path = uri.getPath();
            boolean startsWith = path.startsWith("/");
            int indexOf2 = path.indexOf(":/");
            g0.h hVar = null;
            r1 = null;
            String str6 = null;
            if (indexOf2 >= 0) {
                String substring2 = path.substring(startsWith ? 1 : 0, indexOf2);
                int i2 = indexOf2 + 2;
                int indexOf3 = path.indexOf(47, i2);
                if (indexOf3 > i2) {
                    str2 = path.substring(i2, indexOf3);
                    i2 = indexOf3;
                } else {
                    str2 = null;
                }
                int indexOf4 = path.indexOf(35, i2);
                if (indexOf4 < 0) {
                    indexOf = path.indexOf(36, i2);
                } else {
                    indexOf = path.indexOf(36, indexOf4 + 1);
                }
                if (indexOf4 > i2) {
                    substring = path.substring(i2, indexOf4);
                    if (indexOf > indexOf4) {
                        str4 = path.substring(indexOf4 + 1, indexOf);
                        str5 = path.substring(indexOf);
                        g0.h hVar2 = new g0.h(substring2, substring, str4, str2);
                        hVar2.f924d = str5;
                        hVar = hVar2;
                    } else {
                        str3 = path.substring(indexOf4 + 1);
                    }
                } else {
                    if (indexOf > i2) {
                        substring = path.substring(i2, indexOf);
                        str6 = path.substring(indexOf);
                    } else {
                        substring = path.substring(i2);
                    }
                    str3 = "";
                }
                String str7 = str6;
                str4 = str3;
                str5 = str7;
                g0.h hVar22 = new g0.h(substring2, substring, str4, str2);
                hVar22.f924d = str5;
                hVar = hVar22;
            }
            if (hVar != null) {
                if (b.d.K(c.d(hVar), 256)) {
                    throw new IllegalArgumentException("ZArchiver: Remote storage is read only");
                }
                throw new IllegalArgumentException("ZArchiver: Edit file is supported only in Donation/Pro version");
            }
            throw new FileNotFoundException();
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String[] strArr3;
        int i2;
        String a2 = a(uri);
        if (strArr == null) {
            strArr3 = f1557a;
        } else {
            strArr3 = strArr;
        }
        try {
            File file = new File(a2);
            if (!file.exists()) {
                return null;
            }
            int length = strArr3.length;
            String[] strArr4 = new String[length];
            int length2 = strArr3.length;
            Object[] objArr = new Object[length2];
            int i3 = 0;
            for (String str3 : strArr3) {
                if ("_display_name".equals(str3)) {
                    strArr4[i3] = "_display_name";
                    i2 = i3 + 1;
                    objArr[i3] = b.d.y(a2);
                } else if ("_size".equals(str3)) {
                    strArr4[i3] = "_size";
                    i2 = i3 + 1;
                    objArr[i3] = Long.valueOf(file.length());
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
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No support updates");
    }
}
