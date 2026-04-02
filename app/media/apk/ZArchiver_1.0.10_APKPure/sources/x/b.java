package x;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final l f2064a;

    /* renamed from: b  reason: collision with root package name */
    public int f2065b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f2066c;

    public b(l lVar) {
        this.f2064a = lVar;
    }

    public final int a(byte b2) {
        int i2 = b2 & 255;
        l lVar = this.f2064a;
        int i3 = (lVar.f2092a.f2088a[i2 >> 3] >> ((i2 & 7) << 2)) & 15;
        int i4 = this.f2065b;
        if (i4 == 0) {
            this.f2066c = lVar.f2095d[i3];
        }
        int i5 = (i4 * lVar.f2093b) + i3;
        int i6 = (lVar.f2094c.f2088a[i5 >> 3] >> ((i5 & 7) << 2)) & 15;
        this.f2065b = i6;
        return i6;
    }
}
