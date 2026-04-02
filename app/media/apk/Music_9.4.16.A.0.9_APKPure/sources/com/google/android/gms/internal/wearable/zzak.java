package com.google.android.gms.internal.wearable;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class zzak {
    private final String zza;
    private final zzaj zzb;
    private zzaj zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzak(String str, zzal zzalVar) {
        zzaj zzajVar = new zzaj();
        this.zzb = zzajVar;
        this.zzc = zzajVar;
        str.getClass();
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.zza);
        sb.append('{');
        zzaj zzajVar = this.zzb.zzc;
        String str = GoogleAnalyticsConstants.EMPTY_LABEL;
        while (zzajVar != null) {
            Object obj = zzajVar.zzb;
            sb.append(str);
            String str2 = zzajVar.zza;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String deepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
            }
            zzajVar = zzajVar.zzc;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    public final zzak zza(String str, int i) {
        String valueOf = String.valueOf(i);
        zzai zzaiVar = new zzai(null);
        this.zzc.zzc = zzaiVar;
        this.zzc = zzaiVar;
        zzaiVar.zzb = valueOf;
        zzaiVar.zza = "filterType";
        return this;
    }

    public final zzak zzb(String str, Object obj) {
        zzaj zzajVar = new zzaj();
        this.zzc.zzc = zzajVar;
        this.zzc = zzajVar;
        zzajVar.zzb = obj;
        zzajVar.zza = str;
        return this;
    }
}
