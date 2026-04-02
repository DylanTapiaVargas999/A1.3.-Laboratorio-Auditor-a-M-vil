package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzjq implements zzmg {
    private final zzjl zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzjq(zzjl zzjlVar) {
        zzjl zzjlVar2 = (zzjl) zzkk.zza(zzjlVar, "input");
        this.zza = zzjlVar2;
        zzjlVar2.zzc = this;
    }

    public static zzjq zza(zzjl zzjlVar) {
        zzjq zzjqVar = zzjlVar.zzc;
        return zzjqVar != null ? zzjqVar : new zzjq(zzjlVar);
    }

    private final <T> T zza(zzmj<T> zzmjVar, zzjv zzjvVar) throws IOException {
        T zza = zzmjVar.zza();
        zzc(zza, zzmjVar, zzjvVar);
        zzmjVar.zzd(zza);
        return zza;
    }

    private final Object zza(zznh zznhVar, Class<?> cls, zzjv zzjvVar) throws IOException {
        switch (zzjp.zza[zznhVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(zzs());
            case 2:
                return zzp();
            case 3:
                return Double.valueOf(zza());
            case 4:
                return Integer.valueOf(zze());
            case 5:
                return Integer.valueOf(zzf());
            case 6:
                return Long.valueOf(zzk());
            case 7:
                return Float.valueOf(zzb());
            case 8:
                return Integer.valueOf(zzg());
            case 9:
                return Long.valueOf(zzl());
            case 10:
                zzb(2);
                return zzb(zzmf.zza().zza((Class) cls), zzjvVar);
            case 11:
                return Integer.valueOf(zzh());
            case 12:
                return Long.valueOf(zzm());
            case 13:
                return Integer.valueOf(zzi());
            case 14:
                return Long.valueOf(zzn());
            case 15:
                return zzr();
            case 16:
                return Integer.valueOf(zzj());
            case 17:
                return Long.valueOf(zzo());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private final void zza(int i) throws IOException {
        if (this.zza.zzc() != i) {
            throw zzkq.zzi();
        }
    }

    private final void zza(List<String> list, boolean z) throws IOException {
        int zzi;
        int zzi2;
        if ((this.zzb & 7) != 2) {
            throw zzkq.zza();
        }
        if (!(list instanceof zzky) || z) {
            do {
                list.add(z ? zzr() : zzq());
                if (this.zza.zzu()) {
                    return;
                }
                zzi = this.zza.zzi();
            } while (zzi == this.zzb);
            this.zzd = zzi;
            return;
        }
        zzky zzkyVar = (zzky) list;
        do {
            zzkyVar.zza(zzp());
            if (this.zza.zzu()) {
                return;
            }
            zzi2 = this.zza.zzi();
        } while (zzi2 == this.zzb);
        this.zzd = zzi2;
    }

    private final <T> T zzb(zzmj<T> zzmjVar, zzjv zzjvVar) throws IOException {
        T zza = zzmjVar.zza();
        zzd(zza, zzmjVar, zzjvVar);
        zzmjVar.zzd(zza);
        return zza;
    }

    private final void zzb(int i) throws IOException {
        if ((this.zzb & 7) != i) {
            throw zzkq.zza();
        }
    }

    private static void zzc(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzkq.zzg();
        }
    }

    private final <T> void zzc(T t, zzmj<T> zzmjVar, zzjv zzjvVar) throws IOException {
        int i = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzmjVar.zza(t, this, zzjvVar);
            if (this.zzb == this.zzc) {
                return;
            }
            throw zzkq.zzg();
        } finally {
            this.zzc = i;
        }
    }

    private static void zzd(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzkq.zzg();
        }
    }

    private final <T> void zzd(T t, zzmj<T> zzmjVar, zzjv zzjvVar) throws IOException {
        zzjl zzjlVar;
        int zzj = this.zza.zzj();
        this.zza.zzt();
        int zzb = this.zza.zzb(zzj);
        this.zza.zza++;
        zzmjVar.zza(t, this, zzjvVar);
        this.zza.zzc(0);
        zzjlVar.zza--;
        this.zza.zzd(zzb);
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final double zza() throws IOException {
        zzb(1);
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final <T> void zza(T t, zzmj<T> zzmjVar, zzjv zzjvVar) throws IOException {
        zzb(3);
        zzc(t, zzmjVar, zzjvVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zza(List<Boolean> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzix)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Boolean.valueOf(this.zza.zzv()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Boolean.valueOf(this.zza.zzv()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
        }
        zzix zzixVar = (zzix) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzixVar.zza(this.zza.zzv());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzixVar.zza(this.zza.zzv());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzmg
    @Deprecated
    public final <T> void zza(List<T> list, zzmj<T> zzmjVar, zzjv zzjvVar) throws IOException {
        int zzi;
        int i = this.zzb;
        if ((i & 7) != 3) {
            throw zzkq.zza();
        }
        do {
            list.add(zza(zzmjVar, zzjvVar));
            if (this.zza.zzu() || this.zzd != 0) {
                return;
            }
            zzi = this.zza.zzi();
        } while (zzi == i);
        this.zzd = zzi;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
        r7.zza.zzd(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0065, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzmg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <K, V> void zza(java.util.Map<K, V> r8, com.google.android.gms.internal.measurement.zzli<K, V> r9, com.google.android.gms.internal.measurement.zzjv r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.zzb(r0)
            com.google.android.gms.internal.measurement.zzjl r1 = r7.zza
            int r1 = r1.zzj()
            com.google.android.gms.internal.measurement.zzjl r2 = r7.zza
            int r1 = r2.zzb(r1)
            K r2 = r9.zzb
            V r3 = r9.zzd
        L14:
            int r4 = r7.zzc()     // Catch: java.lang.Throwable -> L39
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5d
            com.google.android.gms.internal.measurement.zzjl r5 = r7.zza     // Catch: java.lang.Throwable -> L39
            boolean r5 = r5.zzu()     // Catch: java.lang.Throwable -> L39
            if (r5 != 0) goto L5d
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L48
            if (r4 == r0) goto L3b
            boolean r4 = r7.zzt()     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
            if (r4 == 0) goto L33
            goto L14
        L33:
            com.google.android.gms.internal.measurement.zzkq r4 = new com.google.android.gms.internal.measurement.zzkq     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
            throw r4     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
        L39:
            r8 = move-exception
            goto L66
        L3b:
            com.google.android.gms.internal.measurement.zznh r4 = r9.zzc     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
            V r5 = r9.zzd     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
            java.lang.Object r3 = r7.zza(r4, r5, r10)     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
            goto L14
        L48:
            com.google.android.gms.internal.measurement.zznh r4 = r9.zza     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
            r5 = 0
            java.lang.Object r2 = r7.zza(r4, r5, r5)     // Catch: java.lang.Throwable -> L39 com.google.android.gms.internal.measurement.zzkt -> L50
            goto L14
        L50:
            boolean r4 = r7.zzt()     // Catch: java.lang.Throwable -> L39
            if (r4 == 0) goto L57
            goto L14
        L57:
            com.google.android.gms.internal.measurement.zzkq r8 = new com.google.android.gms.internal.measurement.zzkq     // Catch: java.lang.Throwable -> L39
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L39
            throw r8     // Catch: java.lang.Throwable -> L39
        L5d:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L39
            com.google.android.gms.internal.measurement.zzjl r8 = r7.zza
            r8.zzd(r1)
            return
        L66:
            com.google.android.gms.internal.measurement.zzjl r9 = r7.zza
            r9.zzd(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjq.zza(java.util.Map, com.google.android.gms.internal.measurement.zzli, com.google.android.gms.internal.measurement.zzjv):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final float zzb() throws IOException {
        zzb(5);
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final <T> void zzb(T t, zzmj<T> zzmjVar, zzjv zzjvVar) throws IOException {
        zzb(2);
        zzd(t, zzmjVar, zzjvVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzb(List<zziz> list) throws IOException {
        int zzi;
        if ((this.zzb & 7) != 2) {
            throw zzkq.zza();
        }
        do {
            list.add(zzp());
            if (this.zza.zzu()) {
                return;
            }
            zzi = this.zza.zzi();
        } while (zzi == this.zzb);
        this.zzd = zzi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzmg
    public final <T> void zzb(List<T> list, zzmj<T> zzmjVar, zzjv zzjvVar) throws IOException {
        int zzi;
        int i = this.zzb;
        if ((i & 7) != 2) {
            throw zzkq.zza();
        }
        do {
            list.add(zzb(zzmjVar, zzjvVar));
            if (this.zza.zzu() || this.zzd != 0) {
                return;
            }
            zzi = this.zza.zzi();
        } while (zzi == i);
        this.zzd = zzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final int zzc() throws IOException {
        int i = this.zzd;
        if (i != 0) {
            this.zzb = i;
            this.zzd = 0;
        } else {
            this.zzb = this.zza.zzi();
        }
        int i2 = this.zzb;
        if (i2 == 0 || i2 == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzc(List<Double> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzjt)) {
            int i = this.zzb & 7;
            if (i == 1) {
                do {
                    list.add(Double.valueOf(this.zza.zza()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzj = this.zza.zzj();
                zzd(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Double.valueOf(this.zza.zza()));
                } while (this.zza.zzc() < zzc);
                return;
            }
        }
        zzjt zzjtVar = (zzjt) list;
        int i2 = this.zzb & 7;
        if (i2 == 1) {
            do {
                zzjtVar.zza(this.zza.zza());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzj2 = this.zza.zzj();
            zzd(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzjtVar.zza(this.zza.zza());
            } while (this.zza.zzc() < zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzd(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzkl)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzd()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Integer.valueOf(this.zza.zzd()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
        }
        zzkl zzklVar = (zzkl) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzklVar.zzd(this.zza.zzd());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzklVar.zzd(this.zza.zzd());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final int zze() throws IOException {
        zzb(0);
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zze(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzkl)) {
            int i = this.zzb & 7;
            if (i == 2) {
                int zzj = this.zza.zzj();
                zzc(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Integer.valueOf(this.zza.zze()));
                } while (this.zza.zzc() < zzc);
                return;
            } else if (i != 5) {
                throw zzkq.zza();
            } else {
                do {
                    list.add(Integer.valueOf(this.zza.zze()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
        }
        zzkl zzklVar = (zzkl) list;
        int i2 = this.zzb & 7;
        if (i2 == 2) {
            int zzj2 = this.zza.zzj();
            zzc(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzklVar.zzd(this.zza.zze());
            } while (this.zza.zzc() < zzc2);
        } else if (i2 != 5) {
            throw zzkq.zza();
        } else {
            do {
                zzklVar.zzd(this.zza.zze());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final int zzf() throws IOException {
        zzb(5);
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzf(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzlc)) {
            int i = this.zzb & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.zza.zzk()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzj = this.zza.zzj();
                zzd(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Long.valueOf(this.zza.zzk()));
                } while (this.zza.zzc() < zzc);
                return;
            }
        }
        zzlc zzlcVar = (zzlc) list;
        int i2 = this.zzb & 7;
        if (i2 == 1) {
            do {
                zzlcVar.zza(this.zza.zzk());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzj2 = this.zza.zzj();
            zzd(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzlcVar.zza(this.zza.zzk());
            } while (this.zza.zzc() < zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final int zzg() throws IOException {
        zzb(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzg(List<Float> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzkh)) {
            int i = this.zzb & 7;
            if (i == 2) {
                int zzj = this.zza.zzj();
                zzc(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Float.valueOf(this.zza.zzb()));
                } while (this.zza.zzc() < zzc);
                return;
            } else if (i != 5) {
                throw zzkq.zza();
            } else {
                do {
                    list.add(Float.valueOf(this.zza.zzb()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
        }
        zzkh zzkhVar = (zzkh) list;
        int i2 = this.zzb & 7;
        if (i2 == 2) {
            int zzj2 = this.zza.zzj();
            zzc(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzkhVar.zza(this.zza.zzb());
            } while (this.zza.zzc() < zzc2);
        } else if (i2 != 5) {
            throw zzkq.zza();
        } else {
            do {
                zzkhVar.zza(this.zza.zzb());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final int zzh() throws IOException {
        zzb(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzh(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzkl)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzf()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Integer.valueOf(this.zza.zzf()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
        }
        zzkl zzklVar = (zzkl) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzklVar.zzd(this.zza.zzf());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzklVar.zzd(this.zza.zzf());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final int zzi() throws IOException {
        zzb(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzi(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzlc)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzl()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Long.valueOf(this.zza.zzl()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
        }
        zzlc zzlcVar = (zzlc) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzlcVar.zza(this.zza.zzl());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzlcVar.zza(this.zza.zzl());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final int zzj() throws IOException {
        zzb(0);
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzj(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzkl)) {
            int i = this.zzb & 7;
            if (i == 2) {
                int zzj = this.zza.zzj();
                zzc(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                } while (this.zza.zzc() < zzc);
                return;
            } else if (i != 5) {
                throw zzkq.zza();
            } else {
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
        }
        zzkl zzklVar = (zzkl) list;
        int i2 = this.zzb & 7;
        if (i2 == 2) {
            int zzj2 = this.zza.zzj();
            zzc(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzklVar.zzd(this.zza.zzg());
            } while (this.zza.zzc() < zzc2);
        } else if (i2 != 5) {
            throw zzkq.zza();
        } else {
            do {
                zzklVar.zzd(this.zza.zzg());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final long zzk() throws IOException {
        zzb(1);
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzk(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzlc)) {
            int i = this.zzb & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.zza.zzn()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzj = this.zza.zzj();
                zzd(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Long.valueOf(this.zza.zzn()));
                } while (this.zza.zzc() < zzc);
                return;
            }
        }
        zzlc zzlcVar = (zzlc) list;
        int i2 = this.zzb & 7;
        if (i2 == 1) {
            do {
                zzlcVar.zza(this.zza.zzn());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzj2 = this.zza.zzj();
            zzd(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzlcVar.zza(this.zza.zzn());
            } while (this.zza.zzc() < zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final long zzl() throws IOException {
        zzb(0);
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzl(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzkl)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzh()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Integer.valueOf(this.zza.zzh()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
        }
        zzkl zzklVar = (zzkl) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzklVar.zzd(this.zza.zzh());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzklVar.zzd(this.zza.zzh());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final long zzm() throws IOException {
        zzb(1);
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzm(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzlc)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzo()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Long.valueOf(this.zza.zzo()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
        }
        zzlc zzlcVar = (zzlc) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzlcVar.zza(this.zza.zzo());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzlcVar.zza(this.zza.zzo());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final long zzn() throws IOException {
        zzb(0);
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzn(List<String> list) throws IOException {
        zza(list, false);
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final long zzo() throws IOException {
        zzb(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzo(List<String> list) throws IOException {
        zza(list, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final zziz zzp() throws IOException {
        zzb(2);
        return this.zza.zzq();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzp(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzkl)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzj()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Integer.valueOf(this.zza.zzj()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
        }
        zzkl zzklVar = (zzkl) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzklVar.zzd(this.zza.zzj());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzklVar.zzd(this.zza.zzj());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final String zzq() throws IOException {
        zzb(2);
        return this.zza.zzr();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final void zzq(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzlc)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzp()));
                    if (this.zza.zzu()) {
                        return;
                    }
                    zzi = this.zza.zzi();
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            } else if (i != 2) {
                throw zzkq.zza();
            } else {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Long.valueOf(this.zza.zzp()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
        }
        zzlc zzlcVar = (zzlc) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzlcVar.zza(this.zza.zzp());
                if (this.zza.zzu()) {
                    return;
                }
                zzi2 = this.zza.zzi();
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
        } else if (i2 != 2) {
            throw zzkq.zza();
        } else {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzlcVar.zza(this.zza.zzp());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final String zzr() throws IOException {
        zzb(2);
        return this.zza.zzs();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final boolean zzs() throws IOException {
        zzb(0);
        return this.zza.zzv();
    }

    @Override // com.google.android.gms.internal.measurement.zzmg
    public final boolean zzt() throws IOException {
        int i;
        if (this.zza.zzu() || (i = this.zzb) == this.zzc) {
            return false;
        }
        return this.zza.zze(i);
    }
}
