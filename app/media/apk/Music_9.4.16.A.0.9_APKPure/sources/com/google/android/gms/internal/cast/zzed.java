package com.google.android.gms.internal.cast;

import android.view.Display;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
final class zzed implements Result {
    private final Status zza;
    private final Display zzb;

    public zzed(Display display) {
        this.zza = Status.RESULT_SUCCESS;
        this.zzb = display;
    }

    public zzed(Status status) {
        this.zza = status;
        this.zzb = null;
    }

    public final Display getPresentationDisplay() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }
}
