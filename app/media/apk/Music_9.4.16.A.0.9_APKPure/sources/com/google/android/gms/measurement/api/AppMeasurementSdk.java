package com.google.android.gms.measurement.api;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzed;
import com.google.android.gms.measurement.internal.zzke;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class AppMeasurementSdk {
    private final zzed zza;

    /* loaded from: classes.dex */
    public interface OnEventListener extends zzke {
    }

    public AppMeasurementSdk(zzed zzedVar) {
        this.zza = zzedVar;
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.zza.zza(str, str2, bundle);
    }

    public List getConditionalUserProperties(String str, String str2) {
        return this.zza.zza(str, str2);
    }

    public int getMaxUserProperties(String str) {
        return this.zza.zza(str);
    }

    public Map getUserProperties(String str, String str2, boolean z) {
        return this.zza.zza(str, str2, z);
    }

    public void logEvent(String str, String str2, Bundle bundle) {
        this.zza.zzb(str, str2, bundle);
    }

    public void registerOnMeasurementEventListener(OnEventListener onEventListener) {
        this.zza.zza(onEventListener);
    }

    public void setConditionalUserProperty(Bundle bundle) {
        this.zza.zza(bundle);
    }
}
