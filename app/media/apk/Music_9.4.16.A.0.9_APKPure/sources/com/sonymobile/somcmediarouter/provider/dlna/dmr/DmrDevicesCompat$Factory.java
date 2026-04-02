package com.sonymobile.somcmediarouter.provider.dlna.dmr;

import android.net.Uri;
import com.sonyericsson.music.datacollection.firebase.FirebaseConstants;
/* loaded from: classes.dex */
public abstract class DmrDevicesCompat$Factory {
    public static Uri getUri() {
        return new Uri.Builder().scheme(FirebaseConstants.EventParams.LANDINGPAGE_CONTENT).authority("com.sonymobile.dlna.provider.dmr").appendEncodedPath("dmr_devices").build();
    }
}
