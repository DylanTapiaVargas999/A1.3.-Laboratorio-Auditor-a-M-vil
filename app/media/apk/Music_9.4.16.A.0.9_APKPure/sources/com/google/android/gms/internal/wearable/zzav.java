package com.google.android.gms.internal.wearable;

import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class zzav extends zzaw {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ int zza(float[] fArr, float f, int i, int i2) {
        while (i < i2) {
            if (fArr[i] == f) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static List zzb(float... fArr) {
        int length = fArr.length;
        return length == 0 ? Collections.emptyList() : new zzau(fArr, 0, length);
    }
}
