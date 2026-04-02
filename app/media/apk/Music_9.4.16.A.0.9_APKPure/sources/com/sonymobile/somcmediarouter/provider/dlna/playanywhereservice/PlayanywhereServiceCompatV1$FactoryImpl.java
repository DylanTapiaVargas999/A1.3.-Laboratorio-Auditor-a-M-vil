package com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice;

import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.sonymobile.playanywhere.IPlayAnywhereSinkController;
import com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice.PlayanywhereServiceCompat;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class PlayanywhereServiceCompatV1$FactoryImpl implements PlayanywhereServiceCompat.Factory {
    private IPlayAnywhereSinkController mPaService;

    @Override // com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice.PlayanywhereServiceCompat.Factory
    public Intent getPlayanywhereServiceIntent() {
        Intent intent = new Intent("com.sonymobile.playanywhere.IPlayAnywhereSinkController");
        intent.setPackage("com.sonymobile.playanywhere");
        return intent;
    }

    @Override // com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice.PlayanywhereServiceCompat.Factory
    public boolean isConnectPlayanywhere() {
        IPlayAnywhereSinkController iPlayAnywhereSinkController = this.mPaService;
        if (iPlayAnywhereSinkController == null) {
            return false;
        }
        try {
            return iPlayAnywhereSinkController.getSinkConnectionMethods(iPlayAnywhereSinkController.getOutputSink()) == 2;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // com.sonymobile.somcmediarouter.provider.dlna.playanywhereservice.PlayanywhereServiceCompat.Factory
    public boolean isConnectPlayanywhere(IBinder iBinder) {
        this.mPaService = IPlayAnywhereSinkController.Stub.asInterface(iBinder);
        return isConnectPlayanywhere();
    }
}
