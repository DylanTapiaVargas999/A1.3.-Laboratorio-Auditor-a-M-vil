package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzkb<T extends zzkd<T>> {
    private static final zzkb<?> zzb = new zzkb<>(true);
    final zzmk<T, Object> zza;
    private boolean zzc;
    private boolean zzd;

    private zzkb() {
        this.zza = new zzmn();
    }

    private zzkb(zzmk<T, Object> zzmkVar) {
        this.zza = zzmkVar;
        zze();
    }

    private zzkb(boolean z) {
        this(new zzmn());
        zze();
    }

    public static int zza(zzkd<?> zzkdVar, Object obj) {
        zznh zzb2 = zzkdVar.zzb();
        int zza = zzkdVar.zza();
        if (zzkdVar.zze()) {
            List list = (List) obj;
            int size = list.size();
            int i = 0;
            if (!zzkdVar.zzd()) {
                int i2 = 0;
                while (i < size) {
                    i2 += zza(zzb2, zza, list.get(i));
                    i++;
                }
                return i2;
            } else if (list.isEmpty()) {
                return 0;
            } else {
                int i3 = 0;
                while (i < size) {
                    i3 += zza(zzb2, list.get(i));
                    i++;
                }
                return zzjr.zzi(zza) + i3 + zzjr.zzj(i3);
            }
        }
        return zza(zzb2, zza, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(zznh zznhVar, int i, Object obj) {
        int zzi = zzjr.zzi(i);
        if (zznhVar == zznh.zzj) {
            zzkk.zza((zzlr) obj);
            zzi <<= 1;
        }
        return zzi + zza(zznhVar, obj);
    }

    private static int zza(zznh zznhVar, Object obj) {
        switch (zzka.zzb[zznhVar.ordinal()]) {
            case 1:
                return zzjr.zza(((Double) obj).doubleValue());
            case 2:
                return zzjr.zza(((Float) obj).floatValue());
            case 3:
                return zzjr.zzd(((Long) obj).longValue());
            case 4:
                return zzjr.zzg(((Long) obj).longValue());
            case 5:
                return zzjr.zzf(((Integer) obj).intValue());
            case 6:
                return zzjr.zzc(((Long) obj).longValue());
            case 7:
                return zzjr.zze(((Integer) obj).intValue());
            case 8:
                return zzjr.zza(((Boolean) obj).booleanValue());
            case 9:
                return zzjr.zzb((zzlr) obj);
            case 10:
                return obj instanceof zzkv ? zzjr.zza((zzkv) obj) : zzjr.zzc((zzlr) obj);
            case 11:
                return obj instanceof zziz ? zzjr.zzb((zziz) obj) : zzjr.zzb((String) obj);
            case 12:
                return obj instanceof zziz ? zzjr.zzb((zziz) obj) : zzjr.zza((byte[]) obj);
            case 13:
                return zzjr.zzj(((Integer) obj).intValue());
            case 14:
                return zzjr.zzg(((Integer) obj).intValue());
            case 15:
                return zzjr.zze(((Long) obj).longValue());
            case 16:
                return zzjr.zzh(((Integer) obj).intValue());
            case 17:
                return zzjr.zzf(((Long) obj).longValue());
            case 18:
                return obj instanceof zzkn ? zzjr.zzd(((zzkn) obj).zza()) : zzjr.zzd(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static int zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() != zzno.MESSAGE || key.zze() || key.zzd()) {
            return zza((zzkd<?>) key, value);
        }
        boolean z = value instanceof zzkv;
        int zza = entry.getKey().zza();
        return z ? zzjr.zza(zza, (zzkv) value) : zzjr.zzb(zza, (zzlr) value);
    }

    private final Object zza(T t) {
        Object obj = this.zza.get(t);
        if (obj instanceof zzkv) {
            zzkv zzkvVar = (zzkv) obj;
            throw new NoSuchMethodError();
        }
        return obj;
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzlw) {
            return ((zzlw) obj).zza();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzjr zzjrVar, zznh zznhVar, int i, Object obj) throws IOException {
        if (zznhVar == zznh.zzj) {
            zzlr zzlrVar = (zzlr) obj;
            zzkk.zza(zzlrVar);
            zzjrVar.zzc(i, 3);
            zzlrVar.zza(zzjrVar);
            zzjrVar.zzc(i, 4);
            return;
        }
        zzjrVar.zzc(i, zznhVar.zza());
        switch (zzka.zzb[zznhVar.ordinal()]) {
            case 1:
                zzjrVar.zzb(((Double) obj).doubleValue());
                return;
            case 2:
                zzjrVar.zzb(((Float) obj).floatValue());
                return;
            case 3:
                zzjrVar.zzb(((Long) obj).longValue());
                return;
            case 4:
                zzjrVar.zzb(((Long) obj).longValue());
                return;
            case 5:
                zzjrVar.zzb(((Integer) obj).intValue());
                return;
            case 6:
                zzjrVar.zza(((Long) obj).longValue());
                return;
            case 7:
                zzjrVar.zza(((Integer) obj).intValue());
                return;
            case 8:
                zzjrVar.zzb(((Boolean) obj).booleanValue());
                return;
            case 9:
                ((zzlr) obj).zza(zzjrVar);
                return;
            case 10:
                zzjrVar.zza((zzlr) obj);
                return;
            case 11:
                if (obj instanceof zziz) {
                    zzjrVar.zza((zziz) obj);
                    return;
                } else {
                    zzjrVar.zza((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof zziz) {
                    zzjrVar.zza((zziz) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                zzjrVar.zzb(bArr, 0, bArr.length);
                return;
            case 13:
                zzjrVar.zzc(((Integer) obj).intValue());
                return;
            case 14:
                zzjrVar.zza(((Integer) obj).intValue());
                return;
            case 15:
                zzjrVar.zza(((Long) obj).longValue());
                return;
            case 16:
                zzjrVar.zzk(((Integer) obj).intValue());
                return;
            case 17:
                zzjrVar.zzh(((Long) obj).longValue());
                return;
            case 18:
                if (obj instanceof zzkn) {
                    zzjrVar.zzb(((zzkn) obj).zza());
                    return;
                } else {
                    zzjrVar.zzb(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    public static <T extends zzkd<T>> zzkb<T> zzb() {
        return (zzkb<T>) zzb;
    }

    private final void zzb(T t, Object obj) {
        if (!t.zze()) {
            zzc(t, obj);
        } else if (!(obj instanceof List)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        } else {
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                zzc(t, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzkv) {
            this.zzd = true;
        }
        this.zza.zza((zzmk<T, Object>) t, (T) obj);
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof zzkv;
        if (key.zze()) {
            if (z) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object zza = zza((zzkb<T>) key);
            List list = (List) value;
            int size = list.size();
            if (zza == null) {
                zza = new ArrayList(size);
            }
            List list2 = (List) zza;
            for (int i = 0; i < size; i++) {
                list2.add(zza(list.get(i)));
            }
            this.zza.zza((zzmk<T, Object>) key, (T) zza);
        } else if (key.zzc() != zzno.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.zza.zza((zzmk<T, Object>) key, (T) zza(value));
        } else {
            Object zza2 = zza((zzkb<T>) key);
            if (zza2 == null) {
                this.zza.zza((zzmk<T, Object>) key, (T) zza(value));
                if (z) {
                    this.zzd = true;
                }
            } else if (z) {
                zzkv zzkvVar = (zzkv) value;
                throw new NoSuchMethodError();
            } else {
                this.zza.zza((zzmk<T, Object>) key, (T) (zza2 instanceof zzlw ? key.zza((zzlw) zza2, (zzlw) value) : key.zza(((zzlr) zza2).zzcn(), (zzlr) value).zzaj()));
            }
        }
    }

    private static boolean zzb(Object obj) {
        if (obj instanceof zzlt) {
            return ((zzlt) obj).zzcr();
        }
        if (obj instanceof zzkv) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void zzc(T r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.measurement.zznh r0 = r2.zzb()
            com.google.android.gms.internal.measurement.zzkk.zza(r3)
            int[] r1 = com.google.android.gms.internal.measurement.zzka.zza
            com.google.android.gms.internal.measurement.zzno r0 = r0.zzb()
            int r0 = r0.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L41;
                case 2: goto L3e;
                case 3: goto L3b;
                case 4: goto L38;
                case 5: goto L35;
                case 6: goto L32;
                case 7: goto L29;
                case 8: goto L20;
                case 9: goto L17;
                default: goto L16;
            }
        L16:
            goto L46
        L17:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.zzlr
            if (r0 != 0) goto L45
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.zzkv
            if (r0 == 0) goto L46
            goto L45
        L20:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L45
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.zzkn
            if (r0 == 0) goto L46
            goto L45
        L29:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.zziz
            if (r0 != 0) goto L45
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L46
            goto L45
        L32:
            boolean r0 = r3 instanceof java.lang.String
            goto L43
        L35:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L43
        L38:
            boolean r0 = r3 instanceof java.lang.Double
            goto L43
        L3b:
            boolean r0 = r3 instanceof java.lang.Float
            goto L43
        L3e:
            boolean r0 = r3 instanceof java.lang.Long
            goto L43
        L41:
            boolean r0 = r3 instanceof java.lang.Integer
        L43:
            if (r0 == 0) goto L46
        L45:
            return
        L46:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r2.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.measurement.zznh r2 = r2.zzb()
            com.google.android.gms.internal.measurement.zzno r2 = r2.zzb()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzkb.zzc(com.google.android.gms.internal.measurement.zzkd, java.lang.Object):void");
    }

    private static <T extends zzkd<T>> boolean zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzno.MESSAGE) {
            boolean zze = key.zze();
            Object value = entry.getValue();
            if (zze) {
                List list = (List) value;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (!zzb(list.get(i))) {
                        return false;
                    }
                }
                return true;
            }
            return zzb(value);
        }
        return true;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzkb zzkbVar = new zzkb();
        int zza = this.zza.zza();
        for (int i = 0; i < zza; i++) {
            Map.Entry<T, Object> zza2 = this.zza.zza(i);
            zzkbVar.zzb(zza2.getKey(), zza2.getValue());
        }
        for (Map.Entry<T, Object> entry : this.zza.zzb()) {
            zzkbVar.zzb(entry.getKey(), entry.getValue());
        }
        zzkbVar.zzd = this.zzd;
        return zzkbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzkb) {
            return this.zza.equals(((zzkb) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zza() {
        int zza = this.zza.zza();
        int i = 0;
        for (int i2 = 0; i2 < zza; i2++) {
            i += zza((Map.Entry) this.zza.zza(i2));
        }
        for (Map.Entry<T, Object> entry : this.zza.zzb()) {
            i += zza((Map.Entry) entry);
        }
        return i;
    }

    public final void zza(zzkb<T> zzkbVar) {
        int zza = zzkbVar.zza.zza();
        for (int i = 0; i < zza; i++) {
            zzb((Map.Entry) zzkbVar.zza.zza(i));
        }
        for (Map.Entry<T, Object> entry : zzkbVar.zza.zzb()) {
            zzb((Map.Entry) entry);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Iterator<Map.Entry<T, Object>> zzc() {
        return this.zza.isEmpty() ? Collections.emptyIterator() : this.zzd ? new zzkx(this.zza.zzc().iterator()) : this.zza.zzc().iterator();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        return this.zza.isEmpty() ? Collections.emptyIterator() : this.zzd ? new zzkx(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zze() {
        if (this.zzc) {
            return;
        }
        int zza = this.zza.zza();
        for (int i = 0; i < zza; i++) {
            Object value = this.zza.zza(i).getValue();
            if (value instanceof zzki) {
                ((zzki) value).zzcp();
            }
        }
        for (Map.Entry<T, Object> entry : this.zza.zzb()) {
            Object value2 = entry.getValue();
            if (value2 instanceof zzki) {
                ((zzki) value2).zzcp();
            }
        }
        this.zza.zzd();
        this.zzc = true;
    }

    public final boolean zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        int zza = this.zza.zza();
        for (int i = 0; i < zza; i++) {
            if (!zzc(this.zza.zza(i))) {
                return false;
            }
        }
        for (Map.Entry<T, Object> entry : this.zza.zzb()) {
            if (!zzc(entry)) {
                return false;
            }
        }
        return true;
    }
}
