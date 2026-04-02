package d0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.ParcelFileDescriptor;
import android.os.ProxyFileDescriptorCallback;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.FileDescriptor;
import java.io.InterruptedIOException;
import ru.zdevs.zarchiver.archiver.NArc;
/* loaded from: classes.dex */
public final class e extends ProxyFileDescriptorCallback implements d, Runnable {

    /* renamed from: a  reason: collision with root package name */
    public volatile byte[] f424a;

    /* renamed from: f  reason: collision with root package name */
    public final long[] f429f;

    /* renamed from: g  reason: collision with root package name */
    public final NArc f430g;

    /* renamed from: h  reason: collision with root package name */
    public final ParcelFileDescriptor f431h;

    /* renamed from: b  reason: collision with root package name */
    public int f425b = 0;

    /* renamed from: c  reason: collision with root package name */
    public FileDescriptor f426c = null;

    /* renamed from: d  reason: collision with root package name */
    public String f427d = null;

    /* renamed from: e  reason: collision with root package name */
    public long f428e = 0;

    /* renamed from: i  reason: collision with root package name */
    public boolean f432i = false;

    /* renamed from: j  reason: collision with root package name */
    public HandlerThread f433j = null;

    public e(long[] jArr, int i2, NArc nArc) {
        this.f429f = jArr;
        this.f424a = new byte[i2];
        this.f430g = nArc;
        this.f431h = ParcelFileDescriptor.adoptFd((int) jArr[0]);
    }

    @Override // d0.d
    public final long a() {
        return this.f429f[2];
    }

    @Override // d0.d
    public final boolean b() {
        return this.f430g != null;
    }

    @Override // d0.d
    public final boolean c() {
        return !this.f432i;
    }

    @Override // d0.d
    public final void d() {
        if (this.f427d != null) {
            v0.c.h(this);
        } else {
            onRelease();
        }
    }

    public final void e(int i2) {
        int i3;
        if (this.f432i) {
            return;
        }
        while (this.f425b < i2) {
            try {
                i3 = Os.read(this.f431h.getFileDescriptor(), this.f424a, this.f425b, 2048);
            } catch (InterruptedIOException unused) {
                i3 = -1;
            }
            if (i3 <= 0) {
                if (!this.f432i) {
                    this.f432i = true;
                    m0.d.c(this.f431h);
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused2) {
                    }
                    m0.d.d(this.f430g);
                    return;
                }
                return;
            }
            this.f425b += i3;
        }
    }

    public final boolean f() {
        if (this.f429f[1] > 0 && this.f424a.length >= this.f429f[1]) {
            return false;
        }
        if (this.f426c == null) {
            if (u0.h.e(null)) {
                String i2 = b.d.i(m0.d.g(), "~" + System.currentTimeMillis() + ".tmp");
                this.f427d = i2;
                FileDescriptor open = Os.open(i2, OsConstants.O_RDWR | OsConstants.O_CREAT, 0);
                this.f426c = open;
                if (open == null) {
                    return false;
                }
            } else {
                m0.d.g();
                b.d.Z(null);
                throw null;
            }
        }
        Os.lseek(this.f426c, 0L, OsConstants.SEEK_END);
        try {
            Os.write(this.f426c, this.f424a, 0, this.f425b);
            this.f428e += this.f425b;
            this.f425b = 0;
            return true;
        } catch (InterruptedIOException unused) {
            return false;
        }
    }

    public final void finalize() {
        HandlerThread handlerThread = this.f433j;
        this.f433j = null;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        try {
            String str = this.f427d;
            if (str != null) {
                Os.remove(str);
                this.f427d = null;
            }
        } catch (ErrnoException unused) {
        }
    }

    @Override // d0.d
    public final Handler getHandler() {
        HandlerThread handlerThread = new HandlerThread("NFileDescriptorBufferedCallback");
        this.f433j = handlerThread;
        handlerThread.start();
        return new Handler(this.f433j.getLooper());
    }

    @Override // d0.d
    public final boolean isOpen() {
        return (this.f426c == null && this.f424a == null) ? false : true;
    }

    @Override // android.os.ProxyFileDescriptorCallback, d0.d
    public final long onGetSize() {
        long j2 = this.f429f[1];
        return j2 > 0 ? j2 : this.f424a.length;
    }

    @Override // android.os.ProxyFileDescriptorCallback
    public final int onRead(long j2, int i2, byte[] bArr) {
        int i3;
        long j3 = this.f428e;
        if (j2 < j3) {
            i3 = Math.min(i2, (int) (j3 - j2));
            Os.lseek(this.f426c, j2, OsConstants.SEEK_SET);
            try {
                Os.read(this.f426c, bArr, 0, i3);
                if (i3 == i2) {
                    return i3;
                }
            } catch (InterruptedIOException unused) {
                return 0;
            }
        } else {
            i3 = 0;
        }
        if (this.f424a == null) {
            return i3;
        }
        while (i2 + j2 > this.f428e + this.f424a.length) {
            e(this.f424a.length);
            int i4 = this.f425b;
            if (i4 <= 0) {
                return i3;
            }
            long j4 = i3 + j2;
            long j5 = this.f428e;
            if (j4 >= j5 && j4 < i4 + j5) {
                int i5 = (int) (j4 - j5);
                System.arraycopy(this.f424a, i5, bArr, i3, this.f425b - i5);
                i3 = (this.f425b - i5) + i3;
            }
            if (!f()) {
                return i3;
            }
        }
        long j6 = this.f428e;
        long j7 = j2 + i3;
        if (j6 <= j7) {
            int i6 = (int) (j7 - j6);
            int min = Math.min(this.f424a.length - i6, i2 - i3);
            if (min == 0) {
                return i3;
            }
            int i7 = i6 + min;
            if (i7 > this.f425b) {
                e(i7);
            }
            int i8 = this.f425b;
            if (i7 > i8) {
                min = i8 - i6;
            }
            if (min < 0) {
                return 0;
            }
            System.arraycopy(this.f424a, i6, bArr, i3, min);
            i3 += min;
            if (this.f432i && f()) {
                this.f424a = null;
            }
        }
        return i3;
    }

    @Override // android.os.ProxyFileDescriptorCallback
    public final void onRelease() {
        this.f424a = null;
        if (!this.f432i) {
            this.f432i = true;
            m0.d.c(this.f431h);
            try {
                Thread.sleep(50L);
            } catch (InterruptedException unused) {
            }
            m0.d.d(this.f430g);
        }
        try {
            FileDescriptor fileDescriptor = this.f426c;
            if (fileDescriptor != null) {
                Os.close(fileDescriptor);
                this.f426c = null;
            }
        } catch (ErrnoException unused2) {
        }
        HandlerThread handlerThread = this.f433j;
        this.f433j = null;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        try {
            String str = this.f427d;
            if (str != null) {
                Os.remove(str);
                this.f427d = null;
            }
        } catch (ErrnoException unused3) {
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        onRelease();
    }
}
