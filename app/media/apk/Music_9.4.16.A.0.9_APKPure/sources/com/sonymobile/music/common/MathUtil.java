package com.sonymobile.music.common;
/* loaded from: classes.dex */
public class MathUtil {
    public static float clamp(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    public static int clamp(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    public static int modulo(int i, int i2) {
        return ((i % i2) + i2) % i2;
    }

    public static int parseInt(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static int percent(int i, int i2) {
        return Math.round((i / i2) * 100.0f);
    }
}
