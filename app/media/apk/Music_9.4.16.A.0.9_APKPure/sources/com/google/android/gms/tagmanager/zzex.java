package com.google.android.gms.tagmanager;

import android.os.Handler;
import android.os.Message;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzex implements Handler.Callback {
    final /* synthetic */ zzey zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzex(zzey zzeyVar) {
        this.zza = zzeyVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        boolean zzm;
        if (message.what == 1) {
            obj = zzfa.zza;
            if (obj.equals(message.obj)) {
                this.zza.zza.zza();
                zzey zzeyVar = this.zza;
                zzm = zzeyVar.zza.zzm();
                if (!zzm) {
                    zzeyVar.zzc(1800000L);
                }
            }
        }
        return true;
    }
}
