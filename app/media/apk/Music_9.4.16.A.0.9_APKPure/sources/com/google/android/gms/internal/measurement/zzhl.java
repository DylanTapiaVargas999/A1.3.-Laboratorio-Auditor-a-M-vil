package com.google.android.gms.internal.measurement;

import android.os.Binder;
/* loaded from: classes.dex */
public final /* synthetic */ class zzhl {
    public static <V> V zza(zzho<V> zzhoVar) {
        try {
            return zzhoVar.zza();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return zzhoVar.zza();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }
}
