package com.google.android.gms.internal.gtm;

import android.os.Build;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
final class zzvk extends zzvd {
    static final boolean zza;
    static final boolean zzb;
    static final boolean zzc;
    private static final AtomicReference zzd;
    private static final AtomicLong zze;
    private static final ConcurrentLinkedQueue zzf;
    private volatile zzum zzg;

    static {
        String str = Build.FINGERPRINT;
        boolean z = false;
        zza = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        zzb = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        if ("eng".equals(str3) || "userdebug".equals(str3)) {
            z = true;
        }
        zzc = z;
        zzd = new AtomicReference();
        zze = new AtomicLong();
        zzf = new ConcurrentLinkedQueue();
    }

    private zzvk(String str) {
        super(str);
        this.zzg = (zza || zzb) ? new zzve().zza(zza()) : zzc ? zzvp.zzc().zzb(false).zza(zza()) : null;
    }

    public static zzum zzb(String str) {
        AtomicReference atomicReference = zzd;
        if (atomicReference.get() != null) {
            return ((zzvf) atomicReference.get()).zza(str);
        }
        int length = str.length();
        while (true) {
            length--;
            if (length >= 0) {
                char charAt = str.charAt(length);
                if (charAt != '$') {
                    if (charAt == '.') {
                        break;
                    }
                } else {
                    str = str.replace('$', '.');
                    break;
                }
            } else {
                break;
            }
        }
        zzvk zzvkVar = new zzvk(str);
        zzvi.zza.offer(zzvkVar);
        if (zzd.get() != null) {
            while (true) {
                zzvk zzvkVar2 = (zzvk) zzvi.zza.poll();
                if (zzvkVar2 == null) {
                    break;
                }
                zzvkVar2.zzg = ((zzvf) zzd.get()).zza(zzvkVar2.zza());
            }
            if (((zzvj) zzf.poll()) != null) {
                zze.getAndDecrement();
                throw null;
            }
        }
        return zzvkVar;
    }
}
