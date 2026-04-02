package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.zztu;
import com.google.android.gms.internal.cast.zztx;
/* loaded from: classes.dex */
public class zztu<MessageType extends zztx<MessageType, BuilderType>, BuilderType extends zztu<MessageType, BuilderType>> extends zzso<MessageType, BuilderType> {
    protected zztx zza;
    private final zztx zzb;

    /* JADX INFO: Access modifiers changed from: protected */
    public zztu(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzM()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzA();
    }

    private static void zza(Object obj, Object obj2) {
        zzvh.zza().zzb(obj.getClass()).zze(obj, obj2);
    }

    @Override // com.google.android.gms.internal.cast.zzso
    /* renamed from: zzp */
    public final zztu zzo() {
        zztu zztuVar = (zztu) this.zzb.zzb(5, null, null);
        zztuVar.zza = zzt();
        return zztuVar;
    }

    public final zztu zzq(zztx zztxVar) {
        if (!this.zzb.equals(zztxVar)) {
            if (!this.zza.zzM()) {
                zzw();
            }
            zza(this.zza, zztxVar);
        }
        return this;
    }

    public final MessageType zzr() {
        MessageType zzt = zzt();
        if (zztx.zzL(zzt, true)) {
            return zzt;
        }
        throw new zzvv(zzt);
    }

    @Override // com.google.android.gms.internal.cast.zzuz
    /* renamed from: zzs */
    public MessageType zzt() {
        if (this.zza.zzM()) {
            this.zza.zzH();
            return (MessageType) this.zza;
        }
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.cast.zzvb
    public final /* bridge */ /* synthetic */ zzva zzu() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzv() {
        if (this.zza.zzM()) {
            return;
        }
        zzw();
    }

    protected void zzw() {
        zztx zzA = this.zzb.zzA();
        zza(zzA, this.zza);
        this.zza = zzA;
    }

    @Override // com.google.android.gms.internal.cast.zzvb
    public final boolean zzx() {
        return zztx.zzL(this.zza, false);
    }
}
