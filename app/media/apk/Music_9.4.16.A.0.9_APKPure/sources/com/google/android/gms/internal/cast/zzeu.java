package com.google.android.gms.internal.cast;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes.dex */
public final class zzeu extends Handler {
    public zzeu() {
        Looper.getMainLooper();
    }

    public zzeu(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
