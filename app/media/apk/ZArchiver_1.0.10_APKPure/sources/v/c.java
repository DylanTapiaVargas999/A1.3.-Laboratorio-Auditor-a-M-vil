package v;
/* loaded from: classes.dex */
public final class c extends g {

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f2000f;

    @Override // v.b
    public final int b(byte[] bArr, int i2) {
        int i3;
        int i4;
        switch (this.f2000f) {
            case 0:
                if ((bArr[i2] & 255) < 161) {
                    return -1;
                }
                return (((i4 - 161) * 94) + (bArr[i2 + 1] & 255)) - 161;
            default:
                int i5 = bArr[i2] & 255;
                if (i5 >= 129 && i5 <= 159) {
                    i3 = i5 - 129;
                } else if (i5 < 224 || i5 > 239) {
                    return -1;
                } else {
                    i3 = (i5 - 224) + 31;
                }
                int i6 = bArr[i2 + 1] & 255;
                int i7 = (i6 - 64) + (i3 * 188);
                if (i6 >= 128) {
                    i7--;
                }
                return i7;
        }
    }
}
