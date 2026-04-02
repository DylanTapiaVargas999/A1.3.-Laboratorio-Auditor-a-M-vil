package com.google.android.gms.internal.wearable;

import com.google.android.gms.internal.wearable.zzaz;
import com.google.android.gms.internal.wearable.zzba;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public abstract class zzaz<MessageType extends zzba<MessageType, BuilderType>, BuilderType extends zzaz<MessageType, BuilderType>> implements zzdr {
    private static void zza(List list, int i) {
        String str = "Element at index " + (list.size() - i) + " is null.";
        int size = list.size();
        while (true) {
            size--;
            if (size < i) {
                throw new NullPointerException(str);
            }
            list.remove(size);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void zzp(Iterable iterable, List list) {
        byte[] bArr = zzcv.zzb;
        iterable.getClass();
        if (iterable instanceof zzde) {
            List zza = ((zzde) iterable).zza();
            zzde zzdeVar = (zzde) list;
            int size = list.size();
            for (Object obj : zza) {
                if (obj == null) {
                    String str = "Element at index " + (zzdeVar.size() - size) + " is null.";
                    int size2 = zzdeVar.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            break;
                        }
                        zzdeVar.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof zzbp) {
                    zzbp zzbpVar = (zzbp) obj;
                } else if (obj instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj;
                    zzbp.zzk(bArr2, 0, bArr2.length);
                } else {
                    zzdeVar.add((String) obj);
                }
                zzdeVar.zzb();
            }
        } else if (iterable instanceof zzdz) {
            list.addAll((Collection) iterable);
        } else {
            int size3 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size3);
            }
            if (list instanceof zzeb) {
                ((zzeb) list).zzf(list.size() + size3);
            }
            int size4 = list.size();
            if (!(iterable instanceof RandomAccess)) {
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
                Object obj3 = list2.get(i);
                if (obj3 == null) {
                    zza(list, size4);
                }
                list.add(obj3);
            }
        }
    }

    @Override // 
    /* renamed from: zzo */
    public abstract zzaz clone();
}
