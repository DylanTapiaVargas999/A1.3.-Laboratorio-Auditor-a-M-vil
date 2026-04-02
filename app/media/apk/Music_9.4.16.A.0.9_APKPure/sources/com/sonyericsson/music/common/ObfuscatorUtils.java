package com.sonyericsson.music.common;

import java.nio.charset.Charset;
/* loaded from: classes.dex */
public class ObfuscatorUtils {
    public static String deobfuscate(int[] iArr) {
        int i;
        int i2;
        int i3 = 1;
        int i4 = iArr[iArr.length - 1];
        byte[] bArr = new byte[i4 * 2];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < i4) {
            if (i5 > 0 && i5 % 4 == 0) {
                i7++;
            }
            int i8 = i6 + 1;
            if (((i7 - ((i7 - 1) * 2)) * (-1)) % 2 == 0) {
                int i9 = i5 % 4;
                i = iArr[(i7 * 2) + i9];
                i2 = i9 * 8;
            } else if (i8 > i7 - i3) {
                int i10 = i5 % 4;
                i = iArr[((i7 - 1) * 2) + i10];
                i2 = 24 - (i10 * 8);
            } else {
                int i11 = i5 % 4;
                i = iArr[((i7 + 1) * 4) + i11];
                i2 = 32 - (i11 * 14);
            }
            bArr[i6] = (byte) ((i >> i2) & 255);
            i3++;
            i5++;
            i6 = i8;
        }
        return new String(bArr, 0, i6, Charset.forName("UTF-8"));
    }
}
