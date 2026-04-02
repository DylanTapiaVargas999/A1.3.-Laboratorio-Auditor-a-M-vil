package com.google.android.gms.internal.wearable;
/* loaded from: classes.dex */
final class zzh extends zzn {
    private final String zzb;
    private final int zzc;
    private final int zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzh(String str, boolean z, int i, zzd zzdVar, zze zzeVar, int i2, zzg zzgVar) {
        this.zzb = str;
        this.zzc = i;
        this.zzd = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzn) {
            zzn zznVar = (zzn) obj;
            if (this.zzb.equals(zznVar.zzc())) {
                zznVar.zzd();
                int i = this.zzc;
                int zze = zznVar.zze();
                if (i == 0) {
                    throw null;
                }
                if (i == zze) {
                    zznVar.zza();
                    zznVar.zzb();
                    int i2 = this.zzd;
                    int zzf = zznVar.zzf();
                    if (i2 == 0) {
                        throw null;
                    }
                    if (zzf == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.zzb.hashCode() ^ 1000003;
        int i = this.zzc;
        if (i != 0) {
            int i2 = (((hashCode * 1000003) ^ 1237) * 1000003) ^ i;
            if (this.zzd != 0) {
                return (i2 * 583896283) ^ 1;
            }
            throw null;
        }
        throw null;
    }

    public final String toString() {
        int i = this.zzc;
        String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS";
        String str2 = this.zzd == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.zzb;
        return "FileComplianceOptions{fileOwner=" + str3 + ", hasDifferentDmaOwner=false, fileChecks=" + str + ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=" + str2 + "}";
    }

    @Override // com.google.android.gms.internal.wearable.zzn
    public final zzd zza() {
        return null;
    }

    @Override // com.google.android.gms.internal.wearable.zzn
    public final zze zzb() {
        return null;
    }

    @Override // com.google.android.gms.internal.wearable.zzn
    public final String zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wearable.zzn
    public final boolean zzd() {
        return false;
    }

    @Override // com.google.android.gms.internal.wearable.zzn
    public final int zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wearable.zzn
    public final int zzf() {
        return this.zzd;
    }
}
