package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgo;
import com.google.android.gms.internal.measurement.zzki;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class zzfz {

    /* loaded from: classes.dex */
    public static final class zza extends zzki<zza, zzb> implements zzlt {
        private static final zza zzc;
        private static volatile zzma<zza> zzd;
        private int zze;
        private boolean zzi;
        private zzkr<C0002zza> zzf = zzki.zzcl();
        private zzkr<zzc> zzg = zzki.zzcl();
        private zzkr<zzf> zzh = zzki.zzcl();
        private zzkr<C0002zza> zzj = zzki.zzcl();

        /* renamed from: com.google.android.gms.internal.measurement.zzfz$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0002zza extends zzki<C0002zza, C0003zza> implements zzlt {
            private static final C0002zza zzc;
            private static volatile zzma<C0002zza> zzd;
            private int zze;
            private int zzf;
            private int zzg;

            /* renamed from: com.google.android.gms.internal.measurement.zzfz$zza$zza$zza  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0003zza extends zzki.zzb<C0002zza, C0003zza> implements zzlt {
                private C0003zza() {
                    super(C0002zza.zzc);
                }
            }

            static {
                C0002zza c0002zza = new C0002zza();
                zzc = c0002zza;
                zzki.zza(C0002zza.class, c0002zza);
            }

            private C0002zza() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.measurement.zzki
            public final Object zza(int i, Object obj, Object obj2) {
                switch (zzgb.zza[i - 1]) {
                    case 1:
                        return new C0002zza();
                    case 2:
                        return new C0003zza();
                    case 3:
                        return zzki.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zze.zzb(), "zzg", zzd.zzb()});
                    case 4:
                        return zzc;
                    case 5:
                        zzma<C0002zza> zzmaVar = zzd;
                        if (zzmaVar == null) {
                            synchronized (C0002zza.class) {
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

            public final zzd zzb() {
                zzd zza = zzd.zza(this.zzg);
                return zza == null ? zzd.CONSENT_STATUS_UNSPECIFIED : zza;
            }

            public final zze zzc() {
                zze zza = zze.zza(this.zzf);
                return zza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zza;
            }
        }

        /* loaded from: classes.dex */
        public static final class zzb extends zzki.zzb<zza, zzb> implements zzlt {
            private zzb() {
                super(zza.zzc);
            }
        }

        /* loaded from: classes.dex */
        public static final class zzc extends zzki<zzc, C0004zza> implements zzlt {
            private static final zzc zzc;
            private static volatile zzma<zzc> zzd;
            private int zze;
            private int zzf;
            private int zzg;

            /* renamed from: com.google.android.gms.internal.measurement.zzfz$zza$zzc$zza  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0004zza extends zzki.zzb<zzc, C0004zza> implements zzlt {
                private C0004zza() {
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

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.measurement.zzki
            public final Object zza(int i, Object obj, Object obj2) {
                switch (zzgb.zza[i - 1]) {
                    case 1:
                        return new zzc();
                    case 2:
                        return new C0004zza();
                    case 3:
                        return zzki.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zze.zzb(), "zzg", zze.zzb()});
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

            public final zze zzb() {
                zze zza = zze.zza(this.zzg);
                return zza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zza;
            }

            public final zze zzc() {
                zze zza = zze.zza(this.zzf);
                return zza == null ? zze.CONSENT_TYPE_UNSPECIFIED : zza;
            }
        }

        /* loaded from: classes.dex */
        public enum zzd implements zzkn {
            CONSENT_STATUS_UNSPECIFIED(0),
            GRANTED(1),
            DENIED(2);
            
            private final int zze;

            zzd(int i) {
                this.zze = i;
            }

            public static zzd zza(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            return null;
                        }
                        return DENIED;
                    }
                    return GRANTED;
                }
                return CONSENT_STATUS_UNSPECIFIED;
            }

            public static zzkm zzb() {
                return zzgc.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.measurement.zzkn
            public final int zza() {
                return this.zze;
            }
        }

        /* loaded from: classes.dex */
        public enum zze implements zzkn {
            CONSENT_TYPE_UNSPECIFIED(0),
            AD_STORAGE(1),
            ANALYTICS_STORAGE(2),
            AD_USER_DATA(3),
            AD_PERSONALIZATION(4);
            
            private final int zzg;

            zze(int i) {
                this.zzg = i;
            }

            public static zze zza(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    return null;
                                }
                                return AD_PERSONALIZATION;
                            }
                            return AD_USER_DATA;
                        }
                        return ANALYTICS_STORAGE;
                    }
                    return AD_STORAGE;
                }
                return CONSENT_TYPE_UNSPECIFIED;
            }

            public static zzkm zzb() {
                return zzgd.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zze.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.measurement.zzkn
            public final int zza() {
                return this.zzg;
            }
        }

        /* loaded from: classes.dex */
        public static final class zzf extends zzki<zzf, C0005zza> implements zzlt {
            private static final zzf zzc;
            private static volatile zzma<zzf> zzd;
            private int zze;
            private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
            private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;

            /* renamed from: com.google.android.gms.internal.measurement.zzfz$zza$zzf$zza  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0005zza extends zzki.zzb<zzf, C0005zza> implements zzlt {
                private C0005zza() {
                    super(zzf.zzc);
                }
            }

            static {
                zzf zzfVar = new zzf();
                zzc = zzfVar;
                zzki.zza(zzf.class, zzfVar);
            }

            private zzf() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.measurement.zzki
            public final Object zza(int i, Object obj, Object obj2) {
                switch (zzgb.zza[i - 1]) {
                    case 1:
                        return new zzf();
                    case 2:
                        return new C0005zza();
                    case 3:
                        return zzki.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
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

            public final String zzb() {
                return this.zzf;
            }
        }

        static {
            zza zzaVar = new zza();
            zzc = zzaVar;
            zzki.zza(zza.class, zzaVar);
        }

        private zza() {
        }

        public static zza zzb() {
            return zzc;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new zzb();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zze", "zzf", C0002zza.class, "zzg", zzc.class, "zzh", zzf.class, "zzi", "zzj", C0002zza.class});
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

        public final List<zzf> zzc() {
            return this.zzh;
        }

        public final List<C0002zza> zzd() {
            return this.zzf;
        }

        public final List<zzc> zze() {
            return this.zzg;
        }

        public final List<C0002zza> zzf() {
            return this.zzj;
        }

        public final boolean zzg() {
            return this.zzi;
        }

        public final boolean zzh() {
            return (this.zze & 1) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzb extends zzki<zzb, zza> implements zzlt {
        private static final zzb zzc;
        private static volatile zzma<zzb> zzd;
        private int zze;
        private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
        private zzkr<zzg> zzg = zzki.zzcl();
        private boolean zzh;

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
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", zzg.class, "zzh"});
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
    }

    /* loaded from: classes.dex */
    public static final class zzc extends zzki<zzc, zza> implements zzlt {
        private static final zzc zzc;
        private static volatile zzma<zzc> zzd;
        private int zze;
        private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
        private boolean zzg;
        private boolean zzh;
        private int zzi;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzc, zza> implements zzlt {
            private zza() {
                super(zzc.zzc);
            }

            public final int zza() {
                return ((zzc) this.zza).zza();
            }

            public final zza zza(String str) {
                zzal();
                zzc.zza((zzc) this.zza, str);
                return this;
            }

            public final String zzb() {
                return ((zzc) this.zza).zzc();
            }

            public final boolean zzc() {
                return ((zzc) this.zza).zzd();
            }

            public final boolean zzd() {
                return ((zzc) this.zza).zze();
            }

            public final boolean zze() {
                return ((zzc) this.zza).zzf();
            }

            public final boolean zzf() {
                return ((zzc) this.zza).zzg();
            }

            public final boolean zzg() {
                return ((zzc) this.zza).zzh();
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
            zzcVar.zze |= 1;
            zzcVar.zzf = str;
        }

        public final int zza() {
            return this.zzi;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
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

        public final String zzc() {
            return this.zzf;
        }

        public final boolean zzd() {
            return this.zzg;
        }

        public final boolean zze() {
            return this.zzh;
        }

        public final boolean zzf() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzg() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzh() {
            return (this.zze & 8) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzd extends zzki<zzd, zza> implements zzlt {
        private static final zzd zzc;
        private static volatile zzma<zzd> zzd;
        private int zze;
        private long zzf;
        private int zzh;
        private boolean zzm;
        private zza zzr;
        private zzf zzs;
        private zzi zzt;
        private zzg zzu;
        private zze zzv;
        private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
        private zzkr<zzh> zzi = zzki.zzcl();
        private zzkr<zzc> zzj = zzki.zzcl();
        private zzkr<zzfw.zza> zzk = zzki.zzcl();
        private String zzl = GoogleAnalyticsConstants.EMPTY_LABEL;
        private zzkr<zzgo.zzc> zzn = zzki.zzcl();
        private zzkr<zzb> zzo = zzki.zzcl();
        private String zzp = GoogleAnalyticsConstants.EMPTY_LABEL;
        private String zzq = GoogleAnalyticsConstants.EMPTY_LABEL;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzd, zza> implements zzlt {
            private zza() {
                super(zzd.zzc);
            }

            public final int zza() {
                return ((zzd) this.zza).zzb();
            }

            public final zzc zza(int i) {
                return ((zzd) this.zza).zza(i);
            }

            public final zza zza(int i, zzc.zza zzaVar) {
                zzal();
                zzd.zza((zzd) this.zza, i, (zzc) ((zzki) zzaVar.zzaj()));
                return this;
            }

            public final zza zzb() {
                zzal();
                zzd.zza((zzd) this.zza);
                return this;
            }

            public final zza zzc() {
                zzal();
                zzd.zzb((zzd) this.zza);
                return this;
            }

            public final String zzd() {
                return ((zzd) this.zza).zzj();
            }

            public final List<zzfw.zza> zze() {
                return Collections.unmodifiableList(((zzd) this.zza).zzk());
            }

            public final List<zzb> zzf() {
                return Collections.unmodifiableList(((zzd) this.zza).zzl());
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzc = zzdVar;
            zzki.zza(zzd.class, zzdVar);
        }

        private zzd() {
        }

        static /* synthetic */ void zza(zzd zzdVar) {
            zzdVar.zzk = zzki.zzcl();
        }

        static /* synthetic */ void zza(zzd zzdVar, int i, zzc zzcVar) {
            zzcVar.getClass();
            zzkr<zzc> zzkrVar = zzdVar.zzj;
            if (!zzkrVar.zzc()) {
                zzdVar.zzj = zzki.zza(zzkrVar);
            }
            zzdVar.zzj.set(i, zzcVar);
        }

        static /* synthetic */ void zzb(zzd zzdVar) {
            zzdVar.zzn = zzki.zzcl();
        }

        public static zza zze() {
            return zzc.zzcg();
        }

        public static zzd zzg() {
            return zzc;
        }

        public final int zza() {
            return this.zzn.size();
        }

        public final zzc zza(int i) {
            return this.zzj.get(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzh.class, "zzj", zzc.class, "zzk", zzfw.zza.class, "zzl", "zzm", "zzn", zzgo.zzc.class, "zzo", zzb.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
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

        public final int zzb() {
            return this.zzj.size();
        }

        public final long zzc() {
            return this.zzf;
        }

        public final zza zzd() {
            zza zzaVar = this.zzr;
            return zzaVar == null ? zza.zzb() : zzaVar;
        }

        public final zzi zzh() {
            zzi zziVar = this.zzt;
            return zziVar == null ? zzi.zzc() : zziVar;
        }

        public final String zzi() {
            return this.zzg;
        }

        public final String zzj() {
            return this.zzp;
        }

        public final List<zzfw.zza> zzk() {
            return this.zzk;
        }

        public final List<zzb> zzl() {
            return this.zzo;
        }

        public final List<zzgo.zzc> zzm() {
            return this.zzn;
        }

        public final List<zzh> zzn() {
            return this.zzi;
        }

        public final boolean zzo() {
            return (this.zze & 128) != 0;
        }

        public final boolean zzp() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzq() {
            return (this.zze & 512) != 0;
        }

        public final boolean zzr() {
            return (this.zze & 1) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class zze extends zzki<zze, zza> implements zzlt {
        private static final zze zzc;
        private static volatile zzma<zze> zzd;
        private zzkr<String> zze = zzki.zzcl();

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zze, zza> implements zzlt {
            private zza() {
                super(zze.zzc);
            }
        }

        static {
            zze zzeVar = new zze();
            zzc = zzeVar;
            zzki.zza(zze.class, zzeVar);
        }

        private zze() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zze"});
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
    }

    /* loaded from: classes.dex */
    public static final class zzf extends zzki<zzf, zza> implements zzlt {
        private static final zzf zzc;
        private static volatile zzma<zzf> zzd;
        private int zze;
        private int zzf = 14;
        private int zzg = 11;
        private int zzh = 60;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzf, zza> implements zzlt {
            private zza() {
                super(zzf.zzc);
            }
        }

        static {
            zzf zzfVar = new zzf();
            zzc = zzfVar;
            zzki.zza(zzf.class, zzfVar);
        }

        private zzf() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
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
    }

    /* loaded from: classes.dex */
    public static final class zzg extends zzki<zzg, zza> implements zzlt {
        private static final zzg zzc;
        private static volatile zzma<zzg> zzd;
        private int zze;
        private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
        private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzg, zza> implements zzlt {
            private zza() {
                super(zzg.zzc);
            }
        }

        static {
            zzg zzgVar = new zzg();
            zzc = zzgVar;
            zzki.zza(zzg.class, zzgVar);
        }

        private zzg() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzg();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzma<zzg> zzmaVar = zzd;
                    if (zzmaVar == null) {
                        synchronized (zzg.class) {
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
    }

    /* loaded from: classes.dex */
    public static final class zzh extends zzki<zzh, zza> implements zzlt {
        private static final zzh zzc;
        private static volatile zzma<zzh> zzd;
        private int zze;
        private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
        private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzh, zza> implements zzlt {
            private zza() {
                super(zzh.zzc);
            }
        }

        static {
            zzh zzhVar = new zzh();
            zzc = zzhVar;
            zzki.zza(zzh.class, zzhVar);
        }

        private zzh() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzma<zzh> zzmaVar = zzd;
                    if (zzmaVar == null) {
                        synchronized (zzh.class) {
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

        public final String zzc() {
            return this.zzg;
        }
    }

    /* loaded from: classes.dex */
    public static final class zzi extends zzki<zzi, zza> implements zzlt {
        private static final zzi zzc;
        private static volatile zzma<zzi> zzd;
        private int zze;
        private int zzi;
        private String zzf = GoogleAnalyticsConstants.EMPTY_LABEL;
        private String zzg = GoogleAnalyticsConstants.EMPTY_LABEL;
        private String zzh = GoogleAnalyticsConstants.EMPTY_LABEL;
        private String zzj = GoogleAnalyticsConstants.EMPTY_LABEL;

        /* loaded from: classes.dex */
        public static final class zza extends zzki.zzb<zzi, zza> implements zzlt {
            private zza() {
                super(zzi.zzc);
            }
        }

        static {
            zzi zziVar = new zzi();
            zzc = zziVar;
            zzki.zza(zzi.class, zziVar);
        }

        private zzi() {
        }

        public static zzi zzc() {
            return zzc;
        }

        public final int zza() {
            return this.zzi;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.zzki
        public final Object zza(int i, Object obj, Object obj2) {
            switch (zzgb.zza[i - 1]) {
                case 1:
                    return new zzi();
                case 2:
                    return new zza();
                case 3:
                    return zzki.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
                case 4:
                    return zzc;
                case 5:
                    zzma<zzi> zzmaVar = zzd;
                    if (zzmaVar == null) {
                        synchronized (zzi.class) {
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
            return this.zzg;
        }

        public final String zze() {
            return this.zzj;
        }

        public final String zzf() {
            return this.zzf;
        }
    }
}
