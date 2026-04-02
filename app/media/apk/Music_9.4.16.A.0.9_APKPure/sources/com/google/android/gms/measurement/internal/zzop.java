package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzju;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/* loaded from: classes.dex */
public final class zzop {
    private final Map zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzop(Map map) {
        HashMap hashMap = new HashMap();
        this.zza = hashMap;
        hashMap.putAll(map);
    }

    private final int zze() {
        try {
            String str = (String) this.zza.get("CmpSdkID");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private final int zzf() {
        try {
            String str = (String) this.zza.get("PolicyVersion");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private final Bundle zzg() {
        int zzf;
        if ("1".equals(this.zza.get("GoogleConsent")) && (zzf = zzf()) >= 0) {
            String str = (String) this.zza.get("PurposeConsents");
            if (TextUtils.isEmpty(str)) {
                return Bundle.EMPTY;
            }
            Bundle bundle = new Bundle();
            String str2 = "denied";
            if (str.length() > 0) {
                bundle.putString(zzju.zza.AD_STORAGE.zze, str.charAt(0) == '1' ? "granted" : "denied");
            }
            if (str.length() > 3) {
                bundle.putString(zzju.zza.AD_PERSONALIZATION.zze, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
            }
            if (str.length() > 6 && zzf >= 4) {
                String str3 = zzju.zza.AD_USER_DATA.zze;
                if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                    str2 = "granted";
                }
                bundle.putString(str3, str2);
            }
            return bundle;
        }
        return Bundle.EMPTY;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzop) {
            return zzd().equalsIgnoreCase(((zzop) obj).zzd());
        }
        return false;
    }

    public final int hashCode() {
        return zzd().hashCode();
    }

    public final String toString() {
        return zzd();
    }

    public final Bundle zza() {
        zzgi zzgiVar = zzbl.zzdk;
        if (!((Boolean) zzgiVar.zza(null)).booleanValue() ? "1".equals(this.zza.get("GoogleConsent")) && "1".equals(this.zza.get("gdprApplies")) && "1".equals(this.zza.get("EnableAdvertiserConsentMode")) : "1".equals(this.zza.get("gdprApplies")) && "1".equals(this.zza.get("EnableAdvertiserConsentMode"))) {
            return Bundle.EMPTY;
        }
        if (((Boolean) zzgiVar.zza(null)).booleanValue() && this.zza.get("Version") != null) {
            if (zzf() < 0) {
                return Bundle.EMPTY;
            }
            Bundle bundle = new Bundle();
            String str = "denied";
            bundle.putString(zzju.zza.AD_STORAGE.zze, Objects.equals(this.zza.get("AuthorizePurpose1"), "1") ? "granted" : "denied");
            bundle.putString(zzju.zza.AD_PERSONALIZATION.zze, (Objects.equals(this.zza.get("AuthorizePurpose3"), "1") && Objects.equals(this.zza.get("AuthorizePurpose4"), "1")) ? "granted" : "denied");
            if (zzf() >= 4) {
                String str2 = zzju.zza.AD_USER_DATA.zze;
                if (Objects.equals(this.zza.get("AuthorizePurpose1"), "1") && Objects.equals(this.zza.get("AuthorizePurpose7"), "1")) {
                    str = "granted";
                }
                bundle.putString(str2, str);
            }
            return bundle;
        }
        return zzg();
    }

    public final String zza(zzop zzopVar) {
        String str = "0";
        String str2 = (zzopVar.zza.isEmpty() || ((String) zzopVar.zza.get("Version")) != null) ? "0" : "1";
        Bundle zza = zza();
        Bundle zza2 = zzopVar.zza();
        str = (zza.size() == zza2.size() && Objects.equals(zza.getString("ad_storage"), zza2.getString("ad_storage")) && Objects.equals(zza.getString("ad_personalization"), zza2.getString("ad_personalization")) && Objects.equals(zza.getString("ad_user_data"), zza2.getString("ad_user_data"))) ? "1" : "1";
        return str2 + str;
    }

    public final String zzb() {
        String str = (String) this.zza.get("PurposeDiagnostics");
        return TextUtils.isEmpty(str) ? "200000" : str;
    }

    public final String zzc() {
        StringBuilder sb = new StringBuilder();
        sb.append("1");
        int zze = zze();
        if (zze < 0 || zze > 4095) {
            sb.append("00");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((zze >> 6) & 63));
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(zze & 63));
        }
        int zzf = zzf();
        if (zzf < 0 || zzf > 63) {
            sb.append("0");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(zzf));
        }
        Preconditions.checkArgument(true);
        int i = "1".equals(this.zza.get("gdprApplies")) ? 2 : 0;
        int i2 = i | 4;
        if ("1".equals(this.zza.get("EnableAdvertiserConsentMode"))) {
            i2 = i | 12;
        }
        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i2));
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzd() {
        StringBuilder sb = new StringBuilder();
        ImmutableList immutableList = zzos.zza;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            Object obj = immutableList.get(i);
            i++;
            String str = (String) obj;
            if (this.zza.containsKey(str)) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append(str);
                sb.append("=");
                sb.append((String) this.zza.get(str));
            }
        }
        return sb.toString();
    }
}
