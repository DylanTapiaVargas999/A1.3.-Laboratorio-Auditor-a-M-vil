package com.google.android.gms.tagmanager;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* loaded from: classes.dex */
public class TagManager {
    private static TagManager zza;
    private final Context zzb;
    private final DataLayer zzc;
    private final zzet zzd;
    private final ConcurrentMap zze;
    private final zzak zzf;

    TagManager(Context context, zzfj zzfjVar, DataLayer dataLayer, zzet zzetVar) {
        Context applicationContext = context.getApplicationContext();
        this.zzb = applicationContext;
        this.zzd = zzetVar;
        this.zze = new ConcurrentHashMap();
        this.zzc = dataLayer;
        dataLayer.zzg(new zzfg(this));
        dataLayer.zzg(new zzg(applicationContext));
        this.zzf = new zzak();
        Preconditions.checkNotNull(applicationContext);
        applicationContext.registerComponentCallbacks(new zzfi(this));
        Preconditions.checkNotNull(applicationContext);
        zzd.zzb(applicationContext);
    }

    public static TagManager getInstance(Context context) {
        TagManager tagManager;
        synchronized (TagManager.class) {
            try {
                if (zza == null) {
                    if (context == null) {
                        Log.e("GoogleTagManager", "TagManager.getInstance requires non-null context.");
                        throw null;
                    }
                    zza = new TagManager(context, new zzfh(), new DataLayer(new zzaz(context)), zzfa.zzg());
                }
                tagManager = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tagManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void zzb(TagManager tagManager, String str) {
        Preconditions.checkNotNull(tagManager.zze);
        for (zzx zzxVar : tagManager.zze.values()) {
            zzxVar.zzd(str);
        }
    }

    public void dispatch() {
        this.zzd.zza();
    }

    public DataLayer getDataLayer() {
        return this.zzc;
    }

    public PendingResult loadContainerPreferFresh(String str, int i) {
        zzag zzagVar = new zzag(this.zzb, this, null, str, i, this.zzf);
        zzagVar.zzm();
        return zzagVar;
    }

    public void setVerboseLoggingEnabled(boolean z) {
        int i = true != z ? 5 : 2;
        zzdc.zza = i;
        zzdc.zzb.zzc(i);
    }

    public final int zza(zzx zzxVar) {
        this.zze.put(zzxVar.zza(), zzxVar);
        return this.zze.size();
    }

    public final boolean zzc(zzx zzxVar) {
        return this.zze.remove(zzxVar.zza()) != null;
    }
}
