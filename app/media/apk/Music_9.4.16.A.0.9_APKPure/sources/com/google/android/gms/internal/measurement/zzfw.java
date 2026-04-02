package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzki;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.List;
/* loaded from: classes.dex */
public final class zzfw {

    /* loaded from: classes.dex */
    public static final class zza extends zzki<zza, C0001zza> implements zzlt {
        private static final zza zzc;
        private static volatile zzma<zza> zzd;
        private int zze;
        private int zzf;
        private zzkr<zze> zzg = zzki.zzcl();
        private zzkr<zzb> zzh = zzki.zzcl();
        private boolean zzi;
        private boolean zzj;

        /* renamed from: com.google.android.gms.internal.measurement.zzfw$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0001zza extends zzki.zzb<zza, C0001zza> implements zzlt {
            private C0001zza() {
                super(zza.zzc);
            }

            public final int zza() {
                return ((zza) this.zza).zzb();
            }

            public final C0001zza zza(int i, zzb.zza zzaVar) {
                zzal();
                zza.zza((zza) this.zza, i, (zzb) ((zzki) zzaVar.zzaj()));
                return this;
            }

            public final C0001zza zza(int i, zze.zza zzaVar) {
                zzal();
                zza.zza((zza) this.zza, i, (zze) ((zzki) zzaVar.zzaj()));
                return this;
            }

            public final zzb zza(int i) {
                return ((zza) this.zza).zza(i);
            }

            public final int zzb() {
                return ((zza) this.zza).zzc();
            }

            public final zze zzb(int i) {
                return ((zza) this.zza).zzb(i);
            }
        }

        static {
            zza zzaVar = new zza();
            zzc = zzaVar;
            zzki.zza(zza.class, zzaVar);
        }

        private zza() {
        }

        static /* synthetic */ void zza(zza zzaVar, int i, zzb zzbVar) {
            zzbVar.getClass();
            zzkr<zzb> zzkrVar = zzaVar.zzh;
            if (!zzkrVar.zzc()) {
                zzaVar.zzh = zzki.zza(zzkrVar);
            }
            zzaVar.zzh.set(i, zzbVar);
        }

        static /* synthetic */ void zza(zza zzaVar, int i, zze zzeVar) {
            zzeVar.getClass();
            zzkr<zze> zzkrVar = zzaVar.zzg;
            if (!zzkrVar.zzc()) {
                zzaVar.zzg = zzki.zza(zzkrVar);
            }
            zzaVar.zzg.set(i, zzeVar);
        }

        public final int zza() {
            return this.zzf;
        }

        public final zzb zza(int i) {
            return this.zzh.get(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzfv.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0001zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", zze.class, "zzh", zzb.class, "zzi", "zzj"});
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

        public final int zzb() {
            return this.zzh.size();
        }

        public final zze zzb(int i) {
            return this.zzg.get(i);
        }

        public final int zzc() {
            return this.zzg.size();
        }

        public final List<zzb> zze() {
            return this.zzh;
        }

        public final List<zze> zzf() {
            return this.zzg;
        }

        public final boolean zzg() {
            return (this.zze & 1) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzki<zzb, zza> implements zzlt {
        private static final zzb zzc;
        private static volatile zzma<zzb> zzd;
        private int zze;
        private int zzf;
        private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
        private zzkr<zzc> zzh = zzki.zzcl();
        private boolean zzi;
        private zzd zzj;
        private boolean zzk;
        private boolean zzl;
        private boolean zzm;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzb, zza> implements zzlt {
            private zza() {
                super(zzb.zzc);
            }

            public final int zza() {
                return ((zzb) this.zza).zza();
            }

            public final zza zza(int i, zzc zzcVar) {
                zzal();
                zzb.zza((zzb) this.zza, i, zzcVar);
                return this;
            }

            public final zza zza(String str) {
                zzal();
                zzb.zza((zzb) this.zza, str);
                return this;
            }

            public final zzc zza(int i) {
                return ((zzb) this.zza).zza(i);
            }

            public final String zzb() {
                return ((zzb) this.zza).zzf();
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzc = zzbVar;
            zzki.zza(zzb.class, zzbVar);
        }

        private zzb() {
        }

        static /* synthetic */ void zza(zzb zzbVar, int i, zzc zzcVar) {
            zzcVar.getClass();
            zzkr<zzc> zzkrVar = zzbVar.zzh;
            if (!zzkrVar.zzc()) {
                zzbVar.zzh = zzki.zza(zzkrVar);
            }
            zzbVar.zzh.set(i, zzcVar);
        }

        static /* synthetic */ void zza(zzb zzbVar, String str) {
            str.getClass();
            zzbVar.zze |= 2;
            zzbVar.zzg = str;
        }

        public static zza zzc() {
            return zzc.zzcg();
        }

        public final int zza() {
            return this.zzh.size();
        }

        public final zzc zza(int i) {
            return this.zzh.get(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzfv.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", zzc.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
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

        public final int zzb() {
            return this.zzf;
        }

        public final zzd zze() {
            zzd zzdVar = this.zzj;
            return zzdVar == null ? zzd.zzc() : zzdVar;
        }

        public final String zzf() {
            return this.zzg;
        }

        public final List<zzc> zzg() {
            return this.zzh;
        }

        public final boolean zzh() {
            return this.zzk;
        }

        public final boolean zzi() {
            return this.zzl;
        }

        public final boolean zzj() {
            return this.zzm;
        }

        public final boolean zzk() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzl() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzm() {
            return (this.zze & 64) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzc extends zzki<zzc, zza> implements zzlt {
        private static final zzc zzc;
        private static volatile zzma<zzc> zzd;
        private int zze;
        private zzf zzf;
        private zzd zzg;
        private boolean zzh;
        private String zzi = GoogleAnalyticsConstants.EMPTY_LABEL;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzc, zza> implements zzlt {
            private zza() {
                super(zzc.zzc);
            }

            public final zza zza(String str) {
                zzal();
                zzc.zza((zzc) this.zza, str);
                return this;
            }
        }

        static {
            zzc zzcVar = new zzc();
            zzc = zzcVar;
            zzki.zza(zzc.class, zzcVar);
        }

        private zzc() {
        }

        static /* synthetic */ void zza(zzc zzcVar, String str) {
            str.getClass();
            zzcVar.zze |= 8;
            zzcVar.zzi = str;
        }

        public static zzc zzb() {
            return zzc;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzfv.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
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

        public final zzd zzc() {
            zzd zzdVar = this.zzg;
            return zzdVar == null ? zzd.zzc() : zzdVar;
        }

        public final zzf zzd() {
            zzf zzfVar = this.zzf;
            return zzfVar == null ? zzf.zzd() : zzfVar;
        }

        public final String zze() {
            return this.zzi;
        }

        public final boolean zzf() {
            return this.zzh;
        }

        public final boolean zzg() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzh() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzi() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzj() {
            return (this.zze & 1) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzd extends zzki<zzd, zza> implements zzlt {
        private static final zzd zzc;
        private static volatile zzma<zzd> zzd;
        private int zze;
        private int zzf;
        private boolean zzg;
        private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
        private String zzi = GoogleAnalyticsConstants.EMPTY_LABEL;
        private String zzj = GoogleAnalyticsConstants.EMPTY_LABEL;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzd, zza> implements zzlt {
            private zza() {
                super(zzd.zzc);
            }
        }

        /* loaded from: classes.dex */
        public enum zzb implements zzkn {
            UNKNOWN_COMPARISON_TYPE(0),
            LESS_THAN(1),
            GREATER_THAN(2),
            EQUAL(3),
            BETWEEN(4);
            
            private final int zzg;

            zzb(int i) {
                this.zzg = i;
            }

            public static zzb zza(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    return null;
                                }
                                return BETWEEN;
                            }
                            return EQUAL;
                        }
                        return GREATER_THAN;
                    }
                    return LESS_THAN;
                }
                return UNKNOWN_COMPARISON_TYPE;
            }

            public static zzkm zzb() {
                return zzfx.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.measurement.zzkn
            public final int zza() {
                return this.zzg;
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzc = zzdVar;
            zzki.zza(zzd.class, zzdVar);
        }

        private zzd() {
        }

        public static zzd zzc() {
            return zzc;
        }

        public final zzb zza() {
            zzb zza2 = zzb.zza(this.zzf);
            return zza2 == null ? zzb.UNKNOWN_COMPARISON_TYPE : zza2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzfv.zza[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", zzb.zzb(), "zzg", "zzh", "zzi", "zzj"});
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

        public final String zzd() {
            return this.zzh;
        }

        public final String zze() {
            return this.zzj;
        }

        public final String zzf() {
            return this.zzi;
        }

        public final boolean zzg() {
            return this.zzg;
        }

        public final boolean zzh() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzi() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzj() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzk() {
            return (this.zze & 16) != 0;
        }

        public final boolean zzl() {
            return (this.zze & 8) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class zze extends zzki<zze, zza> implements zzlt {
        private static final zze zzc;
        private static volatile zzma<zze> zzd;
        private int zze;
        private int zzf;
        private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
        private zzc zzh;
        private boolean zzi;
        private boolean zzj;
        private boolean zzk;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zze, zza> implements zzlt {
            private zza() {
                super(zze.zzc);
            }

            public final zza zza(String str) {
                zzal();
                zze.zza((zze) this.zza, str);
                return this;
            }
        }

        static {
            zze zzeVar = new zze();
            zzc = zzeVar;
            zzki.zza(zze.class, zzeVar);
        }

        private zze() {
        }

        static /* synthetic */ void zza(zze zzeVar, String str) {
            str.getClass();
            zzeVar.zze |= 2;
            zzeVar.zzg = str;
        }

        public static zza zzc() {
            return zzc.zzcg();
        }

        public final int zza() {
            return this.zzf;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzfv.zza[i - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
                case 4:
                    return zzc;
                case 5:
                    zzma<zze> zzmaVar = zzd;
                    if (zzmaVar == null) {
                        synchronized (zze.class) {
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

        public final zzc zzb() {
            zzc zzcVar = this.zzh;
            return zzcVar == null ? zzc.zzb() : zzcVar;
        }

        public final String zze() {
            return this.zzg;
        }

        public final boolean zzf() {
            return this.zzi;
        }

        public final boolean zzg() {
            return this.zzj;
        }

        public final boolean zzh() {
            return this.zzk;
        }

        public final boolean zzi() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzj() {
            return (this.zze & 32) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzf extends zzki<zzf, zza> implements zzlt {
        private static final zzf zzc;
        private static volatile zzma<zzf> zzd;
        private int zze;
        private int zzf;
        private boolean zzh;
        private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
        private zzkr<String> zzi = zzki.zzcl();

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzf, zza> implements zzlt {
            private zza() {
                super(zzf.zzc);
            }
        }

        /* loaded from: classes.dex */
        public enum zzb implements zzkn {
            UNKNOWN_MATCH_TYPE(0),
            REGEXP(1),
            BEGINS_WITH(2),
            ENDS_WITH(3),
            PARTIAL(4),
            EXACT(5),
            IN_LIST(6);
            
            private final int zzi;

            zzb(int i) {
                this.zzi = i;
            }

            public static zzb zza(int i) {
                switch (i) {
                    case 0:
                        return UNKNOWN_MATCH_TYPE;
                    case 1:
                        return REGEXP;
                    case 2:
                        return BEGINS_WITH;
                    case 3:
                        return ENDS_WITH;
                    case 4:
                        return PARTIAL;
                    case 5:
                        return EXACT;
                    case 6:
                        return IN_LIST;
                    default:
                        return null;
                }
            }

            public static zzkm zzb() {
                return zzfy.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzi + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.measurement.zzkn
            public final int zza() {
                return this.zzi;
            }
        }

        static {
            zzf zzfVar = new zzf();
            zzc = zzfVar;
            zzki.zza(zzf.class, zzfVar);
        }

        private zzf() {
        }

        public static zzf zzd() {
            return zzc;
        }

        public final int zza() {
            return this.zzi.size();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzfv.zza[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", zzb.zzb(), "zzg", "zzh", "zzi"});
                case 4:
                    return zzc;
                case 5:
                    zzma<zzf> zzmaVar = zzd;
                    if (zzmaVar == null) {
                        synchronized (zzf.class) {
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

        public final zzb zzb() {
            zzb zza2 = zzb.zza(this.zzf);
            return zza2 == null ? zzb.UNKNOWN_MATCH_TYPE : zza2;
        }

        public final String zze() {
            return this.zzg;
        }

        public final List<String> zzf() {
            return this.zzi;
        }

        public final boolean zzg() {
            return this.zzh;
        }

        public final boolean zzh() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzi() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzj() {
            return (this.zze & 1) != 0;
        }
    }
}
