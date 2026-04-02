package com.google.android.gms.internal.cast;

import android.hardware.display.VirtualDisplay;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
@Deprecated
/* loaded from: classes.dex */
public final class zzee {
    private static final Logger zza = new Logger("CastRemoteDisplayApiImpl");
    private final Api zzb;
    private VirtualDisplay zzc;
    private final zzem zzd = new zzdw(this);

    public zzee(Api api) {
        this.zzb = api;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzf(zzee zzeeVar) {
        VirtualDisplay virtualDisplay = zzeeVar.zzc;
        if (virtualDisplay != null) {
            if (virtualDisplay.getDisplay() != null) {
                Logger logger = zza;
                int displayId = virtualDisplay.getDisplay().getDisplayId();
                logger.d("releasing virtual display: " + displayId, new Object[0]);
            }
            virtualDisplay.release();
        }
        zzeeVar.zzc = null;
    }

    public final PendingResult startRemoteDisplay(GoogleApiClient googleApiClient, String str) {
        zza.d("startRemoteDisplay", new Object[0]);
        return googleApiClient.execute(new zzdx(this, googleApiClient, str));
    }

    public final PendingResult stopRemoteDisplay(GoogleApiClient googleApiClient) {
        zza.d("stopRemoteDisplay", new Object[0]);
        return googleApiClient.execute(new zzdy(this, googleApiClient));
    }
}
