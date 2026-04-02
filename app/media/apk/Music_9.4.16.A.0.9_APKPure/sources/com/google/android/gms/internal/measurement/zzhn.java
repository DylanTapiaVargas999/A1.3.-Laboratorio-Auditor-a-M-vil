package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import com.google.common.base.Preconditions;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzhn implements zzhm {
    private static zzhn zza;
    private final Context zzb;
    private final ContentObserver zzc;
    private boolean zzd;

    private zzhn() {
        this.zzd = false;
        this.zzb = null;
        this.zzc = null;
    }

    private zzhn(Context context) {
        this.zzd = false;
        this.zzb = context;
        this.zzc = new zzhp(this, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzhn zza(Context context) {
        zzhn zzhnVar;
        synchronized (zzhn.class) {
            try {
                if (zza == null) {
                    zza = PermissionChecker.checkSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zzhn(context) : new zzhn();
                }
                zzhn zzhnVar2 = zza;
                if (zzhnVar2 != null && zzhnVar2.zzc != null && !zzhnVar2.zzd) {
                    try {
                        context.getContentResolver().registerContentObserver(zzgt.zza, true, zza.zzc);
                        ((zzhn) Preconditions.checkNotNull(zza)).zzd = true;
                    } catch (SecurityException e) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e);
                    }
                }
                zzhnVar = (zzhn) Preconditions.checkNotNull(zza);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzhnVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void zza() {
        Context context;
        synchronized (zzhn.class) {
            try {
                zzhn zzhnVar = zza;
                if (zzhnVar != null && (context = zzhnVar.zzb) != null && zzhnVar.zzc != null && zzhnVar.zzd) {
                    context.getContentResolver().unregisterContentObserver(zza.zzc);
                }
                zza = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzhm
    /* renamed from: zzb */
    public final String zza(final String str) {
        Context context = this.zzb;
        if (context != null && !zzhd.zza(context)) {
            try {
                return (String) zzhl.zza(new zzho() { // from class: com.google.android.gms.internal.measurement.zzhq
                    @Override // com.google.android.gms.internal.measurement.zzho
                    public final Object zza() {
                        String zza2;
                        zza2 = zzgu.zza(((Context) Preconditions.checkNotNull(zzhn.this.zzb)).getContentResolver(), str, null);
                        return zza2;
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e) {
                Log.e("GservicesLoader", "Unable to read GServices for: " + str, e);
            }
        }
        return null;
    }
}
