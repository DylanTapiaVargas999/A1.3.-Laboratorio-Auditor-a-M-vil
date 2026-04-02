package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzik extends FutureTask implements Comparable {
    final boolean zza;
    private final long zzb;
    private final String zzc;
    private final /* synthetic */ zzij zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzik(zzij zzijVar, Runnable runnable, boolean z, String str) {
        super(com.google.android.gms.internal.measurement.zzdi.zza().zza(runnable), null);
        AtomicLong atomicLong;
        this.zzd = zzijVar;
        Preconditions.checkNotNull(str);
        atomicLong = zzij.zza;
        long andIncrement = atomicLong.getAndIncrement();
        this.zzb = andIncrement;
        this.zzc = str;
        this.zza = z;
        if (andIncrement == Long.MAX_VALUE) {
            zzijVar.zzj().zzg().zza("Tasks index overflow");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzik(zzij zzijVar, Callable callable, boolean z, String str) {
        super(com.google.android.gms.internal.measurement.zzdi.zza().zza(callable));
        AtomicLong atomicLong;
        this.zzd = zzijVar;
        Preconditions.checkNotNull(str);
        atomicLong = zzij.zza;
        long andIncrement = atomicLong.getAndIncrement();
        this.zzb = andIncrement;
        this.zzc = str;
        this.zza = z;
        if (andIncrement == Long.MAX_VALUE) {
            zzijVar.zzj().zzg().zza("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        zzik zzikVar = (zzik) obj;
        boolean z = this.zza;
        if (z != zzikVar.zza) {
            return z ? -1 : 1;
        }
        long j = this.zzb;
        long j2 = zzikVar.zzb;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.zzd.zzj().zzo().zza("Two tasks share the same index. index", Long.valueOf(this.zzb));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.zzd.zzj().zzg().zza(this.zzc, th);
        super.setException(th);
    }
}
