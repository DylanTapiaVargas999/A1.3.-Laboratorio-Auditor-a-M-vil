package com.google.android.gms.internal.cast;

import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.os.RemoteException;
import android.view.Display;
import android.view.Surface;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public final class zzea extends zzdz {
    final /* synthetic */ zzec zza;
    private final zzeh zzb;

    public zzea(zzec zzecVar, zzeh zzehVar) {
        this.zza = zzecVar;
        this.zzb = zzehVar;
    }

    @Override // com.google.android.gms.internal.cast.zzdz, com.google.android.gms.internal.cast.zzej
    public final void zzb(int i, int i2, Surface surface) {
        Logger logger;
        VirtualDisplay virtualDisplay;
        VirtualDisplay virtualDisplay2;
        Logger logger2;
        zzec zzecVar;
        zzed zzedVar;
        VirtualDisplay virtualDisplay3;
        Logger logger3;
        Logger logger4;
        Logger logger5;
        logger = zzee.zza;
        logger.d("onConnected", new Object[0]);
        DisplayManager displayManager = (DisplayManager) this.zzb.getContext().getSystemService("display");
        if (displayManager == null) {
            logger5 = zzee.zza;
            logger5.e("Unable to get the display manager", new Object[0]);
            zzecVar = this.zza;
            zzedVar = new zzed(Status.RESULT_INTERNAL_ERROR);
        } else {
            zzee.zzf(this.zza.zzc);
            this.zza.zzc.zzc = displayManager.createVirtualDisplay("private_display", i, i2, ((i < i2 ? i : i2) * 320) / 1080, surface, 2);
            zzee zzeeVar = this.zza.zzc;
            virtualDisplay = zzeeVar.zzc;
            if (virtualDisplay == null) {
                logger4 = zzee.zza;
                logger4.e("Unable to create virtual display", new Object[0]);
                zzecVar = this.zza;
                zzedVar = new zzed(Status.RESULT_INTERNAL_ERROR);
            } else {
                virtualDisplay2 = zzeeVar.zzc;
                if (virtualDisplay2.getDisplay() == null) {
                    logger3 = zzee.zza;
                    logger3.e("Virtual display does not have a display", new Object[0]);
                    zzecVar = this.zza;
                    zzedVar = new zzed(Status.RESULT_INTERNAL_ERROR);
                } else {
                    try {
                        zzeh zzehVar = this.zzb;
                        virtualDisplay3 = this.zza.zzc.zzc;
                        ((zzek) zzehVar.getService()).zzf(this, virtualDisplay3.getDisplay().getDisplayId());
                        return;
                    } catch (RemoteException | IllegalStateException unused) {
                        logger2 = zzee.zza;
                        logger2.e("Unable to provision the route's new virtual Display", new Object[0]);
                        zzecVar = this.zza;
                        zzedVar = new zzed(Status.RESULT_INTERNAL_ERROR);
                    }
                }
            }
        }
        zzecVar.setResult((zzec) zzedVar);
    }

    @Override // com.google.android.gms.internal.cast.zzdz, com.google.android.gms.internal.cast.zzej
    public final void zzc() {
        Logger logger;
        VirtualDisplay virtualDisplay;
        VirtualDisplay virtualDisplay2;
        Logger logger2;
        Logger logger3;
        logger = zzee.zza;
        logger.d("onConnectedWithDisplay", new Object[0]);
        zzee zzeeVar = this.zza.zzc;
        virtualDisplay = zzeeVar.zzc;
        if (virtualDisplay == null) {
            logger3 = zzee.zza;
            logger3.e("There is no virtual display", new Object[0]);
            this.zza.setResult((zzec) new zzed(Status.RESULT_INTERNAL_ERROR));
            return;
        }
        virtualDisplay2 = zzeeVar.zzc;
        Display display = virtualDisplay2.getDisplay();
        if (display != null) {
            this.zza.setResult((zzec) new zzed(display));
            return;
        }
        logger2 = zzee.zza;
        logger2.e("Virtual display no longer has a display", new Object[0]);
        this.zza.setResult((zzec) new zzed(Status.RESULT_INTERNAL_ERROR));
    }

    @Override // com.google.android.gms.internal.cast.zzdz, com.google.android.gms.internal.cast.zzej
    public final void zzd(int i) throws RemoteException {
        Logger logger;
        logger = zzee.zza;
        logger.d("onError: %d", Integer.valueOf(i));
        zzee.zzf(this.zza.zzc);
        this.zza.setResult((zzec) new zzed(Status.RESULT_INTERNAL_ERROR));
    }
}
