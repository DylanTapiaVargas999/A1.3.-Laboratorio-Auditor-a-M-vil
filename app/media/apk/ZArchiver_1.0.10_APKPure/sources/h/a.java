package h;
/* loaded from: classes.dex */
public final class a<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Class<? extends T> f946a;

    public a(Class<? extends T> cls) {
        this.f946a = cls;
    }

    @Override // h.b
    public final T a() {
        return this.f946a.newInstance();
    }
}
