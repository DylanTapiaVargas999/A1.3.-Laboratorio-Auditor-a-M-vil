package m0;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public final class f extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final FileDescriptor f1052a;

    /* renamed from: b  reason: collision with root package name */
    public final ParcelFileDescriptor f1053b;

    /* renamed from: e  reason: collision with root package name */
    public final long f1056e;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1054c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f1055d = false;

    /* renamed from: f  reason: collision with root package name */
    public long f1057f = 0;

    /* renamed from: g  reason: collision with root package name */
    public long f1058g = 0;

    public f(ParcelFileDescriptor parcelFileDescriptor, long j2) {
        this.f1052a = parcelFileDescriptor.getFileDescriptor();
        this.f1053b = parcelFileDescriptor;
        this.f1056e = j2;
    }

    @Override // java.io.InputStream
    public final int available() {
        long j2 = this.f1056e - this.f1057f;
        if (j2 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j2;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f1054c) {
            if (this.f1055d) {
                return;
            }
            this.f1055d = true;
            try {
                this.f1053b.close();
            } finally {
                super.close();
            }
        }
    }

    public final void finalize() {
        close();
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i2) {
        this.f1058g = this.f1057f;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) != -1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        if (!this.f1055d) {
            try {
                Os.lseek(this.f1052a, this.f1058g, OsConstants.SEEK_SET);
                this.f1057f = this.f1058g;
            } catch (ErrnoException e2) {
                throw new IOException(e2.getMessage(), e2);
            }
        } else {
            throw new IOException("Stream Closed");
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j2) {
        if (!this.f1055d) {
            long min = Math.min(j2, this.f1056e - this.f1057f);
            if (min <= 0) {
                return 0L;
            }
            try {
                Os.lseek(this.f1052a, min, OsConstants.SEEK_CUR);
                this.f1057f += min;
                return min;
            } catch (ErrnoException e2) {
                throw new IOException(e2.getMessage(), e2);
            }
        }
        throw new IOException("Stream Closed");
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        if (this.f1055d && i3 > 0) {
            throw new IOException("Stream Closed");
        }
        int min = Math.min(i3, available());
        if (min <= 0) {
            return available() > 0 ? 0 : -1;
        }
        try {
            int read = Os.read(this.f1052a, bArr, i2, min);
            if (read > 0) {
                this.f1057f += read;
                return read;
            }
            return -1;
        } catch (ErrnoException e2) {
            throw new IOException(e2.getMessage(), e2);
        }
    }
}
