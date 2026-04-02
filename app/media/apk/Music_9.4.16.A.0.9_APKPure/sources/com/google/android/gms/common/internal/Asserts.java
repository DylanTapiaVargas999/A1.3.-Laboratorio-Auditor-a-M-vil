package com.google.android.gms.common.internal;
/* loaded from: classes.dex */
public abstract class Asserts {
    public static void checkNotNull(Object obj, Object obj2) {
        if (obj == null) {
            throw new IllegalArgumentException(String.valueOf(obj2));
        }
    }
}
