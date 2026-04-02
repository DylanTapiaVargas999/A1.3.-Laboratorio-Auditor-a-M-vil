package com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice;

import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.sonymobile.playanywhere.IPlayAnywhereSinkController_v3;
import com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice.PlayanywhereServiceCompat;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class PlayanywhereServiceCompatV3$FactoryImpl implements PlayanywhereServiceCompat.Factory {
    IPlayAnywhereSinkController_v3 mPaService;

    @Override // com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice.PlayanywhereServiceCompat.Factory
    public Intent getPlayanywhereServiceIntent() {
        Intent intent = new Intent("com.sonymobile.playanywhere.IPlayAnywhereSinkController_v3");
        intent.setPackage("com.sonymobile.playanywhere");
        return intent;
    }

    @Override // com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice.PlayanywhereServiceCompat.Factory
    public boolean isConnectPlayanywhere() {
        IPlayAnywhereSinkController_v3 iPlayAnywhereSinkController_v3 = this.mPaService;
        if (iPlayAnywhereSinkController_v3 == null) {
            return false;
        }
        try {
            return iPlayAnywhereSinkController_v3.getSinkConnectionMethods(iPlayAnywhereSinkController_v3.getOutputSink()) == 2;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice.PlayanywhereServiceCompat.Factory
    public boolean isConnectPlayanywhere(IBinder iBinder) {
        this.mPaService = IPlayAnywhereSinkController_v3.Stub.asInterface(iBinder);
        return isConnectPlayanywhere();
    }
}
