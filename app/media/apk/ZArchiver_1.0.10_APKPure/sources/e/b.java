package e;
/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f478a;

    public b(int i2, int i3) {
        if (i3 != 2) {
            this.f478a = new String[i2];
        } else {
            this.f478a = new q.a[i2];
        }
    }

    public final String a(int i2) {
        return ((String[]) this.f478a)[i2];
    }

    public final boolean b(String str) {
        String d2 = d(str);
        if (d2 == null) {
            return false;
        }
        return Boolean.parseBoolean(d2);
    }

    public final Long c(String str) {
        String d2 = d(str);
        if (d2 == null) {
            return null;
        }
        if (d2.startsWith("0x")) {
            return Long.valueOf(d2.substring(2), 16);
        }
        return Long.valueOf(d2);
    }

    public final String d(String str) {
        q.a aVar;
        q.a[] aVarArr = (q.a[]) this.f478a;
        int length = aVarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                aVar = aVarArr[i2];
                if (aVar.f1223b.equals(str)) {
                    break;
                }
                i2++;
            } else {
                aVar = null;
                break;
            }
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f1226e;
    }
}
