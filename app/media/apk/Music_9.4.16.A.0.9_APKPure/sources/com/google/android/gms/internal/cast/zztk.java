package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.List;
/* loaded from: classes.dex */
final class zztk implements zzwi {
    private final zztj zza;

    private zztk(zztj zztjVar) {
        byte[] bArr = zzud.zzb;
        this.zza = zztjVar;
        zztjVar.zza = this;
    }

    public static zztk zza(zztj zztjVar) {
        zztk zztkVar = zztjVar.zza;
        return zztkVar != null ? zztkVar : new zztk(zztjVar);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzA(int i, int i2) throws IOException {
        this.zza.zzs(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzB(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzty)) {
            if (!z) {
                while (i2 < list.size()) {
                    zztj zztjVar = this.zza;
                    int intValue = ((Integer) list.get(i2)).intValue();
                    zztjVar.zzs(i, (intValue >> 31) ^ (intValue + intValue));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += zztj.zzz((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                zztj zztjVar2 = this.zza;
                int intValue3 = ((Integer) list.get(i2)).intValue();
                zztjVar2.zzt((intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
            return;
        }
        zzty zztyVar = (zzty) list;
        if (!z) {
            while (i2 < zztyVar.size()) {
                zztj zztjVar3 = this.zza;
                int zze = zztyVar.zze(i2);
                zztjVar3.zzs(i, (zze >> 31) ^ (zze + zze));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zztyVar.size(); i6++) {
            int zze2 = zztyVar.zze(i6);
            i5 += zztj.zzz((zze2 >> 31) ^ (zze2 + zze2));
        }
        this.zza.zzt(i5);
        while (i2 < zztyVar.size()) {
            zztj zztjVar4 = this.zza;
            int zze3 = zztyVar.zze(i2);
            zztjVar4.zzt((zze3 >> 31) ^ (zze3 + zze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzC(int i, long j) throws IOException {
        this.zza.zzu(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzD(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzup)) {
            if (!z) {
                while (i2 < list.size()) {
                    zztj zztjVar = this.zza;
                    long longValue = ((Long) list.get(i2)).longValue();
                    zztjVar.zzu(i, (longValue >> 63) ^ (longValue + longValue));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long longValue2 = ((Long) list.get(i4)).longValue();
                i3 += zztj.zzA((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                zztj zztjVar2 = this.zza;
                long longValue3 = ((Long) list.get(i2)).longValue();
                zztjVar2.zzv((longValue3 >> 63) ^ (longValue3 + longValue3));
                i2++;
            }
            return;
        }
        zzup zzupVar = (zzup) list;
        if (!z) {
            while (i2 < zzupVar.size()) {
                zztj zztjVar3 = this.zza;
                long zze = zzupVar.zze(i2);
                zztjVar3.zzu(i, (zze >> 63) ^ (zze + zze));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzupVar.size(); i6++) {
            long zze2 = zzupVar.zze(i6);
            i5 += zztj.zzA((zze2 >> 63) ^ (zze2 + zze2));
        }
        this.zza.zzt(i5);
        while (i2 < zzupVar.size()) {
            zztj zztjVar4 = this.zza;
            long zze3 = zzupVar.zze(i2);
            zztjVar4.zzv((zze3 >> 63) ^ (zze3 + zze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzE(int i, String str) throws IOException {
        this.zza.zzp(i, str);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzF(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzum)) {
            while (i2 < list.size()) {
                this.zza.zzp(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzum zzumVar = (zzum) list;
        while (i2 < list.size()) {
            Object zza = zzumVar.zza();
            if (zza instanceof String) {
                this.zza.zzp(i, (String) zza);
            } else {
                this.zza.zze(i, (zztc) zza);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzG(int i, int i2) throws IOException {
        this.zza.zzs(i, i2);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzH(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzty)) {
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
                i3 += zztj.zzz(((Integer) list.get(i4)).intValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzt(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzty zztyVar = (zzty) list;
        if (!z) {
            while (i2 < zztyVar.size()) {
                this.zza.zzs(i, zztyVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zztyVar.size(); i6++) {
            i5 += zztj.zzz(zztyVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zztyVar.size()) {
            this.zza.zzt(zztyVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzI(int i, long j) throws IOException {
        this.zza.zzu(i, j);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzup)) {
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
                i3 += zztj.zzA(((Long) list.get(i4)).longValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzup zzupVar = (zzup) list;
        if (!z) {
            while (i2 < zzupVar.size()) {
                this.zza.zzu(i, zzupVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzupVar.size(); i6++) {
            i5 += zztj.zzA(zzupVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zzupVar.size()) {
            this.zza.zzv(zzupVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzb(int i, boolean z) throws IOException {
        this.zza.zzd(i, z);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzc(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzst)) {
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
        zzst zzstVar = (zzst) list;
        if (!z) {
            while (i2 < zzstVar.size()) {
                this.zza.zzd(i, zzstVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzstVar.size(); i6++) {
            zzstVar.zze(i6);
            i5++;
        }
        this.zza.zzt(i5);
        while (i2 < zzstVar.size()) {
            this.zza.zzb(zzstVar.zze(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzd(int i, zztc zztcVar) throws IOException {
        this.zza.zze(i, zztcVar);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zze(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zze(i, (zztc) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzf(int i, double d) throws IOException {
        this.zza.zzh(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzg(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zztl)) {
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
        zztl zztlVar = (zztl) list;
        if (!z) {
            while (i2 < zztlVar.size()) {
                this.zza.zzh(i, Double.doubleToRawLongBits(zztlVar.zze(i2)));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zztlVar.size(); i6++) {
            zztlVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzt(i5);
        while (i2 < zztlVar.size()) {
            this.zza.zzi(Double.doubleToRawLongBits(zztlVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzh(int i, int i2) throws IOException {
        this.zza.zzj(i, i2);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzi(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzty)) {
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
                i3 += zztj.zzA(((Integer) list.get(i4)).intValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzk(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzty zztyVar = (zzty) list;
        if (!z) {
            while (i2 < zztyVar.size()) {
                this.zza.zzj(i, zztyVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zztyVar.size(); i6++) {
            i5 += zztj.zzA(zztyVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zztyVar.size()) {
            this.zza.zzk(zztyVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzj(int i, int i2) throws IOException {
        this.zza.zzf(i, i2);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzk(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzty)) {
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
        zzty zztyVar = (zzty) list;
        if (!z) {
            while (i2 < zztyVar.size()) {
                this.zza.zzf(i, zztyVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zztyVar.size(); i6++) {
            zztyVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzt(i5);
        while (i2 < zztyVar.size()) {
            this.zza.zzg(zztyVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzl(int i, long j) throws IOException {
        this.zza.zzh(i, j);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzm(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzup)) {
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
        zzup zzupVar = (zzup) list;
        if (!z) {
            while (i2 < zzupVar.size()) {
                this.zza.zzh(i, zzupVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzupVar.size(); i6++) {
            zzupVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzt(i5);
        while (i2 < zzupVar.size()) {
            this.zza.zzi(zzupVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzn(int i, float f) throws IOException {
        this.zza.zzf(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzo(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzts)) {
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
        zzts zztsVar = (zzts) list;
        if (!z) {
            while (i2 < zztsVar.size()) {
                this.zza.zzf(i, Float.floatToRawIntBits(zztsVar.zze(i2)));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zztsVar.size(); i6++) {
            zztsVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzt(i5);
        while (i2 < zztsVar.size()) {
            this.zza.zzg(Float.floatToRawIntBits(zztsVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzp(int i, Object obj, zzvk zzvkVar) throws IOException {
        zztj zztjVar = this.zza;
        zztjVar.zzr(i, 3);
        zzvkVar.zzf((zzva) obj, zztjVar.zza);
        zztjVar.zzr(i, 4);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzq(int i, int i2) throws IOException {
        this.zza.zzj(i, i2);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzr(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzty)) {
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
                i3 += zztj.zzA(((Integer) list.get(i4)).intValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzk(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzty zztyVar = (zzty) list;
        if (!z) {
            while (i2 < zztyVar.size()) {
                this.zza.zzj(i, zztyVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zztyVar.size(); i6++) {
            i5 += zztj.zzA(zztyVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zztyVar.size()) {
            this.zza.zzk(zztyVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzs(int i, long j) throws IOException {
        this.zza.zzu(i, j);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzt(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzup)) {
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
                i3 += zztj.zzA(((Long) list.get(i4)).longValue());
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzup zzupVar = (zzup) list;
        if (!z) {
            while (i2 < zzupVar.size()) {
                this.zza.zzu(i, zzupVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzupVar.size(); i6++) {
            i5 += zztj.zzA(zzupVar.zze(i6));
        }
        this.zza.zzt(i5);
        while (i2 < zzupVar.size()) {
            this.zza.zzv(zzupVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzu(int i, Object obj, zzvk zzvkVar) throws IOException {
        this.zza.zzm(i, (zzva) obj, zzvkVar);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzv(int i, Object obj) throws IOException {
        if (obj instanceof zztc) {
            this.zza.zzo(i, (zztc) obj);
        } else {
            this.zza.zzn(i, (zzva) obj);
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzw(int i, int i2) throws IOException {
        this.zza.zzf(i, i2);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzx(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzty)) {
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
        zzty zztyVar = (zzty) list;
        if (!z) {
            while (i2 < zztyVar.size()) {
                this.zza.zzf(i, zztyVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zztyVar.size(); i6++) {
            zztyVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzt(i5);
        while (i2 < zztyVar.size()) {
            this.zza.zzg(zztyVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzy(int i, long j) throws IOException {
        this.zza.zzh(i, j);
    }

    @Override // com.google.android.gms.internal.cast.zzwi
    public final void zzz(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzup)) {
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
        zzup zzupVar = (zzup) list;
        if (!z) {
            while (i2 < zzupVar.size()) {
                this.zza.zzh(i, zzupVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzupVar.size(); i6++) {
            zzupVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzt(i5);
        while (i2 < zzupVar.size()) {
            this.zza.zzi(zzupVar.zze(i2));
            i2++;
        }
    }
}
