package d0;

import android.os.ParcelFileDescriptor;
import ru.zdevs.zarchiver.archiver.NArc;
/* loaded from: classes.dex */
public final class g extends ParcelFileDescriptor {

    /* renamed from: a  reason: collision with root package name */
    public final NArc f441a;

    /* renamed from: b  reason: collision with root package name */
    public final d f442b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f443c;

    public g(NArc nArc, d dVar, ParcelFileDescriptor parcelFileDescriptor) {
        super(parcelFileDescriptor);
        this.f441a = nArc;
        this.f442b = dVar;
        this.f443c = false;
    }

    @Override // android.os.ParcelFileDescriptor, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (this.f443c) {
                return;
            }
            this.f443c = true;
            if (this.f441a.f1474c == this) {
                this.f441a.f1474c = null;
            }
            super.close();
            this.f442b.d();
            this.f441a.o(this.f442b.a());
        }
    }

    @Override // android.os.ParcelFileDescriptor
    public final int detachFd() {
        if (this.f442b.b()) {
            this.f443c = true;
            if (this.f441a.f1474c == this) {
                this.f441a.f1474c = null;
            }
            return super.detachFd();
        }
        throw new IllegalStateException("Detach FD is not supported");
    }

    @Override // android.os.ParcelFileDescriptor
    public final long getStatSize() {
        long onGetSize = this.f442b.onGetSize();
        if (onGetSize > 0) {
            return onGetSize;
        }
        return -1L;
    }
}
