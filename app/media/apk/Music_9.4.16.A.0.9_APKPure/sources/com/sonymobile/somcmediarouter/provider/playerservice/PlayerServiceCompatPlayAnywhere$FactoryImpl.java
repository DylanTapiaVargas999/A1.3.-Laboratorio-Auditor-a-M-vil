package com.sonymobile.somcmediarouter.provider.playerservice;

import android.content.Intent;
import android.os.IBinder;
import com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat;
/* loaded from: classes.dex */
public class PlayerServiceCompatPlayAnywhere$FactoryImpl implements PlayerServiceCompat.Factory {
    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Factory
    public PlayerServiceCompat.Callbacks getCallbacks() {
        return new MediaPlayerProxyCallbacksImpl();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Factory
    public PlayerServiceCompat.Player getPlayer(IBinder iBinder) {
        return new MediaPlayerProxyPlayerImpl(iBinder);
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Factory
    public Intent getPlayerServiceIntent() {
        Intent intent = new Intent("com.sonymobile.playanywhere.intent.action.PLAYANYWHERE_PLAYER_SERVICE");
        intent.setPackage("com.sonymobile.playanywhere");
        return intent;
    }
}
