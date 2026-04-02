package ru.zdevs.zarchiver.archiver;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import android.os.storage.StorageManager;
import b.d;
import d0.e;
import d0.f;
import d0.g;
import d0.h;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public class NArc implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public volatile long f1472a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1473b;

    /* renamed from: c  reason: collision with root package name */
    public volatile Closeable f1474c = null;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1475d = new Object();

    /* loaded from: classes.dex */
    public static class NArcException extends Exception {
        public NArcException(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static class NArcItem {
        private final long mMTime;
        private final String mPath;
        private final long mSize;

        public NArcItem(String str, long j2, long j3) {
            this.mPath = str;
            this.mSize = j2;
            this.mMTime = j3;
        }

        public long getModifyTime() {
            return this.mMTime;
        }

        public String getPath() {
            return this.mPath;
        }

        public long getSize() {
            if (isDir()) {
                return 0L;
            }
            return this.mSize;
        }

        public boolean isDir() {
            return this.mSize == -2;
        }
    }

    /* loaded from: classes.dex */
    public static class NArcPasswordException extends NArcException {
        public NArcPasswordException() {
            super("Wrong password");
        }
    }

    /* loaded from: classes.dex */
    public static class NArcStreamOutsidePipePosition extends NArcException {
        public NArcStreamOutsidePipePosition() {
            super("Stream outside pipe position");
        }
    }

    public NArc(long j2, String str) {
        this.f1472a = j2;
        this.f1473b = str;
    }

    private static native long cArchiveOpen(String str, String str2, String str3);

    private static native void cCancel(long j2);

    private static native void cClose(long j2);

    private static native NArcItem cGetItem(long j2, int i2, String str);

    private static native int cGetItemCount(long j2);

    private static native long[] cGetStream(long j2, int i2, String str);

    private static native int cSetComment(long j2, String str);

    private static native void cWaitEndStream(long j2, long j3);

    public static NArc j(String str) {
        return k(str, "zip", null);
    }

    public static NArc k(String str, String str2, String str3) {
        if (!C2JBridge.f1460c && !C2JBridge.e()) {
            throw new NArcException("Fail to load library");
        }
        long cArchiveOpen = cArchiveOpen(str, str2, str3);
        if (cArchiveOpen == 0) {
            return null;
        }
        d.y(str);
        return new NArc(cArchiveOpen, str);
    }

    public static NArc l(String str) {
        String str2;
        if (h.d().e(str)) {
            str2 = h.d().c(false);
        } else {
            str2 = null;
        }
        return k(str, d.u(str), str2);
    }

    public final void a() {
        synchronized (this.f1475d) {
            if (!isClosed()) {
                cCancel(this.f1472a);
            }
        }
    }

    public final void b(InputStream inputStream) {
        m0.d.d(inputStream);
        close();
    }

    public final void c() {
        Closeable closeable = this.f1474c;
        this.f1474c = null;
        if (closeable instanceof g) {
            try {
                g gVar = (g) closeable;
                if (gVar.f442b.c()) {
                    gVar.close();
                    return;
                }
                return;
            } catch (IOException unused) {
                return;
            }
        }
        m0.d.d(closeable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        d.y(this.f1473b);
        synchronized (this.f1475d) {
            if (isClosed()) {
                return;
            }
            long j2 = this.f1472a;
            this.f1472a = 0L;
            c();
            synchronized (this) {
                cClose(j2);
            }
        }
    }

    public final ParcelFileDescriptor d(int i2, String str, int i3) {
        ZApp zApp = ZApp.f1281c;
        if (zApp == null) {
            return null;
        }
        return e(zApp, i2, str, i3, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [d0.e] */
    public final synchronized ParcelFileDescriptor e(Context context, int i2, String str, int i3, boolean z2) {
        a aVar;
        int i4;
        NArc nArc;
        if (isClosed()) {
            return null;
        }
        c();
        if (i2 < 0 && str != null) {
            try {
                str = d.b0(str);
            } catch (IOException unused) {
                return null;
            } catch (NArcStreamOutsidePipePosition unused2) {
                String str2 = str;
                if (m()) {
                    return e(context, i2, str2, i3, z2);
                }
                return null;
            }
        } else {
            str = null;
        }
        long[] cGetStream = cGetStream(this.f1472a, i2, str);
        if (cGetStream == null) {
            return null;
        }
        if (i3 != 0) {
            long j2 = cGetStream[1];
            if (j2 > 0) {
                i4 = (int) j2;
            } else {
                i4 = Integer.MAX_VALUE;
            }
            int min = Math.min(i3, i4);
            if (z2) {
                nArc = this;
            } else {
                nArc = null;
            }
            aVar = new e(cGetStream, min, nArc);
        } else {
            aVar = new a(this, i2, str, cGetStream, z2);
        }
        g gVar = new g(this, aVar, ((StorageManager) context.getSystemService("storage")).openProxyFileDescriptor(268435456, aVar, aVar.getHandler()));
        this.f1474c = gVar;
        return gVar;
    }

    public final synchronized NArcItem f(int i2) {
        if (isClosed()) {
            return null;
        }
        return cGetItem(this.f1472a, i2, null);
    }

    public final void finalize() {
        if (!isClosed()) {
            close();
        }
    }

    public final synchronized int g() {
        int i2 = 0;
        if (isClosed()) {
            return 0;
        }
        int cGetItemCount = cGetItemCount(this.f1472a);
        if (cGetItemCount >= 0) {
            i2 = cGetItemCount;
        }
        return i2;
    }

    public final synchronized f h(int i2, String str) {
        String b02;
        if (isClosed()) {
            return null;
        }
        c();
        try {
            long j2 = this.f1472a;
            if (str == null) {
                b02 = null;
            } else {
                b02 = d.b0(str);
            }
            long[] cGetStream = cGetStream(j2, i2, b02);
            if (cGetStream == null) {
                return null;
            }
            f fVar = new f(this, (int) cGetStream[0], cGetStream[1], cGetStream[2]);
            this.f1474c = fVar;
            return fVar;
        } catch (NArcStreamOutsidePipePosition unused) {
            if (!m()) {
                return null;
            }
            return h(i2, str);
        }
    }

    public final synchronized long[] i(int i2, String str) {
        if (isClosed()) {
            return null;
        }
        try {
            return cGetStream(this.f1472a, i2, str);
        } catch (NArcStreamOutsidePipePosition unused) {
            if (!m()) {
                return null;
            }
            return i(i2, str);
        }
    }

    public final boolean isClosed() {
        return this.f1472a == 0;
    }

    public final synchronized boolean m() {
        boolean z2 = false;
        if (isClosed()) {
            return false;
        }
        close();
        this.f1472a = cArchiveOpen(this.f1473b, null, null);
        if (this.f1472a != 0) {
            z2 = true;
        }
        return z2;
    }

    public final synchronized int n(String str) {
        if (isClosed()) {
            return -1;
        }
        return cSetComment(this.f1472a, str);
    }

    public final synchronized void o(long j2) {
        if (isClosed()) {
            return;
        }
        cWaitEndStream(this.f1472a, j2);
    }
}
