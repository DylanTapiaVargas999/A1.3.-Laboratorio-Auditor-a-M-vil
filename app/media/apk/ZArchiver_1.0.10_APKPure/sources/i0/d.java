package i0;

import android.os.ParcelFileDescriptor;
import android.system.Os;
import g0.h;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.InvalidPropertiesFormatException;
import ru.zdevs.zarchiver.archiver.C2JBridge;
import ru.zdevs.zarchiver.io.SAF;
/* loaded from: classes.dex */
public final class d extends g0.f {

    /* renamed from: b  reason: collision with root package name */
    public final File f960b;

    /* renamed from: c  reason: collision with root package name */
    public String f961c;

    public d(File file) {
        super(new h("file", file.getPath()));
        this.f960b = file;
        this.f961c = null;
    }

    @Override // g0.f
    public final h b(String str) {
        File file = new File(this.f960b, str);
        h hVar = new h("file", file.getAbsolutePath());
        try {
        } catch (IOException e2) {
            e = e2;
        }
        if (file.createNewFile()) {
            return hVar;
        }
        e = null;
        try {
            SAF.k(2, hVar.f923c);
            return hVar;
        } catch (FileNotFoundException e3) {
            if (e == null) {
                throw e3;
            }
            throw e;
        }
    }

    @Override // g0.f
    public final boolean c() {
        boolean z2;
        File file = this.f960b;
        if (file.delete()) {
            return true;
        }
        if (SAF.remove(file.getAbsolutePath()) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    @Override // g0.f
    public final boolean d() {
        return this.f960b.exists();
    }

    @Override // g0.f
    public final boolean f(String str) {
        return m0.d.j(b.d.i(this.f960b.getPath(), str));
    }

    @Override // g0.f
    public final String g() {
        return this.f960b.getAbsolutePath();
    }

    @Override // g0.f
    public final String h() {
        return this.f961c;
    }

    @Override // g0.f
    public final boolean k() {
        return this.f960b.isDirectory();
    }

    @Override // g0.f
    public final boolean l() {
        return this.f960b.isFile();
    }

    @Override // g0.f
    public final boolean m() {
        try {
            return m0.c.f(this.f960b);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // g0.f
    public final long n() {
        return this.f960b.lastModified();
    }

    @Override // g0.f
    public final long o() {
        return this.f960b.length();
    }

    @Override // g0.f
    public final g0.f[] p() {
        File[] listFiles = this.f960b.listFiles();
        if (listFiles == null) {
            return new g0.f[0];
        }
        g0.f[] fVarArr = new g0.f[listFiles.length];
        for (int i2 = 0; i2 < listFiles.length; i2++) {
            fVarArr[i2] = new d(listFiles[i2]);
        }
        return fVarArr;
    }

    @Override // g0.f
    public final boolean q(String str) {
        boolean z2;
        File file = new File(this.f960b, str);
        if (file.exists()) {
            return file.isDirectory();
        }
        if (file.mkdir()) {
            return true;
        }
        if (SAF.mkdir(file.getAbsolutePath()) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return true;
        }
        return false;
    }

    @Override // g0.f
    public final boolean s(String str) {
        int mkdirs;
        File file = this.f960b;
        if (str != null) {
            file = new File(file, str);
        }
        if (file.exists()) {
            return file.isDirectory();
        }
        if (!file.mkdirs() && (mkdirs = SAF.mkdirs(file.getAbsolutePath(), 0)) != 0) {
            this.f961c = Os.strerror(-mkdirs);
            return false;
        }
        return true;
    }

    @Override // g0.f
    public final boolean t(h hVar) {
        h hVar2 = this.f912a;
        String str = hVar.f923c;
        File file = this.f960b;
        if (file.renameTo(new File(str, file.getName()))) {
            return true;
        }
        try {
            return SAF.t(b.d.A(hVar2.f923c), hVar2.e(), hVar.f923c);
        } catch (IOException e2) {
            this.f961c = e2.getMessage();
            return false;
        }
    }

    @Override // g0.f
    public final ParcelFileDescriptor v(int i2) {
        return ParcelFileDescriptor.open(this.f960b, i2);
    }

    @Override // g0.f
    public final InputStream w() {
        return new FileInputStream(this.f960b);
    }

    @Override // g0.f
    public final OutputStream x(long j2) {
        OutputStream outputStream;
        File file = this.f960b;
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException e2) {
            try {
                outputStream = SAF.u(file.getAbsolutePath(), false);
            } catch (InvalidPropertiesFormatException unused) {
                outputStream = null;
            }
            if (outputStream != null) {
                return outputStream;
            }
            throw e2;
        }
    }

    @Override // g0.f
    public final boolean y(String str) {
        File file = this.f960b;
        File file2 = new File(file.getParent(), str);
        if (file2.exists()) {
            return false;
        }
        if (file.renameTo(file2)) {
            return true;
        }
        h hVar = this.f912a;
        return SAF.v(b.d.A(hVar.f923c), hVar.e(), str);
    }

    @Override // g0.f
    public final boolean z(long j2, OutputStream outputStream) {
        int cSetMTime;
        if (!this.f960b.setLastModified(j2)) {
            int z2 = b.d.z(outputStream);
            if (z2 > 0) {
                if (!C2JBridge.f1460c && !C2JBridge.e()) {
                    cSetMTime = -1;
                } else {
                    cSetMTime = C2JBridge.cSetMTime(z2, (int) (j2 / 1000));
                }
                if (cSetMTime == 0) {
                }
            }
            return false;
        }
        return true;
    }

    public d(h hVar) {
        super(hVar);
        this.f960b = new File(hVar.f923c);
    }
}
