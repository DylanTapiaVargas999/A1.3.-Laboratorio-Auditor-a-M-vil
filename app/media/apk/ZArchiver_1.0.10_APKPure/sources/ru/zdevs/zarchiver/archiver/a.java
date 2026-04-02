package ru.zdevs.zarchiver.archiver;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.ParcelFileDescriptor;
import android.os.ProxyFileDescriptorCallback;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import d0.d;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InterruptedIOException;
import ru.zdevs.zarchiver.archiver.NArc;
/* loaded from: classes.dex */
public final class a extends ProxyFileDescriptorCallback implements d {

    /* renamed from: a  reason: collision with root package name */
    public final NArc f1476a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1477b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1478c;

    /* renamed from: d  reason: collision with root package name */
    public long[] f1479d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f1480e;

    /* renamed from: g  reason: collision with root package name */
    public ParcelFileDescriptor f1482g;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1481f = false;

    /* renamed from: h  reason: collision with root package name */
    public long f1483h = 0;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1484i = false;

    /* renamed from: j  reason: collision with root package name */
    public HandlerThread f1485j = null;

    public a(NArc nArc, int i2, String str, long[] jArr, boolean z2) {
        this.f1476a = nArc;
        this.f1477b = i2;
        this.f1478c = str;
        this.f1479d = jArr;
        this.f1480e = z2;
        this.f1482g = ParcelFileDescriptor.adoptFd((int) jArr[0]);
    }

    @Override // d0.d
    public final long a() {
        return this.f1479d[2];
    }

    @Override // d0.d
    public final boolean b() {
        if (this.f1484i) {
            return false;
        }
        if (this.f1480e) {
            this.f1481f = true;
        }
        return this.f1481f;
    }

    @Override // d0.d
    public final boolean c() {
        return !this.f1484i;
    }

    @Override // d0.d
    public final void d() {
        onRelease();
    }

    public final void finalize() {
        HandlerThread handlerThread = this.f1485j;
        this.f1485j = null;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    @Override // d0.d
    public final Handler getHandler() {
        HandlerThread handlerThread = new HandlerThread("NFileDescriptorCallback");
        this.f1485j = handlerThread;
        handlerThread.start();
        return new Handler(this.f1485j.getLooper());
    }

    @Override // d0.d
    public final boolean isOpen() {
        return !this.f1484i;
    }

    @Override // android.os.ProxyFileDescriptorCallback, d0.d
    public final long onGetSize() {
        return this.f1479d[1];
    }

    @Override // android.os.ProxyFileDescriptorCallback
    public final int onRead(long j2, int i2, byte[] bArr) {
        if (this.f1484i) {
            return 0;
        }
        long j3 = 0;
        if (this.f1483h > j2) {
            long[] jArr = null;
            try {
                ParcelFileDescriptor parcelFileDescriptor = this.f1482g;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
                this.f1482g = null;
            } catch (IOException unused) {
            }
            try {
                jArr = this.f1476a.i(this.f1477b, this.f1478c);
            } catch (NArc.NArcPasswordException unused2) {
            }
            if (jArr != null) {
                this.f1483h = 0L;
                this.f1479d = jArr;
                this.f1482g = ParcelFileDescriptor.adoptFd((int) jArr[0]);
            } else {
                this.f1483h = 2147483647L;
                throw new ErrnoException("recreateStream", OsConstants.EIO);
            }
        }
        long j4 = this.f1483h;
        if (j4 < j2) {
            long j5 = j2 - j4;
            if (j5 > 0) {
                FileDescriptor fileDescriptor = this.f1482g.getFileDescriptor();
                int min = (int) Math.min(2048L, j5);
                byte[] bArr2 = new byte[min];
                long j6 = j5;
                while (j6 > 0) {
                    try {
                        int read = Os.read(fileDescriptor, bArr2, 0, (int) Math.min(min, j6));
                        if (read < 0) {
                            break;
                        }
                        j6 -= read;
                    } catch (InterruptedIOException e2) {
                        throw new ErrnoException(e2.getMessage(), OsConstants.EINTR);
                    }
                }
                j3 = j5 - j6;
            }
            long j7 = j4 + j3;
            this.f1483h = j7;
            if (j7 != j2) {
                return 0;
            }
        }
        int i3 = i2;
        while (i3 > 0) {
            try {
                int i4 = i2 - i3;
                int read2 = Os.read(this.f1482g.getFileDescriptor(), bArr, i4, i3);
                if (read2 <= 0) {
                    return i4;
                }
                i3 -= read2;
                this.f1483h += read2;
            } catch (IOException unused3) {
                throw new ErrnoException("onRead", OsConstants.EIO);
            }
        }
        return i2 - i3;
    }

    @Override // android.os.ProxyFileDescriptorCallback
    public final void onRelease() {
        if (this.f1484i) {
            return;
        }
        this.f1484i = true;
        m0.d.c(this.f1482g);
        this.f1476a.a();
        if (this.f1481f) {
            this.f1476a.o(this.f1479d[2]);
        }
        if (this.f1480e) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException unused) {
            }
            m0.d.d(this.f1476a);
        }
        HandlerThread handlerThread = this.f1485j;
        this.f1485j = null;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }
}
