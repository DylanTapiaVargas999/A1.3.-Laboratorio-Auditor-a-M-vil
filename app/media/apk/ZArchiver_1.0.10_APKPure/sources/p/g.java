package p;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import o.b;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f1156a = new HashMap();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final l f1157a;

        /* renamed from: b  reason: collision with root package name */
        public final j f1158b;

        /* renamed from: c  reason: collision with root package name */
        public final d f1159c;

        public a(l lVar, j jVar, d dVar) {
            this.f1157a = lVar;
            this.f1158b = jVar;
            this.f1159c = dVar;
        }
    }

    public final List<a> a(long j2) {
        boolean z2;
        o.b bVar;
        short s2 = (short) ((j2 >> 16) & 255);
        int i2 = (int) (65535 & j2);
        f fVar = (f) this.f1156a.get(Short.valueOf((short) ((j2 >> 24) & 255)));
        if (fVar == null) {
            return Collections.emptyList();
        }
        l lVar = (l) fVar.f1154d.get(Short.valueOf(s2));
        List<j> list = (List) fVar.f1155e.get(Short.valueOf(s2));
        if (lVar != null && list != null) {
            if (i2 < lVar.f1172a.length) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (j jVar : list) {
                d a2 = jVar.a(i2);
                if (a2 != null && (bVar = a2.f1147d) != null && (!(bVar instanceof b.i) || j2 != (((b.i) bVar).f1117a & 4294967295L))) {
                    arrayList.add(new a(lVar, jVar, a2));
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }
}
