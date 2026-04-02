package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzzc implements zzadw {
    private final zzzb zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzzc(zzzb zzzbVar) {
        byte[] bArr = zzaco.zzb;
        this.zza = zzzbVar;
        zzzbVar.zzc = this;
    }

    private final Object zzR(zzadx zzadxVar, zzabq zzabqVar) throws IOException {
        Object zze = zzadxVar.zze();
        zzT(zze, zzadxVar, zzabqVar);
        zzadxVar.zzf(zze);
        return zze;
    }

    private final Object zzS(zzadx zzadxVar, zzabq zzabqVar) throws IOException {
        Object zze = zzadxVar.zze();
        zzU(zze, zzadxVar, zzabqVar);
        zzadxVar.zzf(zze);
        return zze;
    }

    private final void zzT(Object obj, zzadx zzadxVar, zzabq zzabqVar) throws IOException {
        int i = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzadxVar.zzh(obj, this, zzabqVar);
            if (this.zzb == this.zzc) {
                return;
            }
            throw new zzacq("Failed to parse the message.");
        } finally {
            this.zzc = i;
        }
    }

    private final void zzU(Object obj, zzadx zzadxVar, zzabq zzabqVar) throws IOException {
        zzzb zzzbVar;
        zzzb zzzbVar2 = this.zza;
        int zzn = zzzbVar2.zzn();
        if (zzzbVar2.zza >= zzzbVar2.zzb) {
            throw new zzacq("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int zze = zzzbVar2.zze(zzn);
        this.zza.zza++;
        zzadxVar.zzh(obj, this, zzabqVar);
        this.zza.zzz(0);
        zzzbVar.zza--;
        this.zza.zzA(zze);
    }

    private final void zzV(int i) throws IOException {
        if (this.zza.zzd() != i) {
            throw new zzacq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private final void zzW(int i) throws IOException {
        if ((this.zzb & 7) != i) {
            throw new zzacp("Protocol message tag had invalid wire type.");
        }
    }

    private static final void zzX(int i) throws IOException {
        if ((i & 3) != 0) {
            throw new zzacq("Failed to parse the message.");
        }
    }

    private static final void zzY(int i) throws IOException {
        if ((i & 7) != 0) {
            throw new zzacq("Failed to parse the message.");
        }
    }

    public static zzzc zzq(zzzb zzzbVar) {
        zzzc zzzcVar = zzzbVar.zzc;
        return zzzcVar != null ? zzzcVar : new zzzc(zzzbVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzA(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar = this.zza;
                int zzd = zzzbVar.zzd() + zzzbVar.zzn();
                do {
                    zzacgVar.zzh(this.zza.zzf());
                } while (this.zza.zzd() < zzd);
                zzV(zzd);
                return;
            }
            do {
                zzacgVar.zzh(this.zza.zzf());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar2 = this.zza;
                int zzd2 = zzzbVar2.zzd() + zzzbVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzf()));
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzf()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzB(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                int zzn = this.zza.zzn();
                zzX(zzn);
                int zzd = this.zza.zzd() + zzn;
                do {
                    zzacgVar.zzh(this.zza.zzg());
                } while (this.zza.zzd() < zzd);
                return;
            } else if (i2 != 5) {
                throw new zzacp("Protocol message tag had invalid wire type.");
            } else {
                do {
                    zzacgVar.zzh(this.zza.zzg());
                    if (this.zza.zzC()) {
                        return;
                    }
                    i = this.zza.zzm();
                } while (i == this.zzb);
            }
        } else {
            int i3 = this.zzb & 7;
            if (i3 == 2) {
                int zzn2 = this.zza.zzn();
                zzX(zzn2);
                int zzd2 = this.zza.zzd() + zzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                } while (this.zza.zzd() < zzd2);
                return;
            } else if (i3 != 5) {
                throw new zzacp("Protocol message tag had invalid wire type.");
            } else {
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                    if (this.zza.zzC()) {
                        return;
                    }
                    zzm = this.zza.zzm();
                } while (zzm == this.zzb);
                i = zzm;
            }
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzC(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzada) {
            zzada zzadaVar = (zzada) list;
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                int zzn = this.zza.zzn();
                zzY(zzn);
                int zzd = zzn + this.zza.zzd();
                do {
                    zzadaVar.zzf(this.zza.zzo());
                } while (this.zza.zzd() < zzd);
                return;
            }
            do {
                zzadaVar.zzf(this.zza.zzo());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                int zzn2 = this.zza.zzn();
                zzY(zzn2);
                int zzd2 = zzn2 + this.zza.zzd();
                do {
                    list.add(Long.valueOf(this.zza.zzo()));
                } while (this.zza.zzd() < zzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzo()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzD(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzabx) {
            zzabx zzabxVar = (zzabx) list;
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                int zzn = this.zza.zzn();
                zzX(zzn);
                int zzd = this.zza.zzd() + zzn;
                do {
                    zzabxVar.zzf(this.zza.zzc());
                } while (this.zza.zzd() < zzd);
                return;
            } else if (i2 != 5) {
                throw new zzacp("Protocol message tag had invalid wire type.");
            } else {
                do {
                    zzabxVar.zzf(this.zza.zzc());
                    if (this.zza.zzC()) {
                        return;
                    }
                    i = this.zza.zzm();
                } while (i == this.zzb);
            }
        } else {
            int i3 = this.zzb & 7;
            if (i3 == 2) {
                int zzn2 = this.zza.zzn();
                zzX(zzn2);
                int zzd2 = this.zza.zzd() + zzn2;
                do {
                    list.add(Float.valueOf(this.zza.zzc()));
                } while (this.zza.zzd() < zzd2);
                return;
            } else if (i3 != 5) {
                throw new zzacp("Protocol message tag had invalid wire type.");
            } else {
                do {
                    list.add(Float.valueOf(this.zza.zzc()));
                    if (this.zza.zzC()) {
                        return;
                    }
                    zzm = this.zza.zzm();
                } while (zzm == this.zzb);
                i = zzm;
            }
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    @Deprecated
    public final void zzE(List list, zzadx zzadxVar, zzabq zzabqVar) throws IOException {
        int zzm;
        int i = this.zzb;
        if ((i & 7) != 3) {
            throw new zzacp("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzR(zzadxVar, zzabqVar));
            if (this.zza.zzC() || this.zzd != 0) {
                return;
            }
            zzm = this.zza.zzm();
        } while (zzm == i);
        this.zzd = zzm;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzF(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar = this.zza;
                int zzd = zzzbVar.zzd() + zzzbVar.zzn();
                do {
                    zzacgVar.zzh(this.zza.zzh());
                } while (this.zza.zzd() < zzd);
                zzV(zzd);
                return;
            }
            do {
                zzacgVar.zzh(this.zza.zzh());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar2 = this.zza;
                int zzd2 = zzzbVar2.zzd() + zzzbVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzh()));
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzh()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzG(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzada) {
            zzada zzadaVar = (zzada) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar = this.zza;
                int zzd = zzzbVar.zzd() + zzzbVar.zzn();
                do {
                    zzadaVar.zzf(this.zza.zzp());
                } while (this.zza.zzd() < zzd);
                zzV(zzd);
                return;
            }
            do {
                zzadaVar.zzf(this.zza.zzp());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar2 = this.zza;
                int zzd2 = zzzbVar2.zzd() + zzzbVar2.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzp()));
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzp()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzH(List list, zzadx zzadxVar, zzabq zzabqVar) throws IOException {
        int zzm;
        int i = this.zzb;
        if ((i & 7) != 2) {
            throw new zzacp("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzS(zzadxVar, zzabqVar));
            if (this.zza.zzC() || this.zzd != 0) {
                return;
            }
            zzm = this.zza.zzm();
        } while (zzm == i);
        this.zzd = zzm;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzI(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                int zzn = this.zza.zzn();
                zzX(zzn);
                int zzd = this.zza.zzd() + zzn;
                do {
                    zzacgVar.zzh(this.zza.zzk());
                } while (this.zza.zzd() < zzd);
                return;
            } else if (i2 != 5) {
                throw new zzacp("Protocol message tag had invalid wire type.");
            } else {
                do {
                    zzacgVar.zzh(this.zza.zzk());
                    if (this.zza.zzC()) {
                        return;
                    }
                    i = this.zza.zzm();
                } while (i == this.zzb);
            }
        } else {
            int i3 = this.zzb & 7;
            if (i3 == 2) {
                int zzn2 = this.zza.zzn();
                zzX(zzn2);
                int zzd2 = this.zza.zzd() + zzn2;
                do {
                    list.add(Integer.valueOf(this.zza.zzk()));
                } while (this.zza.zzd() < zzd2);
                return;
            } else if (i3 != 5) {
                throw new zzacp("Protocol message tag had invalid wire type.");
            } else {
                do {
                    list.add(Integer.valueOf(this.zza.zzk()));
                    if (this.zza.zzC()) {
                        return;
                    }
                    zzm = this.zza.zzm();
                } while (zzm == this.zzb);
                i = zzm;
            }
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzJ(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzada) {
            zzada zzadaVar = (zzada) list;
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                int zzn = this.zza.zzn();
                zzY(zzn);
                int zzd = zzn + this.zza.zzd();
                do {
                    zzadaVar.zzf(this.zza.zzt());
                } while (this.zza.zzd() < zzd);
                return;
            }
            do {
                zzadaVar.zzf(this.zza.zzt());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                int zzn2 = this.zza.zzn();
                zzY(zzn2);
                int zzd2 = zzn2 + this.zza.zzd();
                do {
                    list.add(Long.valueOf(this.zza.zzt()));
                } while (this.zza.zzd() < zzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzt()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzK(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar = this.zza;
                int zzd = zzzbVar.zzd() + zzzbVar.zzn();
                do {
                    zzacgVar.zzh(this.zza.zzl());
                } while (this.zza.zzd() < zzd);
                zzV(zzd);
                return;
            }
            do {
                zzacgVar.zzh(this.zza.zzl());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar2 = this.zza;
                int zzd2 = zzzbVar2.zzd() + zzzbVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzl()));
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzl()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzL(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzada) {
            zzada zzadaVar = (zzada) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar = this.zza;
                int zzd = zzzbVar.zzd() + zzzbVar.zzn();
                do {
                    zzadaVar.zzf(this.zza.zzu());
                } while (this.zza.zzd() < zzd);
                zzV(zzd);
                return;
            }
            do {
                zzadaVar.zzf(this.zza.zzu());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar2 = this.zza;
                int zzd2 = zzzbVar2.zzd() + zzzbVar2.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzu()));
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzu()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    public final void zzM(List list, boolean z) throws IOException {
        int zzm;
        int i;
        if ((this.zzb & 7) != 2) {
            throw new zzacp("Protocol message tag had invalid wire type.");
        }
        if ((list instanceof zzacx) && !z) {
            zzacx zzacxVar = (zzacx) list;
            do {
                zzp();
                zzacxVar.zza();
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            do {
                list.add(z ? zzu() : zzt());
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzN(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzacg) {
            zzacg zzacgVar = (zzacg) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar = this.zza;
                int zzd = zzzbVar.zzd() + zzzbVar.zzn();
                do {
                    zzacgVar.zzh(this.zza.zzn());
                } while (this.zza.zzd() < zzd);
                zzV(zzd);
                return;
            }
            do {
                zzacgVar.zzh(this.zza.zzn());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar2 = this.zza;
                int zzd2 = zzzbVar2.zzd() + zzzbVar2.zzn();
                do {
                    list.add(Integer.valueOf(this.zza.zzn()));
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
                return;
            }
            do {
                list.add(Integer.valueOf(this.zza.zzn()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzO(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzada) {
            zzada zzadaVar = (zzada) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar = this.zza;
                int zzd = zzzbVar.zzd() + zzzbVar.zzn();
                do {
                    zzadaVar.zzf(this.zza.zzv());
                } while (this.zza.zzd() < zzd);
                zzV(zzd);
                return;
            }
            do {
                zzadaVar.zzf(this.zza.zzv());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar2 = this.zza;
                int zzd2 = zzzbVar2.zzd() + zzzbVar2.zzn();
                do {
                    list.add(Long.valueOf(this.zza.zzv()));
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
                return;
            }
            do {
                list.add(Long.valueOf(this.zza.zzv()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final boolean zzP() throws IOException {
        zzW(0);
        return this.zza.zzD();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final boolean zzQ() throws IOException {
        int i;
        if (this.zza.zzC() || (i = this.zzb) == this.zzc) {
            return false;
        }
        return this.zza.zzE(i);
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final double zza() throws IOException {
        zzW(1);
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final float zzb() throws IOException {
        zzW(5);
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final int zzc() throws IOException {
        int i = this.zzd;
        if (i != 0) {
            this.zzb = i;
            this.zzd = 0;
        } else {
            i = this.zza.zzm();
            this.zzb = i;
        }
        if (i == 0 || i == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return i >>> 3;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final int zze() throws IOException {
        zzW(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final int zzf() throws IOException {
        zzW(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final int zzg() throws IOException {
        zzW(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final int zzh() throws IOException {
        zzW(5);
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final int zzi() throws IOException {
        zzW(0);
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final int zzj() throws IOException {
        zzW(0);
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final long zzk() throws IOException {
        zzW(1);
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final long zzl() throws IOException {
        zzW(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final long zzm() throws IOException {
        zzW(1);
        return this.zza.zzt();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final long zzn() throws IOException {
        zzW(0);
        return this.zza.zzu();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final long zzo() throws IOException {
        zzW(0);
        return this.zza.zzv();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final zzyx zzp() throws IOException {
        zzW(2);
        return this.zza.zzw();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    @Deprecated
    public final Object zzr(Class cls, zzabq zzabqVar) throws IOException {
        zzW(3);
        return zzR(zzadt.zza().zzb(cls), zzabqVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final Object zzs(Class cls, zzabq zzabqVar) throws IOException {
        zzW(2);
        return zzS(zzadt.zza().zzb(cls), zzabqVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final String zzt() throws IOException {
        zzW(2);
        return this.zza.zzx();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final String zzu() throws IOException {
        zzW(2);
        return this.zza.zzy();
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzv(Object obj, zzadx zzadxVar, zzabq zzabqVar) throws IOException {
        zzW(3);
        zzT(obj, zzadxVar, zzabqVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzw(Object obj, zzadx zzadxVar, zzabq zzabqVar) throws IOException {
        zzW(2);
        zzU(obj, zzadxVar, zzabqVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzx(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzyo) {
            zzyo zzyoVar = (zzyo) list;
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar = this.zza;
                int zzd = zzzbVar.zzd() + zzzbVar.zzn();
                do {
                    zzyoVar.zze(this.zza.zzD());
                } while (this.zza.zzd() < zzd);
                zzV(zzd);
                return;
            }
            do {
                zzyoVar.zze(this.zza.zzD());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                zzzb zzzbVar2 = this.zza;
                int zzd2 = zzzbVar2.zzd() + zzzbVar2.zzn();
                do {
                    list.add(Boolean.valueOf(this.zza.zzD()));
                } while (this.zza.zzd() < zzd2);
                zzV(zzd2);
                return;
            }
            do {
                list.add(Boolean.valueOf(this.zza.zzD()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzy(List list) throws IOException {
        int zzm;
        if ((this.zzb & 7) != 2) {
            throw new zzacp("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzp());
            if (this.zza.zzC()) {
                return;
            }
            zzm = this.zza.zzm();
        } while (zzm == this.zzb);
        this.zzd = zzm;
    }

    @Override // com.google.android.gms.internal.gtm.zzadw
    public final void zzz(List list) throws IOException {
        int zzm;
        int i;
        if (list instanceof zzabn) {
            zzabn zzabnVar = (zzabn) list;
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                int zzn = this.zza.zzn();
                zzY(zzn);
                int zzd = zzn + this.zza.zzd();
                do {
                    zzabnVar.zzf(this.zza.zzb());
                } while (this.zza.zzd() < zzd);
                return;
            }
            do {
                zzabnVar.zzf(this.zza.zzb());
                if (this.zza.zzC()) {
                    return;
                }
                i = this.zza.zzm();
            } while (i == this.zzb);
        } else {
            int i3 = this.zzb & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new zzacp("Protocol message tag had invalid wire type.");
                }
                int zzn2 = this.zza.zzn();
                zzY(zzn2);
                int zzd2 = zzn2 + this.zza.zzd();
                do {
                    list.add(Double.valueOf(this.zza.zzb()));
                } while (this.zza.zzd() < zzd2);
                return;
            }
            do {
                list.add(Double.valueOf(this.zza.zzb()));
                if (this.zza.zzC()) {
                    return;
                }
                zzm = this.zza.zzm();
            } while (zzm == this.zzb);
            i = zzm;
        }
        this.zzd = i;
    }
}
