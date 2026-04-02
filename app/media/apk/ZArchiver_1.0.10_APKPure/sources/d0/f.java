package d0;

import android.os.ParcelFileDescriptor;
import java.io.FileInputStream;
import ru.zdevs.zarchiver.archiver.NArc;
/* loaded from: classes.dex */
public final class f extends FileInputStream {

    /* renamed from: a  reason: collision with root package name */
    public final NArc f434a;

    /* renamed from: b  reason: collision with root package name */
    public final ParcelFileDescriptor f435b;

    /* renamed from: c  reason: collision with root package name */
    public long f436c;

    /* renamed from: d  reason: collision with root package name */
    public long f437d;

    /* renamed from: e  reason: collision with root package name */
    public final long f438e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f439f;

    /* renamed from: g  reason: collision with root package name */
    public volatile boolean f440g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(ru.zdevs.zarchiver.archiver.NArc r2, int r3, long r4, long r6) {
        /*
            r1 = this;
            android.os.ParcelFileDescriptor r3 = android.os.ParcelFileDescriptor.adoptFd(r3)
            java.io.FileDescriptor r0 = r3.getFileDescriptor()
            r1.<init>(r0)
            r1.f434a = r2
            r1.f435b = r3
            r2 = 0
            r1.f436c = r2
            r1.f437d = r4
            r1.f438e = r6
            r2 = 0
            r1.f439f = r2
            r1.f440g = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.f.<init>(ru.zdevs.zarchiver.archiver.NArc, int, long, long):void");
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final int available() {
        long j2 = this.f437d;
        if (j2 <= 0) {
            return 0;
        }
        long j3 = j2 - this.f436c;
        if (j3 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j3;
    }

    @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (this.f440g) {
                return;
            }
            this.f440g = true;
            if (this.f434a.f1474c == this) {
                this.f434a.f1474c = null;
            }
            try {
                super.close();
                this.f437d = 0L;
                this.f435b.close();
                this.f434a.o(this.f438e);
                if (this.f439f) {
                    this.f434a.close();
                }
            } catch (Throwable th) {
                this.f437d = 0L;
                this.f435b.close();
                this.f434a.o(this.f438e);
                throw th;
            }
        }
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        int read = super.read(bArr, i2, i3);
        if (read > 0) {
            this.f436c += read;
        }
        return read;
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final long skip(long j2) {
        long skip = super.skip(j2);
        if (skip > 0) {
            this.f436c += skip;
        }
        return skip;
    }
}
