package o0;

import android.os.Build;
import w0.a;
/* loaded from: classes.dex */
public final class e {

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f1136a;

        /* renamed from: b  reason: collision with root package name */
        public String f1137b;

        /* renamed from: c  reason: collision with root package name */
        public String f1138c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1139d;
    }

    public static int a(n0.a aVar, String str, a.C0039a c0039a, boolean z2) {
        String str2;
        if (z2 && c0039a != null && Build.VERSION.SDK_INT >= 29) {
            if (!aVar.b("tune2fs -l " + c0039a.f2044a + " | grep 'shared_blocks'")) {
                return -1;
            }
            aVar.k(false);
            if (aVar.f1098h == 0) {
                return -2;
            }
        }
        Object[] objArr = new Object[2];
        if (z2) {
            str2 = "rw";
        } else {
            str2 = "ro";
        }
        objArr[0] = str2;
        objArr[1] = str;
        if (!aVar.b(String.format("mount -o %s,remount %s", objArr))) {
            return -1;
        }
        aVar.k(false);
        if (aVar.f1098h != 0) {
            return -1;
        }
        return 0;
    }
}
