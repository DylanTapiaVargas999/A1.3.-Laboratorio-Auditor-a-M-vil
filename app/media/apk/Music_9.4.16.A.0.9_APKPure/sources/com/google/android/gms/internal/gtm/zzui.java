package com.google.android.gms.internal.gtm;

import com.sonyericsson.music.common.FolderUtils;
/* loaded from: classes.dex */
public class zzui {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzui(String str, Class cls, boolean z) {
        this(str, cls, z, true);
    }

    private zzui(String str, Class cls, boolean z, boolean z2) {
        zzwe.zzb(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z;
        System.identityHashCode(this);
        for (int i = 0; i < 5; i++) {
        }
    }

    public static zzui zza(String str, Class cls) {
        return new zzui(str, cls, false, false);
    }

    public final String toString() {
        Class cls = this.zzb;
        String name = getClass().getName();
        String name2 = cls.getName();
        return name + FolderUtils.SLASH + this.zza + "[" + name2 + "]";
    }

    public final boolean zzb() {
        return this.zzc;
    }
}
