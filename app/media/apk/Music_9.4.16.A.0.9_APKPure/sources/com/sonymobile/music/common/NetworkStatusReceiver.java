package com.sonymobile.music.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Pair;
/* loaded from: classes.dex */
public class NetworkStatusReceiver extends BroadcastReceiver {
    private final Context mContext;
    private ConnectivityListener mListener;
    private boolean mRegisteredReceiver;

    /* loaded from: classes.dex */
    public interface ConnectivityListener {
        void onNetworkAvailabilityChanged(boolean z, int i);
    }

    public NetworkStatusReceiver(Context context, ConnectivityListener connectivityListener) {
        this.mListener = connectivityListener;
        this.mContext = context;
    }

    private void reportConnectivityStatus() {
        if (this.mListener != null) {
            Pair<Boolean, Integer> hasNetworkConnection = NetworkConnectivityUtil.hasNetworkConnection(this.mContext);
            this.mListener.onNetworkAvailabilityChanged(((Boolean) hasNetworkConnection.first).booleanValue(), ((Integer) hasNetworkConnection.second).intValue());
        }
    }

    public Pair<Boolean, Integer> getConnectivityStatus() {
        return NetworkConnectivityUtil.hasNetworkConnection(this.mContext);
    }

    public boolean isConnected() {
        return ((Boolean) getConnectivityStatus().first).booleanValue();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.mRegisteredReceiver && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            reportConnectivityStatus();
        }
    }

    public void setListener(ConnectivityListener connectivityListener) {
        this.mListener = connectivityListener;
    }

    public void start() {
        if (!this.mRegisteredReceiver) {
            this.mContext.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.mRegisteredReceiver = true;
        }
        reportConnectivityStatus();
    }

    public void stop() {
        if (this.mRegisteredReceiver) {
            this.mContext.unregisterReceiver(this);
            this.mRegisteredReceiver = false;
        }
    }
}
