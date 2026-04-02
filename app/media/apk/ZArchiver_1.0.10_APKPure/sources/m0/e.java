package m0;

import java.io.Closeable;
import java.io.DataInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class e extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1050a;

    /* renamed from: b  reason: collision with root package name */
    public final Closeable f1051b;

    public /* synthetic */ e(Closeable closeable, int i2) {
        this.f1050a = i2;
        this.f1051b = closeable;
    }

    public static e a(int i2, String str) {
        n0.a c2 = n0.a.c(i2);
        if (c2.f()) {
            if (c2.n("cat '" + str.replace("'", "'\\''") + "' ; exit $? ;\r\n")) {
                return new e(c2, 1);
            }
        }
        throw new FileNotFoundException(b(c2));
    }

    public static String b(n0.a aVar) {
        String str;
        ZApp zApp;
        if (aVar.f1100j == 2 && (zApp = ZApp.f1281c) != null) {
            return zApp.getString(R.string.MES_SHIZUKU_IS_NOT_RUNNING);
        }
        if (aVar.f() && (str = aVar.f1093c) != null) {
            return str;
        }
        return "Failed to get root shell";
    }

    @Override // java.io.InputStream
    public final int available() {
        switch (this.f1050a) {
            case 0:
                return ((InputStream) this.f1051b).available();
            default:
                return super.available();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f1050a) {
            case 0:
                return;
            default:
                super.close();
                ((n0.a) this.f1051b).close();
                return;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        int i2 = this.f1050a;
        Closeable closeable = this.f1051b;
        switch (i2) {
            case 0:
                return ((InputStream) closeable).read();
            default:
                n0.a aVar = (n0.a) closeable;
                DataInputStream dataInputStream = aVar.f1096f;
                if (dataInputStream == null) {
                    return -1;
                }
                int i3 = 1000;
                while (dataInputStream.available() <= 0) {
                    if (aVar.h() || i3 - 1 == 0) {
                        return -1;
                    }
                    try {
                        ((n0.a) closeable).j(10L);
                    } catch (InterruptedException unused) {
                    }
                }
                return dataInputStream.read();
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j2) {
        switch (this.f1050a) {
            case 0:
                return ((InputStream) this.f1051b).skip(j2);
            default:
                return super.skip(j2);
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        switch (this.f1050a) {
            case 0:
                return ((InputStream) this.f1051b).read(bArr, i2, i3);
            default:
                return super.read(bArr, i2, i3);
        }
    }
}
