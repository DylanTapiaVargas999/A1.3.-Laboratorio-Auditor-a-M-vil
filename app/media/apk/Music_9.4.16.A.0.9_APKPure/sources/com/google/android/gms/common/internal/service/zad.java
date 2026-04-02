package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation$ResultHolder;
/* loaded from: classes.dex */
final class zad extends zaa {
    private final BaseImplementation$ResultHolder zaa;

    public zad(BaseImplementation$ResultHolder baseImplementation$ResultHolder) {
        this.zaa = baseImplementation$ResultHolder;
    }

    @Override // com.google.android.gms.common.internal.service.zak
    public final void zab(int i) {
        this.zaa.setResult(new Status(i));
    }
}
