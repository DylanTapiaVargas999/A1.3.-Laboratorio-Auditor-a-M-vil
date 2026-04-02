package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class zzabq {
    static final zzabq zza = new zzabq(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzabq zzd;
    private final Map zze;

    zzabq() {
        this.zze = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzabq(boolean z) {
        this.zze = Collections.emptyMap();
    }

    public static zzabq zza() {
        zzabq zzabqVar = zzd;
        if (zzabqVar != null) {
            return zzabqVar;
        }
        synchronized (zzabq.class) {
            try {
                zzabq zzabqVar2 = zzd;
                if (zzabqVar2 != null) {
                    return zzabqVar2;
                }
                int i = zzadt.zza;
                zzabq zzb2 = zzaby.zzb(zzabq.class);
                zzd = zzb2;
                return zzb2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public zzace zzb(zzadl zzadlVar, int i) {
        return (zzace) this.zze.get(new zzabp(zzadlVar, i));
    }
}
