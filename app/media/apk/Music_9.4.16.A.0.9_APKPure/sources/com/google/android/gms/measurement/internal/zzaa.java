package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzgg;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzaa {
    private zzgg.zzf zza;
    private Long zzb;
    private long zzc;
    private final /* synthetic */ zzv zzd;

    private zzaa(zzv zzvVar) {
        this.zzd = zzvVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzgg.zzf zza(String str, zzgg.zzf zzfVar) {
        zzhe zzo;
        String str2;
        Object obj;
        String zzg = zzfVar.zzg();
        List<zzgg.zzh> zzh = zzfVar.zzh();
        this.zzd.h_();
        Long l = (Long) zzpz.zzb(zzfVar, "_eid");
        boolean z = l != null;
        if (z && zzg.equals("_ep")) {
            Preconditions.checkNotNull(l);
            this.zzd.h_();
            zzg = (String) zzpz.zzb(zzfVar, "_en");
            if (TextUtils.isEmpty(zzg)) {
                this.zzd.zzj().zzo().zza("Extra parameter without an event name. eventId", l);
                return null;
            }
            if (this.zza == null || this.zzb == null || l.longValue() != this.zzb.longValue()) {
                Pair zza = this.zzd.zzh().zza(str, l);
                if (zza == null || (obj = zza.first) == null) {
                    this.zzd.zzj().zzo().zza("Extra parameter without existing main event. eventName, eventId", zzg, l);
                    return null;
                }
                this.zza = (zzgg.zzf) obj;
                this.zzc = ((Long) zza.second).longValue();
                this.zzd.h_();
                this.zzb = (Long) zzpz.zzb(this.zza, "_eid");
            }
            long j = this.zzc - 1;
            this.zzc = j;
            if (j <= 0) {
                zzap zzh2 = this.zzd.zzh();
                zzh2.zzv();
                zzh2.zzj().zzq().zza("Clearing complex main event info. appId", str);
                try {
                    zzh2.f_().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e) {
                    zzh2.zzj().zzg().zza("Error clearing complex main event", e);
                }
            } else {
                this.zzd.zzh().zza(str, l, this.zzc, this.zza);
            }
            ArrayList arrayList = new ArrayList();
            for (zzgg.zzh zzhVar : this.zza.zzh()) {
                this.zzd.h_();
                if (zzpz.zza(zzfVar, zzhVar.zzg()) == null) {
                    arrayList.add(zzhVar);
                }
            }
            if (arrayList.isEmpty()) {
                zzo = this.zzd.zzj().zzo();
                str2 = "No unique parameters in main event. eventName";
                zzo.zza(str2, zzg);
            } else {
                arrayList.addAll(zzh);
                zzh = arrayList;
            }
        } else if (z) {
            this.zzb = l;
            this.zza = zzfVar;
            this.zzd.h_();
            long longValue = ((Long) zzpz.zza(zzfVar, "_epc", (Object) 0L)).longValue();
            this.zzc = longValue;
            if (longValue <= 0) {
                zzo = this.zzd.zzj().zzo();
                str2 = "Complex event with zero extra param count. eventName";
                zzo.zza(str2, zzg);
            } else {
                this.zzd.zzh().zza(str, (Long) Preconditions.checkNotNull(l), this.zzc, zzfVar);
            }
        }
        return (zzgg.zzf) ((com.google.android.gms.internal.measurement.zzki) zzfVar.zzch().zza(zzg).zzd().zza(zzh).zzaj());
    }
}
