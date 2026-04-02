package e0;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f538a;

    /* renamed from: b  reason: collision with root package name */
    public long f539b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f540c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final int f541d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList<b> f542e;

    /* renamed from: f  reason: collision with root package name */
    public b f543f;

    public b(String str, int i2) {
        this.f538a = str;
        this.f541d = i2;
        if (b()) {
            this.f542e = new ArrayList<>();
        } else {
            this.f542e = null;
        }
        this.f543f = null;
    }

    public final b a(String str) {
        ArrayList<b> arrayList = this.f542e;
        if (arrayList == null) {
            return null;
        }
        Iterator<b> it = arrayList.iterator();
        while (it.hasNext()) {
            b next = it.next();
            if (next.f538a.equals(str)) {
                return next;
            }
        }
        return null;
    }

    public final boolean b() {
        return (this.f541d & 1) != 0;
    }
}
