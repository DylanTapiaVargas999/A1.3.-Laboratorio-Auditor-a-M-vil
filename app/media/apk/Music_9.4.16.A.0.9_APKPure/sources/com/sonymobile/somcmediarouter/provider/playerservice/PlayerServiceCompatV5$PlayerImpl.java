package com.sonymobile.somcmediarouter.provider.playerservice;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.sonyericsson.dlna.playerservice.IPlayerService;
import com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat;
/* loaded from: classes.dex */
class PlayerServiceCompatV5$PlayerImpl implements PlayerServiceCompat.Player {
    private final IPlayerService mService;

    private PlayerServiceCompatV5$PlayerImpl(IBinder iBinder) {
        this.mService = IPlayerService.Stub.asInterface(iBinder);
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public int getDuration() {
        return this.mService.getDuration();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public int getPlaybackPosition() {
        return this.mService.getPlaybackPosition();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public int getVolume() {
        return this.mService.getVolume();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void init() {
        this.mService.init();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void open(Uri uri, int i, int i2, boolean z, Bundle bundle) {
        this.mService.open(uri, i, i2, z, bundle);
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void pause() {
        this.mService.pause();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void play() {
        this.mService.play();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void release() {
        this.mService.release();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void setPlaybackPosition(int i) {
        this.mService.setPlaybackPosition(i);
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void setPlayerId(String str) {
        try {
            this.mService.setPlayerId(str);
        } catch (RemoteException unused) {
        }
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void setVolume(int i) {
        try {
            this.mService.setVolume(i);
        } catch (RemoteException unused) {
        }
    }
}
