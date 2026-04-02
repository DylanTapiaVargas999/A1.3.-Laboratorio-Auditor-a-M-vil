package com.google.android.gms.internal.cast;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzvh {
    public static final /* synthetic */ int zza = 0;
    private static final zzvh zzb = new zzvh();
    private final ConcurrentMap zzd = new ConcurrentHashMap();
    private final zzvl zzc = new zzus();

    private zzvh() {
    }

    public static zzvh zza() {
        return zzb;
    }

    public final zzvk zzb(Class cls) {
        zzud.zzc(cls, "messageType");
        zzvk zzvkVar = (zzvk) this.zzd.get(cls);
        if (zzvkVar == null) {
            zzvkVar = this.zzc.zza(cls);
            zzud.zzc(cls, "messageType");
            zzvk zzvkVar2 = (zzvk) this.zzd.putIfAbsent(cls, zzvkVar);
            if (zzvkVar2 != null) {
                return zzvkVar2;
            }
        }
        return zzvkVar;
    }
}
