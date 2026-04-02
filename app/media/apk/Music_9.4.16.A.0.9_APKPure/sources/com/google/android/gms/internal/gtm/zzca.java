package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
/* loaded from: classes.dex */
public final class zzca implements ServiceConnection {
    final /* synthetic */ zzcb zza;
    private volatile boolean zzb;
    private volatile zzel zzc;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzca(zzcb zzcbVar) {
        this.zza = zzcbVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzca zzcaVar;
        Preconditions.checkMainThread("AnalyticsServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.zza.zzI("Service connected with null binder");
                notifyAll();
                return;
            }
            zzel zzelVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.analytics.internal.IAnalyticsService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.analytics.internal.IAnalyticsService");
                    zzelVar = queryLocalInterface instanceof zzel ? (zzel) queryLocalInterface : new zzel(iBinder);
                    this.zza.zzN("Bound to IAnalyticsService interface");
                } else {
                    this.zza.zzJ("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.zza.zzI("Service connect failed to get IAnalyticsService");
            }
            if (zzelVar == null) {
                try {
                    ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
                    Context zzo = this.zza.zzo();
                    zzcaVar = this.zza.zza;
                    connectionTracker.unbindService(zzo, zzcaVar);
                } catch (IllegalArgumentException unused2) {
                }
            } else if (this.zzb) {
                this.zzc = zzelVar;
            } else {
                this.zza.zzQ("onServiceConnected received after the timeout limit");
                this.zza.zzq().zzi(new zzby(this, zzelVar));
            }
            notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Preconditions.checkMainThread("AnalyticsServiceConnection.onServiceDisconnected");
        this.zza.zzq().zzi(new zzbz(this, componentName));
    }

    public final zzel zza() {
        zzca zzcaVar;
        com.google.android.gms.analytics.zzr.zzh();
        Intent intent = new Intent("com.google.android.gms.analytics.service.START");
        intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.analytics.service.AnalyticsService"));
        Context zzo = this.zza.zzo();
        intent.putExtra("app_package_name", zzo.getPackageName());
        ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
        synchronized (this) {
            this.zzc = null;
            this.zzb = true;
            zzcaVar = this.zza.zza;
            boolean bindService = connectionTracker.bindService(zzo, intent, zzcaVar, 129);
            this.zza.zzO("Bind to service requested", Boolean.valueOf(bindService));
            if (!bindService) {
                this.zzb = false;
                return null;
            }
            try {
                this.zza.zzw();
                wait(((Long) zzeh.zzB.zzb()).longValue());
            } catch (InterruptedException unused) {
                this.zza.zzQ("Wait for service connect was interrupted");
            }
            this.zzb = false;
            zzel zzelVar = this.zzc;
            this.zzc = null;
            if (zzelVar == null) {
                this.zza.zzI("Successfully bound to service but never got onServiceConnected callback");
            }
            return zzelVar;
        }
    }
}
