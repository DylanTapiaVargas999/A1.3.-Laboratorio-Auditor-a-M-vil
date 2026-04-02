package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzim;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.Map;
/* loaded from: classes.dex */
public final class zzos {
    static final ImmutableList zza = ImmutableList.of("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");
    private final ImmutableMap zzb;
    private final ImmutableMap zzc;
    private final ImmutableSet zzd;
    private final char[] zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final String zzk;
    private final String zzl;
    private final String zzm;
    private final boolean zzn;
    private final boolean zzo;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzos(android.content.SharedPreferences r10) {
        /*
            r9 = this;
            com.google.android.gms.internal.measurement.zzin r0 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE
            com.google.android.gms.measurement.internal.zzou r1 = com.google.android.gms.measurement.internal.zzou.CONSENT
            java.util.Map$Entry r0 = com.google.android.gms.measurement.internal.zzor.zza(r0, r1)
            com.google.android.gms.internal.measurement.zzin r2 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_SELECT_BASIC_ADS
            com.google.android.gms.measurement.internal.zzou r3 = com.google.android.gms.measurement.internal.zzou.FLEXIBLE_LEGITIMATE_INTEREST
            java.util.Map$Entry r2 = com.google.android.gms.measurement.internal.zzor.zza(r2, r3)
            com.google.android.gms.internal.measurement.zzin r4 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE
            java.util.Map$Entry r4 = com.google.android.gms.measurement.internal.zzor.zza(r4, r1)
            com.google.android.gms.internal.measurement.zzin r5 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS
            java.util.Map$Entry r1 = com.google.android.gms.measurement.internal.zzor.zza(r5, r1)
            com.google.android.gms.internal.measurement.zzin r5 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE
            java.util.Map$Entry r5 = com.google.android.gms.measurement.internal.zzor.zza(r5, r3)
            com.google.android.gms.internal.measurement.zzin r6 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS
            java.util.Map$Entry r6 = com.google.android.gms.measurement.internal.zzor.zza(r6, r3)
            com.google.android.gms.internal.measurement.zzin r7 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS
            java.util.Map$Entry r3 = com.google.android.gms.measurement.internal.zzor.zza(r7, r3)
            r7 = 7
            java.util.Map$Entry[] r7 = new java.util.Map.Entry[r7]
            r8 = 0
            r7[r8] = r0
            r0 = 1
            r7[r0] = r2
            r0 = 2
            r7[r0] = r4
            r0 = 3
            r7[r0] = r1
            r0 = 4
            r7[r0] = r5
            r0 = 5
            r7[r0] = r6
            r0 = 6
            r7[r0] = r3
            com.google.common.collect.ImmutableMap r0 = com.google.common.collect.ImmutableMap.ofEntries(r7)
            java.lang.String r1 = "CH"
            com.google.common.collect.ImmutableSet r1 = com.google.common.collect.ImmutableSet.of(r1)
            r2 = 755(0x2f3, float:1.058E-42)
            r9.<init>(r10, r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzos.<init>(android.content.SharedPreferences):void");
    }

    private zzos(SharedPreferences sharedPreferences, int i, ImmutableMap immutableMap, ImmutableSet immutableSet) {
        int i2;
        zzim.zzb zzbVar;
        this.zze = new char[5];
        this.zzb = immutableMap;
        this.zzd = immutableSet;
        this.zzf = zza(sharedPreferences, "IABTCF_CmpSdkID");
        this.zzi = zza(sharedPreferences, "IABTCF_PolicyVersion");
        this.zzh = zza(sharedPreferences, "IABTCF_gdprApplies");
        this.zzj = zza(sharedPreferences, "IABTCF_PurposeOneTreatment");
        this.zzg = zza(sharedPreferences, "IABTCF_EnableAdvertiserConsentMode");
        this.zzk = zzb(sharedPreferences, "IABTCF_PublisherCC");
        ImmutableMap.Builder builder = ImmutableMap.builder();
        UnmodifiableIterator it = immutableMap.keySet().iterator();
        while (true) {
            i2 = 1;
            if (!it.hasNext()) {
                break;
            }
            com.google.android.gms.internal.measurement.zzin zzinVar = (com.google.android.gms.internal.measurement.zzin) it.next();
            int zza2 = zzinVar.zza();
            String zzb = zzb(sharedPreferences, "IABTCF_PublisherRestrictions" + zza2);
            if (!TextUtils.isEmpty(zzb) && zzb.length() >= 755) {
                int digit = Character.digit(zzb.charAt(754), 10);
                if (digit < 0 || digit > zzim.zzb.values().length || digit == 0) {
                    zzbVar = zzim.zzb.PURPOSE_RESTRICTION_NOT_ALLOWED;
                } else if (digit == 1) {
                    zzbVar = zzim.zzb.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                } else if (digit == 2) {
                    zzbVar = zzim.zzb.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                }
                builder.put(zzinVar, zzbVar);
            }
            zzbVar = zzim.zzb.PURPOSE_RESTRICTION_UNDEFINED;
            builder.put(zzinVar, zzbVar);
        }
        this.zzc = builder.buildOrThrow();
        this.zzl = zzb(sharedPreferences, "IABTCF_PurposeConsents");
        String zzb2 = zzb(sharedPreferences, "IABTCF_VendorConsents");
        if (TextUtils.isEmpty(zzb2) || zzb2.length() < 755) {
            this.zzn = false;
        } else {
            this.zzn = zzb2.charAt(754) == '1';
        }
        this.zzm = zzb(sharedPreferences, "IABTCF_PurposeLegitimateInterests");
        String zzb3 = zzb(sharedPreferences, "IABTCF_VendorLegitimateInterests");
        if (TextUtils.isEmpty(zzb3) || zzb3.length() < 755) {
            this.zzo = false;
        } else {
            this.zzo = zzb3.charAt(754) == '1';
        }
        this.zze[0] = '2';
        while (true) {
            char[] cArr = this.zze;
            if (i2 <= cArr.length) {
                return;
            }
            cArr[i2] = '0';
            i2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    private static int zza(com.google.android.gms.internal.measurement.zzin zzinVar) {
        if (zzinVar == com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (zzinVar == com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (zzinVar == com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return zzinVar == com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    private final zzim.zzb zzb(com.google.android.gms.internal.measurement.zzin zzinVar) {
        return (zzim.zzb) this.zzc.getOrDefault(zzinVar, zzim.zzb.PURPOSE_RESTRICTION_UNDEFINED);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzb(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, GoogleAnalyticsConstants.EMPTY_LABEL);
        } catch (ClassCastException unused) {
            return GoogleAnalyticsConstants.EMPTY_LABEL;
        }
    }

    private final String zzc(com.google.android.gms.internal.measurement.zzin zzinVar) {
        String str = "0";
        String valueOf = (TextUtils.isEmpty(this.zzl) || this.zzl.length() < zzinVar.zza()) ? "0" : String.valueOf(this.zzl.charAt(zzinVar.zza() - 1));
        if (!TextUtils.isEmpty(this.zzm) && this.zzm.length() >= zzinVar.zza()) {
            str = String.valueOf(this.zzm.charAt(zzinVar.zza() - 1));
        }
        return valueOf + str;
    }

    private final boolean zzd(com.google.android.gms.internal.measurement.zzin zzinVar) {
        int zza2 = zza(zzinVar);
        if (!this.zzn) {
            if (zza2 > 0) {
                char[] cArr = this.zze;
                if (cArr[zza2] != '2') {
                    cArr[zza2] = '4';
                }
            }
            return false;
        } else if (this.zzl.length() < zzinVar.zza()) {
            if (zza2 > 0) {
                char[] cArr2 = this.zze;
                if (cArr2[zza2] != '2') {
                    cArr2[zza2] = '0';
                }
            }
            return false;
        } else {
            boolean z = this.zzl.charAt(zzinVar.zza() - 1) == '1';
            if (zza2 > 0) {
                char[] cArr3 = this.zze;
                if (cArr3[zza2] != '2') {
                    cArr3[zza2] = z ? '1' : '6';
                }
            }
            return z;
        }
    }

    private final boolean zze(com.google.android.gms.internal.measurement.zzin zzinVar) {
        int zza2 = zza(zzinVar);
        if (!this.zzo) {
            if (zza2 > 0) {
                char[] cArr = this.zze;
                if (cArr[zza2] != '2') {
                    cArr[zza2] = '5';
                }
            }
            return false;
        } else if (this.zzm.length() < zzinVar.zza()) {
            if (zza2 > 0) {
                char[] cArr2 = this.zze;
                if (cArr2[zza2] != '2') {
                    cArr2[zza2] = '0';
                }
            }
            return false;
        } else {
            boolean z = this.zzm.charAt(zzinVar.zza() - 1) == '1';
            if (zza2 > 0) {
                char[] cArr3 = this.zze;
                if (cArr3[zza2] != '2') {
                    cArr3[zza2] = z ? '1' : '7';
                }
            }
            return z;
        }
    }

    private final boolean zzf(com.google.android.gms.internal.measurement.zzin zzinVar) {
        int zza2 = zza(zzinVar);
        if (zza2 > 0 && (this.zzh != 1 || this.zzg != 1)) {
            this.zze[zza2] = '2';
        }
        if (zzb(zzinVar) == zzim.zzb.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            if (zza2 > 0) {
                char[] cArr = this.zze;
                if (cArr[zza2] != '2') {
                    cArr[zza2] = '3';
                }
            }
            return false;
        } else if (zzinVar == com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && this.zzj == 1 && this.zzd.contains(this.zzk)) {
            if (zza2 > 0) {
                char[] cArr2 = this.zze;
                if (cArr2[zza2] != '2') {
                    cArr2[zza2] = '1';
                }
            }
            return true;
        } else if (!this.zzb.containsKey(zzinVar)) {
            if (zza2 > 0) {
                char[] cArr3 = this.zze;
                if (cArr3[zza2] != '2') {
                    cArr3[zza2] = '0';
                }
            }
            return false;
        } else {
            zzou zzouVar = (zzou) this.zzb.get(zzinVar);
            if (zzouVar == null) {
                if (zza2 > 0) {
                    char[] cArr4 = this.zze;
                    if (cArr4[zza2] != '2') {
                        cArr4[zza2] = '0';
                    }
                }
                return false;
            }
            int ordinal = zzouVar.ordinal();
            if (ordinal == 0) {
                if (zzb(zzinVar) == zzim.zzb.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST) {
                    if (zza2 > 0) {
                        char[] cArr5 = this.zze;
                        if (cArr5[zza2] != '2') {
                            cArr5[zza2] = '8';
                        }
                    }
                    return false;
                }
                return zzd(zzinVar);
            } else if (ordinal == 1) {
                if (zzb(zzinVar) == zzim.zzb.PURPOSE_RESTRICTION_REQUIRE_CONSENT) {
                    if (zza2 > 0) {
                        char[] cArr6 = this.zze;
                        if (cArr6[zza2] != '2') {
                            cArr6[zza2] = '8';
                        }
                    }
                    return false;
                }
                return zze(zzinVar);
            } else if (ordinal == 2) {
                return zzb(zzinVar) == zzim.zzb.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST ? zze(zzinVar) : zzd(zzinVar);
            } else if (ordinal == 3) {
                return zzb(zzinVar) == zzim.zzb.PURPOSE_RESTRICTION_REQUIRE_CONSENT ? zzd(zzinVar) : zze(zzinVar);
            } else {
                if (zza2 > 0) {
                    char[] cArr7 = this.zze;
                    if (cArr7[zza2] != '2') {
                        cArr7[zza2] = '0';
                    }
                }
                return false;
            }
        }
    }

    public final Map zza() {
        ImmutableMap immutableMap = this.zzc;
        com.google.android.gms.internal.measurement.zzin zzinVar = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        zzim.zzb zzbVar = (zzim.zzb) immutableMap.get(zzinVar);
        ImmutableMap immutableMap2 = this.zzc;
        com.google.android.gms.internal.measurement.zzin zzinVar2 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        zzim.zzb zzbVar2 = (zzim.zzb) immutableMap2.get(zzinVar2);
        ImmutableMap immutableMap3 = this.zzc;
        com.google.android.gms.internal.measurement.zzin zzinVar3 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        zzim.zzb zzbVar3 = (zzim.zzb) immutableMap3.get(zzinVar3);
        ImmutableMap immutableMap4 = this.zzc;
        com.google.android.gms.internal.measurement.zzin zzinVar4 = com.google.android.gms.internal.measurement.zzin.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        zzim.zzb zzbVar4 = (zzim.zzb) immutableMap4.get(zzinVar4);
        ImmutableMap.Builder put = ImmutableMap.builder().put("Version", "2").put("VendorConsent", this.zzn ? "1" : "0").put("VendorLegitimateInterest", this.zzo ? "1" : "0").put("gdprApplies", this.zzh == 1 ? "1" : "0").put("EnableAdvertiserConsentMode", this.zzg == 1 ? "1" : "0").put("PolicyVersion", String.valueOf(this.zzi)).put("CmpSdkID", String.valueOf(this.zzf)).put("PurposeOneTreatment", this.zzj == 1 ? "1" : "0").put("PublisherCC", this.zzk);
        if (zzbVar == null) {
            zzbVar = zzim.zzb.PURPOSE_RESTRICTION_UNDEFINED;
        }
        ImmutableMap.Builder put2 = put.put("PublisherRestrictions1", String.valueOf(zzbVar.zza()));
        if (zzbVar2 == null) {
            zzbVar2 = zzim.zzb.PURPOSE_RESTRICTION_UNDEFINED;
        }
        return put2.put("PublisherRestrictions3", String.valueOf(zzbVar2.zza())).put("PublisherRestrictions4", String.valueOf(zzbVar3 != null ? zzbVar3.zza() : zzim.zzb.PURPOSE_RESTRICTION_UNDEFINED.zza())).put("PublisherRestrictions7", String.valueOf(zzbVar4 != null ? zzbVar4.zza() : zzim.zzb.PURPOSE_RESTRICTION_UNDEFINED.zza())).putAll(ImmutableMap.of((Object) "Purpose1", (Object) zzc(zzinVar), (Object) "Purpose3", (Object) zzc(zzinVar2), (Object) "Purpose4", (Object) zzc(zzinVar3), (Object) "Purpose7", (Object) zzc(zzinVar4))).putAll(ImmutableMap.of((Object) "AuthorizePurpose1", zzf(zzinVar) ? "1" : "0", (Object) "AuthorizePurpose3", zzf(zzinVar2) ? "1" : "0", (Object) "AuthorizePurpose4", zzf(zzinVar3) ? "1" : "0", (Object) "AuthorizePurpose7", zzf(zzinVar4) ? "1" : "0", (Object) "PurposeDiagnostics", (Object) new String(this.zze))).buildOrThrow();
    }
}
