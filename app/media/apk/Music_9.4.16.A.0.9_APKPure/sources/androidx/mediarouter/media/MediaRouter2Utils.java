package androidx.mediarouter.media;

import android.content.IntentFilter;
import android.media.MediaRoute2Info;
import android.media.RouteDiscoveryPreference;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.mediarouter.media.MediaRouteDescriptor;
import androidx.mediarouter.media.MediaRouteSelector;
import com.sonyericsson.music.proxyservice.worker.Task;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
abstract class MediaRouter2Utils {

    /* loaded from: classes.dex */
    private static final class Api34Impl {
        public static void copyDescriptorVisibilityToBuilder(MediaRoute2Info.Builder builder, MediaRouteDescriptor mediaRouteDescriptor) {
            if (mediaRouteDescriptor.isVisibilityPublic()) {
                builder.setVisibilityPublic();
            } else {
                builder.setVisibilityRestricted(mediaRouteDescriptor.getAllowedPackages());
            }
        }

        public static Set<String> getDeduplicationIds(MediaRoute2Info mediaRoute2Info) {
            return mediaRoute2Info.getDeduplicationIds();
        }

        public static int getType(MediaRoute2Info mediaRoute2Info) {
            return mediaRoute2Info.getType();
        }

        public static void setDeduplicationIds(MediaRoute2Info.Builder builder, Set<String> set) {
            builder.setDeduplicationIds(set);
        }

        public static void setDeviceType(MediaRoute2Info.Builder builder, int i) {
            builder.setType(i);
        }
    }

    private static int androidXDeviceTypeToFwkDeviceType(int i) {
        if (i != 1000) {
            switch (i) {
                case 1:
                    return 1001;
                case 2:
                    return 1002;
                case 3:
                    return 8;
                case 4:
                    return 1003;
                case 5:
                    return 1004;
                case 6:
                    return 1005;
                case 7:
                    return 1006;
                case 8:
                    return 1007;
                case 9:
                    return 1008;
                case 10:
                    return 1009;
                case 11:
                    return 1010;
                case 12:
                    return 2;
                case 13:
                    return 3;
                case 14:
                    return 4;
                default:
                    switch (i) {
                        case 16:
                            return 9;
                        case 17:
                            return 11;
                        case 18:
                            return 12;
                        case 19:
                            return 13;
                        case 20:
                            return 22;
                        case 21:
                            return 23;
                        case 22:
                            return 26;
                        case Task.PLAYQUEUE_UPDATED /* 23 */:
                            return 10;
                        case Task.RELEASE_PLAYER /* 24 */:
                            return 29;
                        default:
                            return 0;
                    }
            }
        }
        return 2000;
    }

    private static int fwkDeviceTypeToAndroidXDeviceType(int i) {
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 22) {
                        if (i != 23) {
                            if (i != 26) {
                                if (i != 29) {
                                    if (i != 2000) {
                                        switch (i) {
                                            case 8:
                                                return 3;
                                            case 9:
                                                return 16;
                                            case 10:
                                                return 23;
                                            case 11:
                                                return 17;
                                            case 12:
                                                return 18;
                                            case 13:
                                                return 19;
                                            default:
                                                switch (i) {
                                                    case 1001:
                                                        return 1;
                                                    case 1002:
                                                        return 2;
                                                    case 1003:
                                                        return 4;
                                                    case 1004:
                                                        return 5;
                                                    case 1005:
                                                        return 6;
                                                    case 1006:
                                                        return 7;
                                                    case 1007:
                                                        return 8;
                                                    case 1008:
                                                        return 9;
                                                    case 1009:
                                                        return 10;
                                                    case 1010:
                                                        return 11;
                                                    default:
                                                        return 0;
                                                }
                                        }
                                    }
                                    return 1000;
                                }
                                return 24;
                            }
                            return 22;
                        }
                        return 21;
                    }
                    return 20;
                }
                return 14;
            }
            return 13;
        }
        return 12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List getRouteIds(List list) {
        String id;
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MediaRoute2Info m = MediaRoute2Provider$$ExternalSyntheticApiModelOutline10.m(obj);
            if (m != null) {
                id = m.getId();
                arrayList.add(id);
            }
        }
        return arrayList;
    }

    static String toControlCategory(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 94496206:
                if (str.equals("android.media.route.feature.REMOTE_PLAYBACK")) {
                    c = 0;
                    break;
                }
                break;
            case 1328964233:
                if (str.equals("android.media.route.feature.LIVE_AUDIO")) {
                    c = 1;
                    break;
                }
                break;
            case 1348000558:
                if (str.equals("android.media.route.feature.LIVE_VIDEO")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "android.media.intent.category.REMOTE_PLAYBACK";
            case 1:
                return "android.media.intent.category.LIVE_AUDIO";
            case 2:
                return "android.media.intent.category.LIVE_VIDEO";
            default:
                return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static RouteDiscoveryPreference toDiscoveryPreference(MediaRouteDiscoveryRequest mediaRouteDiscoveryRequest) {
        RouteDiscoveryPreference.Builder m;
        RouteDiscoveryPreference build;
        if (mediaRouteDiscoveryRequest == null || !mediaRouteDiscoveryRequest.isValid()) {
            MediaRouter2Utils$$ExternalSyntheticApiModelOutline1.m();
            m = MediaRouter2Utils$$ExternalSyntheticApiModelOutline0.m(new ArrayList(), false);
        } else {
            boolean isActiveScan = mediaRouteDiscoveryRequest.isActiveScan();
            ArrayList arrayList = new ArrayList();
            for (String str : mediaRouteDiscoveryRequest.getSelector().getControlCategories()) {
                arrayList.add(toRouteFeature(str));
            }
            m = MediaRouter2Utils$$ExternalSyntheticApiModelOutline0.m(arrayList, isActiveScan);
        }
        build = m.build();
        return build;
    }

    static Collection toFeatures(List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IntentFilter intentFilter = (IntentFilter) it.next();
            int countCategories = intentFilter.countCategories();
            for (int i = 0; i < countCategories; i++) {
                hashSet.add(toRouteFeature(intentFilter.getCategory(i)));
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0088, code lost:
        if (r1 != 2) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.media.MediaRoute2Info toFwkMediaRoute2Info(androidx.mediarouter.media.MediaRouteDescriptor r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = r4.getId()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Lf2
            java.lang.String r1 = r4.getName()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L1a
            goto Lf2
        L1a:
            androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline3.m()
            java.lang.String r0 = r4.getId()
            java.lang.String r1 = r4.getName()
            android.media.MediaRoute2Info$Builder r0 = androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline2.m(r0, r1)
            java.lang.String r1 = r4.getDescription()
            android.media.MediaRoute2Info$Builder r0 = androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline14.m(r0, r1)
            int r1 = r4.getConnectionState()
            android.media.MediaRoute2Info$Builder r0 = androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline18.m(r0, r1)
            int r1 = r4.getVolumeHandling()
            android.media.MediaRoute2Info$Builder r0 = androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline19.m(r0, r1)
            int r1 = r4.getVolume()
            android.media.MediaRoute2Info$Builder r0 = androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline20.m(r0, r1)
            int r1 = r4.getVolumeMax()
            android.media.MediaRoute2Info$Builder r0 = androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline21.m(r0, r1)
            java.util.List r1 = r4.getControlFilters()
            java.util.Collection r1 = toFeatures(r1)
            android.media.MediaRoute2Info$Builder r0 = androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline22.m(r0, r1)
            android.net.Uri r1 = r4.getIconUri()
            android.media.MediaRoute2Info$Builder r0 = androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline23.m(r0, r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 34
            if (r1 < r2) goto L80
            java.util.Set r1 = r4.getDeduplicationIds()
            androidx.mediarouter.media.MediaRouter2Utils.Api34Impl.setDeduplicationIds(r0, r1)
            androidx.mediarouter.media.MediaRouter2Utils.Api34Impl.copyDescriptorVisibilityToBuilder(r0, r4)
            int r1 = r4.getDeviceType()
            int r1 = androidXDeviceTypeToFwkDeviceType(r1)
            androidx.mediarouter.media.MediaRouter2Utils.Api34Impl.setDeviceType(r0, r1)
        L80:
            int r1 = r4.getDeviceType()
            r2 = 1
            if (r1 == r2) goto L8b
            r2 = 2
            if (r1 == r2) goto L90
            goto L95
        L8b:
            java.lang.String r1 = "android.media.route.feature.REMOTE_VIDEO_PLAYBACK"
            androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline16.m(r0, r1)
        L90:
            java.lang.String r1 = "android.media.route.feature.REMOTE_AUDIO_PLAYBACK"
            androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline16.m(r0, r1)
        L95:
            java.util.List r1 = r4.getGroupMemberIds()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto La4
            java.lang.String r1 = "android.media.route.feature.REMOTE_GROUP_PLAYBACK"
            androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline16.m(r0, r1)
        La4:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "androidx.mediarouter.media.KEY_EXTRAS"
            android.os.Bundle r3 = r4.getExtras()
            r1.putBundle(r2, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            java.util.List r3 = r4.getControlFilters()
            r2.<init>(r3)
            java.lang.String r3 = "androidx.mediarouter.media.KEY_CONTROL_FILTERS"
            r1.putParcelableArrayList(r3, r2)
            java.lang.String r2 = "androidx.mediarouter.media.KEY_DEVICE_TYPE"
            int r3 = r4.getDeviceType()
            r1.putInt(r2, r3)
            java.lang.String r2 = "androidx.mediarouter.media.KEY_PLAYBACK_TYPE"
            int r3 = r4.getPlaybackType()
            r1.putInt(r2, r3)
            java.lang.String r2 = "androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"
            java.lang.String r3 = r4.getId()
            r1.putString(r2, r3)
            androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline15.m(r0, r1)
            java.util.List r4 = r4.getControlFilters()
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto Led
            java.lang.String r4 = "android.media.route.feature.EMPTY"
            androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline16.m(r0, r4)
        Led:
            android.media.MediaRoute2Info r4 = androidx.mediarouter.media.MediaRouter2Utils$$ExternalSyntheticApiModelOutline17.m(r0)
            return r4
        Lf2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.mediarouter.media.MediaRouter2Utils.toFwkMediaRoute2Info(androidx.mediarouter.media.MediaRouteDescriptor):android.media.MediaRoute2Info");
    }

    public static MediaRouteDescriptor toMediaRouteDescriptor(MediaRoute2Info mediaRoute2Info) {
        String id;
        CharSequence name;
        int connectionState;
        int volumeHandling;
        int volumeMax;
        int volume;
        Bundle extras;
        int i;
        CharSequence description;
        Uri iconUri;
        Bundle extras2;
        if (mediaRoute2Info == null) {
            return null;
        }
        id = mediaRoute2Info.getId();
        name = mediaRoute2Info.getName();
        MediaRouteDescriptor.Builder builder = new MediaRouteDescriptor.Builder(id, name.toString());
        connectionState = mediaRoute2Info.getConnectionState();
        MediaRouteDescriptor.Builder connectionState2 = builder.setConnectionState(connectionState);
        volumeHandling = mediaRoute2Info.getVolumeHandling();
        MediaRouteDescriptor.Builder volumeHandling2 = connectionState2.setVolumeHandling(volumeHandling);
        volumeMax = mediaRoute2Info.getVolumeMax();
        MediaRouteDescriptor.Builder volumeMax2 = volumeHandling2.setVolumeMax(volumeMax);
        volume = mediaRoute2Info.getVolume();
        MediaRouteDescriptor.Builder volume2 = volumeMax2.setVolume(volume);
        extras = mediaRoute2Info.getExtras();
        MediaRouteDescriptor.Builder canDisconnect = volume2.setExtras(extras).setEnabled(true).setCanDisconnect(false);
        if (Build.VERSION.SDK_INT >= 34) {
            canDisconnect.setDeduplicationIds(Api34Impl.getDeduplicationIds(mediaRoute2Info));
            i = fwkDeviceTypeToAndroidXDeviceType(Api34Impl.getType(mediaRoute2Info));
        } else {
            i = 0;
        }
        description = mediaRoute2Info.getDescription();
        if (description != null) {
            canDisconnect.setDescription(description.toString());
        }
        iconUri = mediaRoute2Info.getIconUri();
        if (iconUri != null) {
            canDisconnect.setIconUri(iconUri);
        }
        extras2 = mediaRoute2Info.getExtras();
        if (extras2 != null && extras2.containsKey("androidx.mediarouter.media.KEY_EXTRAS") && extras2.containsKey("androidx.mediarouter.media.KEY_DEVICE_TYPE") && extras2.containsKey("androidx.mediarouter.media.KEY_CONTROL_FILTERS")) {
            canDisconnect.setExtras(extras2.getBundle("androidx.mediarouter.media.KEY_EXTRAS"));
            if (i == 0) {
                i = extras2.getInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", 0);
            }
            canDisconnect.setDeviceType(i);
            canDisconnect.setPlaybackType(extras2.getInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", 1));
            ArrayList parcelableArrayList = extras2.getParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS");
            if (parcelableArrayList != null) {
                canDisconnect.addControlFilters(parcelableArrayList);
            }
            return canDisconnect.build();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaRouteDiscoveryRequest toMediaRouteDiscoveryRequest(RouteDiscoveryPreference routeDiscoveryPreference) {
        List<String> preferredFeatures;
        boolean shouldPerformActiveScan;
        ArrayList arrayList = new ArrayList();
        preferredFeatures = routeDiscoveryPreference.getPreferredFeatures();
        for (String str : preferredFeatures) {
            arrayList.add(toControlCategory(str));
        }
        MediaRouteSelector build = new MediaRouteSelector.Builder().addControlCategories(arrayList).build();
        shouldPerformActiveScan = routeDiscoveryPreference.shouldPerformActiveScan();
        return new MediaRouteDiscoveryRequest(build, shouldPerformActiveScan);
    }

    static String toRouteFeature(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2065577523:
                if (str.equals("android.media.intent.category.REMOTE_PLAYBACK")) {
                    c = 0;
                    break;
                }
                break;
            case 956939050:
                if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                    c = 1;
                    break;
                }
                break;
            case 975975375:
                if (str.equals("android.media.intent.category.LIVE_VIDEO")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "android.media.route.feature.REMOTE_PLAYBACK";
            case 1:
                return "android.media.route.feature.LIVE_AUDIO";
            case 2:
                return "android.media.route.feature.LIVE_VIDEO";
            default:
                return str;
        }
    }
}
