package com.google.android.gms.auth;

import android.accounts.Account;
import android.content.Context;
/* loaded from: classes.dex */
public abstract class GoogleAuthUtil extends zzl {
    public static void clearToken(Context context, String str) {
        zzl.clearToken(context, str);
    }

    public static String getAccountId(Context context, String str) {
        return zzl.getAccountId(context, str);
    }

    public static String getToken(Context context, Account account, String str) {
        return zzl.getToken(context, account, str);
    }
}
