package com.sonymobile.gagtmhelper;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.tagmanager.Container;
import com.google.android.gms.tagmanager.ContainerHolder;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.android.gms.tagmanager.TagManager;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.lang.Thread;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class GaGtmUtils {
    private static volatile GaGtmUtils sInstance;
    private static final Object sLock = new Object();
    private static final Object sPendingEventsLock = new Object();
    private Context mContext;
    private GaGtmSubscriber mGaGtmSubscriber;
    private int mSettingsMode;
    private TagManager mTagManager;
    private String mContainerId = null;
    private int mDefaultContainerResourceId = -1;
    private int mContainerLoadingTimeout = 2;
    private OnContainerLoadedListener mContainerLoadedCallback = null;
    private boolean mInitCalled = false;
    private ContainerHolder mContainerHolder = null;
    private Thread.UncaughtExceptionHandler mDefaultHandler = null;
    private LinkedList mPendingEvents = new LinkedList();
    private volatile boolean mContainerLoaded = false;

    /* loaded from: classes.dex */
    public interface OnContainerLoadedListener {
        void onContainerLoaded(boolean z);
    }

    private GaGtmUtils() {
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "GaGtmUtils constructor");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01c0, code lost:
        r0 = r8.mContext.deleteFile("GTM_buffered_events");
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01cc, code lost:
        if (com.sonymobile.gagtmhelper.GaGtmLog.isEnabled() != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ce, code lost:
        android.util.Log.d("GaGtmHelper", "Buffer file deleted=" + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01e4, code lost:
        if (r1 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e6, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01eb, code lost:
        if (com.sonymobile.gagtmhelper.GaGtmLog.isEnabled() != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01ed, code lost:
        android.util.Log.d("GaGtmHelper", "Push buffered events");
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f4, code lost:
        r0 = r8.mTagManager.getDataLayer();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01fc, code lost:
        monitor-enter(com.sonymobile.gagtmhelper.GaGtmUtils.sLock);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01fd, code lost:
        r2 = (java.util.Map) r1.poll();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0203, code lost:
        if (r2 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0209, code lost:
        if (com.sonymobile.gagtmhelper.GaGtmLog.isEnabled() != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x020b, code lost:
        android.util.Log.d("GaGtmHelper", "item=" + r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0226, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0228, code lost:
        r0.push(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x022d, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x022f, code lost:
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f1, code lost:
        if (r2 != null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f3, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0143, code lost:
        if (r2 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x016b, code lost:
        if (r2 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0193, code lost:
        if (r2 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01bc, code lost:
        if (r2 == null) goto L38;
     */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void deserializeQueueFromFileAndPushLocked() {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonymobile.gagtmhelper.GaGtmUtils.deserializeQueueFromFileAndPushLocked():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadContainerLocked() {
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "downloadContainerLocked");
        }
        TagManager tagManager = TagManager.getInstance(this.mContext);
        this.mTagManager = tagManager;
        tagManager.loadContainerPreferFresh(this.mContainerId, this.mDefaultContainerResourceId).setResultCallback(new ResultCallback() { // from class: com.sonymobile.gagtmhelper.GaGtmUtils.2
            @Override // com.google.android.gms.common.api.ResultCallback
            public void onResult(ContainerHolder containerHolder) {
                if (GaGtmLog.isEnabled()) {
                    Log.d("GaGtmHelper", "onResult");
                }
                GaGtmUtils.this.mContainerHolder = containerHolder;
                if (containerHolder == null) {
                    if (GaGtmLog.isEnabled()) {
                        Log.d("GaGtmHelper", "containerHolder was null");
                    }
                    if (GaGtmUtils.this.mContainerLoadedCallback != null) {
                        if (GaGtmLog.isEnabled()) {
                            Log.d("GaGtmHelper", "Calling callback");
                        }
                        GaGtmUtils.this.mContainerLoadedCallback.onContainerLoaded(false);
                    }
                } else if (containerHolder.getStatus().isSuccess()) {
                    new Thread(new Runnable() { // from class: com.sonymobile.gagtmhelper.GaGtmUtils.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            synchronized (GaGtmUtils.sLock) {
                                GaGtmUtils.this.pushInitDefaultsToDataLayer();
                                GaGtmUtils.this.setContainerDefaults();
                                GaGtmUtils.this.mContainerLoaded = true;
                                GaGtmUtils.this.deserializeQueueFromFileAndPushLocked();
                                GaGtmUtils.this.flushDataLayerQueueLocked();
                            }
                        }
                    }, "downloadContainerLocked_thread").start();
                    if (GaGtmUtils.this.mContainerLoadedCallback != null) {
                        if (GaGtmLog.isEnabled()) {
                            Log.d("GaGtmHelper", "Calling callback");
                        }
                        GaGtmUtils.this.mContainerLoadedCallback.onContainerLoaded(true);
                    }
                } else {
                    if (GaGtmLog.isEnabled()) {
                        Log.d("GaGtmHelper", "success was false");
                    }
                    if (GaGtmUtils.this.mContainerLoadedCallback != null) {
                        if (GaGtmLog.isEnabled()) {
                            Log.d("GaGtmHelper", "Calling callback");
                        }
                        GaGtmUtils.this.mContainerLoadedCallback.onContainerLoaded(false);
                    }
                }
            }
        }, this.mContainerLoadingTimeout, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flushDataLayerQueueLocked() {
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "flushDataLayerQueueLocked");
        }
        DataLayer dataLayer = this.mTagManager.getDataLayer();
        synchronized (sPendingEventsLock) {
            while (true) {
                try {
                    Map<String, Object> map = (Map) this.mPendingEvents.poll();
                    if (map != null) {
                        if (GaGtmLog.isEnabled()) {
                            Log.d("GaGtmHelper", "item=" + map.toString());
                        }
                        dataLayer.push(map);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static GaGtmUtils getInstance() {
        if (sInstance == null) {
            synchronized (GaGtmUtils.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new GaGtmUtils();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRunningOnXperia() {
        String str = Build.MANUFACTURER;
        return str.equals("Sony") || str.equals("SonyEricsson");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushInitDefaultsToDataLayer() {
        String str = GoogleAnalyticsConstants.EMPTY_LABEL;
        String str2 = GoogleAnalyticsConstants.EMPTY_LABEL;
        String str3 = GoogleAnalyticsConstants.EMPTY_LABEL;
        String str4 = GoogleAnalyticsConstants.EMPTY_LABEL;
        String str5 = GoogleAnalyticsConstants.EMPTY_LABEL;
        String str6 = GoogleAnalyticsConstants.EMPTY_LABEL;
        String str7 = GoogleAnalyticsConstants.EMPTY_LABEL;
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "pushInitDefaultsToDataLayer");
        }
        try {
            str = SystemPropertiesProxy.get(this.mContext, "ro.semc.version.cust");
            str2 = SystemPropertiesProxy.get(this.mContext, "ro.semc.version.cust_revision");
            str3 = SystemPropertiesProxy.get(this.mContext, "ro.somc.customerid");
        } catch (Exception e) {
            if (GaGtmLog.isEnabled()) {
                Log.d("GaGtmHelper", "SystemProperty exception:" + e.getMessage());
            }
        }
        TelephonyManager telephonyManager = (TelephonyManager) this.mContext.getSystemService("phone");
        try {
            if (telephonyManager.getSimState() == 5) {
                String simOperator = telephonyManager.getSimOperator();
                if (simOperator.length() != 5) {
                    if (simOperator.length() == 6) {
                    }
                }
                str5 = simOperator.substring(0, 3);
                str4 = simOperator.substring(3);
            } else if (GaGtmLog.isEnabled()) {
                Log.d("GaGtmHelper", "SIM state is not ready");
            }
        } catch (Exception e2) {
            if (GaGtmLog.isEnabled()) {
                Log.d("GaGtmHelper", "Unexpected exception reading SIM info:" + e2.getMessage());
            }
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            if (networkOperator.length() == 5 || networkOperator.length() == 6) {
                str7 = networkOperator.substring(0, 3);
                str6 = networkOperator.substring(3);
            }
        } catch (Exception e3) {
            if (GaGtmLog.isEnabled()) {
                Log.d("GaGtmHelper", "Unexpected exception reading network info:" + e3.getMessage());
            }
        }
        String str8 = Build.ID + " " + Build.VERSION.INCREMENTAL;
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "Pushing to data layer deviceBuildModel:" + Build.MODEL + ", deviceBuildId: " + str8 + ", deviceBuildType:" + Build.TYPE + ", deviceCustomization:" + str + ", deviceCustomizationRevision:" + str2 + ", deviceCustomerId: " + str3 + ", deviceSimMcc: " + str5 + ", deviceSimMnc: " + str4 + ", deviceNetworkMcc: " + str7 + ", deviceNetworkMnc: " + str6);
        }
        synchronized (sPendingEventsLock) {
            this.mPendingEvents.addFirst(DataLayer.mapOf("gagtm-deviceBuildModel", Build.MODEL, "gagtm-deviceBuildId", str8, "gagtm-deviceBuildType", Build.TYPE, "gagtm-deviceCustomization", str, "gagtm-deviceCustomizationRevision", str2, "gagtm-deviceCustomerId", str3, "gagtm-deviceSimMcc", str5, "gagtm-deviceSimMnc", str4, "gagtm-deviceNetworkMcc", str7, "gagtm-deviceNetworkMnc", str6));
        }
    }

    public ContainerHolder getContainerHolder() {
        ContainerHolder containerHolder;
        synchronized (sLock) {
            containerHolder = this.mContainerHolder;
        }
        return containerHolder;
    }

    public boolean init(Context context, String str, int i, int i2, int i3, OnContainerLoadedListener onContainerLoadedListener) {
        synchronized (sLock) {
            try {
                if (this.mInitCalled) {
                    if (GaGtmLog.isEnabled()) {
                        Log.d("GaGtmHelper", "Ignoring call to init, already called.");
                    }
                    return false;
                }
                this.mInitCalled = true;
                if (GaGtmLog.isEnabled()) {
                    Log.d("GaGtmHelper", "setContainerId=" + str + " defaultContainerResourceId=" + i + " containerLoadingTimeout=" + i3);
                    if (onContainerLoadedListener != null) {
                        Log.d("GaGtmHelper", "callback" + onContainerLoadedListener.toString());
                    }
                }
                this.mContext = context.getApplicationContext();
                this.mContainerId = str;
                this.mDefaultContainerResourceId = i;
                this.mContainerLoadingTimeout = i3;
                this.mContainerLoadedCallback = onContainerLoadedListener;
                this.mSettingsMode = i2;
                new Thread(new Runnable() { // from class: com.sonymobile.gagtmhelper.GaGtmUtils.1
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (GaGtmUtils.sLock) {
                            try {
                                if (GaGtmUtils.this.mSettingsMode == 1) {
                                    if (GaGtmUtils.this.isRunningOnXperia()) {
                                        if (GaGtmLog.isEnabled()) {
                                            Log.d("GaGtmHelper", "running on Xperia");
                                        }
                                        if (GaGtmSystemSetting.readSomcGaSetting(GaGtmUtils.this.mContext) != -1) {
                                            GaGtmUtils.this.mGaGtmSubscriber = new GaGtmSubscriber(GaGtmUtils.this.mContext);
                                        } else {
                                            GoogleAnalytics.getInstance(GaGtmUtils.this.mContext).setAppOptOut(true);
                                        }
                                    } else if (GaGtmLog.isEnabled()) {
                                        Log.d("GaGtmHelper", "running on non-Xperia");
                                    }
                                }
                                GaGtmUtils.this.downloadContainerLocked();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }, "init_thread").start();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void pushAppView(String str) {
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "pushAppView screenName=" + str);
        }
        pushToDataLayer(DataLayer.mapOf("event", "appView", "gagtm-screenName", str));
    }

    public void pushEvent(String str, String str2, String str3, long j) {
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "pushEvent category=" + str + " action=" + str2 + " label=" + str3 + " value=" + j);
        }
        pushToDataLayer(DataLayer.mapOf("event", "event", "gagtm-eventCategory", str, "gagtm-eventAction", str2, "gagtm-eventLabel", str3, "gagtm-eventValue", String.valueOf(j)));
    }

    public void pushException(String str) {
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "pushException exceptionDescription=" + str);
        }
        pushToDataLayer(DataLayer.mapOf("event", "exception", "gagtm-exceptionDescription", str));
    }

    public void pushToDataLayer(Map map) {
        if (this.mContainerLoaded) {
            if (GaGtmLog.isEnabled()) {
                Log.d("GaGtmHelper", "pushToDataLayer send directly to data layer");
            }
            synchronized (sLock) {
                this.mTagManager.getDataLayer().push(map);
            }
            return;
        }
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "Container is NOT loaded, add to queue");
        }
        synchronized (sPendingEventsLock) {
            try {
                if (this.mPendingEvents.size() < 50) {
                    this.mPendingEvents.add(map);
                } else if (GaGtmLog.isEnabled()) {
                    Log.w("GaGtmHelper", "Max pending events reached. Dropping event " + map);
                }
            } finally {
            }
        }
    }

    public void setContainerDefaults() {
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "setContainerDefaults");
        }
        ContainerHolder containerHolder = this.mContainerHolder;
        if (containerHolder == null) {
            if (GaGtmLog.isEnabled()) {
                Log.d("GaGtmHelper", "container holder is null exiting");
                return;
            }
            return;
        }
        Container container = containerHolder.getContainer();
        if (container == null) {
            if (GaGtmLog.isEnabled()) {
                Log.d("GaGtmHelper", "container is null exiting");
                return;
            }
            return;
        }
        if (container.isDefault() && GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "container is default");
        }
        int i = (int) container.getLong("gagtm-dispatchPeriod");
        if (i <= 0) {
            i = 1800;
        }
        GoogleAnalytics googleAnalytics = GoogleAnalytics.getInstance(this.mContext);
        if (GaGtmLog.isEnabled()) {
            Log.d("GaGtmHelper", "gaDispatchPeriod:" + i);
        }
        googleAnalytics.setLocalDispatchPeriod(i);
        GaGtmExceptionParser.setMaxReportedRows((int) container.getLong("gagtm-exceptionMaxReportedRows"));
        GaGtmExceptionParser.setMaxTraversedRows((int) container.getLong("gagtm-exceptionMaxTraversedRows"));
        GaGtmExceptionParser.setEnabledPackageNames(container.getString("gagtm-exceptionPackageNames"));
    }
}
