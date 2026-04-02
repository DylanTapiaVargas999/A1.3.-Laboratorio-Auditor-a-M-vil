package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.Api;
/* loaded from: classes.dex */
public abstract class Common {
    public static final Api API;
    public static final Api.ClientKey CLIENT_KEY;
    public static final zae zaa;
    private static final Api.AbstractClientBuilder zab;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        CLIENT_KEY = clientKey;
        zab zabVar = new zab();
        zab = zabVar;
        API = new Api("Common.API", zabVar, clientKey);
        zaa = new zae();
    }
}
