package com.google.android.gms.wearable;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.wearable.internal.zzai;
import com.google.android.gms.wearable.internal.zzav;
import com.google.android.gms.wearable.internal.zzcv;
import com.google.android.gms.wearable.internal.zzgd;
import com.google.android.gms.wearable.internal.zzgt;
/* loaded from: classes.dex */
public abstract class Wearable {
    public static final Api API;
    private static final Api.ClientKey zza;
    private static final Api.AbstractClientBuilder zzb;
    public static final DataApi DataApi = new zzcv();
    public static final CapabilityApi CapabilityApi = new zzai();
    public static final MessageApi MessageApi = new zzgd();
    public static final NodeApi NodeApi = new zzgt();
    public static final ChannelApi ChannelApi = new zzav();

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        zza = clientKey;
        zzo zzoVar = new zzo();
        zzb = zzoVar;
        API = new Api("Wearable.API", zzoVar, clientKey);
    }
}
