package com.google.android.gms.analytics;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
final class zzo implements ThreadFactory {
    private static final AtomicInteger zza = new AtomicInteger();

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzo(zzq zzqVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int incrementAndGet = zza.incrementAndGet();
        return new zzp(runnable, "measurement-" + incrementAndGet);
    }
}
