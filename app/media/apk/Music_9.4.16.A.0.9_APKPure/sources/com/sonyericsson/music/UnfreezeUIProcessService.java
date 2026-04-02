package com.sonyericsson.music;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.sonyericsson.music.common.Debug;
/* loaded from: classes.dex */
public class UnfreezeUIProcessService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override // android.app.Service
    @SuppressLint({"LongLogTag"})
    public int onStartCommand(Intent intent, int i, int i2) {
        Debug.DEBUG.logD(getClass(), "UnfreezeUIProcessService execute onStartCommand and stopSelf");
        stopSelf();
        return 2;
    }
}
