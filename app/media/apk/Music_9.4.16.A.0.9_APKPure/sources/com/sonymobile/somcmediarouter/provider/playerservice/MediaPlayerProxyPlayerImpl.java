package com.sonymobile.somcmediarouter.provider.playerservice;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.sonyericsson.mediaproxy.playerservice.IPlayerService;
import com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat;
import com.sonymobile.somcmediarouter.provider.utils.Log;
/* loaded from: classes.dex */
class MediaPlayerProxyPlayerImpl implements PlayerServiceCompat.Player {
    private static final String TAG = "MediaPlayerProxyPlayerImpl";
    private final IPlayerService mService;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaPlayerProxyPlayerImpl(IBinder iBinder) {
        this.mService = IPlayerService.Stub.asInterface(iBinder);
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public int getDuration() {
        int i;
        try {
            i = this.mService.getDuration();
        } catch (RemoteException unused) {
            i = -1;
        }
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "getDuration() duration=" + i);
        }
        return i;
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public int getPlaybackPosition() {
        int i;
        try {
            i = this.mService.getPlaybackPosition();
        } catch (RemoteException unused) {
            i = -1;
        }
        if (Log.LOG_ENABLE) {
            String str = TAG;
            Log.d(str, "getPlaybackPosition() position=" + i);
        }
        return i;
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public int getVolume() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "getVolume is not support");
            return -1;
        }
        return -1;
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void init() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "init()");
        }
        this.mService.init();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void open(Uri uri, int i, int i2, boolean z, Bundle bundle) {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "open()");
        }
        this.mService.open(uri, i, i2, z, bundle);
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void pause() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "pause()");
        }
        this.mService.pause();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void play() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "play()");
        }
        this.mService.play();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void release() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "release()");
        }
        this.mService.release();
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void setPlaybackPosition(int i) {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "setPlaybackPosition()");
        }
        this.mService.setPlaybackPosition(i);
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void setPlayerId(String str) {
        if (Log.LOG_ENABLE) {
            String str2 = TAG;
            Log.d(str2, "setPlayerId() ID=" + str);
        }
        try {
            this.mService.setPlayerId(str);
        } catch (RemoteException unused) {
        }
    }

    @Override // com.sonymobile.somcmediarouter.provider.playerservice.PlayerServiceCompat.Player
    public void setVolume(int i) {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "setVolume is not support");
        }
    }
}
