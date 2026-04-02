package com.google.android.gms.tagmanager;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzdy extends zzbp {
    private static final String zza = com.google.android.gms.internal.gtm.zza.REGEX_GROUP.toString();
    private static final String zzb = com.google.android.gms.internal.gtm.zzb.ARG0.toString();
    private static final String zzc = com.google.android.gms.internal.gtm.zzb.ARG1.toString();
    private static final String zzd = com.google.android.gms.internal.gtm.zzb.IGNORE_CASE.toString();
    private static final String zze = com.google.android.gms.internal.gtm.zzb.GROUP.toString();

    public zzdy() {
        super(zza, zzb, zzc);
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public final com.google.android.gms.internal.gtm.zzap zza(Map map) {
        Long zzj;
        com.google.android.gms.internal.gtm.zzap zzapVar = (com.google.android.gms.internal.gtm.zzap) map.get(zzb);
        com.google.android.gms.internal.gtm.zzap zzapVar2 = (com.google.android.gms.internal.gtm.zzap) map.get(zzc);
        if (zzapVar == null || zzapVar == zzfp.zza() || zzapVar2 == null || zzapVar2 == zzfp.zza()) {
            return zzfp.zza();
        }
        int i = 1;
        int i2 = true != zzfp.zzf(zzfp.zzk((com.google.android.gms.internal.gtm.zzap) map.get(zzd))).booleanValue() ? 64 : 66;
        com.google.android.gms.internal.gtm.zzap zzapVar3 = (com.google.android.gms.internal.gtm.zzap) map.get(zze);
        if (zzapVar3 == null || ((zzj = zzfp.zzj(zzfp.zzk(zzapVar3))) != zzfp.zzi() && (i = zzj.intValue()) >= 0)) {
            try {
                Matcher matcher = Pattern.compile(zzfp.zzm(zzfp.zzk(zzapVar2)), i2).matcher(zzfp.zzm(zzfp.zzk(zzapVar)));
                String str = null;
                if (matcher.find() && matcher.groupCount() >= i) {
                    str = matcher.group(i);
                }
                return str == null ? zzfp.zza() : zzfp.zzb(str);
            } catch (PatternSyntaxException unused) {
            }
        }
        return zzfp.zza();
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public final boolean zzb() {
        return true;
    }
}
