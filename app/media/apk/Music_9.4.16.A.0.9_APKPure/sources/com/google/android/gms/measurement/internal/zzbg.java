package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class zzbg {
    final String zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final long zze;
    final zzbi zzf;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbg(zzim zzimVar, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzbi zzbiVar;
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        this.zza = str2;
        this.zzb = str3;
        this.zzc = TextUtils.isEmpty(str) ? null : str;
        this.zzd = j;
        this.zze = j2;
        if (j2 != 0 && j2 > j) {
            zzimVar.zzj().zzr().zza("Event created with reverse previous/current timestamps. appId", zzhc.zza(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbiVar = new zzbi(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    zzimVar.zzj().zzg().zza("Param name can't be null");
                } else {
                    Object zzb = zzimVar.zzv().zzb(next, bundle2.get(next));
                    if (zzb == null) {
                        zzimVar.zzj().zzr().zza("Param value can't be null", zzimVar.zzk().zzb(next));
                    } else {
                        zzimVar.zzv().zza(bundle2, next, zzb);
                    }
                }
                it.remove();
            }
            zzbiVar = new zzbi(bundle2);
        }
        this.zzf = zzbiVar;
    }

    private zzbg(zzim zzimVar, String str, String str2, String str3, long j, long j2, zzbi zzbiVar) {
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzbiVar);
        this.zza = str2;
        this.zzb = str3;
        this.zzc = TextUtils.isEmpty(str) ? null : str;
        this.zzd = j;
        this.zze = j2;
        if (j2 != 0 && j2 > j) {
            zzimVar.zzj().zzr().zza("Event created with reverse previous/current timestamps. appId, name", zzhc.zza(str2), zzhc.zza(str3));
        }
        this.zzf = zzbiVar;
    }

    public final String toString() {
        String str = this.zza;
        String str2 = this.zzb;
        String valueOf = String.valueOf(this.zzf);
        return "Event{appId='" + str + "', name='" + str2 + "', params=" + valueOf + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzbg zza(zzim zzimVar, long j) {
        return new zzbg(zzimVar, this.zzc, this.zza, this.zzb, this.zzd, j, this.zzf);
    }
}
