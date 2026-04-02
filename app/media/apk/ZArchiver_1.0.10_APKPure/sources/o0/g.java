package o0;
/* loaded from: classes.dex */
public final class g extends a {
    public static boolean c(n0.a aVar, String str, boolean z2) {
        StringBuilder sb = new StringBuilder();
        if (a.b()) {
            sb.append(a.a());
            sb.append(" rm -f ");
        } else {
            sb.append("rm ");
        }
        if (z2) {
            sb.append("-r ");
        }
        sb.append('\'');
        sb.append(str.replace("'", "'\\''"));
        sb.append('\'');
        if (!aVar.b(sb.toString())) {
            return false;
        }
        aVar.k(false);
        if (aVar.f1098h != 0) {
            return false;
        }
        return true;
    }
}
