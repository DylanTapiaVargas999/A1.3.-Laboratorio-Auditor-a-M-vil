package com.google.android.gms.cast.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.cast.Cast;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.LaunchOptions;
import com.google.android.gms.cast.zzbs;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation$ResultHolder;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class zzx extends GmsClient {
    private static final Logger zze = new Logger("CastClientImpl");
    private static final Object zzf = new Object();
    private static final Object zzg = new Object();
    private Bundle zzA;
    private final Map zzB;
    private BaseImplementation$ResultHolder zzC;
    private BaseImplementation$ResultHolder zzD;
    private ApplicationMetadata zzh;
    private final CastDevice zzi;
    private final Cast.Listener zzj;
    private final Map zzk;
    private final long zzl;
    private final Bundle zzm;
    private zzw zzn;
    private String zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private double zzt;
    private com.google.android.gms.cast.zzat zzu;
    private int zzv;
    private int zzw;
    private final AtomicLong zzx;
    private String zzy;
    private String zzz;

    public zzx(Context context, Looper looper, ClientSettings clientSettings, CastDevice castDevice, long j, Cast.Listener listener, Bundle bundle, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 10, clientSettings, (ConnectionCallbacks) connectionCallbacks, (OnConnectionFailedListener) onConnectionFailedListener);
        this.zzi = castDevice;
        this.zzj = listener;
        this.zzl = j;
        this.zzm = bundle;
        this.zzk = new HashMap();
        this.zzx = new AtomicLong(0L);
        this.zzB = new HashMap();
        zzY();
        zzp();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzH(zzx zzxVar, zza zzaVar) {
        boolean z;
        String zza = zzaVar.zza();
        if (CastUtils.zze(zza, zzxVar.zzo)) {
            z = false;
        } else {
            zzxVar.zzo = zza;
            z = true;
        }
        zze.d("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(zzxVar.zzq));
        Cast.Listener listener = zzxVar.zzj;
        if (listener != null && (z || zzxVar.zzq)) {
            listener.onApplicationStatusChanged();
        }
        zzxVar.zzq = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzI(zzx zzxVar, zzac zzacVar) {
        boolean z;
        boolean z2;
        ApplicationMetadata zze2 = zzacVar.zze();
        if (!CastUtils.zze(zze2, zzxVar.zzh)) {
            zzxVar.zzh = zze2;
            zzxVar.zzj.onApplicationMetadataChanged(zze2);
        }
        double zzb = zzacVar.zzb();
        boolean z3 = true;
        if (Double.isNaN(zzb) || Math.abs(zzb - zzxVar.zzt) <= 1.0E-7d) {
            z = false;
        } else {
            zzxVar.zzt = zzb;
            z = true;
        }
        boolean zzg2 = zzacVar.zzg();
        if (zzg2 != zzxVar.zzp) {
            zzxVar.zzp = zzg2;
            z = true;
        }
        Double.isNaN(zzacVar.zza());
        Logger logger = zze;
        logger.d("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(zzxVar.zzr));
        Cast.Listener listener = zzxVar.zzj;
        if (listener != null && (z || zzxVar.zzr)) {
            listener.onVolumeChanged();
        }
        int zzc = zzacVar.zzc();
        if (zzc != zzxVar.zzv) {
            zzxVar.zzv = zzc;
            z2 = true;
        } else {
            z2 = false;
        }
        logger.d("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(zzxVar.zzr));
        Cast.Listener listener2 = zzxVar.zzj;
        if (listener2 != null && (z2 || zzxVar.zzr)) {
            listener2.onActiveInputStateChanged(zzxVar.zzv);
        }
        int zzd = zzacVar.zzd();
        if (zzd != zzxVar.zzw) {
            zzxVar.zzw = zzd;
        } else {
            z3 = false;
        }
        logger.d("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(zzxVar.zzr));
        Cast.Listener listener3 = zzxVar.zzj;
        if (listener3 != null && (z3 || zzxVar.zzr)) {
            listener3.onStandbyStateChanged(zzxVar.zzw);
        }
        if (!CastUtils.zze(zzxVar.zzu, zzacVar.zzf())) {
            zzxVar.zzu = zzacVar.zzf();
        }
        zzxVar.zzr = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzY() {
        this.zzs = false;
        this.zzv = -1;
        this.zzw = -1;
        this.zzh = null;
        this.zzo = null;
        this.zzt = 0.0d;
        zzp();
        this.zzp = false;
        this.zzu = null;
    }

    private final void zzZ() {
        zze.d("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.zzk) {
            this.zzk.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaa(long j, int i) {
        BaseImplementation$ResultHolder baseImplementation$ResultHolder;
        synchronized (this.zzB) {
            baseImplementation$ResultHolder = (BaseImplementation$ResultHolder) this.zzB.remove(Long.valueOf(j));
        }
        if (baseImplementation$ResultHolder != null) {
            baseImplementation$ResultHolder.setResult(new Status(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzab(int i) {
        synchronized (zzg) {
            try {
                BaseImplementation$ResultHolder baseImplementation$ResultHolder = this.zzD;
                if (baseImplementation$ResultHolder != null) {
                    baseImplementation$ResultHolder.setResult(new Status(i));
                    this.zzD = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzac(BaseImplementation$ResultHolder baseImplementation$ResultHolder) {
        synchronized (zzf) {
            try {
                BaseImplementation$ResultHolder baseImplementation$ResultHolder2 = this.zzC;
                if (baseImplementation$ResultHolder2 != null) {
                    baseImplementation$ResultHolder2.setResult(new zzr(new Status(2477), null, null, null, false));
                }
                this.zzC = baseImplementation$ResultHolder;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzad(BaseImplementation$ResultHolder baseImplementation$ResultHolder) {
        synchronized (zzg) {
            try {
                if (this.zzD != null) {
                    baseImplementation$ResultHolder.setResult(new Status(2001));
                } else {
                    this.zzD = baseImplementation$ResultHolder;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return queryLocalInterface instanceof zzah ? (zzah) queryLocalInterface : new zzah(iBinder);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final void disconnect() {
        Logger logger = zze;
        logger.d("disconnect(); ServiceListener=%s, isConnected=%b", this.zzn, Boolean.valueOf(isConnected()));
        zzw zzwVar = this.zzn;
        this.zzn = null;
        if (zzwVar == null || zzwVar.zzq() == null) {
            logger.d("already disposed, so short-circuiting", new Object[0]);
            return;
        }
        zzZ();
        try {
            try {
                ((zzah) getService()).zzf();
            } finally {
                super.disconnect();
            }
        } catch (RemoteException | IllegalStateException e) {
            zze.d(e, "Error while disconnecting the controller interface", new Object[0]);
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Bundle getConnectionHint() {
        Bundle bundle = this.zzA;
        if (bundle != null) {
            this.zzA = null;
            return bundle;
        }
        return super.getConnectionHint();
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final Bundle getGetServiceRequestExtraArgs() {
        Bundle bundle = new Bundle();
        zze.d("getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s", this.zzy, this.zzz);
        this.zzi.putInBundle(bundle);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", this.zzl);
        Bundle bundle2 = this.zzm;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        this.zzn = new zzw(this);
        bundle.putParcelable("listener", new BinderWrapper(this.zzn));
        String str = this.zzy;
        if (str != null) {
            bundle.putString("last_application_id", str);
            String str2 = this.zzz;
            if (str2 != null) {
                bundle.putString("last_session_id", str2);
            }
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 12800000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getServiceDescriptor() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getStartServiceAction() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        super.onConnectionFailed(connectionResult);
        zzZ();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final void onPostInitHandler(int i, IBinder iBinder, Bundle bundle, int i2) {
        zze.d("in onPostInitHandler; statusCode=%d", Integer.valueOf(i));
        if (i == 0 || i == 2300) {
            this.zzs = true;
            this.zzq = true;
            this.zzr = true;
        } else {
            this.zzs = false;
        }
        if (i == 2300) {
            Bundle bundle2 = new Bundle();
            this.zzA = bundle2;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING", true);
            i = 0;
        }
        super.onPostInitHandler(i, iBinder, bundle, i2);
    }

    public final void zzL(String str, String str2, zzbs zzbsVar, BaseImplementation$ResultHolder baseImplementation$ResultHolder) {
        zzac(baseImplementation$ResultHolder);
        zzbs zzbsVar2 = new zzbs();
        zzah zzahVar = (zzah) getService();
        if (zzW()) {
            zzahVar.zzg(str, str2, zzbsVar2);
        } else {
            zzR(2016);
        }
    }

    public final void zzM(String str, LaunchOptions launchOptions, BaseImplementation$ResultHolder baseImplementation$ResultHolder) {
        zzac(baseImplementation$ResultHolder);
        zzah zzahVar = (zzah) getService();
        if (zzW()) {
            zzahVar.zzh(str, launchOptions);
        } else {
            zzR(2016);
        }
    }

    public final void zzO(String str) {
        Cast.MessageReceivedCallback messageReceivedCallback;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Channel namespace cannot be null or empty");
        }
        synchronized (this.zzk) {
            messageReceivedCallback = (Cast.MessageReceivedCallback) this.zzk.remove(str);
        }
        if (messageReceivedCallback != null) {
            try {
                ((zzah) getService()).zzr(str);
            } catch (IllegalStateException e) {
                zze.d(e, "Error unregistering namespace (%s)", str);
            }
        }
    }

    public final void zzQ(String str, String str2, BaseImplementation$ResultHolder baseImplementation$ResultHolder) {
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("The message payload cannot be null or empty");
        }
        if (str2.length() > 524288) {
            zze.w("Message send failed. Message exceeds maximum size", new Object[0]);
            throw new IllegalArgumentException("Message exceeds maximum size");
        }
        CastUtils.throwIfInvalidNamespace(str);
        long incrementAndGet = this.zzx.incrementAndGet();
        try {
            this.zzB.put(Long.valueOf(incrementAndGet), baseImplementation$ResultHolder);
            zzah zzahVar = (zzah) getService();
            if (zzW()) {
                zzahVar.zzm(str, str2, incrementAndGet);
            } else {
                zzaa(incrementAndGet, 2016);
            }
        } catch (Throwable th) {
            this.zzB.remove(Long.valueOf(incrementAndGet));
            throw th;
        }
    }

    public final void zzR(int i) {
        synchronized (zzf) {
            try {
                BaseImplementation$ResultHolder baseImplementation$ResultHolder = this.zzC;
                if (baseImplementation$ResultHolder != null) {
                    baseImplementation$ResultHolder.setResult(new zzr(new Status(i), null, null, null, false));
                    this.zzC = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzS(String str, Cast.MessageReceivedCallback messageReceivedCallback) {
        CastUtils.throwIfInvalidNamespace(str);
        zzO(str);
        if (messageReceivedCallback != null) {
            synchronized (this.zzk) {
                this.zzk.put(str, messageReceivedCallback);
            }
            zzah zzahVar = (zzah) getService();
            if (zzW()) {
                zzahVar.zzk(str);
            }
        }
    }

    public final void zzV(String str, BaseImplementation$ResultHolder baseImplementation$ResultHolder) {
        zzad(baseImplementation$ResultHolder);
        zzah zzahVar = (zzah) getService();
        if (zzW()) {
            zzahVar.zzp(str);
        } else {
            zzab(2016);
        }
    }

    final boolean zzW() {
        zzw zzwVar;
        return (!this.zzs || (zzwVar = this.zzn) == null || zzwVar.zzr()) ? false : true;
    }

    final double zzp() {
        Preconditions.checkNotNull(this.zzi, "device should not be null");
        if (this.zzi.hasCapability(2048)) {
            return 0.02d;
        }
        return (!this.zzi.hasCapability(4) || this.zzi.hasCapability(1) || "Chromecast Audio".equals(this.zzi.getModelName())) ? 0.05d : 0.02d;
    }

    public final ApplicationMetadata zzt() {
        checkConnected();
        return this.zzh;
    }
}
