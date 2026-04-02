package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class zzlx<T> implements zzmj<T> {
    private final zzlr zza;
    private final zzmz<?, ?> zzb;
    private final boolean zzc;
    private final zzjx<?> zzd;

    private zzlx(zzmz<?, ?> zzmzVar, zzjx<?> zzjxVar, zzlr zzlrVar) {
        this.zzb = zzmzVar;
        this.zzc = zzjxVar.zza(zzlrVar);
        this.zzd = zzjxVar;
        this.zza = zzlrVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> zzlx<T> zza(zzmz<?, ?> zzmzVar, zzjx<?> zzjxVar, zzlr zzlrVar) {
        return new zzlx<>(zzmzVar, zzjxVar, zzlrVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final int zza(T t) {
        zzmz<?, ?> zzmzVar = this.zzb;
        int zzb = zzmzVar.zzb(zzmzVar.zzd(t));
        return this.zzc ? zzb + this.zzd.zza(t).zza() : zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final T zza() {
        zzlr zzlrVar = this.zza;
        return zzlrVar instanceof zzki ? (T) ((zzki) zzlrVar).zzci() : (T) zzlrVar.zzcm().zzak();
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final void zza(T t, zzmg zzmgVar, zzjv zzjvVar) throws IOException {
        boolean zzt;
        zzmz<?, ?> zzmzVar = this.zzb;
        zzjx<?> zzjxVar = this.zzd;
        Object zzc = zzmzVar.zzc(t);
        zzkb<?> zzb = zzjxVar.zzb(t);
        while (zzmgVar.zzc() != Integer.MAX_VALUE) {
            try {
                int zzd = zzmgVar.zzd();
                int i = 0;
                if (zzd != 11) {
                    if ((zzd & 7) == 2) {
                        Object zza = zzjxVar.zza(zzjvVar, this.zza, zzd >>> 3);
                        if (zza != null) {
                            zzjxVar.zza(zzmgVar, zza, zzjvVar, zzb);
                        } else {
                            zzt = zzmzVar.zza((zzmz<?, ?>) zzc, zzmgVar, 0);
                        }
                    } else {
                        zzt = zzmgVar.zzt();
                    }
                    if (!zzt) {
                        zzmzVar.zzb((Object) t, (T) zzc);
                        return;
                    }
                } else {
                    Object obj = null;
                    zziz zzizVar = null;
                    while (zzmgVar.zzc() != Integer.MAX_VALUE) {
                        int zzd2 = zzmgVar.zzd();
                        if (zzd2 != 16) {
                            if (zzd2 != 26) {
                                if (zzd2 == 12 || !zzmgVar.zzt()) {
                                    break;
                                }
                            } else if (obj != null) {
                                zzjxVar.zza(zzmgVar, obj, zzjvVar, zzb);
                            } else {
                                zzizVar = zzmgVar.zzp();
                            }
                        } else {
                            i = zzmgVar.zzj();
                            obj = zzjxVar.zza(zzjvVar, this.zza, i);
                        }
                    }
                    if (zzmgVar.zzd() != 12) {
                        throw zzkq.zzb();
                    } else if (zzizVar != null) {
                        if (obj != null) {
                            zzjxVar.zza(zzizVar, obj, zzjvVar, zzb);
                        } else {
                            zzmzVar.zza((zzmz<?, ?>) zzc, i, zzizVar);
                        }
                    }
                }
            } catch (Throwable th) {
                zzmzVar.zzb((Object) t, (T) zzc);
                throw th;
            }
        }
        zzmzVar.zzb((Object) t, (T) zzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final void zza(T t, zznq zznqVar) throws IOException {
        Iterator<Map.Entry<?, Object>> zzd = this.zzd.zza(t).zzd();
        while (zzd.hasNext()) {
            Map.Entry<?, Object> next = zzd.next();
            zzkd zzkdVar = (zzkd) next.getKey();
            if (zzkdVar.zzc() != zzno.MESSAGE || zzkdVar.zze() || zzkdVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zznqVar.zza(zzkdVar.zza(), next instanceof zzku ? ((zzku) next).zza().zzb() : next.getValue());
        }
        zzmz<?, ?> zzmzVar = this.zzb;
        zzmzVar.zza((zzmz<?, ?>) zzmzVar.zzd(t), zznqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final void zza(T t, T t2) {
        zzml.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzml.zza(this.zzd, t, t2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099 A[EDGE_INSN: B:57:0x0099->B:34:0x0099 ?: BREAK  , SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(T r10, byte[] r11, int r12, int r13, com.google.android.gms.internal.measurement.zziy r14) throws java.io.IOException {
        /*
            r9 = this;
            r0 = r10
            com.google.android.gms.internal.measurement.zzki r0 = (com.google.android.gms.internal.measurement.zzki) r0
            com.google.android.gms.internal.measurement.zzmy r1 = r0.zzb
            com.google.android.gms.internal.measurement.zzmy r2 = com.google.android.gms.internal.measurement.zzmy.zzc()
            if (r1 != r2) goto L11
            com.google.android.gms.internal.measurement.zzmy r1 = com.google.android.gms.internal.measurement.zzmy.zzd()
            r0.zzb = r1
        L11:
            com.google.android.gms.internal.measurement.zzki$zzd r10 = (com.google.android.gms.internal.measurement.zzki.zzd) r10
            r10.zza()
            r10 = 0
            r0 = r10
        L18:
            if (r12 >= r13) goto La4
            int r4 = com.google.android.gms.internal.measurement.zziv.zzc(r11, r12, r14)
            int r2 = r14.zza
            r12 = 11
            r3 = 2
            if (r2 == r12) goto L51
            r12 = r2 & 7
            if (r12 != r3) goto L4c
            com.google.android.gms.internal.measurement.zzjx<?> r12 = r9.zzd
            com.google.android.gms.internal.measurement.zzjv r0 = r14.zzd
            com.google.android.gms.internal.measurement.zzlr r3 = r9.zza
            int r5 = r2 >>> 3
            java.lang.Object r12 = r12.zza(r0, r3, r5)
            r0 = r12
            com.google.android.gms.internal.measurement.zzki$zzf r0 = (com.google.android.gms.internal.measurement.zzki.zzf) r0
            if (r0 != 0) goto L43
            r3 = r11
            r5 = r13
            r6 = r1
            r7 = r14
            int r12 = com.google.android.gms.internal.measurement.zziv.zza(r2, r3, r4, r5, r6, r7)
            goto L18
        L43:
            com.google.android.gms.internal.measurement.zzmf.zza()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L4c:
            int r12 = com.google.android.gms.internal.measurement.zziv.zza(r2, r11, r4, r13, r14)
            goto L18
        L51:
            r12 = 0
            r2 = r10
        L53:
            if (r4 >= r13) goto L99
            int r4 = com.google.android.gms.internal.measurement.zziv.zzc(r11, r4, r14)
            int r5 = r14.zza
            int r6 = r5 >>> 3
            r7 = r5 & 7
            if (r6 == r3) goto L7b
            r8 = 3
            if (r6 == r8) goto L65
            goto L90
        L65:
            if (r0 != 0) goto L72
            if (r7 != r3) goto L90
            int r4 = com.google.android.gms.internal.measurement.zziv.zza(r11, r4, r14)
            java.lang.Object r2 = r14.zzc
            com.google.android.gms.internal.measurement.zziz r2 = (com.google.android.gms.internal.measurement.zziz) r2
            goto L53
        L72:
            com.google.android.gms.internal.measurement.zzmf.zza()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L7b:
            if (r7 != 0) goto L90
            int r4 = com.google.android.gms.internal.measurement.zziv.zzc(r11, r4, r14)
            int r12 = r14.zza
            com.google.android.gms.internal.measurement.zzjx<?> r0 = r9.zzd
            com.google.android.gms.internal.measurement.zzjv r5 = r14.zzd
            com.google.android.gms.internal.measurement.zzlr r6 = r9.zza
            java.lang.Object r0 = r0.zza(r5, r6, r12)
            com.google.android.gms.internal.measurement.zzki$zzf r0 = (com.google.android.gms.internal.measurement.zzki.zzf) r0
            goto L53
        L90:
            r6 = 12
            if (r5 == r6) goto L99
            int r4 = com.google.android.gms.internal.measurement.zziv.zza(r5, r11, r4, r13, r14)
            goto L53
        L99:
            if (r2 == 0) goto La1
            int r12 = r12 << 3
            r12 = r12 | r3
            r1.zza(r12, r2)
        La1:
            r12 = r4
            goto L18
        La4:
            if (r12 != r13) goto La7
            return
        La7:
            com.google.android.gms.internal.measurement.zzkq r10 = com.google.android.gms.internal.measurement.zzkq.zzg()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlx.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.zziy):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final int zzb(T t) {
        int hashCode = this.zzb.zzd(t).hashCode();
        return this.zzc ? (hashCode * 53) + this.zzd.zza(t).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final boolean zzb(T t, T t2) {
        if (this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            if (this.zzc) {
                return this.zzd.zza(t).equals(this.zzd.zza(t2));
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final void zzd(T t) {
        this.zzb.zzf(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.measurement.zzmj
    public final boolean zze(T t) {
        return this.zzd.zza(t).zzg();
    }
}
