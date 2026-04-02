package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.sonyericsson.music.proxyservice.worker.Task;
import java.util.List;
/* loaded from: classes.dex */
public abstract class zzgj extends com.google.android.gms.internal.measurement.zzbx implements zzgk {
    public zzgj() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbx
    protected final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) {
        List zza;
        zzgq zzgqVar = null;
        zzgl zzglVar = null;
        switch (i) {
            case 1:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza((zzbj) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzbj.CREATOR), (zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza((zzpy) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzpy.CREATOR), (zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case Task.PLAYQUEUE_UPDATED /* 23 */:
            case Task.UPDATE_TRACK /* 28 */:
            default:
                return false;
            case 4:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zzd((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case 5:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza((zzbj) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzbj.CREATOR), readString, readString2);
                parcel2.writeNoException();
                return true;
            case 6:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zzh((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case 7:
                boolean zzc = com.google.android.gms.internal.measurement.zzbw.zzc(parcel);
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza = zza((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR), zzc);
                parcel2.writeNoException();
                parcel2.writeTypedList(zza);
                return true;
            case 9:
                String readString3 = parcel.readString();
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                byte[] zza2 = zza((zzbj) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzbj.CREATOR), readString3);
                parcel2.writeNoException();
                parcel2.writeByteArray(zza2);
                return true;
            case 10:
                long readLong = parcel.readLong();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza(readLong, readString4, readString5, readString6);
                parcel2.writeNoException();
                return true;
            case 11:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                String zzb = zzb((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(zzb);
                return true;
            case 12:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza((zzai) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzai.CREATOR), (zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza((zzai) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzai.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza = zza(parcel.readString(), parcel.readString(), com.google.android.gms.internal.measurement.zzbw.zzc(parcel), (zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(zza);
                return true;
            case 15:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                String readString9 = parcel.readString();
                boolean zzc2 = com.google.android.gms.internal.measurement.zzbw.zzc(parcel);
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza = zza(readString7, readString8, readString9, zzc2);
                parcel2.writeNoException();
                parcel2.writeTypedList(zza);
                return true;
            case 16:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza = zza(parcel.readString(), parcel.readString(), (zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(zza);
                return true;
            case 17:
                String readString10 = parcel.readString();
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza = zza(readString10, readString11, readString12);
                parcel2.writeNoException();
                parcel2.writeTypedList(zza);
                return true;
            case 18:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zze((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case 19:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza((Bundle) com.google.android.gms.internal.measurement.zzbw.zza(parcel, Bundle.CREATOR), (zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case 20:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zzf((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case 21:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zzan zza3 = zza((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel2, zza3);
                return true;
            case Task.RELEASE_PLAYER /* 24 */:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza = zza((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR), (Bundle) com.google.android.gms.internal.measurement.zzbw.zza(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(zza);
                return true;
            case Task.AUDIO_FOCUS_CHANGED /* 25 */:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zzi((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case Task.SHUFFLE_NEXT /* 26 */:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zzg((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case Task.ENQUEUE_TRACK /* 27 */:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zzc((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR));
                parcel2.writeNoException();
                return true;
            case 29:
                zzq zzqVar = (zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR);
                zzpb zzpbVar = (zzpb) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzpb.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    zzgqVar = queryLocalInterface instanceof zzgq ? (zzgq) queryLocalInterface : new zzgs(readStrongBinder);
                }
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza(zzqVar, zzpbVar, zzgqVar);
                parcel2.writeNoException();
                return true;
            case 30:
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza((zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR), (zzag) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzag.CREATOR));
                parcel2.writeNoException();
                return true;
            case 31:
                zzq zzqVar2 = (zzq) com.google.android.gms.internal.measurement.zzbw.zza(parcel, zzq.CREATOR);
                Bundle bundle = (Bundle) com.google.android.gms.internal.measurement.zzbw.zza(parcel, Bundle.CREATOR);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    zzglVar = queryLocalInterface2 instanceof zzgl ? (zzgl) queryLocalInterface2 : new zzgn(readStrongBinder2);
                }
                com.google.android.gms.internal.measurement.zzbw.zzb(parcel);
                zza(zzqVar2, bundle, zzglVar);
                parcel2.writeNoException();
                return true;
        }
    }
}
