package z;

import java.io.File;
import v0.a;
/* loaded from: classes.dex */
public final class e0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final String f2184e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2185f;

    public e0(int i2, String str) {
        this.f2184e = str;
        this.f2185f = i2;
    }

    @Override // v0.c
    public final a.b f() {
        String str = this.f2184e;
        int i2 = this.f2185f;
        if (i2 == 0) {
            File file = new File(str + ".hash");
            if (file.exists() && file.delete()) {
                File file2 = new File(str);
                if (!file2.delete()) {
                    file2.getAbsolutePath();
                    return null;
                }
                return null;
            }
            return null;
        } else if (i2 == 1) {
            new File(str).setLastModified(System.currentTimeMillis());
            return null;
        } else {
            return null;
        }
    }

    @Override // v0.c
    public final int j() {
        return 1002;
    }
}
