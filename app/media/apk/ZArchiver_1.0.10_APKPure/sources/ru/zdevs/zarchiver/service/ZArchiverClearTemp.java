package ru.zdevs.zarchiver.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
/* loaded from: classes.dex */
public class ZArchiverClearTemp extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        m0.c.b(false);
        p0.a.a(this);
        stopSelf(i3);
        return 2;
    }
}
