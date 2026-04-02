package com.google.android.gms.internal.wearable;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* loaded from: classes.dex */
final class zzf extends zzm {
    private String zza;
    private byte zzb;
    private int zzc;
    private int zzd;

    public final zzm zza(String str) {
        this.zza = GoogleAnalyticsConstants.EMPTY_LABEL;
        return this;
    }

    @Override // com.google.android.gms.internal.wearable.zzm
    public final zzm zzb(boolean z) {
        this.zzb = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wearable.zzm
    public final zzn zzc() {
        if (this.zzb != 1 || this.zza == null || this.zzc == 0 || this.zzd == 0) {
            StringBuilder sb = new StringBuilder();
            if (this.zza == null) {
                sb.append(" fileOwner");
            }
            if (this.zzb == 0) {
                sb.append(" hasDifferentDmaOwner");
            }
            if (this.zzc == 0) {
                sb.append(" fileChecks");
            }
            if (this.zzd == 0) {
                sb.append(" filePurpose");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new zzh(this.zza, false, this.zzc, null, null, this.zzd, null);
    }

    @Override // com.google.android.gms.internal.wearable.zzm
    final zzm zzd(int i) {
        this.zzc = i;
        return this;
    }

    @Override // com.google.android.gms.internal.wearable.zzm
    public final zzm zze(int i) {
        this.zzd = 1;
        return this;
    }
}
