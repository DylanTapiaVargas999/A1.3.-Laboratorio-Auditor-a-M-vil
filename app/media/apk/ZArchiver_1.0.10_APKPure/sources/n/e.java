package n;
/* loaded from: classes.dex */
public final class e implements g {

    /* renamed from: c  reason: collision with root package name */
    public String f1088c = null;

    /* renamed from: a  reason: collision with root package name */
    public String f1086a = null;

    /* renamed from: b  reason: collision with root package name */
    public Long f1087b = null;

    @Override // n.g
    public final void a() {
    }

    @Override // n.g
    public final void b(d dVar) {
        e.b bVar = (e.b) dVar.f1085d;
        String str = (String) dVar.f1084c;
        str.getClass();
        if (!str.equals("uses-sdk")) {
            if (str.equals("manifest")) {
                this.f1086a = bVar.d("package");
                bVar.d("versionName");
                bVar.c("revisionCode");
                this.f1088c = bVar.d("split");
                Long c2 = bVar.c("versionCodeMajor");
                Long c3 = bVar.c("versionCode");
                this.f1087b = c3;
                if (c2 != null) {
                    if (c3 == null) {
                        this.f1087b = 0L;
                    }
                    this.f1087b = Long.valueOf((c2.longValue() << 32) | (this.f1087b.longValue() & 4294967295L));
                }
                bVar.d("compileSdkVersion");
                return;
            }
            return;
        }
        bVar.d("targetSdkVersion");
        bVar.d("maxSdkVersion");
    }

    @Override // n.g
    public final void c() {
    }

    @Override // n.g
    public final void d() {
    }
}
