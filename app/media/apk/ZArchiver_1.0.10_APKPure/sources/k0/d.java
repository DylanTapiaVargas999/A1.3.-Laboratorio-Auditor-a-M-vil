package k0;

import android.content.ContentProviderClient;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import g0.h;
import java.io.FileInputStream;
import java.io.IOException;
/* loaded from: classes.dex */
public final class d extends FileInputStream {

    /* renamed from: a  reason: collision with root package name */
    public final ContentProviderClient f1002a;

    /* renamed from: b  reason: collision with root package name */
    public final ParcelFileDescriptor f1003b;

    /* renamed from: c  reason: collision with root package name */
    public final h f1004c;

    /* renamed from: d  reason: collision with root package name */
    public long f1005d;

    /* renamed from: e  reason: collision with root package name */
    public long f1006e;

    public d(ContentProviderClient contentProviderClient, h hVar, ParcelFileDescriptor parcelFileDescriptor, long j2) {
        super(parcelFileDescriptor.getFileDescriptor());
        this.f1002a = contentProviderClient;
        this.f1003b = parcelFileDescriptor;
        this.f1004c = hVar;
        this.f1006e = j2;
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final int available() {
        long j2 = this.f1006e;
        if (j2 <= 0) {
            return 0;
        }
        long j3 = j2 - this.f1005d;
        if (j3 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j3;
    }

    @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ParcelFileDescriptor parcelFileDescriptor = this.f1003b;
        ContentProviderClient contentProviderClient = this.f1002a;
        try {
            super.close();
            this.f1006e = 0L;
            parcelFileDescriptor.close();
            if (Build.VERSION.SDK_INT >= 24) {
                contentProviderClient.close();
            } else {
                contentProviderClient.release();
            }
        } catch (Throwable th) {
            this.f1006e = 0L;
            parcelFileDescriptor.close();
            if (Build.VERSION.SDK_INT >= 24) {
                contentProviderClient.close();
            } else {
                contentProviderClient.release();
            }
            throw th;
        }
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        try {
            int read = super.read(bArr, i2, i3);
            if (read > 0) {
                this.f1005d += read;
            }
            return read;
        } catch (IOException e2) {
            String f2 = c.f(this.f1004c);
            if (f2 != null) {
                throw new IOException(f2);
            }
            throw e2;
        }
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public final long skip(long j2) {
        long skip = super.skip(j2);
        if (skip > 0) {
            this.f1005d += skip;
        }
        return skip;
    }
}
