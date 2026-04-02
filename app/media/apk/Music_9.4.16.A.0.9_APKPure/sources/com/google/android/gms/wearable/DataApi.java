package com.google.android.gms.wearable;

import android.net.Uri;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
/* loaded from: classes.dex */
public interface DataApi {
    PendingResult deleteDataItems(GoogleApiClient googleApiClient, Uri uri);

    PendingResult getDataItems(GoogleApiClient googleApiClient);
}
