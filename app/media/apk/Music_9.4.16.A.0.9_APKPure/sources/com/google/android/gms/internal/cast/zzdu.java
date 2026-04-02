package com.google.android.gms.internal.cast;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import androidx.core.content.ContextCompat;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.internal.Preconditions;
import com.sonyericsson.music.proxyservice.worker.Task;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class zzdu implements zzdr {
    private static final Logger zzb = new Logger("ConnectivityMonitor");
    private final zzsf zzc;
    private final ConnectivityManager zze;
    private boolean zzh;
    private final Context zzi;
    private final Object zzj = new Object();
    public final Set zza = Collections.synchronizedSet(new HashSet());
    private final Map zzf = Collections.synchronizedMap(new HashMap());
    private final List zzg = Collections.synchronizedList(new ArrayList());
    private final ConnectivityManager.NetworkCallback zzd = new zzdt(this);

    @TargetApi(Task.PLAYQUEUE_UPDATED)
    public zzdu(Context context, zzsf zzsfVar) {
        this.zzc = zzsfVar;
        this.zzi = context;
        this.zze = (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzc(zzdu zzduVar) {
        synchronized (Preconditions.checkNotNull(zzduVar.zzj)) {
            if (zzduVar.zzf != null && zzduVar.zzg != null) {
                zzb.d("all networks are unavailable.", new Object[0]);
                zzduVar.zzf.clear();
                zzduVar.zzg.clear();
                zzduVar.zzg();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzd(zzdu zzduVar, Network network) {
        synchronized (Preconditions.checkNotNull(zzduVar.zzj)) {
            try {
                if (zzduVar.zzf != null && zzduVar.zzg != null) {
                    zzb.d("the network is lost", new Object[0]);
                    if (zzduVar.zzg.remove(network)) {
                        zzduVar.zzf.remove(network);
                    }
                    zzduVar.zzg();
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf(Network network, LinkProperties linkProperties) {
        synchronized (Preconditions.checkNotNull(this.zzj)) {
            try {
                if (this.zzf != null && this.zzg != null) {
                    zzb.d("a new network is available", new Object[0]);
                    if (this.zzf.containsKey(network)) {
                        this.zzg.remove(network);
                    }
                    this.zzf.put(network, linkProperties);
                    this.zzg.add(network);
                    zzg();
                }
            } finally {
            }
        }
    }

    private final void zzg() {
        if (this.zzc == null) {
            return;
        }
        synchronized (this.zza) {
            try {
                for (final zzdq zzdqVar : this.zza) {
                    if (!this.zzc.isShutdown()) {
                        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.cast.zzds
                            @Override // java.lang.Runnable
                            public final void run() {
                                zzdu.this.zze();
                                zzdqVar.zza();
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.cast.zzdr
    @TargetApi(Task.PLAYQUEUE_UPDATED)
    public final void zza() {
        LinkProperties linkProperties;
        zzb.d("Start monitoring connectivity changes", new Object[0]);
        if (this.zzh || this.zze == null || ContextCompat.checkSelfPermission(this.zzi, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return;
        }
        Network activeNetwork = this.zze.getActiveNetwork();
        if (activeNetwork != null && (linkProperties = this.zze.getLinkProperties(activeNetwork)) != null) {
            zzf(activeNetwork, linkProperties);
        }
        this.zze.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), this.zzd);
        this.zzh = true;
    }

    public final boolean zze() {
        List list = this.zzg;
        return (list == null || list.isEmpty()) ? false : true;
    }
}
