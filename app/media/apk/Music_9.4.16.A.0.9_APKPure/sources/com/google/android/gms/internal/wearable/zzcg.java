package com.google.android.gms.internal.wearable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
final class zzcg {
    private static final zzcg zzb = new zzcg(true);
    final zzel zza = new zzeg();
    private boolean zzc;
    private boolean zzd;

    private zzcg() {
    }

    private zzcg(boolean z) {
        zzf();
        zzf();
    }

    static int zza(zzfa zzfaVar, int i, Object obj) {
        zzbw.zzz(i << 3);
        if (zzfa.zzj == null) {
            zzds zzdsVar = (zzds) obj;
            byte[] bArr = zzcv.zzb;
            if (zzdsVar instanceof zzbb) {
                zzbb zzbbVar = (zzbb) zzdsVar;
                throw null;
            }
        }
        zzfb zzfbVar = zzfb.INT;
        throw null;
    }

    public static int zzb(zzcf zzcfVar, Object obj) {
        zzfa zzb2 = zzcfVar.zzb();
        int zza = zzcfVar.zza();
        if (zzcfVar.zze()) {
            List list = (List) obj;
            int size = list.size();
            if (!zzcfVar.zzd()) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    i += zza(zzb2, zza, list.get(i2));
                }
                return i;
            } else if (list.isEmpty()) {
                return 0;
            } else {
                if (size <= 0) {
                    return zzbw.zzz(zza << 3) + zzbw.zzz(0);
                }
                list.get(0);
                zzfa zzfaVar = zzfa.zza;
                zzfb zzfbVar = zzfb.INT;
                throw null;
            }
        }
        return zza(zzb2, zza, obj);
    }

    public static zzcg zzd() {
        return zzb;
    }

    private static boolean zzi(Map.Entry entry) {
        zzcf zzcfVar = (zzcf) entry.getKey();
        if (zzcfVar.zzc() == zzfb.MESSAGE) {
            boolean zze = zzcfVar.zze();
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
        if (obj instanceof zzdt) {
            return ((zzdt) obj).zzah();
        }
        if (obj instanceof zzdc) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzk(Map.Entry entry) {
        int i;
        int zzz;
        int zzz2;
        int zzM;
        zzcf zzcfVar = (zzcf) entry.getKey();
        Object value = entry.getValue();
        if (zzcfVar.zzc() != zzfb.MESSAGE || zzcfVar.zze() || zzcfVar.zzd()) {
            return zzb(zzcfVar, value);
        }
        boolean z = value instanceof zzdc;
        int zza = ((zzcf) entry.getKey()).zza();
        if (z) {
            int zzz3 = zzbw.zzz(8);
            i = zzz3 + zzz3;
            zzz = zzbw.zzz(16) + zzbw.zzz(zza);
            zzz2 = zzbw.zzz(24);
            zzM = ((zzdc) value).zza();
        } else {
            int zzz4 = zzbw.zzz(8);
            i = zzz4 + zzz4;
            zzz = zzbw.zzz(16) + zzbw.zzz(zza);
            zzz2 = zzbw.zzz(24);
            zzM = ((zzds) value).zzM();
        }
        return i + zzz + zzz2 + zzbw.zzz(zzM) + zzM;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void zzl(com.google.android.gms.internal.wearable.zzcf r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.wearable.zzfa r0 = r2.zzb()
            byte[] r1 = com.google.android.gms.internal.wearable.zzcv.zzb
            r3.getClass()
            com.google.android.gms.internal.wearable.zzfa r1 = com.google.android.gms.internal.wearable.zzfa.zza
            com.google.android.gms.internal.wearable.zzfb r1 = com.google.android.gms.internal.wearable.zzfb.INT
            com.google.android.gms.internal.wearable.zzfb r0 = r0.zza()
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
            boolean r0 = r3 instanceof com.google.android.gms.internal.wearable.zzds
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof com.google.android.gms.internal.wearable.zzdc
            if (r0 == 0) goto L48
            goto L47
        L22:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof com.google.android.gms.internal.wearable.zzcq
            if (r0 == 0) goto L48
            goto L47
        L2b:
            boolean r0 = r3 instanceof com.google.android.gms.internal.wearable.zzbp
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
            com.google.android.gms.internal.wearable.zzfa r2 = r2.zzb()
            com.google.android.gms.internal.wearable.zzfb r2 = r2.zza()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wearable.zzcg.zzl(com.google.android.gms.internal.wearable.zzcf, java.lang.Object):void");
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzcg zzcgVar = new zzcg();
        int zzc = this.zza.zzc();
        for (int i = 0; i < zzc; i++) {
            Map.Entry zzg = this.zza.zzg(i);
            zzcgVar.zzg((zzcf) ((zzeh) zzg).zza(), zzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzd()) {
            zzcgVar.zzg((zzcf) entry.getKey(), entry.getValue());
        }
        zzcgVar.zzd = this.zzd;
        return zzcgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzcg) {
            return this.zza.equals(((zzcg) obj).zza);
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
        return this.zza.isEmpty() ? Collections.emptyIterator() : this.zzd ? new zzda(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzf() {
        if (this.zzc) {
            return;
        }
        int zzc = this.zza.zzc();
        for (int i = 0; i < zzc; i++) {
            Object value = this.zza.zzg(i).getValue();
            if (value instanceof zzco) {
                ((zzco) value).zzY();
            }
        }
        for (Map.Entry entry : this.zza.zzd()) {
            Object value2 = entry.getValue();
            if (value2 instanceof zzco) {
                ((zzco) value2).zzY();
            }
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzg(zzcf zzcfVar, Object obj) {
        if (!zzcfVar.zze()) {
            zzl(zzcfVar, obj);
        } else if (!(obj instanceof List)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        } else {
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                zzl(zzcfVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzdc) {
            this.zzd = true;
        }
        this.zza.put(zzcfVar, obj);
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
