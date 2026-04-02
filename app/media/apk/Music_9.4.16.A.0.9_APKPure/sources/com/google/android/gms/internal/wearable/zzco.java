package com.google.android.gms.internal.wearable;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.internal.wearable.zzck;
import com.google.android.gms.internal.wearable.zzco;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public abstract class zzco<MessageType extends zzco<MessageType, BuilderType>, BuilderType extends zzck<MessageType, BuilderType>> extends zzba<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzeq zzc = zzeq.zzc();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzco zzO(Class cls) {
        Map map = zzb;
        zzco zzcoVar = (zzco) map.get(cls);
        if (zzcoVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzcoVar = (zzco) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzcoVar == null) {
            zzcoVar = (zzco) ((zzco) zzew.zze(cls)).zzG(6, null, null);
            if (zzcoVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, zzcoVar);
        }
        return zzcoVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzco zzQ(zzco zzcoVar, byte[] bArr) throws zzcx {
        int length = bArr.length;
        int i = zzcb.zzb;
        int i2 = zzea.zza;
        zzco zze = zze(zzcoVar, bArr, 0, length, zzcb.zza);
        zzd(zze);
        return zze;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzco zzR(zzco zzcoVar, byte[] bArr, zzcb zzcbVar) throws zzcx {
        zzco zze = zze(zzcoVar, bArr, 0, bArr.length, zzcbVar);
        zzd(zze);
        return zze;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzcs zzS() {
        return zzci.zzf();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzct zzT() {
        return zzdh.zzf();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzcu zzU() {
        return zzeb.zze();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzcu zzV(zzcu zzcuVar) {
        int size = zzcuVar.size();
        return zzcuVar.zzd(size + size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzW(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object zzX(zzds zzdsVar, String str, Object[] objArr) {
        return new zzec(zzdsVar, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void zzaa(Class cls, zzco zzcoVar) {
        zzcoVar.zzZ();
        zzb.put(cls, zzcoVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final boolean zzac(zzco zzcoVar, boolean z) {
        byte byteValue = ((Byte) zzcoVar.zzG(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zzk = zzea.zza().zzb(zzcoVar.getClass()).zzk(zzcoVar);
        if (z) {
            zzcoVar.zzG(2, true != zzk ? null : zzcoVar, null);
        }
        return zzk;
    }

    private final int zzc(zzed zzedVar) {
        return zzea.zza().zzb(getClass()).zza(this);
    }

    private static zzco zzd(zzco zzcoVar) throws zzcx {
        if (zzcoVar == null || zzac(zzcoVar, true)) {
            return zzcoVar;
        }
        throw new zzeo(zzcoVar).zza();
    }

    private static zzco zze(zzco zzcoVar, byte[] bArr, int i, int i2, zzcb zzcbVar) throws zzcx {
        if (i2 == 0) {
            return zzcoVar;
        }
        zzco zzP = zzcoVar.zzP();
        try {
            zzed zzb2 = zzea.zza().zzb(zzP.getClass());
            zzb2.zzh(zzP, bArr, 0, i2, new zzbe(zzcbVar));
            zzb2.zzf(zzP);
            return zzP;
        } catch (zzcx e) {
            throw e;
        } catch (zzeo e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzcx) {
                throw ((zzcx) e3.getCause());
            }
            throw new zzcx(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzea.zza().zzb(getClass()).zzj(this, (zzco) obj);
        }
        return false;
    }

    public final int hashCode() {
        if (zzad()) {
            return zzL();
        }
        int i = this.zza;
        if (i == 0) {
            int zzL = zzL();
            this.zza = zzL;
            return zzL;
        }
        return i;
    }

    public final String toString() {
        return zzdu.zza(this, super.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Object zzG(int i, Object obj, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.wearable.zzba
    public final int zzH(zzed zzedVar) {
        if (zzad()) {
            int zza = zzedVar.zza(this);
            if (zza >= 0) {
                return zza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + zza);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int zza2 = zzedVar.zza(this);
            if (zza2 >= 0) {
                this.zzd = (this.zzd & LinearLayoutManager.INVALID_OFFSET) | zza2;
                return zza2;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + zza2);
        }
        return i;
    }

    final int zzL() {
        return zzea.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.wearable.zzds
    public final int zzM() {
        int i;
        if (zzad()) {
            i = zzc(null);
            if (i < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + i);
            }
        } else {
            i = this.zzd & Integer.MAX_VALUE;
            if (i == Integer.MAX_VALUE) {
                i = zzc(null);
                if (i < 0) {
                    throw new IllegalStateException("serialized size must be non-negative, was " + i);
                }
                this.zzd = (this.zzd & LinearLayoutManager.INVALID_OFFSET) | i;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final zzck zzN() {
        return (zzck) zzG(5, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzco zzP() {
        return (zzco) zzG(4, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzY() {
        zzea.zza().zzb(getClass()).zzf(this);
        zzZ();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzZ() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzab(int i) {
        this.zzd = (this.zzd & LinearLayoutManager.INVALID_OFFSET) | Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzad() {
        return (this.zzd & LinearLayoutManager.INVALID_OFFSET) != 0;
    }

    @Override // com.google.android.gms.internal.wearable.zzds
    public final /* synthetic */ zzdr zzae() {
        return (zzck) zzG(5, null, null);
    }

    @Override // com.google.android.gms.internal.wearable.zzdt
    public final /* synthetic */ zzds zzaf() {
        return (zzco) zzG(6, null, null);
    }

    @Override // com.google.android.gms.internal.wearable.zzds
    public final void zzag(zzbw zzbwVar) throws IOException {
        zzea.zza().zzb(getClass()).zzi(this, zzbx.zza(zzbwVar));
    }

    @Override // com.google.android.gms.internal.wearable.zzdt
    public final boolean zzah() {
        return zzac(this, true);
    }
}
