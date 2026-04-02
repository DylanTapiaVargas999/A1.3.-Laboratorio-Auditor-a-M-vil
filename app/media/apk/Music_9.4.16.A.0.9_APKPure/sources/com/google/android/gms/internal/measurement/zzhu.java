package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.android.gms.internal.measurement.zzhr;
import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public abstract class zzhu<T> {
    private static final Object zza = new Object();
    private static volatile zzif zzb = null;
    private static volatile boolean zzc = false;
    private static zzij zzd;
    private static final AtomicInteger zze;
    private final zzic zzf;
    private final String zzg;
    private Object zzh;
    private volatile int zzi;
    private volatile T zzj;
    private final boolean zzk;
    private volatile boolean zzl;

    static {
        new AtomicReference();
        zzd = new zzij(new zzii() { // from class: com.google.android.gms.internal.measurement.zzhz
            @Override // com.google.android.gms.internal.measurement.zzii
            public final boolean zza() {
                return zzhu.zzd();
            }
        });
        zze = new AtomicInteger();
    }

    private zzhu(zzic zzicVar, String str, T t, boolean z) {
        this.zzi = -1;
        String str2 = zzicVar.zza;
        if (str2 == null && zzicVar.zzb == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str2 != null && zzicVar.zzb != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.zzf = zzicVar;
        this.zzg = str;
        this.zzh = t;
        this.zzk = z;
        this.zzl = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzhu zza(zzic zzicVar, String str, Boolean bool, boolean z) {
        return new zzib(zzicVar, str, bool, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzhu zza(zzic zzicVar, String str, Double d, boolean z) {
        return new zzia(zzicVar, str, d, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzhu zza(zzic zzicVar, String str, Long l, boolean z) {
        return new zzhy(zzicVar, str, l, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzhu zza(zzic zzicVar, String str, String str2, boolean z) {
        return new zzid(zzicVar, str, str2, true);
    }

    private final T zza(zzif zzifVar) {
        Function function;
        String str;
        zzic zzicVar = this.zzf;
        if (!zzicVar.zze && ((function = zzicVar.zzh) == null || ((Boolean) function.apply(zzifVar.zza())).booleanValue())) {
            zzhn zza2 = zzhn.zza(zzifVar.zza());
            zzic zzicVar2 = this.zzf;
            String zza3 = zzicVar2.zze ? null : zza(zzicVar2.zzc);
            if (zza3 != null && (str = (String) zza2.zza(zza3)) != null) {
                return zza((Object) str);
            }
        }
        return null;
    }

    private final String zza(String str) {
        if (str == null || !str.isEmpty()) {
            String str2 = this.zzg;
            return str + str2;
        }
        return this.zzg;
    }

    private final T zzb(zzif zzifVar) {
        Object zza2;
        zzhm zza3 = this.zzf.zzb != null ? zzht.zza(zzifVar.zza(), this.zzf.zzb) ? this.zzf.zzg ? zzhf.zza(zzifVar.zza().getContentResolver(), zzhv.zza(zzhv.zza(zzifVar.zza(), (String) Preconditions.checkNotNull(this.zzf.zzb.getLastPathSegment()))), new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhx
            @Override // java.lang.Runnable
            public final void run() {
                zzhu.zzc();
            }
        }) : zzhf.zza(zzifVar.zza().getContentResolver(), this.zzf.zzb, new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhx
            @Override // java.lang.Runnable
            public final void run() {
                zzhu.zzc();
            }
        }) : null : zzih.zza(zzifVar.zza(), (String) Preconditions.checkNotNull(this.zzf.zza), new Runnable() { // from class: com.google.android.gms.internal.measurement.zzhx
            @Override // java.lang.Runnable
            public final void run() {
                zzhu.zzc();
            }
        });
        if (zza3 == null || (zza2 = zza3.zza(zzb())) == null) {
            return null;
        }
        return zza(zza2);
    }

    public static void zzb(final Context context) {
        if (zzb != null || context == null) {
            return;
        }
        Object obj = zza;
        synchronized (obj) {
            try {
                if (zzb == null) {
                    synchronized (obj) {
                        zzif zzifVar = zzb;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (zzifVar != null) {
                            if (zzifVar.zza() != context) {
                            }
                        }
                        if (zzifVar != null) {
                            zzhf.zzb();
                            zzih.zza();
                            zzhn.zza();
                        }
                        zzb = new zzhg(context, Suppliers.memoize(new Supplier() { // from class: com.google.android.gms.internal.measurement.zzhw
                            @Override // com.google.common.base.Supplier
                            public final Object get() {
                                Optional zza2;
                                zza2 = zzhr.zza.zza(context);
                                return zza2;
                            }
                        }));
                        zze.incrementAndGet();
                    }
                }
            } finally {
            }
        }
    }

    public static void zzc() {
        zze.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean zzd() {
        return true;
    }

    private final T zze() {
        return (T) this.zzh;
    }

    public final T zza() {
        T zzb2;
        if (!this.zzk) {
            Preconditions.checkState(zzd.zza(this.zzg), "Attempt to access PhenotypeFlag not via codegen. All new PhenotypeFlags must be accessed through codegen APIs. If you believe you are seeing this error by mistake, you can add your flag to the exemption list located at //java/com/google/android/libraries/phenotype/client/lockdown/flags.textproto. Send the addition CL to ph-reviews@. See go/phenotype-android-codegen for information about generated code. See go/ph-lockdown for more information about this error.");
        }
        int i = zze.get();
        if (this.zzi < i) {
            synchronized (this) {
                try {
                    if (this.zzi < i) {
                        zzif zzifVar = zzb;
                        Optional absent = Optional.absent();
                        String str = null;
                        if (zzifVar != null && zzifVar.zzb() != null) {
                            absent = (Optional) ((Supplier) Preconditions.checkNotNull(zzifVar.zzb())).get();
                            if (absent.isPresent()) {
                                zzic zzicVar = this.zzf;
                                str = ((zzhs) absent.get()).zza(zzicVar.zzb, zzicVar.zza, zzicVar.zzd, this.zzg);
                            }
                        }
                        Preconditions.checkState(zzifVar != null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        if (!this.zzf.zzf ? (zzb2 = zzb(zzifVar)) == null && (zzb2 = zza(zzifVar)) == null : (zzb2 = zza(zzifVar)) == null && (zzb2 = zzb(zzifVar)) == null) {
                            zzb2 = zze();
                        }
                        if (absent.isPresent()) {
                            zzb2 = str == null ? zze() : zza((Object) str);
                        }
                        this.zzj = zzb2;
                        this.zzi = i;
                    }
                } finally {
                }
            }
        }
        return this.zzj;
    }

    abstract T zza(Object obj);

    public final String zzb() {
        return zza(this.zzf.zzd);
    }
}
