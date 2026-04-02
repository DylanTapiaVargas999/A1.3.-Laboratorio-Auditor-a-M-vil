package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.zzrp;
/* loaded from: classes.dex */
final class zzsi extends zzrp.zzi implements Runnable {
    private final Runnable zzc;

    public zzsi(Runnable runnable) {
        runnable.getClass();
        this.zzc = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzc.run();
        } catch (Throwable th) {
            zzl(th);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.cast.zzrp
    public final String zze() {
        String obj = this.zzc.toString();
        return "task=[" + obj + "]";
    }
}
