package com.google.android.gms.internal.wearable;
/* loaded from: classes.dex */
public final class zzeo extends RuntimeException {
    public zzeo(zzds zzdsVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzcx zza() {
        return new zzcx(getMessage());
    }
}
