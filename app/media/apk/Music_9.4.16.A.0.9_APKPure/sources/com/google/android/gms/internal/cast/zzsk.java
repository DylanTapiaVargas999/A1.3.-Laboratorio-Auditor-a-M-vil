package com.google.android.gms.internal.cast;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes.dex */
public final class zzsk {
    public static zzsf zza(ExecutorService executorService) {
        if (executorService instanceof zzsf) {
            return (zzsf) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new zzsj((ScheduledExecutorService) executorService) : new zzsg(executorService);
    }
}
