package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zziq;
import com.google.android.gms.internal.measurement.zzis;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public abstract class zzis<MessageType extends zziq<MessageType, BuilderType>, BuilderType extends zzis<MessageType, BuilderType>> implements zzlq {
    private final String zza(String str) {
        String name = getClass().getName();
        return "Reading " + name + " from a " + str + " threw an IOException (should never happen).";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T> void zza(Iterable<T> iterable, List<? super T> list) {
        zziz zzizVar;
        zzkk.zza(iterable);
        if (iterable instanceof zzky) {
            List<?> zza = ((zzky) iterable).zza();
            zzky zzkyVar = (zzky) list;
            int size = list.size();
            for (Object obj : zza) {
                if (obj == null) {
                    String str = "Element at index " + (zzkyVar.size() - size) + " is null.";
                    for (int size2 = zzkyVar.size() - 1; size2 >= size; size2--) {
                        zzkyVar.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof zziz) {
                    zzizVar = (zziz) obj;
                } else if (obj instanceof byte[]) {
                    zzizVar = zziz.zza((byte[]) obj);
                } else {
                    zzkyVar.add((String) obj);
                }
                zzkyVar.zza(zzizVar);
            }
        } else if (iterable instanceof zzmd) {
            list.addAll((Collection) iterable);
        } else {
            if (iterable instanceof Collection) {
                int size3 = ((Collection) iterable).size();
                if (list instanceof ArrayList) {
                    ((ArrayList) list).ensureCapacity(list.size() + size3);
                } else if (list instanceof zzme) {
                    ((zzme) list).zzb(list.size() + size3);
                }
            }
            int size4 = list.size();
            if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
                for (Object obj2 : iterable) {
                    if (obj2 == null) {
                        zza(list, size4);
                    }
                    list.add(obj2);
                }
                return;
            }
            List list2 = (List) iterable;
            int size5 = list2.size();
            for (int i = 0; i < size5; i++) {
                Object obj3 = (Object) list2.get(i);
                if (obj3 == 0) {
                    zza(list, size4);
                }
                list.add(obj3);
            }
        }
    }

    private static void zza(List<?> list, int i) {
        String str = "Element at index " + (list.size() - i) + " is null.";
        for (int size = list.size() - 1; size >= i; size--) {
            list.remove(size);
        }
        throw new NullPointerException(str);
    }

    @Override // 
    /* renamed from: zza */
    public abstract BuilderType zzb(zzjl zzjlVar, zzjv zzjvVar) throws IOException;

    public BuilderType zza(byte[] bArr, int i, int i2) throws zzkq {
        try {
            zzjl zza = zzjl.zza(bArr, 0, i2, false);
            zzb(zza, zzjv.zza);
            zza.zzc(0);
            return this;
        } catch (zzkq e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("byte array"), e2);
        }
    }

    public BuilderType zza(byte[] bArr, int i, int i2, zzjv zzjvVar) throws zzkq {
        try {
            zzjl zza = zzjl.zza(bArr, 0, i2, false);
            zzb(zza, zzjvVar);
            zza.zzc(0);
            return this;
        } catch (zzkq e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException(zza("byte array"), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlq
    public final /* synthetic */ zzlq zza(byte[] bArr) throws zzkq {
        return zza(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.zzlq
    public final /* synthetic */ zzlq zza(byte[] bArr, zzjv zzjvVar) throws zzkq {
        return zza(bArr, 0, bArr.length, zzjvVar);
    }

    @Override // 
    /* renamed from: zzag */
    public abstract BuilderType clone();
}
