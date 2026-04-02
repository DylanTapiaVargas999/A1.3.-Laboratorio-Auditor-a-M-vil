package c;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: g  reason: collision with root package name */
    public static boolean f222g = false;

    /* renamed from: a  reason: collision with root package name */
    public final c f223a;

    /* renamed from: b  reason: collision with root package name */
    public final C0003a f224b = new C0003a();

    /* renamed from: c  reason: collision with root package name */
    public final C0003a f225c = new C0003a();

    /* renamed from: d  reason: collision with root package name */
    public final C0003a f226d = new C0003a();

    /* renamed from: e  reason: collision with root package name */
    public long f227e = 0;

    /* renamed from: f  reason: collision with root package name */
    public boolean f228f = false;

    /* renamed from: c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0003a {

        /* renamed from: a  reason: collision with root package name */
        public int f229a;

        /* renamed from: b  reason: collision with root package name */
        public int f230b;

        /* renamed from: c  reason: collision with root package name */
        public int f231c;

        /* renamed from: d  reason: collision with root package name */
        public int f232d;
    }

    public a(c cVar) {
        this.f223a = cVar;
    }

    public static int a(float f2, float f3, float f4) {
        double d2;
        double d3 = f2;
        double d4 = f3;
        double d5 = (f4 - d4) / 2.0d;
        double d6 = d3 * 2.0d;
        if (d6 < 1.0d) {
            d2 = (d5 * d6 * d6) + d4;
        } else {
            double d7 = d6 - 1.0d;
            d2 = ((((d7 - 2.0d) * d7) - 1.0d) * (-d5)) + d4;
        }
        return (int) d2;
    }
}
