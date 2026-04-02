package b0;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public int f165a;

    /* renamed from: b  reason: collision with root package name */
    public String f166b;

    /* renamed from: c  reason: collision with root package name */
    public g0.h f167c;

    /* renamed from: d  reason: collision with root package name */
    public String f168d = "";

    /* renamed from: e  reason: collision with root package name */
    public int f169e;

    public e(int i2, int i3, String str, g0.h hVar) {
        this.f165a = i2;
        this.f166b = str;
        this.f167c = hVar;
        this.f169e = (byte) i3;
    }

    public static e a(int i2, String str) {
        if (str.length() < 6) {
            return null;
        }
        int indexOf = str.indexOf(41);
        int indexOf2 = str.indexOf(93);
        if (indexOf < 0 || indexOf2 < 0) {
            return null;
        }
        String substring = str.substring(1, indexOf);
        return new e(Integer.parseInt(substring), i2, str.substring(indexOf + 2, indexOf2), new g0.h(str.substring(indexOf2 + 1)));
    }

    public final boolean b(int i2) {
        return (i2 & this.f169e) != 0;
    }

    public final String toString() {
        return "(" + this.f165a + ")[" + this.f166b + "]" + this.f167c.r();
    }
}
