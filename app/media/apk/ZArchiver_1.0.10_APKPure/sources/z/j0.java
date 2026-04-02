package z;

import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.Objects;
import p0.a;
import ru.zdevs.zarchiver.ZArchiver;
import v0.a;
/* loaded from: classes.dex */
public final class j0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final WeakReference<f0.y> f2199e;

    /* renamed from: f  reason: collision with root package name */
    public final g0.h f2200f;

    /* renamed from: g  reason: collision with root package name */
    public final g0.h f2201g;

    /* renamed from: h  reason: collision with root package name */
    public final String[] f2202h;

    public j0(f0.y yVar, g0.h hVar, g0.h hVar2, String[] strArr) {
        this.f2199e = new WeakReference<>(yVar);
        this.f2200f = hVar;
        this.f2201g = hVar2;
        this.f2202h = strArr;
        Objects.toString(hVar);
    }

    @Override // v0.c
    public final a.b f() {
        boolean z2;
        Object obj;
        g0.h hVar = this.f2200f;
        try {
            String[] strArr = this.f2202h;
            if (strArr != null) {
                z2 = p0.a.i(this.f2201g, strArr);
            } else if (b.d.E(hVar.f923c) == 6) {
                z2 = p0.a.g(hVar);
            } else {
                z2 = p0.a.j(hVar, ZArchiver.class);
            }
        } catch (a.b e2) {
            ZArchiver z3 = ZArchiver.z();
            if (z3 != null) {
                z3.startActivityForResult(e2.f1177a, 1203);
            }
            z2 = false;
        }
        f0.y yVar = this.f2199e.get();
        if (yVar != null) {
            SparseArray<Object> sparseArray = yVar.f672e;
            if (sparseArray == null) {
                obj = null;
            } else {
                obj = sparseArray.get(0);
            }
            if (obj == this) {
                yVar.n(0, null);
            }
            if (!z2) {
                yVar.e();
            }
        }
        return null;
    }
}
