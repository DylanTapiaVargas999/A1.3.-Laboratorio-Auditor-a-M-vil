package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
public enum zzahl implements zzach {
    TOMBSTONE_UNSPECIFIED(0),
    TOMBSTONE_RETAIN(1),
    TOMBSTONE_DROP(2);
    
    private static final zzaci zzd = new zzaci() { // from class: com.google.android.gms.internal.gtm.zzahk
        @Override // com.google.android.gms.internal.gtm.zzaci
        public final /* synthetic */ zzach zza(int i) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return null;
                    }
                    return zzahl.TOMBSTONE_DROP;
                }
                return zzahl.TOMBSTONE_RETAIN;
            }
            return zzahl.TOMBSTONE_UNSPECIFIED;
        }
    };
    private final int zzf;

    zzahl(int i) {
        this.zzf = i;
    }

    public static zzaci zzb() {
        return zzd;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.gtm.zzach
    public final int zza() {
        return this.zzf;
    }
}
