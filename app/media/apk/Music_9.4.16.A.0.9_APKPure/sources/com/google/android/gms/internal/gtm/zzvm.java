package com.google.android.gms.internal.gtm;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.Set;
import java.util.logging.Level;
/* loaded from: classes.dex */
public final class zzvm implements zzvf {
    private final String zza;
    private final Level zzb;
    private final Set zzc;
    private final zzuw zzd;
    private final int zze;

    private zzvm() {
        this(GoogleAnalyticsConstants.EMPTY_LABEL, true, 2, Level.ALL, false, zzvp.zzd(), zzvp.zzb());
    }

    private zzvm(String str, boolean z, int i, Level level, boolean z2, Set set, zzuw zzuwVar) {
        this.zza = GoogleAnalyticsConstants.EMPTY_LABEL;
        this.zze = 2;
        this.zzb = level;
        this.zzc = set;
        this.zzd = zzuwVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzvf
    public final zzum zza(String str) {
        return new zzvp(this.zza, str, true, 2, this.zzb, this.zzc, this.zzd, null);
    }

    public final zzvm zzb(boolean z) {
        Set set = this.zzc;
        zzuw zzuwVar = this.zzd;
        return new zzvm(this.zza, true, 2, Level.OFF, false, set, zzuwVar);
    }
}
