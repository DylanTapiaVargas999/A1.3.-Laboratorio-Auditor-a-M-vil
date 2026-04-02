package com.sonymobile.somcmediarouter.provider.dlna;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import androidx.mediarouter.media.MediaRouteDescriptor;
import androidx.mediarouter.media.MediaRouteProvider;
import androidx.mediarouter.media.MediaRouteProviderDescriptor;
import com.sonyericsson.music.common.FolderUtils;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import com.sonymobile.somcmediarouter.R$string;
import com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteController;
import com.sonymobile.somcmediarouter.provider.dlna.DlnaScanner;
import com.sonymobile.somcmediarouter.provider.utils.IdCreator;
import com.sonymobile.somcmediarouter.provider.utils.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public final class DlnaMediaRouteProvider extends MediaRouteProvider {
    private static final String TAG = "DlnaMediaRouteProvider";
    private static final IntentFilter audioFilter;
    private static final IntentFilter dlnaFilter;
    private static final IntentFilter imageFilter;
    private static final IntentFilter videoFilter;
    private SharedPreferences mApplicationPreferences;
    private DlnaScanner.ScanResultCallback mCallback;
    private SharedPreferences.OnSharedPreferenceChangeListener mChangeListener;
    private Context mContext;
    private DlnaMediaRouteController.ProviderCallback mControllCallback;
    private DlnaMediaRouteController mController;
    private DlnaScanner mDlnaScanner;
    private List mDmrDevices;
    private PreferenceHelper mHelper;
    private String mRouteId;

    static {
        IntentFilter intentFilter = new IntentFilter();
        dlnaFilter = intentFilter;
        intentFilter.addDataScheme("dlna");
        intentFilter.addDataScheme("http");
        intentFilter.addDataScheme("https");
        intentFilter.addDataScheme("rtsp");
        intentFilter.addDataScheme("file");
        intentFilter.addDataScheme(FirebaseConstants.EventParams.LANDINGPAGE_CONTENT);
        intentFilter.addAction("android.media.intent.action.PLAY");
        intentFilter.addAction("android.media.intent.action.SEEK");
        intentFilter.addAction("android.media.intent.action.GET_STATUS");
        intentFilter.addAction("android.media.intent.action.PAUSE");
        intentFilter.addAction("android.media.intent.action.RESUME");
        intentFilter.addAction("android.media.intent.action.STOP");
        intentFilter.addCategory("android.media.intent.category.REMOTE_PLAYBACK");
        IntentFilter intentFilter2 = new IntentFilter(intentFilter);
        imageFilter = intentFilter2;
        intentFilter2.addCategory("com.sonymobile.somcmediarouter.provider.dlna.intent.category.CATEGORY_DLNA_IMAGE");
        addDataTypeUnchecked(intentFilter2, "image/*");
        IntentFilter intentFilter3 = new IntentFilter(intentFilter);
        audioFilter = intentFilter3;
        intentFilter3.addCategory("com.sonymobile.somcmediarouter.provider.dlna.intent.category.CATEGORY_DLNA_AUDIO");
        addDataTypeUnchecked(intentFilter3, "audio/*");
        IntentFilter intentFilter4 = new IntentFilter(intentFilter);
        videoFilter = intentFilter4;
        intentFilter4.addCategory("com.sonymobile.somcmediarouter.provider.dlna.intent.category.CATEGORY_DLNA_VIDEO");
        addDataTypeUnchecked(intentFilter4, "video/*");
    }

    public DlnaMediaRouteProvider(Context context) {
        super(context);
        this.mDmrDevices = null;
        this.mChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteProvider.1
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                if (str.equals(DlnaMediaRouteProvider.this.mHelper.getKeyValue())) {
                    DlnaMediaRouteProvider dlnaMediaRouteProvider = DlnaMediaRouteProvider.this;
                    dlnaMediaRouteProvider.publishRoutes(dlnaMediaRouteProvider.createDlnaDescriptor(dlnaMediaRouteProvider.mDmrDevices));
                }
            }
        };
        this.mCallback = new DlnaScanner.ScanResultCallback() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteProvider.2
            @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaScanner.ScanResultCallback
            public void updateDlnaList(List list) {
                if (Log.LOG_ENABLE) {
                    Log.d(DlnaMediaRouteProvider.TAG, "callback updateDlnaList");
                }
                DlnaMediaRouteProvider.this.mDmrDevices = list;
                DlnaMediaRouteProvider dlnaMediaRouteProvider = DlnaMediaRouteProvider.this;
                dlnaMediaRouteProvider.publishRoutes(dlnaMediaRouteProvider.createDlnaDescriptor(list));
            }
        };
        this.mControllCallback = new DlnaMediaRouteController.ProviderCallback() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteProvider.3
            @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteController.ProviderCallback
            public void onClearRouteId() {
                DlnaMediaRouteProvider.this.mRouteId = null;
            }

            @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteController.ProviderCallback
            public void onUpdateDmrList() {
                DlnaMediaRouteProvider.this.mDlnaScanner.updateDmrList();
            }

            @Override // com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteController.ProviderCallback
            public void onVolumeChanged(String str, int i) {
                if (Log.LOG_ENABLE) {
                    String str2 = DlnaMediaRouteProvider.TAG;
                    Log.d(str2, "onVolumeChanged() ID : " + str + " volume : " + i);
                }
                DlnaMediaRouteProvider.this.updateRoutes(str, i);
            }
        };
        if (Log.LOG_ENABLE) {
            Log.d(TAG, TAG);
        }
        this.mContext = context;
        this.mDlnaScanner = new DlnaScanner(this.mContext);
        PreferenceHelper preferenceHelper = new PreferenceHelper(context);
        this.mHelper = preferenceHelper;
        SharedPreferences applicationPreference = preferenceHelper.getApplicationPreference();
        this.mApplicationPreferences = applicationPreference;
        applicationPreference.registerOnSharedPreferenceChangeListener(this.mChangeListener);
    }

    private static void addDataTypeUnchecked(IntentFilter intentFilter, String str) {
        try {
            intentFilter.addDataType(str);
        } catch (IntentFilter.MalformedMimeTypeException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList createDlnaDescriptor(List list) {
        boolean z = Log.LOG_ENABLE;
        if (z) {
            Log.d(TAG, "createDlnaDescriptor");
        }
        if (list == null) {
            if (z) {
                Log.d(TAG, "dmrDevices is null");
                return null;
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DlnaScanner.DlnaDevice dlnaDevice = (DlnaScanner.DlnaDevice) it.next();
            if (Log.LOG_ENABLE) {
                String str = TAG;
                Log.d(str, "CreateDlnaDescriptor = " + dlnaDevice.getName());
                Log.d(str, "CreateDlnaDescriptor.category = " + dlnaDevice.getSupportCategory() + " Capabilities = " + dlnaDevice.getCapabilities());
            }
            ArrayList arrayList2 = new ArrayList();
            if (dlnaDevice.getCapabilities() == -1) {
                arrayList2.add(imageFilter);
                arrayList2.add(audioFilter);
                arrayList2.add(videoFilter);
            } else {
                if ((dlnaDevice.getCapabilities() & 1) != 0) {
                    arrayList2.add(imageFilter);
                }
                if ((dlnaDevice.getCapabilities() & 2) != 0) {
                    arrayList2.add(audioFilter);
                }
                if ((dlnaDevice.getCapabilities() & 4) != 0) {
                    arrayList2.add(videoFilter);
                }
                if (arrayList2.isEmpty()) {
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("KEY_DLNA_UDN", dlnaDevice.getDlnaUdn());
            bundle.putString("KEY_DLNA_NAME", dlnaDevice.getName());
            bundle.putString("KEY_DLNA_ICON_URI", dlnaDevice.getDlnaIconUri());
            arrayList.add(new MediaRouteDescriptor.Builder(IdCreator.createRouteId(dlnaDevice.getDlnaUdn()), dlnaDevice.getName()).setIconUri(Uri.parse("android.resource://" + this.mContext.getPackageName() + FolderUtils.SLASH + this.mHelper.getIconResourceId())).setDescription(getDefaultSubtitle(dlnaDevice.getSupportCategory())).addControlFilters(arrayList2).setPlaybackStream(3).setPlaybackType(1).setVolumeHandling(dlnaDevice.isDlnaVolumeControlSupported() ? 1 : 0).setVolumeMax(100).setVolume(0).setExtras(bundle).build());
        }
        return arrayList;
    }

    private String getDefaultSubtitle(String str) {
        StringBuilder sb;
        int i;
        Resources resources = this.mContext.getResources();
        if (DlnaScanner.CategoryCode.CATEGORY_TV.equals(DlnaScanner.CategoryCode.fromName(str))) {
            sb = new StringBuilder();
            sb.append(resources.getString(R$string.media_route_controller_home_network_txt));
            sb.append(": ");
            i = R$string.media_route_controller_home_network_tv_txt;
        } else if (!DlnaScanner.CategoryCode.CATEGORY_SPEAKER.equals(DlnaScanner.CategoryCode.fromName(str))) {
            return GoogleAnalyticsConstants.EMPTY_LABEL;
        } else {
            sb = new StringBuilder();
            sb.append(resources.getString(R$string.media_route_controller_home_network_txt));
            sb.append(": ");
            i = R$string.media_route_controller_home_network_speaker_txt;
        }
        sb.append(resources.getString(i));
        return sb.toString();
    }

    private MediaRouteDescriptor getRoute(String str) {
        MediaRouteProviderDescriptor descriptor = getDescriptor();
        if (descriptor != null) {
            for (MediaRouteDescriptor mediaRouteDescriptor : descriptor.getRoutes()) {
                if (mediaRouteDescriptor.getId().equals(str)) {
                    return mediaRouteDescriptor;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRoutes(String str, int i) {
        if (str == null) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "updateRoutes() failure: invalid route ID.");
            }
        } else if (str.isEmpty()) {
            if (Log.LOG_ENABLE) {
                Log.d(TAG, "updateRoutes() failure: invalid route ID.");
            }
        } else {
            MediaRouteProviderDescriptor descriptor = getDescriptor();
            if (descriptor == null) {
                if (Log.LOG_ENABLE) {
                    Log.d(TAG, "updateRoutes() failure: invalid descriptor.");
                    return;
                }
                return;
            }
            List<MediaRouteDescriptor> routes = descriptor.getRoutes();
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (MediaRouteDescriptor mediaRouteDescriptor : routes) {
                if (mediaRouteDescriptor.getId().equals(str)) {
                    if (Log.LOG_ENABLE) {
                        String str2 = TAG;
                        Log.d(str2, "updateRoutes(): update [" + str + "] " + mediaRouteDescriptor.getVolume() + " -> " + i);
                    }
                    mediaRouteDescriptor = new MediaRouteDescriptor.Builder(mediaRouteDescriptor).setVolume(i).build();
                    z = true;
                }
                arrayList.add(mediaRouteDescriptor);
            }
            if (z) {
                publishRoutes(arrayList);
            }
        }
    }

    @Override // androidx.mediarouter.media.MediaRouteProvider
    public MediaRouteProvider.RouteController onCreateRouteController(String str) {
        boolean z = Log.LOG_ENABLE;
        if (z) {
            Log.d(TAG, "onCreateRouteController");
        }
        MediaRouteDescriptor route = getRoute(str);
        if (route == null) {
            return null;
        }
        Bundle extras = route.getExtras();
        if (!str.equals(this.mRouteId)) {
            this.mController = new DlnaMediaRouteController(getContext(), str, extras, this.mControllCallback);
            this.mRouteId = str;
            if (z) {
                String str2 = TAG;
                Log.d(str2, "create controller ID:" + str + " Extra:" + extras);
            }
        }
        return this.mController;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    @Override // androidx.mediarouter.media.MediaRouteProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDiscoveryRequestChanged(androidx.mediarouter.media.MediaRouteDiscoveryRequest r4) {
        /*
            r3 = this;
            boolean r0 = com.sonymobile.somcmediarouter.provider.utils.Log.LOG_ENABLE
            if (r0 == 0) goto L25
            java.lang.String r0 = com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteProvider.TAG
            java.lang.String r1 = "onDiscoveryRequestChanged"
            com.sonymobile.somcmediarouter.provider.utils.Log.d(r0, r1)
            if (r4 == 0) goto L25
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "MediaRouteRequest = "
            r1.append(r2)
            java.lang.String r2 = r4.toString()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.sonymobile.somcmediarouter.provider.utils.Log.d(r0, r1)
        L25:
            if (r4 != 0) goto L2d
            com.sonymobile.somcmediarouter.provider.dlna.DlnaScanner r4 = r3.mDlnaScanner
            r4.teardown()
            return
        L2d:
            androidx.mediarouter.media.MediaRouteSelector r4 = r4.getSelector()
            java.util.List r4 = r4.getControlCategories()
            java.util.Iterator r4 = r4.iterator()
        L39:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "com.sonymobile.somcmediarouter.provider.dlna.intent.category.CATEGORY_DLNA_AUDIO"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L5d
            java.lang.String r1 = "com.sonymobile.somcmediarouter.provider.dlna.intent.category.CATEGORY_DLNA_IMAGE"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L5d
            java.lang.String r1 = "com.sonymobile.somcmediarouter.provider.dlna.intent.category.CATEGORY_DLNA_VIDEO"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L39
        L5d:
            com.sonymobile.somcmediarouter.provider.dlna.DlnaScanner r4 = r3.mDlnaScanner
            com.sonymobile.somcmediarouter.provider.dlna.DlnaScanner$ScanResultCallback r0 = r3.mCallback
            r4.setup(r0)
            return
        L65:
            com.sonymobile.somcmediarouter.provider.dlna.DlnaScanner r4 = r3.mDlnaScanner
            r4.teardown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteProvider.onDiscoveryRequestChanged(androidx.mediarouter.media.MediaRouteDiscoveryRequest):void");
    }

    public void publishRoutes(final ArrayList arrayList) {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "publishRoutes");
        }
        if (arrayList == null) {
            return;
        }
        getHandler().post(new Runnable() { // from class: com.sonymobile.somcmediarouter.provider.dlna.DlnaMediaRouteProvider.4
            @Override // java.lang.Runnable
            public void run() {
                DlnaMediaRouteProvider.this.setDescriptor(new MediaRouteProviderDescriptor.Builder().addRoutes(arrayList).build());
            }
        });
    }

    public void terminateProvider() {
        if (Log.LOG_ENABLE) {
            Log.d(TAG, "terminateProvider");
        }
        SharedPreferences sharedPreferences = this.mApplicationPreferences;
        if (sharedPreferences != null) {
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(this.mChangeListener);
        }
    }
}
