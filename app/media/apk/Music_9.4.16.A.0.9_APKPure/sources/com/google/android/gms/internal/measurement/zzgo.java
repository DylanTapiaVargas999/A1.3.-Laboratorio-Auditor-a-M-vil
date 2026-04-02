package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzki;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.List;
/* loaded from: classes.dex */
public final class zzgo {

    /* loaded from: classes.dex */
    public static final class zza extends zzki<zza, C0007zza> implements zzlt {
        private static final zza zzc;
        private static volatile zzma<zza> zzd;
        private zzkr<zzb> zze = zzki.zzcl();

        /* renamed from: com.google.android.gms.internal.measurement.zzgo$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0007zza extends zzki.zzb<zza, C0007zza> implements zzlt {
            private C0007zza() {
                super(zza.zzc);
            }
        }

        static {
            zza zzaVar = new zza();
            zzc = zzaVar;
            zzki.zza(zza.class, zzaVar);
        }

        private zza() {
        }

        public static zza zzc() {
            return zzc;
        }

        public final int zza() {
            return this.zze.size();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgq.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0007zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzb.class});
                case 4:
                    return zzc;
                case 5:
                    zzma<zza> zzmaVar = zzd;
                    if (zzmaVar == null) {
                        synchronized (zza.class) {
                            try {
                                zzmaVar = zzd;
                                if (zzmaVar == null) {
                                    zzmaVar = new zzki.zza<>(zzc);
                                    zzd = zzmaVar;
                                }
                            } finally {
                            }
                        }
                    }
                    return zzmaVar;
                case 6:
                    return (byte) 1;
                default:
                    throw null;
            }
        }

        public final List<zzb> zzd() {
            return this.zze;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzki<zzb, zza> implements zzlt {
        private static final zzb zzc;
        private static volatile zzma<zzb> zzd;
        private int zze;
        private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
        private zzkr<zzd> zzg = zzki.zzcl();

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzb, zza> implements zzlt {
            private zza() {
                super(zzb.zzc);
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzc = zzbVar;
            zzki.zza(zzb.class, zzbVar);
        }

        private zzb() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgq.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", zzd.class});
                case 4:
                    return zzc;
                case 5:
                    zzma<zzb> zzmaVar = zzd;
                    if (zzmaVar == null) {
                        synchronized (zzb.class) {
                            try {
                                zzmaVar = zzd;
                                if (zzmaVar == null) {
                                    zzmaVar = new zzki.zza<>(zzc);
                                    zzd = zzmaVar;
                                }
                            } finally {
                            }
                        }
                    }
                    return zzmaVar;
                case 6:
                    return (byte) 1;
                default:
                    throw null;
            }
        }

        public final String zzb() {
            return this.zzf;
        }

        public final List<zzd> zzc() {
            return this.zzg;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzc extends zzki<zzc, zza> implements zzlt {
        private static final zzc zzc;
        private static volatile zzma<zzc> zzd;
        private int zze;
        private zzkr<zzd> zzf = zzki.zzcl();
        private zza zzg;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzc, zza> implements zzlt {
            private zza() {
                super(zzc.zzc);
            }
        }

        static {
            zzc zzcVar = new zzc();
            zzc = zzcVar;
            zzki.zza(zzc.class, zzcVar);
        }

        private zzc() {
        }

        public final zza zza() {
            zza zzaVar = this.zzg;
            return zzaVar == null ? zza.zzc() : zzaVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgq.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", zzd.class, "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzma<zzc> zzmaVar = zzd;
                    if (zzmaVar == null) {
                        synchronized (zzc.class) {
                            try {
                                zzmaVar = zzd;
                                if (zzmaVar == null) {
                                    zzmaVar = new zzki.zza<>(zzc);
                                    zzd = zzmaVar;
                                }
                            } finally {
                            }
                        }
                    }
                    return zzmaVar;
                case 6:
                    return (byte) 1;
                default:
                    throw null;
            }
        }

        public final List<zzd> zzc() {
            return this.zzf;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzd extends zzki<zzd, zzb> implements zzlt {
        private static final zzd zzc;
        private static volatile zzma<zzd> zzd;
        private int zze;
        private int zzf;
        private zzkr<zzd> zzg = zzki.zzcl();
        private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
        private String zzi = GoogleAnalyticsConstants.EMPTY_LABEL;
        private boolean zzj;
        private double zzk;

        /* loaded from: classes.dex */
        public enum zza implements zzkn {
            UNKNOWN(0),
            STRING(1),
            NUMBER(2),
            BOOLEAN(3),
            STATEMENT(4);
            
            private final int zzg;

            zza(int i) {
                this.zzg = i;
            }

            public static zza zza(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    return null;
                                }
                                return STATEMENT;
                            }
                            return BOOLEAN;
                        }
                        return NUMBER;
                    }
                    return STRING;
                }
                return UNKNOWN;
            }

            public static zzkm zzb() {
                return zzgs.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.measurement.zzkn
            public final int zza() {
                return this.zzg;
            }
        }

        /* loaded from: classes.dex */
        public static final class zzb extends zzki.zzb<zzd, zzb> implements zzlt {
            private zzb() {
                super(zzd.zzc);
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzc = zzdVar;
            zzki.zza(zzd.class, zzdVar);
        }

        private zzd() {
        }

        public final double zza() {
            return this.zzk;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgq.zza[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zzb();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", zza.zzb(), "zzg", zzd.class, "zzh", "zzi", "zzj", "zzk"});
                case 4:
                    return zzc;
                case 5:
                    zzma<zzd> zzmaVar = zzd;
                    if (zzmaVar == null) {
                        synchronized (zzd.class) {
                            try {
                                zzmaVar = zzd;
                                if (zzmaVar == null) {
                                    zzmaVar = new zzki.zza<>(zzc);
                                    zzd = zzmaVar;
                                }
                            } finally {
                            }
                        }
                    }
                    return zzmaVar;
                case 6:
                    return (byte) 1;
                default:
                    throw null;
            }
        }

        public final zza zzb() {
            zza zza2 = zza.zza(this.zzf);
            return zza2 == null ? zza.UNKNOWN : zza2;
        }

        public final String zzd() {
            return this.zzh;
        }

        public final String zze() {
            return this.zzi;
        }

        public final List<zzd> zzf() {
            return this.zzg;
        }

        public final boolean zzg() {
            return this.zzj;
        }

        public final boolean zzh() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzi() {
            return (this.zze & 16) != 0;
        }

        public final boolean zzj() {
            return (this.zze & 4) != 0;
        }
    }
}
