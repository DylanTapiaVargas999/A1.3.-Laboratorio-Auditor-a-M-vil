package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class zzadp implements zzadx {
    private final zzadl zza;
    private final zzaem zzb;
    private final boolean zzc;
    private final zzabr zzd;

    private zzadp(zzaem zzaemVar, zzabr zzabrVar, zzadl zzadlVar) {
        this.zzb = zzaemVar;
        this.zzc = zzadlVar instanceof zzacc;
        this.zzd = zzabrVar;
        this.zza = zzadlVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzadp zzc(zzaem zzaemVar, zzabr zzabrVar, zzadl zzadlVar) {
        return new zzadp(zzaemVar, zzabrVar, zzadlVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final int zza(Object obj) {
        int zzb = ((zzacf) obj).zzc.zzb();
        return this.zzc ? zzb + ((zzacc) obj).zza.zzc() : zzb;
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final int zzb(Object obj) {
        int hashCode = ((zzacf) obj).zzc.hashCode();
        return this.zzc ? (hashCode * 53) + ((zzacc) obj).zza.zza.hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final Object zze() {
        zzadl zzadlVar = this.zza;
        return zzadlVar instanceof zzacf ? ((zzacf) zzadlVar).zzae() : zzadlVar.zzav().zzE();
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final void zzf(Object obj) {
        this.zzb.zzi(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final void zzg(Object obj, Object obj2) {
        zzadz.zzq(this.zzb, obj, obj2);
        if (this.zzc) {
            zzadz.zzp(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final void zzh(Object obj, zzadw zzadwVar, zzabq zzabqVar) throws IOException {
        boolean zzQ;
        zzaem zzaemVar = this.zzb;
        Object zza = zzaemVar.zza(obj);
        zzabv zzU = ((zzacc) obj).zzU();
        while (zzadwVar.zzc() != Integer.MAX_VALUE) {
            try {
                int zzd = zzadwVar.zzd();
                zzabr zzabrVar = this.zzd;
                if (zzd != 11) {
                    if ((zzd & 7) == 2) {
                        zzace zzb = zzabqVar.zzb(this.zza, zzd >>> 3);
                        if (zzb != null) {
                            zzabrVar.zzb(zzadwVar, zzb, zzabqVar, zzU);
                        } else {
                            zzQ = zzaemVar.zzk(zza, zzadwVar, 0);
                        }
                    } else {
                        zzQ = zzadwVar.zzQ();
                    }
                    if (!zzQ) {
                        break;
                    }
                } else {
                    zzace zzaceVar = null;
                    zzyx zzyxVar = null;
                    int i = 0;
                    while (zzadwVar.zzc() != Integer.MAX_VALUE) {
                        int zzd2 = zzadwVar.zzd();
                        if (zzd2 == 16) {
                            i = zzadwVar.zzj();
                            zzaceVar = zzabqVar.zzb(this.zza, i);
                        } else if (zzd2 == 26) {
                            if (zzaceVar != null) {
                                zzabrVar.zzb(zzadwVar, zzaceVar, zzabqVar, zzU);
                            } else {
                                zzyxVar = zzadwVar.zzp();
                            }
                        } else if (!zzadwVar.zzQ()) {
                            break;
                        }
                    }
                    if (zzadwVar.zzd() != 12) {
                        throw new zzacq("Protocol message end-group tag did not match expected tag.");
                    } else if (zzyxVar != null) {
                        if (zzaceVar != null) {
                            zzadk zzav = zzaceVar.zzc.zzav();
                            zzzb zzH = zzzb.zzH(((zzyv) zzyxVar).zza, 0, ((zzyv) zzyxVar).zzd(), true);
                            zzav.zzy(zzH, zzabqVar);
                            zzU.zzk(zzaceVar.zzd, zzav.zzE());
                            zzH.zzz(0);
                        } else {
                            zzaemVar.zzg(zza, i, zzyxVar);
                        }
                    }
                }
            } finally {
                zzaemVar.zzj(obj, zza);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5 A[EDGE_INSN: B:55:0x00b5->B:33:0x00b5 ?: BREAK  , SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzadx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzi(java.lang.Object r11, byte[] r12, int r13, int r14, com.google.android.gms.internal.gtm.zzyl r15) throws java.io.IOException {
        /*
            r10 = this;
            r0 = r11
            com.google.android.gms.internal.gtm.zzacf r0 = (com.google.android.gms.internal.gtm.zzacf) r0
            com.google.android.gms.internal.gtm.zzaen r1 = r0.zzc
            com.google.android.gms.internal.gtm.zzaen r2 = com.google.android.gms.internal.gtm.zzaen.zzc()
            if (r1 != r2) goto L11
            com.google.android.gms.internal.gtm.zzaen r1 = com.google.android.gms.internal.gtm.zzaen.zzf()
            r0.zzc = r1
        L11:
            com.google.android.gms.internal.gtm.zzacc r11 = (com.google.android.gms.internal.gtm.zzacc) r11
            com.google.android.gms.internal.gtm.zzabv r11 = r11.zzU()
            r0 = 0
            r2 = r0
        L19:
            if (r13 >= r14) goto Lc0
            int r4 = com.google.android.gms.internal.gtm.zzym.zzi(r12, r13, r15)
            int r13 = r15.zza
            r3 = 11
            r5 = 2
            if (r13 == r3) goto L60
            r3 = r13 & 7
            if (r3 != r5) goto L5b
            com.google.android.gms.internal.gtm.zzabq r2 = r15.zzd
            com.google.android.gms.internal.gtm.zzadl r3 = r10.zza
            int r5 = r13 >>> 3
            com.google.android.gms.internal.gtm.zzace r8 = r2.zzb(r3, r5)
            if (r8 == 0) goto L51
            com.google.android.gms.internal.gtm.zzadl r13 = r8.zzc
            com.google.android.gms.internal.gtm.zzadt r2 = com.google.android.gms.internal.gtm.zzadt.zza()
            java.lang.Class r13 = r13.getClass()
            com.google.android.gms.internal.gtm.zzadx r13 = r2.zzb(r13)
            int r13 = com.google.android.gms.internal.gtm.zzym.zzd(r13, r12, r4, r14, r15)
            java.lang.Object r2 = r15.zzc
            com.google.android.gms.internal.gtm.zzacd r3 = r8.zzd
            r11.zzk(r3, r2)
        L4f:
            r2 = r8
            goto L19
        L51:
            r2 = r13
            r3 = r12
            r5 = r14
            r6 = r1
            r7 = r15
            int r13 = com.google.android.gms.internal.gtm.zzym.zzh(r2, r3, r4, r5, r6, r7)
            goto L4f
        L5b:
            int r13 = com.google.android.gms.internal.gtm.zzym.zzo(r13, r12, r4, r14, r15)
            goto L19
        L60:
            r13 = 0
            r3 = r0
        L62:
            if (r4 >= r14) goto Lb5
            int r4 = com.google.android.gms.internal.gtm.zzym.zzi(r12, r4, r15)
            int r6 = r15.zza
            int r7 = r6 >>> 3
            r8 = r6 & 7
            if (r7 == r5) goto L9b
            r9 = 3
            if (r7 == r9) goto L74
            goto Lac
        L74:
            if (r2 == 0) goto L90
            com.google.android.gms.internal.gtm.zzadl r6 = r2.zzc
            com.google.android.gms.internal.gtm.zzadt r7 = com.google.android.gms.internal.gtm.zzadt.zza()
            java.lang.Class r6 = r6.getClass()
            com.google.android.gms.internal.gtm.zzadx r6 = r7.zzb(r6)
            int r4 = com.google.android.gms.internal.gtm.zzym.zzd(r6, r12, r4, r14, r15)
            java.lang.Object r6 = r15.zzc
            com.google.android.gms.internal.gtm.zzacd r7 = r2.zzd
            r11.zzk(r7, r6)
            goto L62
        L90:
            if (r8 != r5) goto Lac
            int r4 = com.google.android.gms.internal.gtm.zzym.zza(r12, r4, r15)
            java.lang.Object r3 = r15.zzc
            com.google.android.gms.internal.gtm.zzyx r3 = (com.google.android.gms.internal.gtm.zzyx) r3
            goto L62
        L9b:
            if (r8 != 0) goto Lac
            int r4 = com.google.android.gms.internal.gtm.zzym.zzi(r12, r4, r15)
            int r13 = r15.zza
            com.google.android.gms.internal.gtm.zzabq r2 = r15.zzd
            com.google.android.gms.internal.gtm.zzadl r6 = r10.zza
            com.google.android.gms.internal.gtm.zzace r2 = r2.zzb(r6, r13)
            goto L62
        Lac:
            r7 = 12
            if (r6 == r7) goto Lb5
            int r4 = com.google.android.gms.internal.gtm.zzym.zzo(r6, r12, r4, r14, r15)
            goto L62
        Lb5:
            if (r3 == 0) goto Lbd
            int r13 = r13 << 3
            r13 = r13 | r5
            r1.zzj(r13, r3)
        Lbd:
            r13 = r4
            goto L19
        Lc0:
            if (r13 != r14) goto Lc3
            return
        Lc3:
            com.google.android.gms.internal.gtm.zzacq r11 = new com.google.android.gms.internal.gtm.zzacq
            java.lang.String r12 = "Failed to parse the message."
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzadp.zzi(java.lang.Object, byte[], int, int, com.google.android.gms.internal.gtm.zzyl):void");
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final void zzj(Object obj, zzaez zzaezVar) throws IOException {
        Iterator zzg = ((zzacc) obj).zza.zzg();
        while (zzg.hasNext()) {
            Map.Entry entry = (Map.Entry) zzg.next();
            zzabu zzabuVar = (zzabu) entry.getKey();
            if (zzabuVar.zze() != zzaey.MESSAGE || zzabuVar.zzg()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzabuVar.zzf();
            zzaezVar.zzw(zzabuVar.zza(), entry instanceof zzacs ? ((zzacs) entry).zza().zzb() : entry.getValue());
        }
        ((zzacf) obj).zzc.zzk(zzaezVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final boolean zzk(Object obj, Object obj2) {
        if (((zzacf) obj).zzc.equals(((zzacf) obj2).zzc)) {
            if (this.zzc) {
                return ((zzacc) obj).zza.equals(((zzacc) obj2).zza);
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.gtm.zzadx
    public final boolean zzl(Object obj) {
        return ((zzacc) obj).zza.zzm();
    }
}
