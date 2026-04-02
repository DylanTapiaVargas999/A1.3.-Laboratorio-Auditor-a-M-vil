package n0;
/* loaded from: classes.dex */
public final class b extends a {
    public b() {
        try {
            e(new ProcessBuilder(new String[0]).command("sh").start());
        } catch (Exception unused) {
        }
    }

    @Override // n0.a
    public final int d() {
        return 0;
    }
}
