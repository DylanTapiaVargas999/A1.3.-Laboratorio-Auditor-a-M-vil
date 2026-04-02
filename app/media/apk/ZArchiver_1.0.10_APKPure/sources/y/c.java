package y;

import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import java.io.InputStream;
import java.io.OutputStream;
/* loaded from: classes.dex */
public final class c extends Process implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public j.a f2121a;

    /* renamed from: b  reason: collision with root package name */
    public ParcelFileDescriptor.AutoCloseOutputStream f2122b;

    /* renamed from: c  reason: collision with root package name */
    public ParcelFileDescriptor.AutoCloseInputStream f2123c;

    public c(j.a aVar) {
        this.f2121a = aVar;
        try {
            aVar.asBinder().linkToDeath(this, 0);
        } catch (RemoteException e2) {
            Log.e("ShizukuRemoteProcess", "linkToDeath", e2);
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f2121a = null;
        Log.v("ShizukuRemoteProcess", "remote process is dead");
    }

    @Override // java.lang.Process
    public final void destroy() {
        try {
            this.f2121a.destroy();
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // java.lang.Process
    public final int exitValue() {
        try {
            return this.f2121a.f();
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // java.lang.Process
    public final InputStream getErrorStream() {
        try {
            return new ParcelFileDescriptor.AutoCloseInputStream(this.f2121a.a());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // java.lang.Process
    public final InputStream getInputStream() {
        if (this.f2123c == null) {
            try {
                this.f2123c = new ParcelFileDescriptor.AutoCloseInputStream(this.f2121a.c());
            } catch (RemoteException e2) {
                throw new RuntimeException(e2);
            }
        }
        return this.f2123c;
    }

    @Override // java.lang.Process
    public final OutputStream getOutputStream() {
        if (this.f2122b == null) {
            try {
                this.f2122b = new ParcelFileDescriptor.AutoCloseOutputStream(this.f2121a.b());
            } catch (RemoteException e2) {
                throw new RuntimeException(e2);
            }
        }
        return this.f2122b;
    }

    @Override // java.lang.Process
    public final int waitFor() {
        try {
            return this.f2121a.g();
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }
}
