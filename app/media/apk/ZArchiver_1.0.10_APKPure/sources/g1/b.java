package g1;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f928a;

    /* renamed from: b  reason: collision with root package name */
    public final String[] f929b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f930c;

    /* renamed from: d  reason: collision with root package name */
    public int f931d;

    public b(int i2) {
        if (i2 > 0) {
            this.f931d = 0;
            this.f928a = new int[i2];
            this.f929b = new String[i2];
            this.f930c = new byte[i2];
            return;
        }
        throw new IllegalArgumentException("Capacity: " + i2);
    }

    public final byte a(String str) {
        boolean z2;
        int hashCode = str.hashCode();
        for (int i2 = 0; i2 < this.f931d; i2++) {
            if (this.f928a[i2] == hashCode) {
                String str2 = this.f929b[i2];
                int length = str2.length();
                if (length == str.length()) {
                    int i3 = 0;
                    while (true) {
                        int i4 = length - 1;
                        if (length != 0) {
                            if (str2.charAt(i3) != str.charAt(i3)) {
                                break;
                            }
                            i3++;
                            length = i4;
                        } else {
                            z2 = true;
                            break;
                        }
                    }
                }
                z2 = false;
                if (z2) {
                    return this.f930c[i2];
                }
            }
        }
        return (byte) 0;
    }

    public final void b(String str, byte b2) {
        int i2 = this.f931d;
        int[] iArr = this.f928a;
        if (i2 < iArr.length) {
            iArr[i2] = str.hashCode();
            int i3 = this.f931d;
            this.f929b[i3] = str;
            this.f930c[i3] = b2;
            this.f931d = i3 + 1;
            return;
        }
        throw new IllegalArgumentException("Capacity: " + iArr.length);
    }
}
