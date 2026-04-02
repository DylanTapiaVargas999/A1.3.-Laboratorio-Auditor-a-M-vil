package p;

import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public String f1161a;

    /* renamed from: b  reason: collision with root package name */
    public final short f1162b;

    /* renamed from: c  reason: collision with root package name */
    public e.b f1163c;

    /* renamed from: d  reason: collision with root package name */
    public ByteBuffer f1164d;

    /* renamed from: e  reason: collision with root package name */
    public long[] f1165e;

    /* renamed from: f  reason: collision with root package name */
    public e.b f1166f;

    /* renamed from: g  reason: collision with root package name */
    public final int f1167g;

    public j(k kVar) {
        this.f1162b = (short) (kVar.f1168d & 255);
        this.f1167g = kVar.f1171g.f1143a & 65535;
    }

    public final d a(int i2) {
        long[] jArr = this.f1165e;
        if (i2 >= jArr.length) {
            return null;
        }
        long j2 = jArr[i2];
        if (j2 == 4294967295L) {
            return null;
        }
        b.d.R(this.f1164d, j2);
        long position = this.f1164d.position();
        d dVar = new d();
        dVar.f1144a = b.d.W(this.f1164d);
        dVar.f1145b = b.d.W(this.f1164d);
        dVar.f1146c = this.f1163c.a(this.f1164d.getInt());
        if ((dVar.f1145b & 1) != 0) {
            e eVar = new e(dVar);
            eVar.f1148e = b.d.V(this.f1164d);
            eVar.f1149f = b.d.V(this.f1164d);
            b.d.R(this.f1164d, position + dVar.f1144a);
            i[] iVarArr = new i[(int) eVar.f1149f];
            for (int i3 = 0; i3 < eVar.f1149f; i3++) {
                i iVar = new i();
                b.d.V(this.f1164d);
                r.b.a(this.f1164d, this.f1166f);
                iVarArr[i3] = iVar;
            }
            eVar.f1150g = iVarArr;
            return eVar;
        }
        b.d.R(this.f1164d, position + dVar.f1144a);
        dVar.f1147d = r.b.a(this.f1164d, this.f1166f);
        return dVar;
    }

    public final String toString() {
        return "Type{name='" + this.f1161a + "', id=" + ((int) this.f1162b) + '}';
    }
}
