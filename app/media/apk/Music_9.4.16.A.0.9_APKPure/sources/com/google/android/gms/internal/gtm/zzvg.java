package com.google.android.gms.internal.gtm;

import android.os.Build;
import dalvik.system.VMStack;
/* loaded from: classes.dex */
public final class zzvg extends zzvc {
    private static final boolean zza = zza.zza();
    private static final boolean zzb;
    private static final zzvb zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class zza {
        zza() {
        }

        static boolean zza() {
            return zzvg.zzt();
        }
    }

    static {
        String str = Build.FINGERPRINT;
        boolean z = true;
        if (str != null && !"robolectric".equals(str)) {
            z = false;
        }
        zzb = z;
        zzc = new zzvb() { // from class: com.google.android.gms.internal.gtm.zzvg.1
            @Override // com.google.android.gms.internal.gtm.zzvb
            public zzuh zza(Class<?> cls, int i) {
                return zzuh.zza;
            }

            @Override // com.google.android.gms.internal.gtm.zzvb
            public String zzb(Class cls) {
                StackTraceElement zza2;
                if (zzvg.zza) {
                    try {
                        if (cls.equals(zzvg.zzp())) {
                            return VMStack.getStackClass2().getName();
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (!zzvg.zzb || (zza2 = zzwd.zza(cls, 1)) == null) {
                    return null;
                }
                return zza2.getClassName();
            }
        };
    }

    static Class<?> zzp() {
        return VMStack.getStackClass2();
    }

    static String zzq() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean zzt() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", new Class[0]);
            return zza.class.getName().equals(zzq());
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzvc
    protected zzum zze(String str) {
        return zzvk.zzb(str);
    }

    @Override // com.google.android.gms.internal.gtm.zzvc
    protected zzvb zzh() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzvc
    protected zzvq zzj() {
        return zzvl.zzb();
    }

    @Override // com.google.android.gms.internal.gtm.zzvc
    protected String zzm() {
        return "platform: Android";
    }
}
