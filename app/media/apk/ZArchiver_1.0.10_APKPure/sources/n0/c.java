package n0;

import android.os.HandlerThread;
import android.os.ProxyFileDescriptorCallback;
import android.system.ErrnoException;
import android.system.OsConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
/* loaded from: classes.dex */
public final class c extends ProxyFileDescriptorCallback {

    /* renamed from: a  reason: collision with root package name */
    public final int f1101a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1102b;

    /* renamed from: c  reason: collision with root package name */
    public final long f1103c;

    /* renamed from: d  reason: collision with root package name */
    public m0.e f1104d;

    /* renamed from: e  reason: collision with root package name */
    public d f1105e;

    /* renamed from: f  reason: collision with root package name */
    public long f1106f = 0;

    /* renamed from: g  reason: collision with root package name */
    public HandlerThread f1107g;

    public c(int i2, String str, long j2, boolean z2) {
        this.f1101a = i2;
        this.f1102b = str;
        this.f1103c = j2;
        if (z2) {
            this.f1104d = m0.e.a(i2, str);
        } else {
            this.f1105e = d.a(i2, str);
        }
        this.f1107g = null;
    }

    public final void finalize() {
        HandlerThread handlerThread = this.f1107g;
        this.f1107g = null;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    @Override // android.os.ProxyFileDescriptorCallback
    public final long onGetSize() {
        return this.f1104d != null ? this.f1103c : this.f1106f;
    }

    @Override // android.os.ProxyFileDescriptorCallback
    public final int onRead(long j2, int i2, byte[] bArr) {
        m0.e eVar = this.f1104d;
        if (eVar != null) {
            long j3 = 0;
            if (this.f1106f > j2) {
                try {
                    m0.d.d(eVar);
                    this.f1104d = m0.e.a(this.f1101a, this.f1102b);
                    this.f1106f = 0L;
                } catch (FileNotFoundException e2) {
                    throw new ErrnoException(e2.getMessage(), -1);
                }
            }
            long j4 = this.f1106f;
            if (j4 < j2) {
                long j5 = j2 - j4;
                if (j5 > 0) {
                    int min = (int) Math.min(2048L, j5);
                    byte[] bArr2 = new byte[min];
                    long j6 = j5;
                    while (j6 > 0) {
                        try {
                            int read = this.f1104d.read(bArr2, 0, (int) Math.min(min, j6));
                            if (read < 0) {
                                break;
                            }
                            j6 -= read;
                        } catch (IOException e3) {
                            throw new ErrnoException(e3.getMessage(), OsConstants.EINTR);
                        }
                    }
                    j3 = j5 - j6;
                }
                long j7 = j4 + j3;
                this.f1106f = j7;
                if (j7 != j2) {
                    return 0;
                }
            }
            int i3 = i2;
            while (i3 > 0) {
                try {
                    int i4 = i2 - i3;
                    int read2 = this.f1104d.read(bArr, i4, i3);
                    if (read2 <= 0) {
                        return i4;
                    }
                    i3 -= read2;
                    this.f1106f += read2;
                } catch (IOException unused) {
                    throw new ErrnoException("onRead", OsConstants.EIO);
                }
            }
            return i2 - i3;
        }
        throw new ErrnoException("onRead", OsConstants.EBADF);
    }

    @Override // android.os.ProxyFileDescriptorCallback
    public final void onRelease() {
        m0.d.d(this.f1104d);
        this.f1104d = null;
        m0.d.d(this.f1105e);
        this.f1105e = null;
        HandlerThread handlerThread = this.f1107g;
        this.f1107g = null;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    @Override // android.os.ProxyFileDescriptorCallback
    public final int onWrite(long j2, int i2, byte[] bArr) {
        d dVar = this.f1105e;
        if (dVar != null) {
            if (this.f1106f != j2) {
                dVar.f1109b = false;
                return 0;
            }
            try {
                dVar.write(bArr, 0, i2);
                this.f1106f += i2;
                return i2;
            } catch (IOException unused) {
                this.f1105e.f1109b = false;
                throw new ErrnoException("onWrite", OsConstants.EIO);
            }
        }
        throw new ErrnoException("onWrite", OsConstants.EBADF);
    }
}
