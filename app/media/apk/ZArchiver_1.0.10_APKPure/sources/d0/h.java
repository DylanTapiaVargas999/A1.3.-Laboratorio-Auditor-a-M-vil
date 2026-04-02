package d0;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: d  reason: collision with root package name */
    public static h f444d;

    /* renamed from: a  reason: collision with root package name */
    public String f445a;

    /* renamed from: b  reason: collision with root package name */
    public String f446b;

    /* renamed from: c  reason: collision with root package name */
    public int f447c;

    public h() {
        a();
    }

    public static h d() {
        if (f444d == null) {
            f444d = new h();
        }
        return f444d;
    }

    public final synchronized void a() {
        this.f445a = null;
        this.f446b = null;
    }

    public final synchronized String b(String str, boolean z2) {
        String str2;
        if (str == null) {
            return "";
        }
        String str3 = this.f445a;
        if (str3 != null && str3.endsWith(str) && (str2 = this.f446b) != null) {
            if (z2) {
                str2 = str2.replace("\\", "\\\\");
            }
            return str2;
        }
        return "";
    }

    public final synchronized String c(boolean z2) {
        String str;
        if (this.f445a != null && (str = this.f446b) != null) {
            if (z2) {
                str = str.replace("\\", "\\\\");
            }
            return str;
        }
        return "";
    }

    public final synchronized boolean e(String str) {
        boolean z2 = false;
        if (str == null) {
            return false;
        }
        String str2 = this.f445a;
        if (str2 != null && str2.endsWith(str)) {
            if (!u0.h.e(this.f446b)) {
                z2 = true;
            }
        }
        return z2;
    }

    public final synchronized boolean f(String str) {
        boolean z2 = false;
        if (str == null) {
            return false;
        }
        String str2 = this.f445a;
        if (str2 == null || !str2.endsWith(str)) {
            return false;
        }
        if (1 == this.f447c) {
            z2 = true;
        }
        return z2;
    }

    public final synchronized void g(String str, String str2) {
        this.f445a = str;
        this.f446b = str2;
        this.f447c = 1;
    }
}
