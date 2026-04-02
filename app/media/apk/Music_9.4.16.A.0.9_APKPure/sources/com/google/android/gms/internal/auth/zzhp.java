package com.google.android.gms.internal.auth;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
public enum zzhp {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(GoogleAnalyticsConstants.EMPTY_LABEL),
    BYTE_STRING(zzef.zzb),
    ENUM(null),
    MESSAGE(null);
    
    private final Object zzk;

    zzhp(Object obj) {
        this.zzk = obj;
    }
}
