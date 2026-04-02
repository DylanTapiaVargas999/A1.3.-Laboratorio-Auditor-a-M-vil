package u0;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.system.Os;
import java.io.File;
import java.net.URLDecoder;
import java.util.Iterator;
import ru.zdevs.zarchiver.ZApp;
import w0.c;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f1988a = {"/storage/emulated/", "/sdcard/"};

    public static boolean a(String str) {
        return str != null && new File(str).exists();
    }

    public static String b(Uri uri, String str, String[] strArr) {
        Throwable th;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            cursor = ZApp.e().getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                        cursor.close();
                        return string;
                    }
                } catch (Exception unused) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Exception unused2) {
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String c(Context context, Uri uri) {
        Context c2 = ZApp.c(context);
        if (c2 == null) {
            return null;
        }
        try {
            Cursor query = c2.getContentResolver().query(uri, null, null, null, null);
            if (query == null) {
                if (query != null) {
                    query.close();
                }
                return null;
            }
            int columnIndex = query.getColumnIndex("_display_name");
            query.moveToFirst();
            String string = query.getString(columnIndex);
            query.close();
            return string;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String d(Context context, Uri uri) {
        Throwable th;
        ParcelFileDescriptor parcelFileDescriptor;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        try {
            parcelFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptor == null) {
                m0.d.c(parcelFileDescriptor);
                return null;
            }
            try {
                String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
                m0.d.c(parcelFileDescriptor);
                return readlink;
            } catch (Exception unused) {
                m0.d.c(parcelFileDescriptor);
                return null;
            } catch (Throwable th2) {
                th = th2;
                parcelFileDescriptor2 = parcelFileDescriptor;
                m0.d.c(parcelFileDescriptor2);
                throw th;
            }
        } catch (Exception unused2) {
            parcelFileDescriptor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String e(Context context, Uri uri) {
        Uri uri2 = null;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if ("com.android.externalstorage.documents".equals(uri.getAuthority())) {
                String[] split = DocumentsContract.getDocumentId(uri).split(":");
                String str = split[0];
                if ("primary".equalsIgnoreCase(str)) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                } else if ("home".equalsIgnoreCase(str)) {
                    return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS) + "/" + split[1];
                } else {
                    c.a f2 = w0.c.f(str);
                    if (f2 != null) {
                        return f2.f2054b + "/" + split[1];
                    }
                }
            } else if ("com.android.providers.downloads.documents".equals(uri.getAuthority())) {
                return b(ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(DocumentsContract.getDocumentId(uri))), null, null);
            } else {
                if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
                    String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
                    String str2 = split2[0];
                    if ("image".equals(str2)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str2)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str2)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return b(uri2, "_id=?", new String[]{split2[1]});
                }
            }
        } else if ("content".equalsIgnoreCase(uri.getScheme())) {
            if ("com.google.android.apps.photos.content".equals(uri.getAuthority())) {
                return uri.getLastPathSegment();
            }
            return b(uri, null, null);
        }
        return null;
    }

    public static String f(Context context, Uri uri) {
        String str;
        if (uri == null) {
            return null;
        }
        if ("file".equals(uri.getScheme())) {
            return uri.getPath();
        }
        if (!"content".equals(uri.getScheme())) {
            return null;
        }
        uri.toString();
        Context c2 = ZApp.c(context);
        if (c2 != null) {
            try {
                str = e(c2, uri);
            } catch (Exception unused) {
                str = null;
            }
            if (a(str)) {
                return str;
            }
            String d2 = d(c2, uri);
            if (a(d2)) {
                return d2;
            }
        }
        String query = uri.getQuery();
        if (query != null && query.contains("file://")) {
            String decode = URLDecoder.decode(query.substring(query.indexOf("file://") + 7));
            if (a(decode)) {
                return decode;
            }
        }
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf("%3A");
        if (indexOf > 0) {
            String decode2 = URLDecoder.decode(uri2.substring(indexOf + 3));
            Iterator it = w0.c.k().iterator();
            while (it.hasNext()) {
                File file = new File(((c.a) it.next()).f2054b, decode2);
                if (file.exists()) {
                    return file.getAbsolutePath();
                }
            }
        }
        String[] strArr = f1988a;
        for (int i2 = 0; i2 < 2; i2++) {
            int indexOf2 = uri2.indexOf(strArr[i2]);
            if (indexOf2 >= 0) {
                int indexOf3 = uri2.indexOf("?", indexOf2);
                if (indexOf3 < 0) {
                    indexOf3 = uri2.length();
                }
                String decode3 = URLDecoder.decode(uri2.substring(indexOf2, indexOf3));
                if (a(decode3)) {
                    return decode3;
                }
            }
        }
        return null;
    }
}
