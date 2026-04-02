package z;

import android.content.ClipData;
import java.util.ArrayList;
import ru.zdevs.zarchiver.ZApp;
import v0.a;
/* loaded from: classes.dex */
public final class m0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final ClipData f2217e;

    public m0(int i2, ClipData clipData) {
        this.f2217e = clipData;
    }

    @Override // v0.c
    public final a.b f() {
        ZApp zApp = ZApp.f1281c;
        if (zApp == null) {
            return null;
        }
        int itemCount = this.f2217e.getItemCount();
        ArrayList arrayList = new ArrayList(itemCount);
        for (int i2 = 0; i2 < itemCount; i2++) {
            String d2 = u0.f.d(zApp, this.f2217e.getItemAt(i2).getUri());
            if (d2 != null) {
                String[] a2 = w0.f.a(d2);
                if (a2 != null && m0.h.b(a2)) {
                    d2 = m0.h.a(d2, a2[2]);
                }
                arrayList.add(new g0.h("file", d2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new y(arrayList);
    }

    @Override // v0.c
    public final int j() {
        return 14;
    }
}
