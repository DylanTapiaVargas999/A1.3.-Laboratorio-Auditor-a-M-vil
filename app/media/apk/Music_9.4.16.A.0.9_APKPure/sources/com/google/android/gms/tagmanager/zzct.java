package com.google.android.gms.tagmanager;

import android.util.Log;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzct extends zzbp {
    private static final String zza = com.google.android.gms.internal.gtm.zza.JOINER.toString();
    private static final String zzb = com.google.android.gms.internal.gtm.zzb.ARG0.toString();
    private static final String zzc = com.google.android.gms.internal.gtm.zzb.ITEM_SEPARATOR.toString();
    private static final String zzd = com.google.android.gms.internal.gtm.zzb.KEY_VALUE_SEPARATOR.toString();
    private static final String zze = com.google.android.gms.internal.gtm.zzb.ESCAPE.toString();

    public zzct() {
        super(zza, zzb);
    }

    private static final void zzc(Set set, String str) {
        for (int i = 0; i < str.length(); i++) {
            set.add(Character.valueOf(str.charAt(i)));
        }
    }

    private static final String zzd(String str, int i, Set set) {
        int i2 = i - 1;
        if (i2 == 1) {
            try {
                return zzfs.zza(str);
            } catch (UnsupportedEncodingException e) {
                Log.e("GoogleTagManager", "Joiner: unsupported encoding", e);
                return str;
            }
        } else if (i2 != 2) {
            return str;
        } else {
            String replace = str.replace("\\", "\\\\");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String ch = ((Character) it.next()).toString();
                replace = replace.replace(ch, "\\".concat(String.valueOf(ch)));
            }
            return replace;
        }
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public final com.google.android.gms.internal.gtm.zzap zza(Map map) {
        int i;
        com.google.android.gms.internal.gtm.zzap zzapVar = (com.google.android.gms.internal.gtm.zzap) map.get(zzb);
        if (zzapVar == null) {
            return zzfp.zza();
        }
        com.google.android.gms.internal.gtm.zzap zzapVar2 = (com.google.android.gms.internal.gtm.zzap) map.get(zzc);
        String zzm = zzapVar2 != null ? zzfp.zzm(zzfp.zzk(zzapVar2)) : GoogleAnalyticsConstants.EMPTY_LABEL;
        com.google.android.gms.internal.gtm.zzap zzapVar3 = (com.google.android.gms.internal.gtm.zzap) map.get(zzd);
        String zzm2 = zzapVar3 != null ? zzfp.zzm(zzfp.zzk(zzapVar3)) : "=";
        com.google.android.gms.internal.gtm.zzap zzapVar4 = (com.google.android.gms.internal.gtm.zzap) map.get(zze);
        HashSet hashSet = null;
        boolean z = true;
        if (zzapVar4 != null) {
            String zzm3 = zzfp.zzm(zzfp.zzk(zzapVar4));
            if ("url".equals(zzm3)) {
                i = 2;
            } else if (!"backslash".equals(zzm3)) {
                Log.e("GoogleTagManager", "Joiner: unsupported escape type: ".concat(String.valueOf(zzm3)));
                return zzfp.zza();
            } else {
                hashSet = new HashSet();
                zzc(hashSet, zzm);
                zzc(hashSet, zzm2);
                hashSet.remove('\\');
                i = 3;
            }
        } else {
            i = 1;
        }
        StringBuilder sb = new StringBuilder();
        int zzO = zzapVar.zzO();
        if (zzO == 2) {
            for (com.google.android.gms.internal.gtm.zzap zzapVar5 : zzapVar.zzr()) {
                if (!z) {
                    sb.append(zzm);
                }
                sb.append(zzd(zzfp.zzm(zzfp.zzk(zzapVar5)), i, hashSet));
                z = false;
            }
        } else if (zzO != 3) {
            sb.append(zzd(zzfp.zzm(zzfp.zzk(zzapVar)), i, hashSet));
        } else {
            for (int i2 = 0; i2 < zzapVar.zzc(); i2++) {
                if (i2 > 0) {
                    sb.append(zzm);
                }
                String zzm4 = zzfp.zzm(zzfp.zzk(zzapVar.zzk(i2)));
                String zzm5 = zzfp.zzm(zzfp.zzk(zzapVar.zzl(i2)));
                sb.append(zzd(zzm4, i, hashSet));
                sb.append(zzm2);
                sb.append(zzd(zzm5, i, hashSet));
            }
        }
        return zzfp.zzb(sb.toString());
    }

    @Override // com.google.android.gms.tagmanager.zzbp
    public final boolean zzb() {
        return true;
    }
}
