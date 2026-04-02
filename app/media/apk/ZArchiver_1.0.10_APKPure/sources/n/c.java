package n;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import o.b;
import p.g;
import p.j;
/* loaded from: classes.dex */
public final class c implements g {

    /* renamed from: a  reason: collision with root package name */
    public final l.a f1078a = new l.a();

    /* renamed from: b  reason: collision with root package name */
    public List<l.b> f1079b = Collections.emptyList();

    /* renamed from: c  reason: collision with root package name */
    public final p.g f1080c;

    /* renamed from: d  reason: collision with root package name */
    public final Locale f1081d;

    public c(p.g gVar, Locale locale) {
        this.f1080c = gVar;
        this.f1081d = locale;
    }

    @Override // n.g
    public final void a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // n.g
    public final void b(d dVar) {
        char c2;
        q.a aVar;
        o.b bVar;
        e.b bVar2 = (e.b) dVar.f1085d;
        String str = (String) dVar.f1084c;
        str.getClass();
        switch (str.hashCode()) {
            case -517618225:
                if (str.equals("permission")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -266709319:
                if (str.equals("uses-sdk")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 130625071:
                if (str.equals("manifest")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 599862896:
                if (str.equals("uses-permission")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 896788286:
                if (str.equals("supports-screens")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1554253136:
                if (str.equals("application")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 1792785909:
                if (str.equals("uses-feature")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        l.a aVar2 = this.f1078a;
        switch (c2) {
            case 0:
                bVar2.d("name");
                bVar2.d("label");
                bVar2.d("icon");
                bVar2.d("description");
                bVar2.d("group");
                bVar2.d("android:protectionLevel");
                aVar2.f1021l.add(new b.d());
                return;
            case 1:
                String d2 = bVar2.d("minSdkVersion");
                if (d2 != null) {
                    aVar2.f1016g = d2;
                }
                String d3 = bVar2.d("targetSdkVersion");
                if (d3 != null) {
                    aVar2.f1017h = d3;
                }
                String d4 = bVar2.d("maxSdkVersion");
                if (d4 != null) {
                    aVar2.f1018i = d4;
                    return;
                }
                return;
            case 2:
                aVar2.f1010a = bVar2.d("package");
                aVar2.f1013d = bVar2.d("versionName");
                bVar2.c("revisionCode");
                aVar2.f1015f = bVar2.d("split");
                bVar2.d("configForSplit");
                bVar2.b("isFeatureSplit");
                bVar2.b("isSplitRequired");
                bVar2.b("isolatedSplits");
                Long c3 = bVar2.c("versionCodeMajor");
                Long c4 = bVar2.c("versionCode");
                if (c3 != null) {
                    if (c4 == null) {
                        c4 = 0L;
                    }
                    c4 = Long.valueOf((c3.longValue() << 32) | (4294967295L & c4.longValue()));
                }
                aVar2.f1014e = c4;
                bVar2.d("installLocation");
                bVar2.d("compileSdkVersion");
                bVar2.d("compileSdkVersionCodename");
                bVar2.d("platformBuildVersionCode");
                bVar2.d("platformBuildVersionName");
                return;
            case 3:
                aVar2.f1019j.add(bVar2.d("name"));
                return;
            case 4:
                bVar2.b("anyDensity");
                aVar2.getClass();
                bVar2.b("smallScreens");
                bVar2.b("normalScreens");
                bVar2.b("largeScreens");
                return;
            case 5:
                bVar2.b("debuggable");
                aVar2.getClass();
                String d5 = bVar2.d("label");
                if (d5 != null) {
                    aVar2.f1011b = d5;
                }
                q.a[] aVarArr = (q.a[]) bVar2.f478a;
                int length = aVarArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        aVar = aVarArr[i2];
                        if (!aVar.f1223b.equals("icon")) {
                            i2++;
                        }
                    } else {
                        aVar = null;
                    }
                }
                if (aVar != null) {
                    if (aVar.f1225d instanceof b.i) {
                        p.g gVar = this.f1080c;
                        List<g.a> a2 = gVar.a(((b.i) bVar).f1117a & 4294967295L);
                        if (!a2.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            boolean z2 = false;
                            for (g.a aVar3 : a2) {
                                j jVar = aVar3.f1158b;
                                String a3 = aVar3.f1159c.a(gVar, this.f1081d);
                                int i3 = jVar.f1167g;
                                if (i3 == 0) {
                                    aVar2.f1012c = a3;
                                    z2 = true;
                                }
                                arrayList.add(new l.b(i3, a3));
                            }
                            if (!z2) {
                                aVar2.f1012c = ((l.b) arrayList.get(0)).f1022a;
                            }
                            this.f1079b = arrayList;
                            return;
                        }
                        return;
                    }
                    String str2 = aVar.f1226e;
                    if (str2 != null) {
                        aVar2.f1012c = str2;
                        this.f1079b = Collections.singletonList(new l.b(0, str2));
                        return;
                    }
                    return;
                }
                return;
            case 6:
                String d6 = bVar2.d("name");
                bVar2.b("required");
                if (d6 != null) {
                    aVar2.f1020k.add(new l.c(d6));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // n.g
    public final void c() {
    }

    @Override // n.g
    public final void d() {
    }
}
