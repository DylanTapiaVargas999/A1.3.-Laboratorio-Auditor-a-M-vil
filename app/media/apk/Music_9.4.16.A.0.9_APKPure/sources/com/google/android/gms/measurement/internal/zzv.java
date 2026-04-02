package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzv extends zzpf {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzv(zzpk zzpkVar) {
        super(zzpkVar);
    }

    private final zzx zza(Integer num) {
        if (this.zzc.containsKey(num)) {
            return (zzx) this.zzc.get(num);
        }
        zzx zzxVar = new zzx(this, this.zza);
        this.zzc.put(num, zzxVar);
        return zzxVar;
    }

    private final boolean zza(int i, int i2) {
        zzx zzxVar = (zzx) this.zzc.get(Integer.valueOf(i));
        if (zzxVar == null) {
            return false;
        }
        return zzx.zza(zzxVar).get(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x05dd, code lost:
        r7 = zzj().zzr();
        r8 = com.google.android.gms.measurement.internal.zzhc.zza(r52.zza);
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x05ef, code lost:
        if (r9.zzi() == false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05f1, code lost:
        r9 = java.lang.Integer.valueOf(r9.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x05fa, code lost:
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x05fb, code lost:
        r7.zza("Invalid property filter ID. appId, id", r8, java.lang.String.valueOf(r9));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List zza(java.lang.String r53, java.util.List r54, java.util.List r55, java.lang.Long r56, java.lang.Long r57, boolean r58) {
        /*
            Method dump skipped, instructions count: 1710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzv.zza(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long, boolean):java.util.List");
    }

    @Override // com.google.android.gms.measurement.internal.zzpf
    protected final boolean zzc() {
        return false;
    }
}
