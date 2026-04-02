package c0;
/* loaded from: classes.dex */
public final class i extends b {
    public i(int i2) {
        super(i2);
    }

    public final synchronized void i(f fVar) {
        this.f291c = null;
        if (fVar.f313g) {
            this.f289a++;
            this.f290b += fVar.f310d;
        }
        add(fVar);
    }

    @Override // c0.b, java.util.ArrayList, java.util.AbstractList, java.util.List
    /* renamed from: j */
    public final synchronized f get(int i2) {
        return (f) super.get(i2);
    }

    public i(i iVar) {
        super(iVar);
    }
}
