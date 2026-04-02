package m0;

import android.database.Cursor;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import android.text.GetChars;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.archiver.C2JBridge;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static String f1046a;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final byte[] f1047a;

        /* renamed from: b  reason: collision with root package name */
        public final String f1048b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f1049c;

        public a(byte[] bArr, String str, boolean z2) {
            this.f1047a = bArr;
            this.f1048b = str;
            this.f1049c = z2;
        }
    }

    public static boolean a(String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            Matcher matcher = Pattern.compile("[|:<*>?\\\\]").matcher(str);
            if (matcher.find()) {
                ZApp.j("Name contains an invalid character: " + matcher.group());
                return true;
            }
            return false;
        }
        return false;
    }

    public static void b(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void c(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void e(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void f(ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException unused) {
            }
        }
    }

    public static String g() {
        String str = f1046a;
        if (str != null) {
            return str;
        }
        File file = null;
        try {
            file = ZApp.e().getExternalFilesDir(null);
        } catch (Exception unused) {
        }
        if (file != null) {
            f1046a = file.getAbsolutePath();
        } else {
            f1046a = w0.c.i().f2054b + "/Android/data/ru.zdevs.zarchiver/files";
        }
        return f1046a;
    }

    public static boolean h(String str) {
        return j(str);
    }

    public static boolean i(String str) {
        boolean z2;
        boolean z3 = true;
        boolean z4 = false;
        if (Os.lstat(str) != null) {
            z2 = true;
            if (z2 && Build.VERSION.SDK_INT > 33) {
                if (C2JBridge.f1460c || C2JBridge.e()) {
                    if (C2JBridge.cIsExist(str) != 0) {
                        z3 = false;
                    }
                    z4 = z3;
                }
                return z4;
            }
        }
        z2 = false;
        return z2 ? z2 : z2;
    }

    public static boolean j(String str) {
        try {
            return Os.access(str, OsConstants.F_OK);
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean k(String str) {
        String str2 = f1046a;
        if (str2 != null) {
            return str.startsWith(str2);
        }
        return str.contains("/Android/data/ru.zdevs.zarchiver/files/");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0064, code lost:
        if (r4 == '3') goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072 A[Catch: all -> 0x00c8, TryCatch #1 {all -> 0x00c8, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0011, B:36:0x0079, B:13:0x002a, B:15:0x0032, B:17:0x003a, B:18:0x0040, B:20:0x004c, B:22:0x0052, B:30:0x0066, B:32:0x006d, B:34:0x0072), top: B:59:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b7 A[Catch: all -> 0x00c5, TryCatch #0 {all -> 0x00c5, blocks: (B:37:0x0095, B:38:0x009a, B:41:0x00a2, B:45:0x00ac, B:46:0x00b3, B:48:0x00b7, B:49:0x00ba), top: B:57:0x0095 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static m0.d.a l(java.io.InputStream r6, ru.zdevs.zarchiver.ui.editor.b r7, java.lang.String r8, u0.d r9) {
        /*
            r0 = 0
            if (r8 != 0) goto L24
            boolean r8 = r6.markSupported()     // Catch: java.lang.Throwable -> Lc8
            r1 = 4096(0x1000, float:5.74E-42)
            if (r8 != 0) goto L11
            java.io.BufferedInputStream r8 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> Lc8
            r8.<init>(r6, r1)     // Catch: java.lang.Throwable -> Lc8
            r6 = r8
        L11:
            r6.mark(r1)     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r8 = s.b.a(r6)     // Catch: java.lang.Throwable -> Lc8
            r6.reset()     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r1 = "US-ASCII"
            boolean r1 = r1.equals(r8)     // Catch: java.lang.Throwable -> Lc8
            if (r1 == 0) goto L24
            r8 = r0
        L24:
            r1 = 0
            if (r8 != 0) goto L2a
            java.lang.String r8 = "UTF-8"
            goto L78
        L2a:
            java.lang.String r2 = "UTF-"
            boolean r2 = r8.startsWith(r2)     // Catch: java.lang.Throwable -> Lc8
            if (r2 == 0) goto L78
            boolean r2 = r6.markSupported()     // Catch: java.lang.Throwable -> Lc8
            r3 = 16
            if (r2 != 0) goto L40
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> Lc8
            r2.<init>(r6, r3)     // Catch: java.lang.Throwable -> Lc8
            r6 = r2
        L40:
            r6.mark(r3)     // Catch: java.lang.Throwable -> Lc8
            r2 = 4
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> Lc8
            int r4 = r6.read(r3)     // Catch: java.lang.Throwable -> Lc8
            if (r4 != r2) goto L6c
            java.lang.String r4 = s.b.b(r3)     // Catch: java.lang.Throwable -> Lc8
            if (r4 == 0) goto L6c
            char r4 = r8.charAt(r2)     // Catch: java.lang.Throwable -> Lc8
            r5 = 56
            if (r4 != r5) goto L5c
            r2 = 3
            goto L66
        L5c:
            r5 = 49
            if (r4 != r5) goto L62
            r2 = 2
            goto L66
        L62:
            r5 = 51
            if (r4 != r5) goto L6c
        L66:
            byte[] r4 = new byte[r2]     // Catch: java.lang.Throwable -> Lc8
            java.lang.System.arraycopy(r3, r1, r4, r1, r2)     // Catch: java.lang.Throwable -> Lc8
            goto L6d
        L6c:
            r4 = r0
        L6d:
            r6.reset()     // Catch: java.lang.Throwable -> Lc8
            if (r4 == 0) goto L79
            int r2 = r4.length     // Catch: java.lang.Throwable -> Lc8
            long r2 = (long) r2     // Catch: java.lang.Throwable -> Lc8
            r6.skip(r2)     // Catch: java.lang.Throwable -> Lc8
            goto L79
        L78:
            r4 = r0
        L79:
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r8)     // Catch: java.lang.Throwable -> Lc8
            java.nio.charset.CharsetDecoder r2 = r2.newDecoder()     // Catch: java.lang.Throwable -> Lc8
            java.nio.charset.CodingErrorAction r3 = java.nio.charset.CodingErrorAction.REPLACE     // Catch: java.lang.Throwable -> Lc8
            r2.onMalformedInput(r3)     // Catch: java.lang.Throwable -> Lc8
            java.nio.charset.CodingErrorAction r3 = java.nio.charset.CodingErrorAction.REPLACE     // Catch: java.lang.Throwable -> Lc8
            r2.onUnmappableCharacter(r3)     // Catch: java.lang.Throwable -> Lc8
            m0.g r3 = new m0.g     // Catch: java.lang.Throwable -> Lc8
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Lc8
            r5.<init>(r6, r2)     // Catch: java.lang.Throwable -> Lc8
            r3.<init>(r5)     // Catch: java.lang.Throwable -> Lc8
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc5
            r6.<init>()     // Catch: java.lang.Throwable -> Lc5
        L9a:
            boolean r2 = r3.c(r6)     // Catch: java.lang.Throwable -> Lc5
            if (r2 == 0) goto Lb3
            if (r9 == 0) goto Lac
            boolean r2 = r9.isCancelled()     // Catch: java.lang.Throwable -> Lc5
            if (r2 == 0) goto Lac
            d(r3)
            return r0
        Lac:
            r7.o(r6)     // Catch: java.lang.Throwable -> Lc5
            r6.setLength(r1)     // Catch: java.lang.Throwable -> Lc5
            goto L9a
        Lb3:
            int r6 = r7.f1702c     // Catch: java.lang.Throwable -> Lc5
            if (r6 != 0) goto Lba
            r7.clear()     // Catch: java.lang.Throwable -> Lc5
        Lba:
            m0.d$a r6 = new m0.d$a     // Catch: java.lang.Throwable -> Lc5
            boolean r7 = r3.f1064f     // Catch: java.lang.Throwable -> Lc5
            r6.<init>(r4, r8, r7)     // Catch: java.lang.Throwable -> Lc5
            d(r3)
            return r6
        Lc5:
            r6 = move-exception
            r0 = r3
            goto Lc9
        Lc8:
            r6 = move-exception
        Lc9:
            d(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.d.l(java.io.InputStream, ru.zdevs.zarchiver.ui.editor.b, java.lang.String, u0.d):m0.d$a");
    }

    public static String m(DataInputStream dataInputStream, boolean z2) {
        int read;
        byte[] bArr = new byte[1024];
        int i2 = 0;
        while (true) {
            if (!z2 && dataInputStream.available() <= 0) {
                read = -1;
            } else {
                read = dataInputStream.read();
            }
            if (read != -1) {
                if (read != 10) {
                    if (read != 13) {
                        bArr[i2] = (byte) read;
                        i2++;
                    }
                } else {
                    return new String(bArr, 0, i2, "UTF-8");
                }
            } else if (i2 == 0) {
                return null;
            } else {
                return new String(bArr, 0, i2, "UTF-8");
            }
        }
    }

    public static void n(OutputStream outputStream, CharSequence charSequence, a aVar, long j2) {
        char[] cArr;
        String charSequence2;
        byte[] bytes;
        byte[] bArr = aVar.f1047a;
        if (bArr != null) {
            outputStream.write(bArr);
        }
        int length = charSequence.length();
        boolean z2 = charSequence instanceof GetChars;
        if (z2) {
            cArr = new char[8192];
        } else {
            cArr = null;
        }
        long j3 = 0;
        int i2 = 0;
        while (i2 < length) {
            int min = Math.min(i2 + 8192, length);
            if (z2) {
                ((GetChars) charSequence).getChars(i2, min, cArr, 0);
                charSequence2 = new String(cArr, 0, min - i2);
            } else {
                charSequence2 = charSequence.subSequence(i2, min).toString();
            }
            if (aVar.f1049c) {
                charSequence2 = charSequence2.replace("\n", "\r\n");
            }
            outputStream.write(charSequence2.getBytes(aVar.f1048b));
            j3 += bytes.length;
            i2 = min;
        }
        outputStream.flush();
        if (j2 > j3 && (outputStream instanceof FileOutputStream)) {
            try {
                Os.ftruncate(((FileOutputStream) outputStream).getFD(), j3);
            } catch (Exception unused) {
            }
        }
    }
}
