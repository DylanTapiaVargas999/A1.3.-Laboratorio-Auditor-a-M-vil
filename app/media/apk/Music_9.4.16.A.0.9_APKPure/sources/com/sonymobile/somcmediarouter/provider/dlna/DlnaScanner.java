package com.sonymobile.somcmediarouter.provider.dlna;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.sonymobile.somcmediarouter.provider.dlna.dmr.DmrDevicesCompat$Factory;
import com.sonymobile.somcmediarouter.provider.utils.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class DlnaScanner {
    private static final String TAG = "DlnaScanner";
    private Context mContext;
    private Uri mDmrTableUri = DmrDevicesCompat$Factory.getUri();
    private HandlerThread mScannerThread = null;
    private DlnaScannerHandler mScanner = null;
    private ScanResultCallback mCallback = null;
    private Object mHandlerLock = new Object();
    private List mDmrDevices = new ArrayList();
    private Cursor mCursor = null;
    private ContentObserver mDmrContentObserver = new ContentObserver(new Handler()) { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaScanner.1
        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            if (Log.LOG_ENABLE) {
                Log.d(DlnaScanner.TAG, "ContentObserver:onChange");
            }
            super.onChange(z);
            DlnaScanner.this.sendMessage(3);
        }
    };

    /* loaded from: classes.dex */
    public enum CategoryCode {
        CATEGORY_TV(2),
        CATEGORY_SPEAKER(4),
        CATEGORY_UNKNOWN(1);
        
        private int mCode;

        CategoryCode(int i) {
            this.mCode = i;
        }

        public static CategoryCode fromName(String str) {
            try {
                return valueOf(str);
            } catch (Exception unused) {
                return CATEGORY_UNKNOWN;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class DlnaDevice {
        private int mDlnaCapabilities;
        private Uri mDlnaIconUri;
        private String mDlnaUdn;
        private boolean mIsVolumeControlSuppoted;
        private String mModel;
        private String mName;
        private String mSupportCategory;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class Builder {
            private Uri mDlnaIconUri;
            private String mDlnaUdn;
            private String mModel;
            private String mName;
            private String mSupportCategory;
            private int mDlnaCapabilities = 0;
            private boolean mIsVolumeControlSuppoted = false;

            Builder() {
            }

            DlnaDevice build() {
                return new DlnaDevice(this);
            }

            public Builder setCapabilities(int i) {
                this.mDlnaCapabilities = i;
                return this;
            }

            public Builder setDlnaIconUri(String str) {
                this.mDlnaIconUri = (str == null || str.isEmpty()) ? null : Uri.parse(str);
                return this;
            }

            public Builder setDlnaUdn(String str) {
                this.mDlnaUdn = str;
                return this;
            }

            public Builder setDlnaVolumeControlSupported(int i) {
                if (i == 1) {
                    this.mIsVolumeControlSuppoted = true;
                }
                return this;
            }

            public Builder setName(String str) {
                this.mName = str;
                return this;
            }

            public Builder setSupportCategory(String str) {
                this.mSupportCategory = str;
                return this;
            }
        }

        public DlnaDevice(Builder builder) {
            this.mDlnaCapabilities = 0;
            this.mIsVolumeControlSuppoted = false;
            this.mDlnaCapabilities = builder.mDlnaCapabilities;
            this.mName = builder.mName;
            this.mModel = builder.mModel;
            this.mDlnaUdn = builder.mDlnaUdn;
            this.mSupportCategory = builder.mSupportCategory;
            this.mDlnaIconUri = builder.mDlnaIconUri;
            this.mIsVolumeControlSuppoted = builder.mIsVolumeControlSuppoted;
        }

        public int getCapabilities() {
            return this.mDlnaCapabilities;
        }

        public String getDlnaIconUri() {
            Uri uri = this.mDlnaIconUri;
            if (uri != null) {
                return uri.toString();
            }
            return null;
        }

        public String getDlnaUdn() {
            return this.mDlnaUdn;
        }

        public String getName() {
            return this.mName;
        }

        public String getSupportCategory() {
            return this.mSupportCategory;
        }

        public boolean isDlnaVolumeControlSupported() {
            return this.mIsVolumeControlSuppoted;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class DlnaScannerHandler extends Handler {
        public DlnaScannerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaScanner.TAG, "handleMessage MSG_SETUP");
                }
                DlnaScanner.this.mCallback = (ScanResultCallback) message.obj;
                DlnaScanner.this.startObserver();
            } else if (i == 2) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaScanner.TAG, "handleMessage MSG_SETUP_DMR_CURSOR");
                }
                DlnaScanner.this.createDmrList();
                if (DlnaScanner.this.mCallback != null) {
                    DlnaScanner.this.mCallback.updateDlnaList(DlnaScanner.this.mDmrDevices);
                }
            } else if (i == 3) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaScanner.TAG, "handleMessage MSG_UPDATE_DMR_LIST");
                }
                DlnaScanner.this.handleUpdateDmrList();
            } else if (i == 4) {
                boolean z = Log.LOG_ENABLE;
                if (z) {
                    Log.d(DlnaScanner.TAG, "handleMessage MSG_TEARDOWN");
                }
                synchronized (DlnaScanner.this.mHandlerLock) {
                    DlnaScanner.this.mScannerThread = null;
                    DlnaScanner.this.mScanner = null;
                }
                DlnaScanner.this.stopObserver();
                DlnaScanner.this.disposeDmrCursor();
                if (z) {
                    Log.d(DlnaScanner.TAG, "handleMessage MSG_TEARDOWN end");
                }
                getLooper().quit();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface ScanResultCallback {
        void updateDlnaList(List list);
    }

    public DlnaScanner(Context context) {
        this.mContext = null;
        this.mContext = context;
    }

    private DlnaDevice createDeviceFromDmrCursor(Cursor cursor) {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "createDeviceFromDmrCursor");
        }
        int columnIndex = cursor.getColumnIndex("device_id");
        int columnIndex2 = cursor.getColumnIndex("device_name");
        int columnIndex3 = cursor.getColumnIndex("uri_icon");
        int columnIndex4 = cursor.getColumnIndex("device_capabilities");
        int columnIndex5 = cursor.getColumnIndex("IsVolumeControlSupported");
        return new DlnaDevice.Builder().setDlnaUdn(cursor.getString(columnIndex)).setName(cursor.getString(columnIndex2)).setDlnaIconUri(cursor.getString(columnIndex3)).setCapabilities(cursor.getInt(columnIndex4)).setSupportCategory(getCategory(cursor.getInt(columnIndex4)).name()).setDlnaVolumeControlSupported(columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 0).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createDmrList() {
        boolean z = Log.LOG_ENABLE;
        if (z) {
            Log.d(TAG, "createDmrList in");
        }
        updateDmrCursor();
        if (this.mCursor == null) {
            Log.d(TAG, "mCursor == null");
            this.mDmrDevices.clear();
            return;
        }
        if (z) {
            Log.d(TAG, "initialize DMR List");
        }
        ArrayList arrayList = new ArrayList();
        while (this.mCursor.moveToNext()) {
            arrayList.add(createDeviceFromDmrCursor(this.mCursor));
        }
        this.mDmrDevices.clear();
        this.mDmrDevices.addAll(arrayList);
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "createDmrList out");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disposeDmrCursor() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "disposeDmrCursor");
        }
        Cursor cursor = this.mCursor;
        if (cursor != null) {
            cursor.close();
            this.mCursor = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUpdateDmrList() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "updateDmrList");
        }
        ArrayList arrayList = new ArrayList(this.mDmrDevices);
        createDmrList();
        notifyDmrListUpdated(arrayList);
    }

    private boolean isEqual(List list, List list2) {
        String str;
        String str2;
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "isEqual");
        }
        if (list.size() != list2.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DlnaDevice dlnaDevice = (DlnaDevice) it.next();
            if (dlnaDevice == null) {
                str = TAG;
                str2 = "oldDevice is null";
            } else {
                String dlnaUdn = dlnaDevice.getDlnaUdn();
                String dlnaIconUri = dlnaDevice.getDlnaIconUri();
                if (dlnaUdn != null && dlnaIconUri != null) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        DlnaDevice dlnaDevice2 = (DlnaDevice) it2.next();
                        if (dlnaUdn.equals(dlnaDevice2.getDlnaUdn()) && dlnaIconUri.equals(dlnaDevice2.getDlnaIconUri())) {
                            break;
                        }
                    }
                    return false;
                }
                str = TAG;
                str2 = "oldDevice udn or iconUri is null";
            }
            Log.d(str, str2);
        }
        return true;
    }

    private void notifyDmrListUpdated(List list) {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "notifyDmrListUpdated");
        }
        if ((removeDisappearedDevices(list, this.mDmrDevices) || !isEqual(list, this.mDmrDevices)) && this.mCallback != null) {
            Log.d(TAG, "updateDlnaList()");
            this.mCallback.updateDlnaList(this.mDmrDevices);
        }
    }

    private boolean removeDisappearedDevices(List list, List list2) {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "removeDisappearedDevices");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        boolean z = false;
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            DlnaDevice dlnaDevice = (DlnaDevice) it.next();
            if (dlnaDevice != null) {
                String dlnaUdn = dlnaDevice.getDlnaUdn();
                int capabilities = dlnaDevice.getCapabilities();
                if (dlnaUdn != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        DlnaDevice dlnaDevice2 = (DlnaDevice) it2.next();
                        if (dlnaUdn.equals(dlnaDevice2.getDlnaUdn())) {
                            if (capabilities != dlnaDevice2.getCapabilities() && capabilities == -1) {
                                z = true;
                            }
                        }
                    }
                    z2 = false;
                    if (!z2) {
                        arrayList.add(dlnaDevice);
                    }
                }
            }
        }
        if (z) {
            this.mDmrDevices.clear();
            this.mDmrDevices.addAll(arrayList);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessage(int i) {
        sendMessage(i, null);
    }

    private void sendMessage(int i, Object obj) {
        DlnaScannerHandler dlnaScannerHandler;
        synchronized (this.mHandlerLock) {
            try {
                if (this.mScannerThread != null && (dlnaScannerHandler = this.mScanner) != null) {
                    Message obtainMessage = dlnaScannerHandler.obtainMessage(i);
                    obtainMessage.obj = obj;
                    obtainMessage.sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void setupDmrCursor() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "setupDmrCursor");
        }
        Context context = this.mContext;
        if (context == null || this.mCursor != null || this.mDmrTableUri == null) {
            return;
        }
        this.mCursor = context.getContentResolver().query(this.mDmrTableUri, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startObserver() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "startObserver");
        }
        this.mContext.getContentResolver().registerContentObserver(this.mDmrTableUri, false, this.mDmrContentObserver);
        sendMessage(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopObserver() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "endObserver");
        }
        this.mContext.getContentResolver().unregisterContentObserver(this.mDmrContentObserver);
    }

    private void updateDmrCursor() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "updateDmrCursor");
        }
        disposeDmrCursor();
        setupDmrCursor();
    }

    public CategoryCode getCategory(int i) {
        CategoryCode categoryCode = CategoryCode.CATEGORY_TV;
        CategoryCode categoryCode2 = new CategoryCode[]{categoryCode, CategoryCode.CATEGORY_SPEAKER, categoryCode, categoryCode}[(i & 6) >> 1];
        String str = TAG;
        Log.d(str, "getCategory() capability=" + i + " category=" + categoryCode2);
        return categoryCode2;
    }

    public void setup(ScanResultCallback scanResultCallback) {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "setup");
        }
        synchronized (this.mHandlerLock) {
            try {
                if (this.mScannerThread == null) {
                    HandlerThread handlerThread = new HandlerThread(getClass().getSimpleName());
                    this.mScannerThread = handlerThread;
                    handlerThread.start();
                    Looper looper = this.mScannerThread.getLooper();
                    if (looper != null) {
                        this.mScanner = new DlnaScannerHandler(looper);
                    }
                    sendMessage(1, scanResultCallback);
                } else {
                    sendMessage(3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void teardown() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "teardown");
        }
        sendMessage(4);
    }

    public void updateDmrList() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "updateDmrList");
        }
        sendMessage(3);
    }
}
