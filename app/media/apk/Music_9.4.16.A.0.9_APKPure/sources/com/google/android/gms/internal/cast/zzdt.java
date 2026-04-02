package com.google.android.gms.internal.cast;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
/* loaded from: classes.dex */
final class zzdt extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzdu zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdt(zzdu zzduVar) {
        this.zza = zzduVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        this.zza.zzf(network, linkProperties);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        zzdu.zzd(this.zza, network);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        zzdu.zzc(this.zza);
    }
}
