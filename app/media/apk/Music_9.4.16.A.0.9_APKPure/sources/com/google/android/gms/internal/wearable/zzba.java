package com.google.android.gms.internal.wearable;

import com.google.android.gms.internal.wearable.zzaz;
import com.google.android.gms.internal.wearable.zzba;
import java.io.IOException;
import java.util.List;
/* loaded from: classes.dex */
public abstract class zzba<MessageType extends zzba<MessageType, BuilderType>, BuilderType extends zzaz<MessageType, BuilderType>> implements zzds {
    protected int zza = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    public static void zzJ(Iterable iterable, List list) {
        zzaz.zzp(iterable, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int zzH(zzed zzedVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.wearable.zzds
    public final zzbp zzI() {
        try {
            int zzM = zzM();
            zzbp zzbpVar = zzbp.zzb;
            byte[] bArr = new byte[zzM];
            zzbt zzbtVar = new zzbt(bArr, 0, zzM);
            zzag(zzbtVar);
            zzbtVar.zzB();
            return new zzbn(bArr);
        } catch (IOException e) {
            String name = getClass().getName();
            throw new RuntimeException("Serializing " + name + " to a ByteString threw an IOException (should never happen).", e);
        }
    }

    public final byte[] zzK() {
        try {
            int zzM = zzM();
            byte[] bArr = new byte[zzM];
            zzbt zzbtVar = new zzbt(bArr, 0, zzM);
            zzag(zzbtVar);
            zzbtVar.zzB();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            throw new RuntimeException("Serializing " + name + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
