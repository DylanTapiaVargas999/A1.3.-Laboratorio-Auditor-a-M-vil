package d;

import android.graphics.Path;
import android.util.Log;
/* loaded from: classes.dex */
public final class a {
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
        if (r17 == 0) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093 A[Catch: NumberFormatException -> 0x00c2, LOOP:3: B:25:0x0069->B:43:0x0093, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00c2, blocks: (B:22:0x0054, B:25:0x0069, B:27:0x006f, B:31:0x007b, B:43:0x0093, B:45:0x0099, B:48:0x00a9, B:51:0x00b0, B:52:0x00bc, B:53:0x00c1), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0099 A[Catch: NumberFormatException -> 0x00c2, TryCatch #0 {NumberFormatException -> 0x00c2, blocks: (B:22:0x0054, B:25:0x0069, B:27:0x006f, B:31:0x007b, B:43:0x0093, B:45:0x0099, B:48:0x00a9, B:51:0x00b0, B:52:0x00bc, B:53:0x00c1), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9 A[Catch: NumberFormatException -> 0x00c2, TryCatch #0 {NumberFormatException -> 0x00c2, blocks: (B:22:0x0054, B:25:0x0069, B:27:0x006f, B:31:0x007b, B:43:0x0093, B:45:0x0099, B:48:0x00a9, B:51:0x00b0, B:52:0x00bc, B:53:0x00c1), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0092 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static d.a.C0004a[] a(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d.a.a(java.lang.String):d.a$a[]");
    }

    /* renamed from: d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0004a {

        /* renamed from: a  reason: collision with root package name */
        public final char f397a;

        /* renamed from: b  reason: collision with root package name */
        public final float[] f398b;

        public C0004a(char c2, float[] fArr) {
            this.f397a = c2;
            this.f398b = fArr;
        }

        public static void a(Path path, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z2, boolean z3) {
            double d2;
            double d3;
            double radians = Math.toRadians(f8);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d4 = f2;
            double d5 = f3;
            double d6 = (d5 * sin) + (d4 * cos);
            double d7 = d4;
            double d8 = f6;
            double d9 = d6 / d8;
            double d10 = f7;
            double d11 = ((d5 * cos) + ((-f2) * sin)) / d10;
            double d12 = d5;
            double d13 = f5;
            double d14 = ((d13 * sin) + (f4 * cos)) / d8;
            double d15 = ((d13 * cos) + ((-f4) * sin)) / d10;
            double d16 = d9 - d14;
            double d17 = d11 - d15;
            double d18 = (d9 + d14) / 2.0d;
            double d19 = (d11 + d15) / 2.0d;
            double d20 = (d17 * d17) + (d16 * d16);
            if (d20 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d21 = (1.0d / d20) - 0.25d;
            if (d21 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d20);
                float sqrt = (float) (Math.sqrt(d20) / 1.99999d);
                a(path, f2, f3, f4, f5, f6 * sqrt, f7 * sqrt, f8, z2, z3);
                return;
            }
            double sqrt2 = Math.sqrt(d21);
            double d22 = d16 * sqrt2;
            double d23 = sqrt2 * d17;
            if (z2 == z3) {
                d2 = d18 - d23;
                d3 = d19 + d22;
            } else {
                d2 = d18 + d23;
                d3 = d19 - d22;
            }
            double atan2 = Math.atan2(d11 - d3, d9 - d2);
            double atan22 = Math.atan2(d15 - d3, d14 - d2) - atan2;
            int i2 = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
            if (z3 != (i2 >= 0)) {
                atan22 = i2 > 0 ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            double d24 = d2 * d8;
            double d25 = d3 * d10;
            double d26 = (d24 * cos) - (d25 * sin);
            double d27 = (d25 * cos) + (d24 * sin);
            int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
            double cos2 = Math.cos(radians);
            double sin2 = Math.sin(radians);
            double cos3 = Math.cos(atan2);
            double sin3 = Math.sin(atan2);
            double d28 = -d8;
            double d29 = d28 * cos2;
            double d30 = d10 * sin2;
            double d31 = (d29 * sin3) - (d30 * cos3);
            double d32 = d28 * sin2;
            double d33 = d10 * cos2;
            double d34 = (cos3 * d33) + (sin3 * d32);
            double d35 = d33;
            double d36 = atan22 / ceil;
            int i3 = 0;
            while (i3 < ceil) {
                double d37 = atan2 + d36;
                double sin4 = Math.sin(d37);
                double cos4 = Math.cos(d37);
                double d38 = d36;
                double d39 = (((d8 * cos2) * cos4) + d26) - (d30 * sin4);
                double d40 = d35;
                double d41 = d26;
                double d42 = (d40 * sin4) + (d8 * sin2 * cos4) + d27;
                double d43 = (d29 * sin4) - (d30 * cos4);
                double d44 = (cos4 * d40) + (sin4 * d32);
                double d45 = d37 - atan2;
                double tan = Math.tan(d45 / 2.0d);
                double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d45)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d31 * sqrt3) + d7), (float) ((d34 * sqrt3) + d12), (float) (d39 - (sqrt3 * d43)), (float) (d42 - (sqrt3 * d44)), (float) d39, (float) d42);
                i3++;
                atan2 = d37;
                d32 = d32;
                cos2 = cos2;
                ceil = ceil;
                d34 = d44;
                d8 = d8;
                d31 = d43;
                d7 = d39;
                d12 = d42;
                d26 = d41;
                d36 = d38;
                d35 = d40;
            }
        }

        public C0004a(C0004a c0004a) {
            this.f397a = c0004a.f397a;
            float[] fArr = c0004a.f398b;
            int length = fArr.length;
            if (length >= 0) {
                int min = Math.min(length, fArr.length);
                float[] fArr2 = new float[length];
                System.arraycopy(fArr, 0, fArr2, 0, min);
                this.f398b = fArr2;
                return;
            }
            throw new IllegalArgumentException();
        }
    }
}
