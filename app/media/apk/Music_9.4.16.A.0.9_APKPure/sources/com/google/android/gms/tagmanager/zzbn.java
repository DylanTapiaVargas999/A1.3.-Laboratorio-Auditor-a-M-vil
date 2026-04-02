package com.google.android.gms.tagmanager;

import java.util.Map;
/* loaded from: classes.dex */
public final class zzbn extends zzff {
    private static final String zza = com.google.android.gms.internal.gtm.zza.EQUALS.toString();

    public zzbn() {
        super(zza);
    }

    @Override // com.google.android.gms.tagmanager.zzff
    protected final boolean zzc(String str, String str2, Map map) {
        return str.equals(str2);
    }
}
