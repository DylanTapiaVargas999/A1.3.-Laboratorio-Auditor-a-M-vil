package b1;

import android.graphics.Paint;
import android.os.Build;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f213a;

    /* renamed from: b  reason: collision with root package name */
    public byte f214b;

    /* renamed from: c  reason: collision with root package name */
    public int f215c;

    /* renamed from: d  reason: collision with root package name */
    public int f216d;

    /* renamed from: e  reason: collision with root package name */
    public int f217e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f218f;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x006f, code lost:
        if (r11 == null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.e.<init>(android.content.Context):void");
    }

    public final int a(byte b2) {
        return this.f218f[(b2 < 0 || b2 >= 11) ? (byte) 0 : (byte) 0];
    }

    public final int b() {
        if (this.f215c == 0) {
            Paint paint = this.f213a;
            this.f215c = (int) paint.ascent();
            this.f216d = (int) paint.descent();
        }
        return this.f216d - this.f215c;
    }

    public final float c(int i2, int i3, char[] cArr, int i4) {
        float textRunAdvances;
        int i5 = Build.VERSION.SDK_INT;
        Paint paint = this.f213a;
        if (i5 < 29) {
            textRunAdvances = paint.measureText(cArr, i2, i3);
        } else {
            textRunAdvances = paint.getTextRunAdvances(cArr, i2, i3, 0, i4, false, null, 0);
        }
        return (int) textRunAdvances;
    }
}
