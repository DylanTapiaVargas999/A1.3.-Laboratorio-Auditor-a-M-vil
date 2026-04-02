package n;
/* loaded from: classes.dex */
public final class a implements g {

    /* renamed from: a  reason: collision with root package name */
    public boolean f1068a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1069b;

    /* renamed from: c  reason: collision with root package name */
    public String f1070c;

    /* renamed from: d  reason: collision with root package name */
    public String f1071d;

    public static String e(d dVar, String str) {
        q.a[] aVarArr;
        for (q.a aVar : (q.a[]) ((e.b) dVar.f1085d).f478a) {
            if (aVar.f1223b.equals(str)) {
                return aVar.f1226e;
            }
        }
        return null;
    }

    @Override // n.g
    public final void a() {
    }

    @Override // n.g
    public final void b(d dVar) {
        if (((String) dVar.f1084c).equals("background")) {
            this.f1068a = false;
            this.f1069b = true;
            this.f1071d = e(dVar, "drawable");
        } else if (((String) dVar.f1084c).equals("foreground")) {
            this.f1068a = true;
            this.f1069b = false;
            this.f1070c = e(dVar, "drawable");
        } else if (((String) dVar.f1084c).equals("bitmap")) {
            if (this.f1068a) {
                this.f1070c = e(dVar, "src");
            } else if (this.f1069b) {
                this.f1071d = e(dVar, "src");
            }
        }
    }

    @Override // n.g
    public final void c() {
    }

    @Override // n.g
    public final void d() {
    }
}
