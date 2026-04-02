package com.google.android.gms.internal.cast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
final class zztq {
    private static final zztq zzb = new zztq(true);
    final zzvs zza = new zzvn();
    private boolean zzc;
    private boolean zzd;

    private zztq() {
    }

    private zztq(boolean z) {
        zzf();
        zzf();
    }

    static int zza(zzwg zzwgVar, int i, Object obj) {
        zztj.zzz(i << 3);
        if (zzwg.zzj == null) {
            zzva zzvaVar = (zzva) obj;
            byte[] bArr = zzud.zzb;
            if (zzvaVar instanceof zzsq) {
                zzsq zzsqVar = (zzsq) zzvaVar;
                throw null;
            }
        }
        zzwh zzwhVar = zzwh.INT;
        throw null;
    }

    public static int zzb(zztp zztpVar, Object obj) {
        zzwg zzb2 = zztpVar.zzb();
        int zza = zztpVar.zza();
        if (zztpVar.zze()) {
            List list = (List) obj;
            int size = list.size();
            if (!zztpVar.zzd()) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    i += zza(zzb2, zza, list.get(i2));
                }
                return i;
            } else if (list.isEmpty()) {
                return 0;
            } else {
                if (size <= 0) {
                    return zztj.zzz(zza << 3) + zztj.zzz(0);
                }
                list.get(0);
                zzwg zzwgVar = zzwg.zza;
                zzwh zzwhVar = zzwh.INT;
                throw null;
            }
        }
        return zza(zzb2, zza, obj);
    }

    public static zztq zzd() {
        return zzb;
    }

    private static boolean zzi(Map.Entry entry) {
        zztp zztpVar = (zztp) entry.getKey();
        if (zztpVar.zzc() == zzwh.MESSAGE) {
            boolean zze = zztpVar.zze();
            Object value = entry.getValue();
            if (zze) {
                List list = (List) value;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (!zzj(list.get(i))) {
                        return false;
                    }
                }
                return true;
            }
            return zzj(value);
        }
        return true;
    }

    private static boolean zzj(Object obj) {
        if (obj instanceof zzvb) {
            return ((zzvb) obj).zzx();
        }
        if (obj instanceof zzuk) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzk(Map.Entry entry) {
        int i;
        int zzz;
        int zzz2;
        int zzw;
        zztp zztpVar = (zztp) entry.getKey();
        Object value = entry.getValue();
        if (zztpVar.zzc() != zzwh.MESSAGE || zztpVar.zze() || zztpVar.zzd()) {
            return zzb(zztpVar, value);
        }
        boolean z = value instanceof zzuk;
        int zza = ((zztp) entry.getKey()).zza();
        if (z) {
            int zzz3 = zztj.zzz(8);
            i = zzz3 + zzz3;
            zzz = zztj.zzz(16) + zztj.zzz(zza);
            zzz2 = zztj.zzz(24);
            zzw = ((zzuk) value).zza();
        } else {
            int zzz4 = zztj.zzz(8);
            i = zzz4 + zzz4;
            zzz = zztj.zzz(16) + zztj.zzz(zza);
            zzz2 = zztj.zzz(24);
            zzw = ((zzva) value).zzw();
        }
        return i + zzz + zzz2 + zztj.zzz(zzw) + zzw;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void zzl(com.google.android.gms.internal.cast.zztp r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.cast.zzwg r0 = r2.zzb()
            byte[] r1 = com.google.android.gms.internal.cast.zzud.zzb
            r3.getClass()
            com.google.android.gms.internal.cast.zzwg r1 = com.google.android.gms.internal.cast.zzwg.zza
            com.google.android.gms.internal.cast.zzwh r1 = com.google.android.gms.internal.cast.zzwh.INT
            com.google.android.gms.internal.cast.zzwh r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L43;
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L2b;
                case 7: goto L22;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L48
        L19:
            boolean r0 = r3 instanceof com.google.android.gms.internal.cast.zzva
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof com.google.android.gms.internal.cast.zzuk
            if (r0 == 0) goto L48
            goto L47
        L22:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof com.google.android.gms.internal.cast.zzml
            if (r0 == 0) goto L48
            goto L47
        L2b:
            boolean r0 = r3 instanceof com.google.android.gms.internal.cast.zztc
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L48
            goto L47
        L34:
            boolean r0 = r3 instanceof java.lang.String
            goto L45
        L37:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L45
        L3a:
            boolean r0 = r3 instanceof java.lang.Double
            goto L45
        L3d:
            boolean r0 = r3 instanceof java.lang.Float
            goto L45
        L40:
            boolean r0 = r3 instanceof java.lang.Long
            goto L45
        L43:
            boolean r0 = r3 instanceof java.lang.Integer
        L45:
            if (r0 == 0) goto L48
        L47:
            return
        L48:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r2.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.cast.zzwg r2 = r2.zzb()
            com.google.android.gms.internal.cast.zzwh r2 = r2.zza()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.zztq.zzl(com.google.android.gms.internal.cast.zztp, java.lang.Object):void");
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zztq zztqVar = new zztq();
        int zzc = this.zza.zzc();
        for (int i = 0; i < zzc; i++) {
            Map.Entry zzg = this.zza.zzg(i);
            zztqVar.zzg((zztp) ((zzvo) zzg).zza(), zzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzd()) {
            zztqVar.zzg((zztp) entry.getKey(), entry.getValue());
        }
        zztqVar.zzd = this.zzd;
        return zztqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zztq) {
            return this.zza.equals(((zztq) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzc() {
        int zzc = this.zza.zzc();
        int i = 0;
        for (int i2 = 0; i2 < zzc; i2++) {
            i += zzk(this.zza.zzg(i2));
        }
        for (Map.Entry entry : this.zza.zzd()) {
            i += zzk(entry);
        }
        return i;
    }

    public final Iterator zze() {
        return this.zza.isEmpty() ? Collections.emptyIterator() : this.zzd ? new zzui(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzf() {
        if (this.zzc) {
            return;
        }
        int zzc = this.zza.zzc();
        for (int i = 0; i < zzc; i++) {
            Object value = this.zza.zzg(i).getValue();
            if (value instanceof zztx) {
                ((zztx) value).zzH();
            }
        }
        for (Map.Entry entry : this.zza.zzd()) {
            Object value2 = entry.getValue();
            if (value2 instanceof zztx) {
                ((zztx) value2).zzH();
            }
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzg(zztp zztpVar, Object obj) {
        if (!zztpVar.zze()) {
            zzl(zztpVar, obj);
        } else if (!(obj instanceof List)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        } else {
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                zzl(zztpVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzuk) {
            this.zzd = true;
        }
        this.zza.put(zztpVar, obj);
    }

    public final boolean zzh() {
        int zzc = this.zza.zzc();
        for (int i = 0; i < zzc; i++) {
            if (!zzi(this.zza.zzg(i))) {
                return false;
            }
        }
        for (Map.Entry entry : this.zza.zzd()) {
            if (!zzi(entry)) {
                return false;
            }
        }
        return true;
    }
}
