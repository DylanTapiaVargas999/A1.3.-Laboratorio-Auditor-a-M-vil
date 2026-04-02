package com.sonymobile.somcmediarouter.provider.dlna;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.sonymobile.somcmediarouter.provider.utils.Log;
import java.util.concurrent.atomic.AtomicBoolean;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class PollingManager {
    private static final String TAG = "PollingManager";
    private final Callback mCallback;
    private PollingThread mPollingThread = new PollingThread();
    private HandlerThread mHandlerThread = null;
    private Handler mHandler = null;
    private AtomicBoolean mUpdatePlaybackPosition = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public interface Callback {
        void requestUpdatePosition(boolean z);
    }

    /* loaded from: classes.dex */
    private class PollingThread implements Handler.Callback {
        private PollingThread() {
        }

        private void notifyUpdatePosition(boolean z) {
            if (PollingManager.this.mUpdatePlaybackPosition.get()) {
                PollingManager.this.mCallback.requestUpdatePosition(z);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                if (!PollingManager.this.mHandler.hasMessages(1)) {
                    notifyUpdatePosition(true);
                }
            } else if (i == 1) {
                notifyUpdatePosition(true);
                return true;
            } else if (i != 2) {
                return false;
            } else {
                notifyUpdatePosition(false);
            }
            PollingManager.this.mHandler.sendEmptyMessageDelayed(0, 5000L);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PollingManager(Callback callback) {
        this.mCallback = callback;
    }

    public void cancelUpdateForOnShot() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "cancelUpdateForOnShot()");
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        handler.removeMessages(1);
    }

    public void createThread() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "createThread()");
        }
        HandlerThread handlerThread = new HandlerThread("PollingThread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        Looper looper = this.mHandlerThread.getLooper();
        if (looper != null) {
            synchronized (this.mPollingThread) {
                this.mHandler = new Handler(looper, this.mPollingThread);
            }
        }
    }

    public void disableGetPosition() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "disableGetPosition()");
        }
        this.mUpdatePlaybackPosition.set(false);
    }

    public void enableGetPosition() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "enableGetPosition()");
        }
        this.mUpdatePlaybackPosition.set(true);
    }

    public void requestUpdateForOnShot() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "requestUpdateForOnShot()");
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        handler.removeMessages(1);
        this.mHandler.sendEmptyMessageDelayed(1, 2000L);
    }

    public void restartThread() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "restartThread()");
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        handler.removeMessages(0);
        this.mHandler.sendEmptyMessageDelayed(0, 5000L);
    }

    public void startThread() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "startThread()");
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        handler.removeMessages(0);
        this.mHandler.sendEmptyMessageDelayed(2, 0L);
    }

    public void stopThread() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "stopThread()");
        }
        if (this.mHandlerThread != null) {
            this.mHandler.getLooper().quit();
            this.mHandlerThread = null;
            this.mHandler = null;
        }
    }
}
