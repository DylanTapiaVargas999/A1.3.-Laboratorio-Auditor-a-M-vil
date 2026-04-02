package t;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class j extends b {

    /* renamed from: b  reason: collision with root package name */
    public int f1947b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f1948c;

    /* renamed from: d  reason: collision with root package name */
    public b f1949d;

    /* renamed from: e  reason: collision with root package name */
    public int f1950e;

    public j() {
        ArrayList arrayList = new ArrayList();
        this.f1948c = arrayList;
        arrayList.add(new g());
        arrayList.add(new n());
        arrayList.add(new a());
        arrayList.add(new l());
        arrayList.add(new c());
        arrayList.add(new d());
        arrayList.add(new e());
        e();
    }

    @Override // t.b
    public final String a() {
        if (this.f1949d == null) {
            b();
            if (this.f1949d == null) {
                this.f1949d = (b) this.f1948c.get(0);
            }
        }
        return this.f1949d.a();
    }

    @Override // t.b
    public final float b() {
        int i2 = this.f1947b;
        if (i2 == 2) {
            return 0.99f;
        }
        if (i2 == 3) {
            return 0.01f;
        }
        Iterator it = this.f1948c.iterator();
        float f2 = 0.0f;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f1907a) {
                float b2 = bVar.b();
                if (f2 < b2) {
                    this.f1949d = bVar;
                    f2 = b2;
                }
            }
        }
        return f2;
    }

    @Override // t.b
    public final int c() {
        return this.f1947b;
    }

    @Override // t.b
    public final int d(byte[] bArr, int i2) {
        b bVar;
        byte[] bArr2 = new byte[i2];
        int i3 = i2 + 0;
        int i4 = 0;
        boolean z2 = true;
        for (int i5 = 0; i5 < i3; i5++) {
            byte b2 = bArr[i5];
            if ((b2 & 128) != 0) {
                bArr2[i4] = b2;
                i4++;
                z2 = true;
            } else if (z2) {
                bArr2[i4] = b2;
                i4++;
                z2 = false;
            }
        }
        Iterator it = this.f1948c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            bVar = (b) it.next();
            if (bVar.f1907a) {
                int d2 = bVar.d(bArr2, i4);
                if (d2 == 2 || 0.99f == bVar.b()) {
                    break;
                } else if (d2 == 3) {
                    bVar.f1907a = false;
                    int i6 = this.f1950e - 1;
                    this.f1950e = i6;
                    if (i6 <= 0) {
                        this.f1947b = 3;
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        this.f1949d = bVar;
        this.f1947b = 2;
        return this.f1947b;
    }

    @Override // t.b
    public final void e() {
        this.f1950e = 0;
        Iterator it = this.f1948c.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            bVar.e();
            bVar.f1907a = true;
            this.f1950e++;
        }
        this.f1949d = null;
        this.f1947b = 1;
    }
}
