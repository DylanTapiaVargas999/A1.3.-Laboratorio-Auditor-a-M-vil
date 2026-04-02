package com.google.android.gms.internal.wearable;

import java.io.IOException;
import java.util.List;
/* loaded from: classes.dex */
final class zzbx implements zzfc {
    private final zzbw zza;

    private zzbx(zzbw zzbwVar) {
        byte[] bArr = zzcv.zzb;
        this.zza = zzbwVar;
        zzbwVar.zza = this;
    }

    public static zzbx zza(zzbw zzbwVar) {
        zzbx zzbxVar = zzbwVar.zza;
        return zzbxVar != null ? zzbxVar : new zzbx(zzbwVar);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzi(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzdh zzdhVar = (zzdh) list;
        if (!z) {
            while (i2 < zzdhVar.size()) {
                this.zza.zzh(i, zzdhVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzdhVar.size(); i6++) {
            zzdhVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzt(i5);
        while (i2 < zzdhVar.size()) {
            this.zza.zzi(zzdhVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzB(int i, int i2) throws IOException {
        this.zza.zzs(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcp)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzbw zzbwVar = this.zza;
                    int intValue = ((Integer) list.get(i2)).intValue();
                    zzbwVar.zzs(i, (intValue >> 31) ^ (intValue + intValue));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += zzbw.zzz((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                zzbw zzbwVar2 = this.zza;
                int intValue3 = ((Integer) list.get(i2)).intValue();
                zzbwVar2.zzt((intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
            return;
        }
        zzcp zzcpVar = (zzcp) list;
        if (!z) {
            while (i2 < zzcpVar.size()) {
                zzbw zzbwVar3 = this.zza;
                int zze = zzcpVar.zze(i2);
                zzbwVar3.zzs(i, (zze >> 31) ^ (zze + zze));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzcpVar.size(); i6++) {
            int zze2 = zzcpVar.zze(i6);
            i5 += zzbw.zzz((zze2 >> 31) ^ (zze2 + zze2));
        }
        this.zza.zzt(i5);
        while (i2 < zzcpVar.size()) {
            zzbw zzbwVar4 = this.zza;
            int zze3 = zzcpVar.zze(i2);
            zzbwVar4.zzt((zze3 >> 31) ^ (zze3 + zze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzD(int i, long j) throws IOException {
        this.zza.zzu(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdh)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzbw zzbwVar = this.zza;
                    long longValue = ((Long) list.get(i2)).longValue();
                    zzbwVar.zzu(i, (longValue >> 63) ^ (longValue + longValue));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long longValue2 = ((Long) list.get(i4)).longValue();
                i3 += zzbw.zzA((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                zzbw zzbwVar2 = this.zza;
                long longValue3 = ((Long) list.get(i2)).longValue();
                zzbwVar2.zzv((longValue3 >> 63) ^ (longValue3 + longValue3));
                i2++;
            }
            return;
        }
        zzdh zzdhVar = (zzdh) list;
        if (!z) {
            while (i2 < zzdhVar.size()) {
                zzbw zzbwVar3 = this.zza;
                long zze = zzdhVar.zze(i2);
                zzbwVar3.zzu(i, (zze >> 63) ^ (zze + zze));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzdhVar.size(); i6++) {
            long zze2 = zzdhVar.zze(i6);
            i5 += zzbw.zzA((zze2 >> 63) ^ (zze2 + zze2));
        }
        this.zza.zzt(i5);
        while (i2 < zzdhVar.size()) {
            zzbw zzbwVar4 = this.zza;
            long zze3 = zzdhVar.zze(i2);
            zzbwVar4.zzv((zze3 >> 63) ^ (zze3 + zze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    @Deprecated
    public final void zzF(int i) throws IOException {
        this.zza.zzr(i, 3);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzG(int i, String str) throws IOException {
        this.zza.zzp(i, str);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzH(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzde)) {
            while (i2 < list.size()) {
                this.zza.zzp(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzde zzdeVar = (zzde) list;
        while (i2 < list.size()) {
            Object zzc = zzdeVar.zzc();
            if (zzc instanceof String) {
                this.zza.zzp(i, (String) zzc);
            } else {
                this.zza.zze(i, (zzbp) zzc);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzI(int i, int i2) throws IOException {
        this.zza.zzs(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcp)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzs(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzbw.zzz(((Integer) list.get(i4)).intValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzt(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcp zzcpVar = (zzcp) list;
        if (!z) {
            while (i2 < zzcpVar.size()) {
                this.zza.zzs(i, zzcpVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzcpVar.size(); i6++) {
            i5 += zzbw.zzz(zzcpVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zzcpVar.size()) {
            this.zza.zzt(zzcpVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzK(int i, long j) throws IOException {
        this.zza.zzu(i, j);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzu(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzbw.zzA(((Long) list.get(i4)).longValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzdh zzdhVar = (zzdh) list;
        if (!z) {
            while (i2 < zzdhVar.size()) {
                this.zza.zzu(i, zzdhVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzdhVar.size(); i6++) {
            i5 += zzbw.zzA(zzdhVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zzdhVar.size()) {
            this.zza.zzv(zzdhVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzb(int i, boolean z) throws IOException {
        this.zza.zzd(i, z);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzc(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzbg)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).booleanValue();
                i3++;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzb(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzbg zzbgVar = (zzbg) list;
        if (!z) {
            while (i2 < zzbgVar.size()) {
                this.zza.zzd(i, zzbgVar.zzf(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzbgVar.size(); i6++) {
            zzbgVar.zzf(i6);
            i5++;
        }
        this.zza.zzt(i5);
        while (i2 < zzbgVar.size()) {
            this.zza.zzb(zzbgVar.zzf(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzd(int i, zzbp zzbpVar) throws IOException {
        this.zza.zze(i, zzbpVar);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zze(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zze(i, (zzbp) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzf(int i, double d) throws IOException {
        this.zza.zzh(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzg(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzby)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).doubleValue();
                i3 += 8;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzi(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzby zzbyVar = (zzby) list;
        if (!z) {
            while (i2 < zzbyVar.size()) {
                this.zza.zzh(i, Double.doubleToRawLongBits(zzbyVar.zze(i2)));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzbyVar.size(); i6++) {
            zzbyVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzt(i5);
        while (i2 < zzbyVar.size()) {
            this.zza.zzi(Double.doubleToRawLongBits(zzbyVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    @Deprecated
    public final void zzh(int i) throws IOException {
        this.zza.zzr(i, 4);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzj(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzj(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcp)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzbw.zzA(((Integer) list.get(i4)).intValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzk(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcp zzcpVar = (zzcp) list;
        if (!z) {
            while (i2 < zzcpVar.size()) {
                this.zza.zzj(i, zzcpVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzcpVar.size(); i6++) {
            i5 += zzbw.zzA(zzcpVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zzcpVar.size()) {
            this.zza.zzk(zzcpVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzk(int i, int i2) throws IOException {
        this.zza.zzf(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzl(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcp)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzg(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcp zzcpVar = (zzcp) list;
        if (!z) {
            while (i2 < zzcpVar.size()) {
                this.zza.zzf(i, zzcpVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzcpVar.size(); i6++) {
            zzcpVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzt(i5);
        while (i2 < zzcpVar.size()) {
            this.zza.zzg(zzcpVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzm(int i, long j) throws IOException {
        this.zza.zzh(i, j);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzn(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzi(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzdh zzdhVar = (zzdh) list;
        if (!z) {
            while (i2 < zzdhVar.size()) {
                this.zza.zzh(i, zzdhVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzdhVar.size(); i6++) {
            zzdhVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzt(i5);
        while (i2 < zzdhVar.size()) {
            this.zza.zzi(zzdhVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzo(int i, float f) throws IOException {
        this.zza.zzf(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzp(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzci)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).floatValue();
                i3 += 4;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzg(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzci zzciVar = (zzci) list;
        if (!z) {
            while (i2 < zzciVar.size()) {
                this.zza.zzf(i, Float.floatToRawIntBits(zzciVar.zze(i2)));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzciVar.size(); i6++) {
            zzciVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzt(i5);
        while (i2 < zzciVar.size()) {
            this.zza.zzg(Float.floatToRawIntBits(zzciVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzq(int i, Object obj, zzed zzedVar) throws IOException {
        zzbw zzbwVar = this.zza;
        zzbwVar.zzr(i, 3);
        zzedVar.zzi((zzds) obj, zzbwVar.zza);
        zzbwVar.zzr(i, 4);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzr(int i, int i2) throws IOException {
        this.zza.zzj(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzs(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcp)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzbw.zzA(((Integer) list.get(i4)).intValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzk(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcp zzcpVar = (zzcp) list;
        if (!z) {
            while (i2 < zzcpVar.size()) {
                this.zza.zzj(i, zzcpVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzcpVar.size(); i6++) {
            i5 += zzbw.zzA(zzcpVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zzcpVar.size()) {
            this.zza.zzk(zzcpVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzt(int i, long j) throws IOException {
        this.zza.zzu(i, j);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzu(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzdh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzu(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzbw.zzA(((Long) list.get(i4)).longValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzdh zzdhVar = (zzdh) list;
        if (!z) {
            while (i2 < zzdhVar.size()) {
                this.zza.zzu(i, zzdhVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzdhVar.size(); i6++) {
            i5 += zzbw.zzA(zzdhVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zzdhVar.size()) {
            this.zza.zzv(zzdhVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzv(int i, Object obj, zzed zzedVar) throws IOException {
        this.zza.zzm(i, (zzds) obj, zzedVar);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzw(int i, Object obj) throws IOException {
        if (obj instanceof zzbp) {
            this.zza.zzo(i, (zzbp) obj);
        } else {
            this.zza.zzn(i, (zzds) obj);
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzx(int i, int i2) throws IOException {
        this.zza.zzf(i, i2);
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzcp)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzg(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzcp zzcpVar = (zzcp) list;
        if (!z) {
            while (i2 < zzcpVar.size()) {
                this.zza.zzf(i, zzcpVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzcpVar.size(); i6++) {
            zzcpVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzt(i5);
        while (i2 < zzcpVar.size()) {
            this.zza.zzg(zzcpVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.wearable.zzfc
    public final void zzz(int i, long j) throws IOException {
        this.zza.zzh(i, j);
    }
}
