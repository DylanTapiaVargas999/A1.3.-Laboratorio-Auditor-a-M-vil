package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
/* loaded from: classes.dex */
public final class zzhw implements ServiceConnection {
    final /* synthetic */ zzht zza;
    private final String zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhw(zzht zzhtVar, String str) {
        this.zza = zzhtVar;
        this.zzb = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.zza.zza.zzj().zzr().zza("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.zzbz zza = com.google.android.gms.internal.measurement.zzby.zza(iBinder);
            if (zza == null) {
                this.zza.zza.zzj().zzr().zza("Install Referrer Service implementation was not found");
                return;
            }
            this.zza.zza.zzj().zzq().zza("Install Referrer Service connected");
            this.zza.zza.zzl().zzb(new zzhv(this, zza, this));
        } catch (RuntimeException e) {
            this.zza.zza.zzj().zzr().zza("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.zza.zza.zzj().zzq().zza("Install Referrer Service disconnected");
    }
}
