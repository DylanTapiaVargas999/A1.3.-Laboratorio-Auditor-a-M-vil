package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.sonyericsson.music.proxyservice.worker.Task;
/* loaded from: classes.dex */
public abstract class zzfo extends com.google.android.gms.internal.wearable.zzb implements zzfp {
    public zzfo() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks");
    }

    @Override // com.google.android.gms.internal.wearable.zzb
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 2:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzu((zzel) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzel.CREATOR));
                break;
            case 3:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzK((zzhm) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzhm.CREATOR));
                break;
            case 4:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzx((zzer) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzer.CREATOR));
                break;
            case 5:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzi((DataHolder) com.google.android.gms.internal.wearable.zzc.zza(parcel, DataHolder.CREATOR));
                break;
            case 6:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzj((zzdn) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzdn.CREATOR));
                break;
            case 7:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzM((zzhw) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzhw.CREATOR));
                break;
            case 8:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzB((zzez) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzez.CREATOR));
                break;
            case 9:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzC((zzfb) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzfb.CREATOR));
                break;
            case 10:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzw((zzep) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzep.CREATOR));
                break;
            case 11:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzO((Status) com.google.android.gms.internal.wearable.zzc.zza(parcel, Status.CREATOR));
                break;
            case 12:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzG((zzia) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzia.CREATOR));
                break;
            case 13:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzv((zzen) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzen.CREATOR));
                break;
            case 14:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzI((zzhg) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzhg.CREATOR));
                break;
            case 15:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzg((zzcd) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzcd.CREATOR));
                break;
            case 16:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzh((zzcd) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzcd.CREATOR));
                break;
            case 17:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzo((zzdz) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzdz.CREATOR));
                break;
            case 18:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzp((zzeb) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzeb.CREATOR));
                break;
            case 19:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zze((zzbx) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzbx.CREATOR));
                break;
            case 20:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzf((zzbz) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzbz.CREATOR));
                break;
            case 21:
            case Task.RELEASE_PLAYER /* 24 */:
            case Task.AUDIO_FOCUS_CHANGED /* 25 */:
            case 31:
            case 32:
            case 33:
            case 44:
            case 45:
            default:
                return false;
            case 22:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzn((zzdx) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzdx.CREATOR));
                break;
            case Task.PLAYQUEUE_UPDATED /* 23 */:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzk((zzdr) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzdr.CREATOR));
                break;
            case Task.SHUFFLE_NEXT /* 26 */:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzb((zzh) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzh.CREATOR));
                break;
            case Task.ENQUEUE_TRACK /* 27 */:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzL((zzhq) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzhq.CREATOR));
                break;
            case Task.UPDATE_TRACK /* 28 */:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzq((zzee) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzee.CREATOR));
                break;
            case 29:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzs((zzei) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzei.CREATOR));
                break;
            case 30:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzr((zzeg) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzeg.CREATOR));
                break;
            case 34:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzN((zzhu) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzhu.CREATOR));
                break;
            case 35:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzy((zzet) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzet.CREATOR));
                break;
            case 36:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzJ((zzhk) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzhk.CREATOR));
                break;
            case 37:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzt((zzej) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzej.CREATOR));
                break;
            case 38:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzP((zzch) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzch.CREATOR));
                break;
            case 39:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzD((zzfd) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzfd.CREATOR));
                break;
            case 40:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzc((zzp) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzp.CREATOR));
                break;
            case 41:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzl((zzdt) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzdt.CREATOR));
                break;
            case 42:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzm((zzdv) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzdv.CREATOR));
                break;
            case 43:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzF((zzfh) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzfh.CREATOR));
                break;
            case 46:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzd((zzu) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzu.CREATOR));
                break;
            case 47:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzE((zzff) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzff.CREATOR));
                break;
            case 48:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzA((zzex) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzex.CREATOR));
                break;
            case 49:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzH((zzfj) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzfj.CREATOR));
                break;
            case 50:
                com.google.android.gms.internal.wearable.zzc.zzb(parcel);
                zzz((zzev) com.google.android.gms.internal.wearable.zzc.zza(parcel, zzev.CREATOR));
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
