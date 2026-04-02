package com.google.android.gms.internal.wearable;

import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class zzay {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ int zza(long[] jArr, long j, int i, int i2) {
        while (i < i2) {
            if (jArr[i] == j) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static List zzb(long... jArr) {
        int length = jArr.length;
        return length == 0 ? Collections.emptyList() : new zzax(jArr, 0, length);
    }
}
