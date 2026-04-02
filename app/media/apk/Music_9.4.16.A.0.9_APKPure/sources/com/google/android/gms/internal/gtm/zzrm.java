package com.google.android.gms.internal.gtm;

import android.util.Log;
import com.sonyericsson.music.common.IntentConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public final class zzrm {
    public static zzap zza(zzap zzapVar) {
        zzak zzg = zzap.zzg();
        zzg.zzt(1);
        zzg.zzt(zzapVar.zzO());
        zzg.zzi();
        zzg.zza(zzapVar.zzq());
        zzg.zzo(zzapVar.zzN());
        return (zzap) zzg.zzD();
    }

    public static zzrg zzb(zzz zzzVar) throws zzrk {
        zzap[] zzapVarArr = new zzap[zzzVar.zzf()];
        for (int i = 0; i < zzzVar.zzf(); i++) {
            zze(i, zzzVar, zzapVarArr, new HashSet(0));
        }
        zzrh zzrhVar = new zzrh(null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < zzzVar.zze(); i2++) {
            arrayList.add(zzf(zzzVar.zzi(i2), zzzVar, zzapVarArr));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < zzzVar.zzc(); i3++) {
            arrayList2.add(zzf(zzzVar.zzh(i3), zzzVar, zzapVarArr));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < zzzVar.zza(); i4++) {
            zzre zzf = zzf(zzzVar.zzg(i4), zzzVar, zzapVarArr);
            zzrhVar.zzb(zzf);
            arrayList3.add(zzf);
        }
        for (zzab zzabVar : zzzVar.zzq()) {
            zzrj zzrjVar = new zzrj(null);
            for (Integer num : zzabVar.zzh()) {
                zzrjVar.zzg((zzre) arrayList2.get(num.intValue()));
            }
            for (Integer num2 : zzabVar.zzg()) {
                zzrjVar.zzf((zzre) arrayList2.get(num2.intValue()));
            }
            for (Integer num3 : zzabVar.zze()) {
                zzrjVar.zzd((zzre) arrayList.get(num3.intValue()));
            }
            for (Integer num4 : zzabVar.zzf()) {
                zzrjVar.zze(zzzVar.zzm(num4.intValue()).zzp());
            }
            for (Integer num5 : zzabVar.zzk()) {
                zzrjVar.zzj((zzre) arrayList.get(num5.intValue()));
            }
            for (Integer num6 : zzabVar.zzl()) {
                zzrjVar.zzk(zzzVar.zzm(num6.intValue()).zzp());
            }
            for (Integer num7 : zzabVar.zzc()) {
                zzrjVar.zzb((zzre) arrayList3.get(num7.intValue()));
            }
            for (Integer num8 : zzabVar.zzd()) {
                zzrjVar.zzc(zzzVar.zzm(num8.intValue()).zzp());
            }
            for (Integer num9 : zzabVar.zzi()) {
                zzrjVar.zzh((zzre) arrayList3.get(num9.intValue()));
            }
            for (Integer num10 : zzabVar.zzj()) {
                zzrjVar.zzi(zzzVar.zzm(num10.intValue()).zzp());
            }
            zzrhVar.zzc(zzrjVar.zza());
        }
        zzrhVar.zze(zzzVar.zzn());
        zzrhVar.zzd(zzzVar.zzd());
        return zzrhVar.zza();
    }

    public static void zzc(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[IntentConstants.KEYCODE_VENDOR_1];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return;
            }
            outputStream.write(bArr, 0, read);
        }
    }

    private static zzad zzd(zzap zzapVar) throws zzrk {
        zzace zzaceVar = zzad.zza;
        if (!zzapVar.zzW(zzaceVar)) {
            zzh("Expected a ServingValue and didn't get one. Value is: ".concat(String.valueOf(zzapVar)));
        }
        return (zzad) zzapVar.zzV(zzaceVar);
    }

    private static zzap zze(int i, zzz zzzVar, zzap[] zzapVarArr, Set set) throws zzrk {
        zzak zzakVar;
        Integer valueOf = Integer.valueOf(i);
        if (set.contains(valueOf)) {
            String obj = set.toString();
            zzh("Value cycle detected.  Current value reference: " + i + ".  Previous value references: " + obj + ".");
        }
        zzak zzakVar2 = (zzak) ((zzap) zzg(zzzVar.zzr(), i, "values")).zzaa();
        zzap zzapVar = zzapVarArr[i];
        if (zzapVar != null) {
            return zzapVar;
        }
        set.add(valueOf);
        int zzu = zzakVar2.zzu();
        if (zzu != 2) {
            if (zzu == 3) {
                zzakVar = (zzak) zza((zzap) zzakVar2.zzD()).zzaa();
                zzad zzd = zzd((zzap) zzakVar2.zzD());
                if (zzd.zzc() != zzd.zzd()) {
                    int zzc = zzd.zzc();
                    int zzd2 = zzd.zzd();
                    zzh("Uneven map keys (" + zzc + ") and map values (" + zzd2 + ")");
                }
                zzakVar.zzk();
                zzakVar.zzl();
                for (Integer num : zzd.zzg()) {
                    zzakVar.zzf(zze(num.intValue(), zzzVar, zzapVarArr, set));
                }
                for (Integer num2 : zzd.zzh()) {
                    zzakVar.zzg(zze(num2.intValue(), zzzVar, zzapVarArr, set));
                }
            } else if (zzu == 4) {
                zzakVar = (zzak) zza((zzap) zzakVar2.zzD()).zzaa();
                zzakVar.zzr(com.google.android.gms.tagmanager.zzfp.zzm(com.google.android.gms.tagmanager.zzfp.zzk(zze(zzd((zzap) zzakVar2.zzD()).zza(), zzzVar, zzapVarArr, set))));
            } else if (zzu == 7) {
                zzakVar = (zzak) zza((zzap) zzakVar2.zzD()).zzaa();
                zzad zzd3 = zzd((zzap) zzakVar2.zzD());
                zzakVar.zzm();
                for (Integer num3 : zzd3.zzi()) {
                    zzakVar.zzh(zze(num3.intValue(), zzzVar, zzapVarArr, set));
                }
            }
            zzakVar2 = zzakVar;
        } else {
            zzad zzd4 = zzd((zzap) zzakVar2.zzD());
            zzakVar2 = (zzak) zza((zzap) zzakVar2.zzD()).zzaa();
            zzakVar2.zzj();
            for (Integer num4 : zzd4.zzf()) {
                zzakVar2.zze(zze(num4.intValue(), zzzVar, zzapVarArr, set));
            }
        }
        zzapVarArr[i] = (zzap) zzakVar2.zzD();
        set.remove(Integer.valueOf(i));
        return (zzap) zzakVar2.zzD();
    }

    private static zzre zzf(zzr zzrVar, zzz zzzVar, zzap[] zzapVarArr) throws zzrk {
        zzrf zzrfVar = new zzrf(null);
        for (Integer num : zzrVar.zzc()) {
            zzx zzxVar = (zzx) zzg(zzzVar.zzp(), num.intValue(), "properties");
            String str = (String) zzg(zzzVar.zzo(), zzxVar.zza(), "keys");
            int zzc = zzxVar.zzc();
            if (zzc < 0 || zzc >= zzapVarArr.length) {
                zzh("Index out of bounds detected: " + zzc + " in values");
            }
            zzap zzapVar = zzapVarArr[zzc];
            if (zzb.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzrfVar.zzc(zzapVar);
            } else {
                zzrfVar.zzb(str, zzapVar);
            }
        }
        return zzrfVar.zza();
    }

    private static Object zzg(List list, int i, String str) throws zzrk {
        if (i < 0 || i >= list.size()) {
            zzh("Index out of bounds detected: " + i + " in " + str);
        }
        return list.get(i);
    }

    private static void zzh(String str) throws zzrk {
        Log.e("GoogleTagManager", str);
        throw new zzrk(str);
    }
}
