package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public final class zzael extends RuntimeException {
    public zzael(zzadl zzadlVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzacq zza() {
        return new zzacq(getMessage());
    }
}
