package androidx.mediarouter.media;

import android.content.Context;
import android.content.Intent;
import android.media.MediaRoute2Info;
import android.media.MediaRoute2ProviderService;
import android.media.RouteDiscoveryPreference;
import android.media.RoutingSessionInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.collection.ArrayMap;
import androidx.mediarouter.media.MediaRouteProvider;
import androidx.mediarouter.media.MediaRouteProviderService;
import androidx.mediarouter.media.MediaRouter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MediaRoute2ProviderServiceAdapter extends MediaRoute2ProviderService {
    static final boolean DEBUG = false;
    private volatile MediaRouteProviderDescriptor mProviderDescriptor;
    final MediaRouteProviderService.MediaRouteProviderServiceImplApi30 mServiceImpl;
    private final Object mLock = new Object();
    final Map mSessionRecords = new ArrayMap();
    final SparseArray mSessionIdMap = new SparseArray();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class DynamicGroupRouteControllerProxy extends MediaRouteProvider.DynamicGroupRouteController {
        final MediaRouteProvider.RouteController mRouteController;
        private final String mRouteId;

        DynamicGroupRouteControllerProxy(String str, MediaRouteProvider.RouteController routeController) {
            this.mRouteId = str;
            this.mRouteController = routeController;
        }

        public String getRouteId() {
            return this.mRouteId;
        }

        @Override // androidx.mediarouter.media.MediaRouteProvider.DynamicGroupRouteController
        public void onAddMemberRoute(String str) {
        }

        @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
        public boolean onControlRequest(Intent intent, MediaRouter.ControlRequestCallback controlRequestCallback) {
            return this.mRouteController.onControlRequest(intent, controlRequestCallback);
        }

        @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
        public void onRelease() {
            this.mRouteController.onRelease();
        }

        @Override // androidx.mediarouter.media.MediaRouteProvider.DynamicGroupRouteController
        public void onRemoveMemberRoute(String str) {
        }

        @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
        public void onSelect() {
            this.mRouteController.onSelect();
        }

        @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
        public void onSetVolume(int i) {
            this.mRouteController.onSetVolume(i);
        }

        @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
        public void onUnselect(int i) {
            this.mRouteController.onUnselect(i);
        }

        @Override // androidx.mediarouter.media.MediaRouteProvider.DynamicGroupRouteController
        public void onUpdateMemberRoutes(List list) {
        }

        @Override // androidx.mediarouter.media.MediaRouteProvider.RouteController
        public void onUpdateVolume(int i) {
            this.mRouteController.onUpdateVolume(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class IncomingHandler extends Handler {
        private final MediaRoute2ProviderServiceAdapter mServiceAdapter;
        private final String mSessionId;

        IncomingHandler(MediaRoute2ProviderServiceAdapter mediaRoute2ProviderServiceAdapter, String str) {
            super(Looper.myLooper());
            this.mServiceAdapter = mediaRoute2ProviderServiceAdapter;
            this.mSessionId = str;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Messenger messenger = message.replyTo;
            int i = message.what;
            int i2 = message.arg1;
            Object obj = message.obj;
            Bundle data = message.getData();
            if (i == 7) {
                int i3 = data.getInt("volume", -1);
                String string = data.getString("routeId");
                if (i3 < 0 || string == null) {
                    return;
                }
                this.mServiceAdapter.setRouteVolume(string, i3);
            } else if (i != 8) {
                if (i == 9 && (obj instanceof Intent)) {
                    this.mServiceAdapter.onControlRequest(messenger, i2, this.mSessionId, (Intent) obj);
                }
            } else {
                int i4 = data.getInt("volume", 0);
                String string2 = data.getString("routeId");
                if (i4 == 0 || string2 == null) {
                    return;
                }
                this.mServiceAdapter.updateRouteVolume(string2, i4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class SessionRecord {
        private final WeakReference mClientRecord;
        private final MediaRouteProvider.DynamicGroupRouteController mController;
        private final int mFlags;
        private boolean mIsCreated;
        private boolean mIsReleased;
        private final long mRequestId;
        String mRouteId;
        private final Map mRouteIdToControllerMap;
        String mSessionId;
        private RoutingSessionInfo mSessionInfo;

        SessionRecord(MediaRoute2ProviderServiceAdapter mediaRoute2ProviderServiceAdapter, MediaRouteProvider.DynamicGroupRouteController dynamicGroupRouteController, long j, int i) {
            this(dynamicGroupRouteController, j, i, null);
        }

        SessionRecord(MediaRouteProvider.DynamicGroupRouteController dynamicGroupRouteController, long j, int i, MediaRouteProviderService.MediaRouteProviderServiceImplApi30.ClientRecord clientRecord) {
            this.mRouteIdToControllerMap = new ArrayMap();
            this.mIsCreated = false;
            this.mController = dynamicGroupRouteController;
            this.mRequestId = j;
            this.mFlags = i;
            this.mClientRecord = new WeakReference(clientRecord);
        }

        private MediaRouteProvider.RouteController getOrCreateRouteController(String str, String str2) {
            MediaRouteProvider.RouteController routeController = (MediaRouteProvider.RouteController) this.mRouteIdToControllerMap.get(str);
            if (routeController != null) {
                return routeController;
            }
            MediaRouteProvider.RouteController onCreateRouteController = str2 == null ? MediaRoute2ProviderServiceAdapter.this.getMediaRouteProvider().onCreateRouteController(str) : MediaRoute2ProviderServiceAdapter.this.getMediaRouteProvider().onCreateRouteController(str, str2);
            if (onCreateRouteController != null) {
                this.mRouteIdToControllerMap.put(str, onCreateRouteController);
            }
            return onCreateRouteController;
        }

        private void notifySessionCreated() {
            if (this.mIsCreated) {
                Log.w("MR2ProviderService", "notifySessionCreated: Routing session is already created.");
                return;
            }
            this.mIsCreated = true;
            MediaRoute2ProviderServiceAdapter.this.notifySessionCreated(this.mRequestId, this.mSessionInfo);
        }

        private boolean releaseRouteControllerByRouteId(String str) {
            MediaRouteProvider.RouteController routeController = (MediaRouteProvider.RouteController) this.mRouteIdToControllerMap.remove(str);
            if (routeController != null) {
                routeController.onUnselect(0);
                routeController.onRelease();
                return true;
            }
            return false;
        }

        MediaRouteProvider.RouteController findControllerByRouteId(String str) {
            MediaRouteProviderService.MediaRouteProviderServiceImplApi30.ClientRecord clientRecord = (MediaRouteProviderService.MediaRouteProviderServiceImplApi30.ClientRecord) this.mClientRecord.get();
            return clientRecord != null ? clientRecord.findControllerByRouteId(str) : (MediaRouteProvider.RouteController) this.mRouteIdToControllerMap.get(str);
        }

        public int getFlags() {
            return this.mFlags;
        }

        MediaRouteProvider.DynamicGroupRouteController getGroupController() {
            return this.mController;
        }

        public void release(boolean z) {
            MediaRouteProviderService.MediaRouteProviderServiceImplApi30.ClientRecord clientRecord;
            if (this.mIsReleased) {
                return;
            }
            if ((this.mFlags & 3) == 3) {
                updateMemberRouteControllers(null, this.mSessionInfo, null);
            }
            if (z) {
                this.mController.onUnselect(2);
                this.mController.onRelease();
                if ((this.mFlags & 1) == 0 && (clientRecord = (MediaRouteProviderService.MediaRouteProviderServiceImplApi30.ClientRecord) this.mClientRecord.get()) != null) {
                    MediaRouteProvider.RouteController routeController = this.mController;
                    if (routeController instanceof DynamicGroupRouteControllerProxy) {
                        routeController = ((DynamicGroupRouteControllerProxy) routeController).mRouteController;
                    }
                    clientRecord.releaseControllerByProvider(routeController, this.mRouteId);
                }
            }
            this.mIsReleased = true;
            MediaRoute2ProviderServiceAdapter.this.notifySessionReleased(this.mSessionId);
        }

        void setSessionInfo(RoutingSessionInfo routingSessionInfo) {
            CharSequence name;
            String str;
            RoutingSessionInfo.Builder controlHints;
            RoutingSessionInfo build;
            CharSequence name2;
            if (this.mSessionInfo != null) {
                Log.w("MR2ProviderService", "setSessionInfo: This shouldn't be called after sessionInfo is set");
                return;
            }
            Messenger messenger = new Messenger(new IncomingHandler(MediaRoute2ProviderServiceAdapter.this, this.mSessionId));
            RoutingSessionInfo.Builder m = MediaRoute2ProviderServiceAdapter$SessionRecord$$ExternalSyntheticApiModelOutline0.m(routingSessionInfo);
            Bundle bundle = new Bundle();
            bundle.putParcelable("androidx.mediarouter.media.KEY_MESSENGER", messenger);
            name = routingSessionInfo.getName();
            if (name != null) {
                name2 = routingSessionInfo.getName();
                str = name2.toString();
            } else {
                str = null;
            }
            bundle.putString("androidx.mediarouter.media.KEY_SESSION_NAME", str);
            controlHints = m.setControlHints(bundle);
            build = controlHints.build();
            this.mSessionInfo = build;
        }

        public void setStaticMemberRouteId(String str) {
            this.mRouteIdToControllerMap.put(str, this.mController);
        }

        public void updateMemberRouteControllers(String str, RoutingSessionInfo routingSessionInfo, RoutingSessionInfo routingSessionInfo2) {
            List<String> emptyList = routingSessionInfo == null ? Collections.emptyList() : routingSessionInfo.getSelectedRoutes();
            List<String> emptyList2 = routingSessionInfo2 == null ? Collections.emptyList() : routingSessionInfo2.getSelectedRoutes();
            for (String str2 : emptyList2) {
                if (findControllerByRouteId(str2) == null) {
                    getOrCreateRouteController(str2, str).onSelect();
                }
            }
            for (String str3 : emptyList) {
                if (!emptyList2.contains(str3)) {
                    releaseRouteControllerByRouteId(str3);
                }
            }
        }

        public void updateSessionInfo(MediaRouteDescriptor mediaRouteDescriptor, Collection collection) {
            RoutingSessionInfo build;
            RoutingSessionInfo build2;
            RoutingSessionInfo.Builder name;
            RoutingSessionInfo.Builder volume;
            RoutingSessionInfo.Builder volumeMax;
            Bundle controlHints;
            RoutingSessionInfo routingSessionInfo = this.mSessionInfo;
            if (routingSessionInfo == null) {
                Log.w("MR2ProviderService", "updateSessionInfo: mSessionInfo is null. This shouldn't happen.");
            } else if (mediaRouteDescriptor == null || mediaRouteDescriptor.isEnabled()) {
                RoutingSessionInfo.Builder m = MediaRoute2ProviderServiceAdapter$SessionRecord$$ExternalSyntheticApiModelOutline0.m(routingSessionInfo);
                if (mediaRouteDescriptor != null) {
                    this.mRouteId = mediaRouteDescriptor.getId();
                    name = m.setName(mediaRouteDescriptor.getName());
                    volume = name.setVolume(mediaRouteDescriptor.getVolume());
                    volumeMax = volume.setVolumeMax(mediaRouteDescriptor.getVolumeMax());
                    volumeMax.setVolumeHandling(mediaRouteDescriptor.getVolumeHandling());
                    m.clearSelectedRoutes();
                    if (mediaRouteDescriptor.getGroupMemberIds().isEmpty()) {
                        m.addSelectedRoute(this.mRouteId);
                    } else {
                        for (String str : mediaRouteDescriptor.getGroupMemberIds()) {
                            m.addSelectedRoute(str);
                        }
                    }
                    controlHints = routingSessionInfo.getControlHints();
                    if (controlHints == null) {
                        Log.w("MR2ProviderService", "updateSessionInfo: controlHints is null. This shouldn't happen.");
                        controlHints = new Bundle();
                    }
                    controlHints.putString("androidx.mediarouter.media.KEY_SESSION_NAME", mediaRouteDescriptor.getName());
                    controlHints.putBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE", mediaRouteDescriptor.asBundle());
                    m.setControlHints(controlHints);
                }
                build = m.build();
                this.mSessionInfo = build;
                if (collection != null && !collection.isEmpty()) {
                    m.clearSelectedRoutes();
                    m.clearSelectableRoutes();
                    m.clearDeselectableRoutes();
                    m.clearTransferableRoutes();
                    Iterator it = collection.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor dynamicRouteDescriptor = (MediaRouteProvider.DynamicGroupRouteController.DynamicRouteDescriptor) it.next();
                        String id = dynamicRouteDescriptor.getRouteDescriptor().getId();
                        int i = dynamicRouteDescriptor.mSelectionState;
                        if (i == 2 || i == 3) {
                            m.addSelectedRoute(id);
                            z = true;
                        }
                        if (dynamicRouteDescriptor.isGroupable()) {
                            m.addSelectableRoute(id);
                        }
                        if (dynamicRouteDescriptor.isUnselectable()) {
                            m.addDeselectableRoute(id);
                        }
                        if (dynamicRouteDescriptor.isTransferable()) {
                            m.addTransferableRoute(id);
                        }
                    }
                    if (z) {
                        build2 = m.build();
                        this.mSessionInfo = build2;
                    }
                }
                if (MediaRoute2ProviderServiceAdapter.DEBUG) {
                    Log.d("MR2ProviderService", "updateSessionInfo: groupRoute=" + mediaRouteDescriptor + ", sessionInfo=" + this.mSessionInfo);
                }
                if ((this.mFlags & 5) == 5 && mediaRouteDescriptor != null) {
                    updateMemberRouteControllers(mediaRouteDescriptor.getId(), routingSessionInfo, this.mSessionInfo);
                }
                if (this.mIsCreated) {
                    MediaRoute2ProviderServiceAdapter.this.notifySessionUpdated(this.mSessionInfo);
                } else {
                    notifySessionCreated();
                }
            } else {
                MediaRoute2ProviderServiceAdapter.this.onReleaseSession(0L, this.mSessionId);
            }
        }
    }

    static {
        Log.isLoggable("MR2ProviderService", 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaRoute2ProviderServiceAdapter(MediaRouteProviderService.MediaRouteProviderServiceImplApi30 mediaRouteProviderServiceImplApi30) {
        this.mServiceImpl = mediaRouteProviderServiceImplApi30;
    }

    private String assignSessionId(SessionRecord sessionRecord) {
        String uuid;
        synchronized (this.mLock) {
            do {
                uuid = UUID.randomUUID().toString();
            } while (this.mSessionRecords.containsKey(uuid));
            sessionRecord.mSessionId = uuid;
            this.mSessionRecords.put(uuid, sessionRecord);
        }
        return uuid;
    }

    private MediaRouteProvider.RouteController findControllerByRouteId(String str) {
        ArrayList<SessionRecord> arrayList;
        synchronized (this.mLock) {
            arrayList = new ArrayList(this.mSessionRecords.values());
        }
        for (SessionRecord sessionRecord : arrayList) {
            MediaRouteProvider.RouteController findControllerByRouteId = sessionRecord.findControllerByRouteId(str);
            if (findControllerByRouteId != null) {
                return findControllerByRouteId;
            }
        }
        return null;
    }

    private MediaRouteProvider.DynamicGroupRouteController findControllerBySessionId(String str) {
        MediaRouteProvider.DynamicGroupRouteController groupController;
        synchronized (this.mLock) {
            SessionRecord sessionRecord = (SessionRecord) this.mSessionRecords.get(str);
            groupController = sessionRecord == null ? null : sessionRecord.getGroupController();
        }
        return groupController;
    }

    private SessionRecord findSessionRecordByController(MediaRouteProvider.DynamicGroupRouteController dynamicGroupRouteController) {
        synchronized (this.mLock) {
            try {
                for (Map.Entry entry : this.mSessionRecords.entrySet()) {
                    SessionRecord sessionRecord = (SessionRecord) entry.getValue();
                    if (sessionRecord.getGroupController() == dynamicGroupRouteController) {
                        return sessionRecord;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private MediaRouteDescriptor getRouteDescriptor(String str, String str2) {
        String str3;
        if (getMediaRouteProvider() == null || this.mProviderDescriptor == null) {
            str3 = str2 + ": no provider info";
        } else {
            for (MediaRouteDescriptor mediaRouteDescriptor : this.mProviderDescriptor.getRoutes()) {
                if (TextUtils.equals(mediaRouteDescriptor.getId(), str)) {
                    return mediaRouteDescriptor;
                }
            }
            str3 = str2 + ": Couldn't find a route : " + str;
        }
        Log.w("MR2ProviderService", str3);
        return null;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    MediaRouteProvider getMediaRouteProvider() {
        MediaRouteProviderService service = this.mServiceImpl.getService();
        if (service == null) {
            return null;
        }
        return service.getMediaRouteProvider();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [androidx.mediarouter.media.MediaRouteProvider$DynamicGroupRouteController] */
    public void notifyRouteControllerAdded(MediaRouteProviderService.MediaRouteProviderServiceImplApi30.ClientRecord clientRecord, MediaRouteProvider.RouteController routeController, int i, String str, String str2) {
        int i2;
        DynamicGroupRouteControllerProxy dynamicGroupRouteControllerProxy;
        RoutingSessionInfo.Builder name;
        RoutingSessionInfo.Builder volumeHandling;
        RoutingSessionInfo.Builder volume;
        RoutingSessionInfo.Builder volumeMax;
        RoutingSessionInfo build;
        MediaRouteDescriptor routeDescriptor = getRouteDescriptor(str2, "notifyRouteControllerAdded");
        if (routeDescriptor == null) {
            return;
        }
        if (routeController instanceof MediaRouteProvider.DynamicGroupRouteController) {
            dynamicGroupRouteControllerProxy = (MediaRouteProvider.DynamicGroupRouteController) routeController;
            i2 = 6;
        } else {
            i2 = !routeDescriptor.getGroupMemberIds().isEmpty() ? 2 : 0;
            dynamicGroupRouteControllerProxy = new DynamicGroupRouteControllerProxy(str2, routeController);
        }
        SessionRecord sessionRecord = new SessionRecord(dynamicGroupRouteControllerProxy, 0L, i2, clientRecord);
        sessionRecord.mRouteId = str2;
        String assignSessionId = assignSessionId(sessionRecord);
        this.mSessionIdMap.put(i, assignSessionId);
        name = MediaRoute2ProviderServiceAdapter$$ExternalSyntheticApiModelOutline0.m(assignSessionId, str).setName(routeDescriptor.getName());
        volumeHandling = name.setVolumeHandling(routeDescriptor.getVolumeHandling());
        volume = volumeHandling.setVolume(routeDescriptor.getVolume());
        volumeMax = volume.setVolumeMax(routeDescriptor.getVolumeMax());
        if (routeDescriptor.getGroupMemberIds().isEmpty()) {
            volumeMax.addSelectedRoute(str2);
        } else {
            for (String str3 : routeDescriptor.getGroupMemberIds()) {
                volumeMax.addSelectedRoute(str3);
            }
        }
        build = volumeMax.build();
        sessionRecord.setSessionInfo(build);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyRouteControllerRemoved(int i) {
        SessionRecord sessionRecord;
        String str = (String) this.mSessionIdMap.get(i);
        if (str == null) {
            return;
        }
        this.mSessionIdMap.remove(i);
        synchronized (this.mLock) {
            sessionRecord = (SessionRecord) this.mSessionRecords.remove(str);
        }
        if (sessionRecord != null) {
            sessionRecord.release(false);
        }
    }

    void onControlRequest(final Messenger messenger, final int i, final String str, final Intent intent) {
        RoutingSessionInfo sessionInfo;
        sessionInfo = getSessionInfo(str);
        if (sessionInfo == null) {
            Log.w("MR2ProviderService", "onCustomCommand: Couldn't find a session");
            return;
        }
        MediaRouteProvider.DynamicGroupRouteController findControllerBySessionId = findControllerBySessionId(str);
        if (findControllerBySessionId != null) {
            findControllerBySessionId.onControlRequest(intent, new MediaRouter.ControlRequestCallback() { // from class: androidx.mediarouter.media.MediaRoute2ProviderServiceAdapter.1
                @Override // androidx.mediarouter.media.MediaRouter.ControlRequestCallback
                public void onError(String str2, Bundle bundle) {
                    Messenger messenger2;
                    int i2;
                    int i3;
                    Bundle bundle2;
                    if (MediaRoute2ProviderServiceAdapter.DEBUG) {
                        Log.d("MR2ProviderService", "Route control request failed, sessionId=" + str + ", intent=" + intent + ", error=" + str2 + ", data=" + bundle);
                    }
                    if (str2 != null) {
                        bundle2 = new Bundle();
                        bundle2.putString("error", str2);
                        messenger2 = messenger;
                        i2 = i;
                        i3 = 0;
                    } else {
                        messenger2 = messenger;
                        i2 = i;
                        i3 = 0;
                        bundle2 = null;
                    }
                    sendReply(messenger2, 4, i2, i3, bundle, bundle2);
                }

                @Override // androidx.mediarouter.media.MediaRouter.ControlRequestCallback
                public void onResult(Bundle bundle) {
                    if (MediaRoute2ProviderServiceAdapter.DEBUG) {
                        Log.d("MR2ProviderService", "Route control request succeeded, sessionId=" + str + ", intent=" + intent + ", data=" + bundle);
                    }
                    sendReply(messenger, 3, i, 0, bundle, null);
                }

                void sendReply(Messenger messenger2, int i2, int i3, int i4, Object obj, Bundle bundle) {
                    Message obtain = Message.obtain();
                    obtain.what = i2;
                    obtain.arg1 = i3;
                    obtain.arg2 = i4;
                    obtain.obj = obj;
                    obtain.setData(bundle);
                    try {
                        messenger2.send(obtain);
                    } catch (DeadObjectException unused) {
                    } catch (RemoteException e) {
                        Log.e("MR2ProviderService", "Could not send message to the client.", e);
                    }
                }
            });
            return;
        }
        Log.w("MR2ProviderService", "onControlRequest: Couldn't find a controller");
        notifyRequestFailed(i, 3);
    }

    public void onCreateSession(long j, String str, String str2, Bundle bundle) {
        int i;
        MediaRouteProvider.DynamicGroupRouteController dynamicGroupRouteControllerProxy;
        RoutingSessionInfo.Builder name;
        RoutingSessionInfo.Builder volumeHandling;
        RoutingSessionInfo.Builder volume;
        RoutingSessionInfo.Builder volumeMax;
        RoutingSessionInfo build;
        MediaRouteProvider mediaRouteProvider = getMediaRouteProvider();
        MediaRouteDescriptor routeDescriptor = getRouteDescriptor(str2, "onCreateSession");
        if (routeDescriptor == null) {
            notifyRequestFailed(j, 3);
            return;
        }
        if (this.mProviderDescriptor.supportsDynamicGroupRoute()) {
            dynamicGroupRouteControllerProxy = mediaRouteProvider.onCreateDynamicGroupRouteController(str2);
            if (dynamicGroupRouteControllerProxy == null) {
                Log.w("MR2ProviderService", "onCreateSession: Couldn't create a dynamic controller");
                notifyRequestFailed(j, 1);
                return;
            }
            i = 7;
        } else {
            MediaRouteProvider.RouteController onCreateRouteController = mediaRouteProvider.onCreateRouteController(str2);
            if (onCreateRouteController == null) {
                Log.w("MR2ProviderService", "onCreateSession: Couldn't create a controller");
                notifyRequestFailed(j, 1);
                return;
            }
            i = routeDescriptor.getGroupMemberIds().isEmpty() ? 1 : 3;
            dynamicGroupRouteControllerProxy = new DynamicGroupRouteControllerProxy(str2, onCreateRouteController);
        }
        dynamicGroupRouteControllerProxy.onSelect();
        SessionRecord sessionRecord = new SessionRecord(this, dynamicGroupRouteControllerProxy, j, i);
        name = MediaRoute2ProviderServiceAdapter$$ExternalSyntheticApiModelOutline0.m(assignSessionId(sessionRecord), str).setName(routeDescriptor.getName());
        volumeHandling = name.setVolumeHandling(routeDescriptor.getVolumeHandling());
        volume = volumeHandling.setVolume(routeDescriptor.getVolume());
        volumeMax = volume.setVolumeMax(routeDescriptor.getVolumeMax());
        if (routeDescriptor.getGroupMemberIds().isEmpty()) {
            volumeMax.addSelectedRoute(str2);
        } else {
            for (String str3 : routeDescriptor.getGroupMemberIds()) {
                volumeMax.addSelectedRoute(str3);
            }
        }
        build = volumeMax.build();
        sessionRecord.setSessionInfo(build);
        if ((i & 4) == 0) {
            if ((i & 2) != 0) {
                sessionRecord.updateMemberRouteControllers(str2, null, build);
            } else {
                sessionRecord.setStaticMemberRouteId(str2);
            }
        }
        this.mServiceImpl.setDynamicRoutesChangedListener(dynamicGroupRouteControllerProxy);
    }

    public void onDeselectRoute(long j, String str, String str2) {
        RoutingSessionInfo sessionInfo;
        sessionInfo = getSessionInfo(str);
        if (sessionInfo == null) {
            Log.w("MR2ProviderService", "onDeselectRoute: Couldn't find a session");
            notifyRequestFailed(j, 4);
        } else if (getRouteDescriptor(str2, "onDeselectRoute") == null) {
            notifyRequestFailed(j, 3);
        } else {
            MediaRouteProvider.DynamicGroupRouteController findControllerBySessionId = findControllerBySessionId(str);
            if (findControllerBySessionId != null) {
                findControllerBySessionId.onRemoveMemberRoute(str2);
                return;
            }
            Log.w("MR2ProviderService", "onDeselectRoute: Couldn't find a controller");
            notifyRequestFailed(j, 3);
        }
    }

    public void onDiscoveryPreferenceChanged(RouteDiscoveryPreference routeDiscoveryPreference) {
        this.mServiceImpl.setBaseDiscoveryRequest(MediaRouter2Utils.toMediaRouteDiscoveryRequest(routeDiscoveryPreference));
    }

    public void onReleaseSession(long j, String str) {
        RoutingSessionInfo sessionInfo;
        SessionRecord sessionRecord;
        sessionInfo = getSessionInfo(str);
        if (sessionInfo == null) {
            return;
        }
        synchronized (this.mLock) {
            sessionRecord = (SessionRecord) this.mSessionRecords.remove(str);
        }
        if (sessionRecord != null) {
            sessionRecord.release(true);
            return;
        }
        Log.w("MR2ProviderService", "onReleaseSession: Couldn't find a session");
        notifyRequestFailed(j, 4);
    }

    public void onSelectRoute(long j, String str, String str2) {
        RoutingSessionInfo sessionInfo;
        sessionInfo = getSessionInfo(str);
        if (sessionInfo == null) {
            Log.w("MR2ProviderService", "onSelectRoute: Couldn't find a session");
            notifyRequestFailed(j, 4);
        } else if (getRouteDescriptor(str2, "onSelectRoute") == null) {
            notifyRequestFailed(j, 3);
        } else {
            MediaRouteProvider.DynamicGroupRouteController findControllerBySessionId = findControllerBySessionId(str);
            if (findControllerBySessionId != null) {
                findControllerBySessionId.onAddMemberRoute(str2);
                return;
            }
            Log.w("MR2ProviderService", "onSelectRoute: Couldn't find a controller");
            notifyRequestFailed(j, 3);
        }
    }

    public void onSetRouteVolume(long j, String str, int i) {
        MediaRouteProvider.RouteController findControllerByRouteId = findControllerByRouteId(str);
        if (findControllerByRouteId != null) {
            findControllerByRouteId.onSetVolume(i);
            return;
        }
        Log.w("MR2ProviderService", "onSetRouteVolume: Couldn't find a controller for routeId=" + str);
        notifyRequestFailed(j, 3);
    }

    public void onSetSessionVolume(long j, String str, int i) {
        RoutingSessionInfo sessionInfo;
        int i2;
        sessionInfo = getSessionInfo(str);
        if (sessionInfo == null) {
            Log.w("MR2ProviderService", "onSetSessionVolume: Couldn't find a session");
            i2 = 4;
        } else {
            MediaRouteProvider.DynamicGroupRouteController findControllerBySessionId = findControllerBySessionId(str);
            if (findControllerBySessionId != null) {
                findControllerBySessionId.onSetVolume(i);
                return;
            } else {
                Log.w("MR2ProviderService", "onSetSessionVolume: Couldn't find a controller");
                i2 = 3;
            }
        }
        notifyRequestFailed(j, i2);
    }

    public void onTransferToRoute(long j, String str, String str2) {
        RoutingSessionInfo sessionInfo;
        sessionInfo = getSessionInfo(str);
        if (sessionInfo == null) {
            Log.w("MR2ProviderService", "onTransferToRoute: Couldn't find a session");
            notifyRequestFailed(j, 4);
        } else if (getRouteDescriptor(str2, "onTransferToRoute") == null) {
            notifyRequestFailed(j, 3);
        } else {
            MediaRouteProvider.DynamicGroupRouteController findControllerBySessionId = findControllerBySessionId(str);
            if (findControllerBySessionId != null) {
                findControllerBySessionId.onUpdateMemberRoutes(Collections.singletonList(str2));
                return;
            }
            Log.w("MR2ProviderService", "onTransferToRoute: Couldn't find a controller");
            notifyRequestFailed(j, 3);
        }
    }

    public void setDynamicRouteDescriptor(MediaRouteProvider.DynamicGroupRouteController dynamicGroupRouteController, MediaRouteDescriptor mediaRouteDescriptor, Collection collection) {
        SessionRecord findSessionRecordByController = findSessionRecordByController(dynamicGroupRouteController);
        if (findSessionRecordByController == null) {
            Log.w("MR2ProviderService", "setDynamicRouteDescriptor: Ignoring unknown controller");
        } else {
            findSessionRecordByController.updateSessionInfo(mediaRouteDescriptor, collection);
        }
    }

    public void setProviderDescriptor(MediaRouteProviderDescriptor mediaRouteProviderDescriptor) {
        this.mProviderDescriptor = mediaRouteProviderDescriptor;
        List<MediaRouteDescriptor> emptyList = mediaRouteProviderDescriptor == null ? Collections.emptyList() : mediaRouteProviderDescriptor.getRoutes();
        ArrayMap arrayMap = new ArrayMap();
        for (MediaRouteDescriptor mediaRouteDescriptor : emptyList) {
            if (mediaRouteDescriptor != null) {
                arrayMap.put(mediaRouteDescriptor.getId(), mediaRouteDescriptor);
            }
        }
        updateStaticSessions(arrayMap);
        ArrayList arrayList = new ArrayList();
        for (MediaRouteDescriptor mediaRouteDescriptor2 : arrayMap.values()) {
            MediaRoute2Info fwkMediaRoute2Info = MediaRouter2Utils.toFwkMediaRoute2Info(mediaRouteDescriptor2);
            if (fwkMediaRoute2Info != null) {
                arrayList.add(fwkMediaRoute2Info);
            }
        }
        notifyRoutes(arrayList);
    }

    void setRouteVolume(String str, int i) {
        MediaRouteProvider.RouteController findControllerByRouteId = findControllerByRouteId(str);
        if (findControllerByRouteId != null) {
            findControllerByRouteId.onSetVolume(i);
            return;
        }
        Log.w("MR2ProviderService", "setRouteVolume: Couldn't find a controller for routeId=" + str);
    }

    void updateRouteVolume(String str, int i) {
        MediaRouteProvider.RouteController findControllerByRouteId = findControllerByRouteId(str);
        if (findControllerByRouteId != null) {
            findControllerByRouteId.onUpdateVolume(i);
            return;
        }
        Log.w("MR2ProviderService", "updateRouteVolume: Couldn't find a controller for routeId=" + str);
    }

    void updateStaticSessions(Map map) {
        ArrayList<SessionRecord> arrayList = new ArrayList();
        synchronized (this.mLock) {
            try {
                for (SessionRecord sessionRecord : this.mSessionRecords.values()) {
                    if ((sessionRecord.getFlags() & 4) == 0) {
                        arrayList.add(sessionRecord);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (SessionRecord sessionRecord2 : arrayList) {
            DynamicGroupRouteControllerProxy dynamicGroupRouteControllerProxy = (DynamicGroupRouteControllerProxy) sessionRecord2.getGroupController();
            if (map.containsKey(dynamicGroupRouteControllerProxy.getRouteId())) {
                sessionRecord2.updateSessionInfo((MediaRouteDescriptor) map.get(dynamicGroupRouteControllerProxy.getRouteId()), null);
            }
        }
    }
}
