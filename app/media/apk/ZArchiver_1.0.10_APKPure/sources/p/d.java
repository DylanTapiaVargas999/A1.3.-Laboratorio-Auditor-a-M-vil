package p;

import java.util.Locale;
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public int f1144a;

    /* renamed from: b  reason: collision with root package name */
    public int f1145b;

    /* renamed from: c  reason: collision with root package name */
    public String f1146c;

    /* renamed from: d  reason: collision with root package name */
    public o.b f1147d;

    public String a(g gVar, Locale locale) {
        o.b bVar = this.f1147d;
        if (bVar != null) {
            return bVar.c(gVar, locale);
        }
        return "null";
    }

    public String toString() {
        return "ResourceEntry{size=" + this.f1144a + ", flags=" + this.f1145b + ", key='" + this.f1146c + "', value=" + this.f1147d + '}';
    }
}
