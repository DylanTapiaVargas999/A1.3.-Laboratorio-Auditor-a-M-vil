package u;
/* loaded from: classes.dex */
public final class a extends b {
    @Override // u.b
    public final int a(byte[] bArr, int i2) {
        int i3;
        if ((bArr[i2] & 255) == 164 && (i3 = bArr[i2 + 1] & 255) >= 161 && i3 <= 243) {
            return i3 - 161;
        }
        return -1;
    }
}
