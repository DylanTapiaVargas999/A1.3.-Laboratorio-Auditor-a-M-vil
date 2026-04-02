package p;

import java.util.Arrays;
import java.util.Locale;
/* loaded from: classes.dex */
public final class e extends d {

    /* renamed from: e  reason: collision with root package name */
    public long f1148e;

    /* renamed from: f  reason: collision with root package name */
    public long f1149f;

    /* renamed from: g  reason: collision with root package name */
    public i[] f1150g;

    public e(d dVar) {
        this.f1144a = dVar.f1144a;
        this.f1145b = dVar.f1145b;
        this.f1146c = dVar.f1146c;
    }

    @Override // p.d
    public final String a(g gVar, Locale locale) {
        i[] iVarArr = this.f1150g;
        if (iVarArr.length > 0) {
            iVarArr[0].getClass();
        }
        return null;
    }

    @Override // p.d
    public final String toString() {
        return "ResourceMapEntry{parent=" + this.f1148e + ", count=" + this.f1149f + ", resourceTableMaps=" + Arrays.toString(this.f1150g) + '}';
    }
}
