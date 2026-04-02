package c1;
/* loaded from: classes.dex */
public final class a extends b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f336a;

    /* renamed from: b  reason: collision with root package name */
    public final int f337b;

    public /* synthetic */ a(int i2, int i3) {
        this.f336a = i3;
        this.f337b = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x00ab, code lost:
        if (r5 == '-') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00ad, code lost:
        r12 = 64;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0070  */
    @Override // c1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte a(byte r12, char r13, char[] r14, int r15) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.a.a(byte, char, char[], int):byte");
    }

    @Override // c1.b
    public final int c() {
        return this.f337b;
    }

    @Override // c1.b
    public final byte d(byte b2) {
        switch (this.f336a) {
            case 0:
                if (b2 == 5) {
                    return b2;
                }
                return (byte) 1;
            default:
                if (b2 == 5) {
                    return b2;
                }
                return (byte) 0;
        }
    }

    @Override // c1.b
    public final byte e(byte b2) {
        switch (this.f336a) {
            case 0:
                if (b2 == 7) {
                    return (byte) 1;
                }
                if (b2 == 23) {
                    return (byte) 0;
                }
                if (b2 == 39) {
                    b2 = 2;
                }
                return b2;
            default:
                if (b2 == 7) {
                    return (byte) 1;
                }
                if ((b2 & 15) == 2 || b2 == 5) {
                    return b2;
                }
                return (byte) 0;
        }
    }

    @Override // c1.b
    public final byte f(char[] cArr, int i2, int i3) {
        switch (this.f336a) {
            case 0:
                return (byte) 0;
            default:
                return (byte) 12;
        }
    }
}
