package com.google.android.gms.internal.wearable;

import com.google.android.gms.internal.wearable.zzck;
import com.google.android.gms.internal.wearable.zzco;
/* loaded from: classes.dex */
public class zzck<MessageType extends zzco<MessageType, BuilderType>, BuilderType extends zzck<MessageType, BuilderType>> extends zzaz<MessageType, BuilderType> {
    protected zzco zza;
    private final zzco zzb;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzck(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzad()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzP();
    }

    @Override // com.google.android.gms.internal.wearable.zzdt
    public final /* bridge */ /* synthetic */ zzds zzaf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.wearable.zzdt
    public final boolean zzah() {
        return zzco.zzac(this.zza, false);
    }

    @Override // com.google.android.gms.internal.wearable.zzaz
    /* renamed from: zzq */
    public final zzck zzo() {
        zzck zzckVar = (zzck) this.zzb.zzG(5, null, null);
        zzckVar.zza = zzt();
        return zzckVar;
    }

    public final MessageType zzr() {
        MessageType zzt = zzt();
        if (zzco.zzac(zzt, true)) {
            return zzt;
        }
        throw new zzeo(zzt);
    }

    @Override // com.google.android.gms.internal.wearable.zzdr
    /* renamed from: zzs */
    public MessageType zzt() {
        if (this.zza.zzad()) {
            this.zza.zzY();
            return (MessageType) this.zza;
        }
        return (MessageType) this.zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzv() {
        if (this.zza.zzad()) {
            return;
        }
        zzw();
    }

    protected void zzw() {
        zzco zzP = this.zzb.zzP();
        zzea.zza().zzb(zzP.getClass()).zzg(zzP, this.zza);
        this.zza = zzP;
    }
}
