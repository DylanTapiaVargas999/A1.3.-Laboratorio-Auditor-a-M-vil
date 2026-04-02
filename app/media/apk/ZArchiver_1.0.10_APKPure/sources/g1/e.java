package g1;

import java.util.Comparator;
/* loaded from: classes.dex */
public final class e implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f934a;

    public /* synthetic */ e(int i2) {
        this.f934a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f934a) {
            case 0:
                c0.d dVar = (c0.d) obj;
                c0.d dVar2 = (c0.d) obj2;
                if (dVar.f()) {
                    if (dVar2.f()) {
                        int compareToIgnoreCase = ((c0.f) dVar).f320k.f923c.compareToIgnoreCase(((c0.f) dVar2).f320k.f923c);
                        if (compareToIgnoreCase == 0) {
                            return dVar.f307a.compareToIgnoreCase(dVar2.f307a);
                        }
                        return compareToIgnoreCase;
                    }
                    return 1;
                } else if (dVar2.f()) {
                    return -1;
                } else {
                    return dVar.f307a.compareToIgnoreCase(dVar2.f307a);
                }
            default:
                return b.d.g((String) obj, (String) obj2);
        }
    }
}
