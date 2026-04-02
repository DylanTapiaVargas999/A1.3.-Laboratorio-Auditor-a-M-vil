package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.List;
/* loaded from: classes.dex */
final class zzzj implements zzaez {
    private final zzzi zza;

    private zzzj(zzzi zzziVar) {
        byte[] bArr = zzaco.zzb;
        this.zza = zzziVar;
        zzziVar.zze = this;
    }

    public static zzzj zza(zzzi zzziVar) {
        zzzj zzzjVar = zzziVar.zze;
        return zzzjVar != null ? zzzjVar : new zzzj(zzziVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzada)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzk(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzada zzadaVar = (zzada) list;
        if (!z) {
            while (i2 < zzadaVar.size()) {
                this.zza.zzj(i, zzadaVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzadaVar.size(); i6++) {
            zzadaVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzu(i5);
        while (i2 < zzadaVar.size()) {
            this.zza.zzk(zzadaVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzB(int i, int i2) throws IOException {
        this.zza.zzt(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzacg)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzzi zzziVar = this.zza;
                    int intValue = ((Integer) list.get(i2)).intValue();
                    zzziVar.zzt(i, (intValue >> 31) ^ (intValue + intValue));
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += zzzi.zzC((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                zzzi zzziVar2 = this.zza;
                int intValue3 = ((Integer) list.get(i2)).intValue();
                zzziVar2.zzu((intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
            return;
        }
        zzacg zzacgVar = (zzacg) list;
        if (!z) {
            while (i2 < zzacgVar.size()) {
                zzzi zzziVar3 = this.zza;
                int zze = zzacgVar.zze(i2);
                zzziVar3.zzt(i, (zze >> 31) ^ (zze + zze));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzacgVar.size(); i6++) {
            int zze2 = zzacgVar.zze(i6);
            i5 += zzzi.zzC((zze2 >> 31) ^ (zze2 + zze2));
        }
        this.zza.zzu(i5);
        while (i2 < zzacgVar.size()) {
            zzzi zzziVar4 = this.zza;
            int zze3 = zzacgVar.zze(i2);
            zzziVar4.zzu((zze3 >> 31) ^ (zze3 + zze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzD(int i, long j) throws IOException {
        this.zza.zzv(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzada)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzzi zzziVar = this.zza;
                    long longValue = ((Long) list.get(i2)).longValue();
                    zzziVar.zzv(i, (longValue >> 63) ^ (longValue + longValue));
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long longValue2 = ((Long) list.get(i4)).longValue();
                i3 += zzzi.zzD((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                zzzi zzziVar2 = this.zza;
                long longValue3 = ((Long) list.get(i2)).longValue();
                zzziVar2.zzw((longValue3 >> 63) ^ (longValue3 + longValue3));
                i2++;
            }
            return;
        }
        zzada zzadaVar = (zzada) list;
        if (!z) {
            while (i2 < zzadaVar.size()) {
                zzzi zzziVar3 = this.zza;
                long zze = zzadaVar.zze(i2);
                zzziVar3.zzv(i, (zze >> 63) ^ (zze + zze));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzadaVar.size(); i6++) {
            long zze2 = zzadaVar.zze(i6);
            i5 += zzzi.zzD((zze2 >> 63) ^ (zze2 + zze2));
        }
        this.zza.zzu(i5);
        while (i2 < zzadaVar.size()) {
            zzzi zzziVar4 = this.zza;
            long zze3 = zzadaVar.zze(i2);
            zzziVar4.zzw((zze3 >> 63) ^ (zze3 + zze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    @Deprecated
    public final void zzF(int i) throws IOException {
        this.zza.zzs(i, 3);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzG(int i, String str) throws IOException {
        this.zza.zzq(i, str);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzH(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzacx)) {
            while (i2 < list.size()) {
                this.zza.zzq(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzacx zzacxVar = (zzacx) list;
        while (i2 < list.size()) {
            Object zzb = zzacxVar.zzb();
            if (zzb instanceof String) {
                this.zza.zzq(i, (String) zzb);
            } else {
                this.zza.zzL(i, (zzyx) zzb);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzI(int i, int i2) throws IOException {
        this.zza.zzt(i, i2);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzacg)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzt(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzzi.zzC(((Integer) list.get(i4)).intValue());
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzu(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzacg zzacgVar = (zzacg) list;
        if (!z) {
            while (i2 < zzacgVar.size()) {
                this.zza.zzt(i, zzacgVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzacgVar.size(); i6++) {
            i5 += zzzi.zzC(zzacgVar.zze(i6));
        }
        this.zza.zzu(i5);
        while (i2 < zzacgVar.size()) {
            this.zza.zzu(zzacgVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzK(int i, long j) throws IOException {
        this.zza.zzv(i, j);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzada)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzv(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzzi.zzD(((Long) list.get(i4)).longValue());
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzada zzadaVar = (zzada) list;
        if (!z) {
            while (i2 < zzadaVar.size()) {
                this.zza.zzv(i, zzadaVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzadaVar.size(); i6++) {
            i5 += zzzi.zzD(zzadaVar.zze(i6));
        }
        this.zza.zzu(i5);
        while (i2 < zzadaVar.size()) {
            this.zza.zzw(zzadaVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzb(int i, boolean z) throws IOException {
        this.zza.zzK(i, z);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzc(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzyo)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzK(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).booleanValue();
                i3++;
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzJ(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzyo zzyoVar = (zzyo) list;
        if (!z) {
            while (i2 < zzyoVar.size()) {
                this.zza.zzK(i, zzyoVar.zzf(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzyoVar.size(); i6++) {
            zzyoVar.zzf(i6);
            i5++;
        }
        this.zza.zzu(i5);
        while (i2 < zzyoVar.size()) {
            this.zza.zzJ(zzyoVar.zzf(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzd(int i, zzyx zzyxVar) throws IOException {
        this.zza.zzL(i, zzyxVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zze(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zzL(i, (zzyx) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzf(int i, double d) throws IOException {
        this.zza.zzj(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzg(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzabn)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).doubleValue();
                i3 += 8;
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzk(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzabn zzabnVar = (zzabn) list;
        if (!z) {
            while (i2 < zzabnVar.size()) {
                this.zza.zzj(i, Double.doubleToRawLongBits(zzabnVar.zze(i2)));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzabnVar.size(); i6++) {
            zzabnVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzu(i5);
        while (i2 < zzabnVar.size()) {
            this.zza.zzk(Double.doubleToRawLongBits(zzabnVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    @Deprecated
    public final void zzh(int i) throws IOException {
        this.zza.zzs(i, 4);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzl(i, i2);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzj(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzacg)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzl(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzzi.zzD(((Integer) list.get(i4)).intValue());
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzacg zzacgVar = (zzacg) list;
        if (!z) {
            while (i2 < zzacgVar.size()) {
                this.zza.zzl(i, zzacgVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzacgVar.size(); i6++) {
            i5 += zzzi.zzD(zzacgVar.zze(i6));
        }
        this.zza.zzu(i5);
        while (i2 < zzacgVar.size()) {
            this.zza.zzm(zzacgVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzk(int i, int i2) throws IOException {
        this.zza.zzh(i, i2);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzl(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzacg)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzi(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzacg zzacgVar = (zzacg) list;
        if (!z) {
            while (i2 < zzacgVar.size()) {
                this.zza.zzh(i, zzacgVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzacgVar.size(); i6++) {
            zzacgVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzu(i5);
        while (i2 < zzacgVar.size()) {
            this.zza.zzi(zzacgVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzm(int i, long j) throws IOException {
        this.zza.zzj(i, j);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzn(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzada)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzk(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzada zzadaVar = (zzada) list;
        if (!z) {
            while (i2 < zzadaVar.size()) {
                this.zza.zzj(i, zzadaVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzadaVar.size(); i6++) {
            zzadaVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzu(i5);
        while (i2 < zzadaVar.size()) {
            this.zza.zzk(zzadaVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzo(int i, float f) throws IOException {
        this.zza.zzh(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzp(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzabx)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).floatValue();
                i3 += 4;
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzi(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzabx zzabxVar = (zzabx) list;
        if (!z) {
            while (i2 < zzabxVar.size()) {
                this.zza.zzh(i, Float.floatToRawIntBits(zzabxVar.zze(i2)));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzabxVar.size(); i6++) {
            zzabxVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzu(i5);
        while (i2 < zzabxVar.size()) {
            this.zza.zzi(Float.floatToRawIntBits(zzabxVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzq(int i, Object obj, zzadx zzadxVar) throws IOException {
        zzzi zzziVar = this.zza;
        zzziVar.zzs(i, 3);
        zzadxVar.zzj((zzadl) obj, zzziVar.zze);
        zzziVar.zzs(i, 4);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzr(int i, int i2) throws IOException {
        this.zza.zzl(i, i2);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzs(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzacg)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzl(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzzi.zzD(((Integer) list.get(i4)).intValue());
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzacg zzacgVar = (zzacg) list;
        if (!z) {
            while (i2 < zzacgVar.size()) {
                this.zza.zzl(i, zzacgVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzacgVar.size(); i6++) {
            i5 += zzzi.zzD(zzacgVar.zze(i6));
        }
        this.zza.zzu(i5);
        while (i2 < zzacgVar.size()) {
            this.zza.zzm(zzacgVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzt(int i, long j) throws IOException {
        this.zza.zzv(i, j);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzu(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzada)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzv(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzzi.zzD(((Long) list.get(i4)).longValue());
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzada zzadaVar = (zzada) list;
        if (!z) {
            while (i2 < zzadaVar.size()) {
                this.zza.zzv(i, zzadaVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzadaVar.size(); i6++) {
            i5 += zzzi.zzD(zzadaVar.zze(i6));
        }
        this.zza.zzu(i5);
        while (i2 < zzadaVar.size()) {
            this.zza.zzw(zzadaVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzv(int i, Object obj, zzadx zzadxVar) throws IOException {
        this.zza.zzn(i, (zzadl) obj, zzadxVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzw(int i, Object obj) throws IOException {
        if (obj instanceof zzyx) {
            this.zza.zzp(i, (zzyx) obj);
        } else {
            this.zza.zzo(i, (zzadl) obj);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzx(int i, int i2) throws IOException {
        this.zza.zzh(i, i2);
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzacg)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            this.zza.zzu(i3);
            while (i2 < list.size()) {
                this.zza.zzi(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzacg zzacgVar = (zzacg) list;
        if (!z) {
            while (i2 < zzacgVar.size()) {
                this.zza.zzh(i, zzacgVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzacgVar.size(); i6++) {
            zzacgVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzu(i5);
        while (i2 < zzacgVar.size()) {
            this.zza.zzi(zzacgVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzaez
    public final void zzz(int i, long j) throws IOException {
        this.zza.zzj(i, j);
    }
}
