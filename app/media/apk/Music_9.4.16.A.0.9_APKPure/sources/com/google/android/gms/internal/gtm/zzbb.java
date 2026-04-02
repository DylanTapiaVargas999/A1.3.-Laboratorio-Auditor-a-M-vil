package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.sonyericsson.music.common.SettingsStore;
import java.util.HashMap;
/* loaded from: classes.dex */
public final class zzbb extends com.google.android.gms.analytics.zzj {
    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("category", null);
        hashMap.put("action", null);
        hashMap.put("label", null);
        hashMap.put(SettingsStore.Preferences.Columns.VALUE, 0L);
        return com.google.android.gms.analytics.zzj.zza(hashMap);
    }

    @Override // com.google.android.gms.analytics.zzj
    public final /* bridge */ /* synthetic */ void zzc(com.google.android.gms.analytics.zzj zzjVar) {
        zzbb zzbbVar = (zzbb) zzjVar;
        TextUtils.isEmpty(null);
        TextUtils.isEmpty(null);
        TextUtils.isEmpty(null);
    }
}
