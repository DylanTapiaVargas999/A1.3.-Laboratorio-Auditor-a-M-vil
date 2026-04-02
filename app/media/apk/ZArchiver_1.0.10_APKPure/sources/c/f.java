package c;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public int f277a;

    /* renamed from: b  reason: collision with root package name */
    public int f278b;

    /* renamed from: c  reason: collision with root package name */
    public int f279c;

    /* renamed from: d  reason: collision with root package name */
    public int f280d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList<a> f281e = new ArrayList<>();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public b f282a;

        /* renamed from: b  reason: collision with root package name */
        public b f283b;

        /* renamed from: c  reason: collision with root package name */
        public int f284c;

        /* renamed from: d  reason: collision with root package name */
        public int f285d;

        /* renamed from: e  reason: collision with root package name */
        public int f286e;

        public a(b bVar) {
            this.f282a = bVar;
            this.f283b = bVar.f235c;
            this.f284c = bVar.b();
            this.f285d = bVar.f238f;
            this.f286e = bVar.f240h;
        }
    }

    public f(g gVar) {
        this.f277a = gVar.f268r;
        this.f278b = gVar.f269s;
        this.f279c = gVar.e();
        this.f280d = gVar.d();
        ArrayList<b> arrayList = gVar.f262l;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f281e.add(new a(arrayList.get(i2)));
        }
    }
}
