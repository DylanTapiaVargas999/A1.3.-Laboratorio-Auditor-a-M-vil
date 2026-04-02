package l0;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import g0.f;
import g0.h;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import ru.zdevs.zarchiver.io.ZAIO;
/* loaded from: classes.dex */
public final class c extends f {

    /* renamed from: b  reason: collision with root package name */
    public final Uri f1029b;

    /* renamed from: c  reason: collision with root package name */
    public long f1030c;

    public c(h hVar) {
        super(hVar);
        this.f1029b = ZAIO.c(hVar.f923c);
        this.f1030c = -1L;
    }

    @Override // g0.f
    public final h b(String str) {
        return null;
    }

    @Override // g0.f
    public final boolean c() {
        return false;
    }

    @Override // g0.f
    public final boolean d() {
        return true;
    }

    @Override // g0.f
    public final boolean f(String str) {
        return false;
    }

    @Override // g0.f
    public final boolean k() {
        return false;
    }

    @Override // g0.f
    public final boolean l() {
        return true;
    }

    @Override // g0.f
    public final boolean m() {
        return false;
    }

    @Override // g0.f
    public final long n() {
        return 0L;
    }

    @Override // g0.f
    public final long o() {
        if (this.f1030c == -1) {
            this.f1030c = ZAIO.b(this.f1029b);
        }
        return this.f1030c;
    }

    @Override // g0.f
    public final f[] p() {
        return new f[0];
    }

    @Override // g0.f
    public final boolean q(String str) {
        return false;
    }

    @Override // g0.f
    public final boolean s(String str) {
        return false;
    }

    @Override // g0.f
    public final boolean t(h hVar) {
        return false;
    }

    @Override // g0.f
    public final ParcelFileDescriptor v(int i2) {
        if ((i2 & 536870912) != 536870912) {
            ParcelFileDescriptor e2 = ZAIO.e(this.f1029b, "r");
            if (e2 != null) {
                return e2;
            }
            throw new FileNotFoundException();
        }
        throw new FileNotFoundException("Create file not supported");
    }

    @Override // g0.f
    public final InputStream w() {
        return new FileInputStream(v(268435456).getFileDescriptor());
    }

    @Override // g0.f
    public final OutputStream x(long j2) {
        return null;
    }

    @Override // g0.f
    public final boolean y(String str) {
        return false;
    }

    @Override // g0.f
    public final boolean z(long j2, OutputStream outputStream) {
        return false;
    }
}
