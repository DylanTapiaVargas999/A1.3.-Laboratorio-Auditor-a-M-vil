package com.google.android.gms.cast.internal;
/* loaded from: classes.dex */
public abstract class zzq {
    protected final Logger zza;
    private final String zzb;
    private zzas zzc;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzq(String str, String str2, String str3) {
        CastUtils.throwIfInvalidNamespace(str);
        this.zzb = str;
        this.zza = new Logger("MediaControlChannel", null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long zzd() {
        zzas zzasVar = this.zzc;
        if (zzasVar == null) {
            this.zza.e("Attempt to generate requestId without a sink", new Object[0]);
            return 0L;
        }
        return zzasVar.zza();
    }

    public final String zze() {
        return this.zzb;
    }

    public abstract void zzf();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzg(String str, long j, String str2) {
        this.zza.v("Sending text message: %s to: %s", str, null);
        zzas zzasVar = this.zzc;
        if (zzasVar == null) {
            this.zza.e("Attempt to send text message without a sink", new Object[0]);
        } else {
            zzasVar.zzb(this.zzb, str, j, null);
        }
    }

    public final void zzh(zzas zzasVar) {
        this.zzc = zzasVar;
        if (zzasVar == null) {
            zzf();
        }
    }
}
