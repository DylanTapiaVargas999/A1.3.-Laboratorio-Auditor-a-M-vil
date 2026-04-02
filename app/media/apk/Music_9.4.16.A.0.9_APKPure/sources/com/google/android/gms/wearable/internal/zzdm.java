package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.data.DataBufferRef;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.sonyericsson.music.landingpage.provider.RecentlyPlayedStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzdm extends DataBufferRef implements DataItem {
    private final int zza;

    public zzdm(DataHolder dataHolder, int i, int i2) {
        super(dataHolder, i);
        this.zza = i2;
    }

    public final Map getAssets() {
        HashMap hashMap = new HashMap(this.zza);
        for (int i = 0; i < this.zza; i++) {
            zzdi zzdiVar = new zzdi(this.mDataHolder, this.mDataRow + i);
            if (zzdiVar.getString("asset_key") != null) {
                hashMap.put(zzdiVar.getString("asset_key"), zzdiVar);
            }
        }
        return hashMap;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final Uri getUri() {
        return Uri.parse(getString("path"));
    }

    public final String toString() {
        boolean isLoggable = Log.isLoggable("DataItem", 3);
        byte[] byteArray = getByteArray(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA);
        Map assets = getAssets();
        StringBuilder sb = new StringBuilder("DataItemRef{ ");
        sb.append("uri=".concat(String.valueOf(getUri())));
        sb.append(", dataSz=".concat((byteArray == null ? "null" : Integer.valueOf(byteArray.length)).toString()));
        int size = assets.size();
        sb.append(", numAssets=" + size);
        if (isLoggable && !assets.isEmpty()) {
            sb.append(", assets=[");
            String str = GoogleAnalyticsConstants.EMPTY_LABEL;
            for (Map.Entry entry : assets.entrySet()) {
                String id = ((DataItemAsset) entry.getValue()).getId();
                sb.append(str + ((String) entry.getKey()) + ": " + id);
                str = ", ";
            }
            sb.append("]");
        }
        sb.append(" }");
        return sb.toString();
    }
}
