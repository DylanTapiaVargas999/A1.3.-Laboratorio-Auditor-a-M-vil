package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzju;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
/* loaded from: classes.dex */
public final class zzbb {
    private static final zzbb zza = new zzbb(null, 100);
    private final int zzb;
    private final String zzc;
    private final Boolean zzd;
    private final String zze;
    private final EnumMap zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbb(Boolean bool, int i) {
        this((Boolean) null, i, (Boolean) null, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbb(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(zzju.zza.class);
        this.zzf = enumMap;
        enumMap.put((EnumMap) zzju.zza.AD_USER_DATA, (zzju.zza) zzju.zza(bool));
        this.zzb = i;
        this.zzc = zzh();
        this.zzd = bool2;
        this.zze = str;
    }

    private zzbb(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(zzju.zza.class);
        this.zzf = enumMap2;
        enumMap2.putAll(enumMap);
        this.zzb = i;
        this.zzc = zzh();
        this.zzd = bool;
        this.zze = str;
    }

    public static zzbb zza(Bundle bundle, int i) {
        zzju.zza[] zza2;
        if (bundle == null) {
            return new zzbb(null, i);
        }
        EnumMap enumMap = new EnumMap(zzju.zza.class);
        for (zzju.zza zzaVar : zzjw.DMA.zza()) {
            enumMap.put((EnumMap) zzaVar, (zzju.zza) zzju.zza(bundle.getString(zzaVar.zze)));
        }
        return new zzbb(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzbb zza(zzjx zzjxVar, int i) {
        EnumMap enumMap = new EnumMap(zzju.zza.class);
        enumMap.put((EnumMap) zzju.zza.AD_USER_DATA, (zzju.zza) zzjxVar);
        return new zzbb(enumMap, -10, (Boolean) null, (String) null);
    }

    public static zzbb zza(String str) {
        if (str == null || str.length() <= 0) {
            return zza;
        }
        String[] split = str.split(":");
        int parseInt = Integer.parseInt(split[0]);
        EnumMap enumMap = new EnumMap(zzju.zza.class);
        zzju.zza[] zza2 = zzjw.DMA.zza();
        int length = zza2.length;
        int i = 1;
        int i2 = 0;
        while (i2 < length) {
            enumMap.put((EnumMap) zza2[i2], (zzju.zza) zzju.zza(split[i].charAt(0)));
            i2++;
            i++;
        }
        return new zzbb(enumMap, parseInt, (Boolean) null, (String) null);
    }

    public static Boolean zza(Bundle bundle) {
        zzjx zza2;
        if (bundle == null || (zza2 = zzju.zza(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i = zzbe.zza[zza2.ordinal()];
        if (i != 3) {
            if (i != 4) {
                return null;
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    private final String zzh() {
        zzju.zza[] zza2;
        StringBuilder sb = new StringBuilder();
        sb.append(this.zzb);
        for (zzju.zza zzaVar : zzjw.DMA.zza()) {
            sb.append(":");
            sb.append(zzju.zza((zzjx) this.zzf.get(zzaVar)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbb) {
            zzbb zzbbVar = (zzbb) obj;
            if (this.zzc.equalsIgnoreCase(zzbbVar.zzc) && Objects.equals(this.zzd, zzbbVar.zzd)) {
                return Objects.equals(this.zze, zzbbVar.zze);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = this.zzd;
        int i = bool == null ? 3 : bool.booleanValue() ? 7 : 13;
        String str = this.zze;
        return this.zzc.hashCode() + (i * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    public final String toString() {
        zzju.zza[] zza2;
        int i;
        String str;
        StringBuilder sb = new StringBuilder("source=");
        sb.append(zzju.zza(this.zzb));
        for (zzju.zza zzaVar : zzjw.DMA.zza()) {
            sb.append(",");
            sb.append(zzaVar.zze);
            sb.append("=");
            zzjx zzjxVar = (zzjx) this.zzf.get(zzaVar);
            if (zzjxVar == null || (i = zzbe.zza[zzjxVar.ordinal()]) == 1) {
                sb.append("uninitialized");
            } else {
                if (i == 2) {
                    str = "eu_consent_policy";
                } else if (i == 3) {
                    str = "denied";
                } else if (i == 4) {
                    str = "granted";
                }
                sb.append(str);
            }
        }
        if (this.zzd != null) {
            sb.append(",isDmaRegion=");
            sb.append(this.zzd);
        }
        if (this.zze != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(this.zze);
        }
        return sb.toString();
    }

    public final int zza() {
        return this.zzb;
    }

    public final Bundle zzb() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.zzf.entrySet()) {
            String zzb = zzju.zzb((zzjx) entry.getValue());
            if (zzb != null) {
                bundle.putString(((zzju.zza) entry.getKey()).zze, zzb);
            }
        }
        Boolean bool = this.zzd;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.zze;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final zzjx zzc() {
        zzjx zzjxVar = (zzjx) this.zzf.get(zzju.zza.AD_USER_DATA);
        return zzjxVar == null ? zzjx.UNINITIALIZED : zzjxVar;
    }

    public final Boolean zzd() {
        return this.zzd;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        for (zzjx zzjxVar : this.zzf.values()) {
            if (zzjxVar != zzjx.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }
}
