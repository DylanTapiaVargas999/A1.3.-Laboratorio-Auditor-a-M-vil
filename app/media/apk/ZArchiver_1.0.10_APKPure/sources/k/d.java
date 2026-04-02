package k;

import java.util.Locale;
import p.g;
/* loaded from: classes.dex */
public final class d implements e.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f982a = 0;

    /* renamed from: b  reason: collision with root package name */
    public Object f983b;

    /* renamed from: c  reason: collision with root package name */
    public Object f984c;

    public d(g gVar, o.b[] bVarArr) {
        this.f983b = gVar;
        this.f984c = bVarArr;
    }

    public final int a(int i2, int i3) {
        Object obj = this.f984c;
        if (((o.b[]) obj)[i2] != null) {
            return ((o.b[]) obj)[i2].b();
        }
        return i3;
    }

    public final float b(float f2, int i2) {
        Object obj = this.f984c;
        if (((o.b[]) obj)[i2] != null) {
            return ((o.b[]) obj)[i2].a();
        }
        return f2;
    }

    public final float c(float f2, int i2) {
        Object obj = this.f984c;
        if (((o.b[]) obj)[i2] != null) {
            return ((o.b[]) obj)[i2].a();
        }
        return f2;
    }

    public final int d(int i2, int i3) {
        Object obj = this.f984c;
        if (((o.b[]) obj)[i2] != null) {
            return ((o.b[]) obj)[i2].b();
        }
        return i3;
    }

    public final String e(int i2) {
        Object obj = this.f984c;
        if (((o.b[]) obj)[i2] != null) {
            return ((o.b[]) obj)[i2].c((g) this.f983b, Locale.ENGLISH);
        }
        return null;
    }

    public final String toString() {
        switch (this.f982a) {
            case 1:
                return "XmlCData{data='" + ((String) this.f983b) + "', typedData=" + ((o.b) this.f984c) + '}';
            default:
                return super.toString();
        }
    }
}
