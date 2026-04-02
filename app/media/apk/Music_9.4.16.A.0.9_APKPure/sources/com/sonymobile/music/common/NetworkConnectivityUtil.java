package com.sonymobile.music.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Pair;
/* loaded from: classes.dex */
public class NetworkConnectivityUtil {
    public static final int NETWORK_TYPE_UNKNOWN = -1;

    private NetworkConnectivityUtil() {
    }

    public static int getConnectedNetworkType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return -1;
        }
        return activeNetworkInfo.getType();
    }

    public static Pair<Boolean, Integer> hasNetworkConnection(Context context) {
        Pair<Boolean, Integer> pair;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            pair = new Pair<>(Boolean.FALSE, -1);
        } else if (isValidNetworkConnection(activeNetworkInfo.getType())) {
            return new Pair<>(Boolean.valueOf(activeNetworkInfo.isConnected()), Integer.valueOf(activeNetworkInfo.getType()));
        } else {
            pair = new Pair<>(Boolean.FALSE, -1);
        }
        return pair;
    }

    public static boolean isNetworkConnected(Context context, int i) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getType() == i && activeNetworkInfo.isConnected();
    }

    public static boolean isValidNetworkConnection(int i) {
        return i == 7 || i == 9 || i == 0 || i == 1 || i == 6;
    }
}
