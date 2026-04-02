package p0;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p0.e;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: b  reason: collision with root package name */
    public final int f1220b;

    /* renamed from: c  reason: collision with root package name */
    public int f1221c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap<Integer, e.a> f1219a = new LinkedHashMap<>(0, 0.75f, true);

    public i(int i2) {
        this.f1220b = i2;
    }

    public final synchronized void a() {
        this.f1219a.clear();
        this.f1221c = 0;
    }

    public final synchronized e.a b(Integer num) {
        return this.f1219a.get(num);
    }

    public final void c(Integer num, e.a aVar) {
        int i2;
        synchronized (this) {
            try {
                e.a put = this.f1219a.put(num, aVar);
                int i3 = this.f1221c;
                Bitmap bitmap = aVar.f1183a;
                int i4 = 1024;
                if (bitmap != null) {
                    i2 = bitmap.getAllocationByteCount() + 1024;
                } else {
                    i2 = 1024;
                }
                int i5 = i3 + i2;
                this.f1221c = i5;
                if (put != null) {
                    Bitmap bitmap2 = put.f1183a;
                    if (bitmap2 != null) {
                        i4 = 1024 + bitmap2.getAllocationByteCount();
                    }
                    this.f1221c = i5 - i4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e(this.f1220b);
    }

    public final synchronized void d(Integer num) {
        e.a remove = this.f1219a.remove(num);
        if (remove != null) {
            int i2 = this.f1221c;
            Bitmap bitmap = remove.f1183a;
            int i3 = 1024;
            if (bitmap != null) {
                i3 = 1024 + bitmap.getAllocationByteCount();
            }
            this.f1221c = i2 - i3;
        }
    }

    public final void e(int i2) {
        while (this.f1221c > i2) {
            synchronized (this) {
                Iterator<Integer> it = this.f1219a.keySet().iterator();
                if (it.hasNext()) {
                    d(it.next());
                } else {
                    this.f1221c = 0;
                    return;
                }
            }
        }
    }

    public final void f() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = null;
            for (Map.Entry<Integer, e.a> entry : this.f1219a.entrySet()) {
                e.a value = entry.getValue();
                if (value != null && value.f1186d != 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(entry.getKey());
                }
            }
        }
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d((Integer) it.next());
        }
    }
}
