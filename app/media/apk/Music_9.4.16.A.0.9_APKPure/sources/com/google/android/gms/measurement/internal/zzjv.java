package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.sonyericsson.music.common.SettingsStore;
/* loaded from: classes.dex */
public abstract class zzjv {
    public static Object zza(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        throw new IllegalStateException(String.format("Invalid conditional user property field type. '%s' expected [%s] but was [%s]", str, cls.getCanonicalName(), obj2.getClass().getCanonicalName()));
    }

    public static void zza(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble(SettingsStore.Preferences.Columns.VALUE, ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong(SettingsStore.Preferences.Columns.VALUE, ((Long) obj).longValue());
        } else {
            bundle.putString(SettingsStore.Preferences.Columns.VALUE, obj.toString());
        }
    }
}
