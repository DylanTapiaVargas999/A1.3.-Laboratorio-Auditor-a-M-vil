package com.google.android.gms.internal.gtm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzabv {
    private static final zzabv zzb = new zzabv(true);
    final zzaef zza = new zzaea();
    private boolean zzc;
    private boolean zzd;

    private zzabv() {
    }

    private zzabv(boolean z) {
        zzi();
        zzi();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int zza(zzaex zzaexVar, int i, Object obj) {
        long longValue;
        int zza;
        int intValue;
        int intValue2;
        int zzC = zzzi.zzC(i << 3);
        if (zzaexVar == zzaex.zzj) {
            zzadl zzadlVar = (zzadl) obj;
            byte[] bArr = zzaco.zzb;
            if (zzadlVar instanceof zzyi) {
                zzyi zzyiVar = (zzyi) zzadlVar;
                throw null;
            }
            zzC += zzC;
        }
        zzaey zzaeyVar = zzaey.INT;
        int i2 = 4;
        switch (zzaexVar.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                i2 = 8;
                break;
            case 1:
                ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                longValue = ((Long) obj).longValue();
                i2 = zzzi.zzD(longValue);
                break;
            case 4:
                intValue2 = ((Integer) obj).intValue();
                longValue = intValue2;
                i2 = zzzi.zzD(longValue);
                break;
            case 5:
            case 15:
                ((Long) obj).longValue();
                i2 = 8;
                break;
            case 6:
            case 14:
                ((Integer) obj).intValue();
                break;
            case 7:
                ((Boolean) obj).booleanValue();
                i2 = 1;
                break;
            case 8:
                if (!(obj instanceof zzyx)) {
                    i2 = zzzi.zzB((String) obj);
                    break;
                }
                zza = ((zzyx) obj).zzd();
                i2 = zzzi.zzC(zza) + zza;
                break;
            case 9:
                i2 = ((zzadl) obj).zzY();
                break;
            case 10:
                if (!(obj instanceof zzacv)) {
                    i2 = zzzi.zzz((zzadl) obj);
                    break;
                } else {
                    zza = ((zzacv) obj).zza();
                    i2 = zzzi.zzC(zza) + zza;
                    break;
                }
            case 11:
                if (!(obj instanceof zzyx)) {
                    zza = ((byte[]) obj).length;
                    i2 = zzzi.zzC(zza) + zza;
                    break;
                }
                zza = ((zzyx) obj).zzd();
                i2 = zzzi.zzC(zza) + zza;
            case 12:
                intValue = ((Integer) obj).intValue();
                i2 = zzzi.zzC(intValue);
                break;
            case 13:
                if (obj instanceof zzach) {
                    intValue2 = ((zzach) obj).zza();
                    longValue = intValue2;
                    i2 = zzzi.zzD(longValue);
                    break;
                }
                intValue2 = ((Integer) obj).intValue();
                longValue = intValue2;
                i2 = zzzi.zzD(longValue);
            case 16:
                int intValue3 = ((Integer) obj).intValue();
                intValue = (intValue3 >> 31) ^ (intValue3 + intValue3);
                i2 = zzzi.zzC(intValue);
                break;
            case 17:
                long longValue2 = ((Long) obj).longValue();
                longValue = (longValue2 >> 63) ^ (longValue2 + longValue2);
                i2 = zzzi.zzD(longValue);
                break;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return zzC + i2;
    }

    public static int zzb(zzabu zzabuVar, Object obj) {
        zzaex zzd = zzabuVar.zzd();
        int zza = zzabuVar.zza();
        if (zzabuVar.zzg()) {
            List list = (List) obj;
            int size = list.size();
            zzabuVar.zzf();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                i += zza(zzd, zza, list.get(i2));
            }
            return i;
        }
        return zza(zzd, zza, obj);
    }

    public static zzabv zze() {
        return zzb;
    }

    private static Object zzn(Object obj) {
        if (obj instanceof zzadq) {
            return ((zzadq) obj).zzc();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            return bArr2;
        }
        return obj;
    }

    private final void zzo(Map.Entry entry) {
        zzabu zzabuVar = (zzabu) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof zzacv;
        if (zzabuVar.zzg()) {
            if (z) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object zzf = zzf(zzabuVar);
            List list = (List) value;
            int size = list.size();
            if (zzf == null) {
                zzf = new ArrayList(size);
            }
            List list2 = (List) zzf;
            for (int i = 0; i < size; i++) {
                list2.add(zzn(list.get(i)));
            }
            this.zza.put(zzabuVar, zzf);
        } else if (zzabuVar.zze() != zzaey.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.zza.put(zzabuVar, zzn(value));
        } else {
            Object zzf2 = zzf(zzabuVar);
            if (zzf2 == null) {
                this.zza.put(zzabuVar, zzn(value));
                if (z) {
                    this.zzd = true;
                }
            } else if (z) {
                zzacv zzacvVar = (zzacv) value;
                throw null;
            } else {
                this.zza.put(zzabuVar, zzf2 instanceof zzadq ? zzabuVar.zzc((zzadq) zzf2, (zzadq) value) : zzabuVar.zzb(((zzadl) zzf2).zzaw(), (zzadl) value).zzD());
            }
        }
    }

    private static boolean zzp(Map.Entry entry) {
        zzabu zzabuVar = (zzabu) entry.getKey();
        if (zzabuVar.zze() == zzaey.MESSAGE) {
            boolean zzg = zzabuVar.zzg();
            Object value = entry.getValue();
            if (zzg) {
                List list = (List) value;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (!zzq(list.get(i))) {
                        return false;
                    }
                }
                return true;
            }
            return zzq(value);
        }
        return true;
    }

    private static boolean zzq(Object obj) {
        if (obj instanceof zzadm) {
            return ((zzadm) obj).zzaz();
        }
        if (obj instanceof zzacv) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzr(Map.Entry entry) {
        int i;
        int zzC;
        int zzC2;
        zzabu zzabuVar = (zzabu) entry.getKey();
        Object value = entry.getValue();
        if (zzabuVar.zze() != zzaey.MESSAGE || zzabuVar.zzg()) {
            return zzb(zzabuVar, value);
        }
        zzabuVar.zzf();
        boolean z = value instanceof zzacv;
        int zza = ((zzabu) entry.getKey()).zza();
        if (z) {
            int zzC3 = zzzi.zzC(8);
            i = zzC3 + zzC3;
            zzC = zzzi.zzC(16) + zzzi.zzC(zza);
            int zzC4 = zzzi.zzC(24);
            int zza2 = ((zzacv) value).zza();
            zzC2 = zzC4 + zzzi.zzC(zza2) + zza2;
        } else {
            int zzC5 = zzzi.zzC(8);
            i = zzC5 + zzC5;
            zzC = zzzi.zzC(16) + zzzi.zzC(zza);
            zzC2 = zzzi.zzC(24) + zzzi.zzz((zzadl) value);
        }
        return i + zzC + zzC2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void zzs(com.google.android.gms.internal.gtm.zzabu r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.gtm.zzaex r0 = r2.zzd()
            byte[] r1 = com.google.android.gms.internal.gtm.zzaco.zzb
            r3.getClass()
            com.google.android.gms.internal.gtm.zzaex r1 = com.google.android.gms.internal.gtm.zzaex.zza
            com.google.android.gms.internal.gtm.zzaey r1 = com.google.android.gms.internal.gtm.zzaey.INT
            com.google.android.gms.internal.gtm.zzaey r0 = r0.zza()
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
            boolean r0 = r3 instanceof com.google.android.gms.internal.gtm.zzadl
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof com.google.android.gms.internal.gtm.zzacv
            if (r0 == 0) goto L48
            goto L47
        L22:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L47
            boolean r0 = r3 instanceof com.google.android.gms.internal.gtm.zzach
            if (r0 == 0) goto L48
            goto L47
        L2b:
            boolean r0 = r3 instanceof com.google.android.gms.internal.gtm.zzyx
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
            com.google.android.gms.internal.gtm.zzaex r2 = r2.zzd()
            com.google.android.gms.internal.gtm.zzaey r2 = r2.zza()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzabv.zzs(com.google.android.gms.internal.gtm.zzabu, java.lang.Object):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzabv) {
            return this.zza.equals(((zzabv) obj).zza);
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
            i += zzr(this.zza.zzg(i2));
        }
        for (Map.Entry entry : this.zza.zzd()) {
            i += zzr(entry);
        }
        return i;
    }

    /* renamed from: zzd */
    public final zzabv clone() {
        zzabv zzabvVar = new zzabv();
        int zzc = this.zza.zzc();
        for (int i = 0; i < zzc; i++) {
            Map.Entry zzg = this.zza.zzg(i);
            zzabvVar.zzk((zzabu) ((zzaeb) zzg).zza(), zzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzd()) {
            zzabvVar.zzk((zzabu) entry.getKey(), entry.getValue());
        }
        zzabvVar.zzd = this.zzd;
        return zzabvVar;
    }

    public final Object zzf(zzabu zzabuVar) {
        Object obj = this.zza.get(zzabuVar);
        if (obj instanceof zzacv) {
            zzacv zzacvVar = (zzacv) obj;
            throw null;
        }
        return obj;
    }

    public final Iterator zzg() {
        return this.zza.isEmpty() ? Collections.emptyIterator() : this.zzd ? new zzact(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzh(zzabu zzabuVar, Object obj) {
        List list;
        if (!((zzacd) zzabuVar).zzd) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        zzs(zzabuVar, obj);
        Object zzf = zzf(zzabuVar);
        if (zzf == null) {
            list = new ArrayList();
            this.zza.put(zzabuVar, list);
        } else {
            list = (List) zzf;
        }
        list.add(obj);
    }

    public final void zzi() {
        if (this.zzc) {
            return;
        }
        int zzc = this.zza.zzc();
        for (int i = 0; i < zzc; i++) {
            Object value = this.zza.zzg(i).getValue();
            if (value instanceof zzacf) {
                ((zzacf) value).zzam();
            }
        }
        for (Map.Entry entry : this.zza.zzd()) {
            Object value2 = entry.getValue();
            if (value2 instanceof zzacf) {
                ((zzacf) value2).zzam();
            }
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzj(zzabv zzabvVar) {
        int zzc = zzabvVar.zza.zzc();
        for (int i = 0; i < zzc; i++) {
            zzo(zzabvVar.zza.zzg(i));
        }
        for (Map.Entry entry : zzabvVar.zza.zzd()) {
            zzo(entry);
        }
    }

    public final void zzk(zzabu zzabuVar, Object obj) {
        if (!zzabuVar.zzg()) {
            zzs(zzabuVar, obj);
        } else if (!(obj instanceof List)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        } else {
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                zzs(zzabuVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzacv) {
            this.zzd = true;
        }
        this.zza.put(zzabuVar, obj);
    }

    public final boolean zzl() {
        return this.zzc;
    }

    public final boolean zzm() {
        int zzc = this.zza.zzc();
        for (int i = 0; i < zzc; i++) {
            if (!zzp(this.zza.zzg(i))) {
                return false;
            }
        }
        for (Map.Entry entry : this.zza.zzd()) {
            if (!zzp(entry)) {
                return false;
            }
        }
        return true;
    }
}
