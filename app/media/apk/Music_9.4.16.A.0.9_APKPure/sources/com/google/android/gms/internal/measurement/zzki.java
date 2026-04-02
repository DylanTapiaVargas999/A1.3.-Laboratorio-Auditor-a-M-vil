package com.google.android.gms.internal.measurement;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.internal.measurement.zzki;
import com.google.android.gms.internal.measurement.zzki.zzb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public abstract class zzki<MessageType extends zzki<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zziq<MessageType, BuilderType> {
    private static Map<Class<?>, zzki<?, ?>> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzmy zzb = zzmy.zzc();

    /* loaded from: classes.dex */
    protected static class zza<T extends zzki<T, ?>> extends zziu<T> {
        public zza(T t) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class zzb<MessageType extends zzki<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzis<MessageType, BuilderType> {
        protected MessageType zza;
        private final MessageType zzb;

        /* JADX INFO: Access modifiers changed from: protected */
        public zzb(MessageType messagetype) {
            this.zzb = messagetype;
            if (messagetype.zzcs()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.zza = (MessageType) messagetype.zzci();
        }

        private static <MessageType> void zza(MessageType messagetype, MessageType messagetype2) {
            zzmf.zza().zza((zzmf) messagetype).zza(messagetype, messagetype2);
        }

        private final BuilderType zzb(byte[] bArr, int i, int i2, zzjv zzjvVar) throws zzkq {
            if (!this.zza.zzcs()) {
                zzam();
            }
            try {
                zzmf.zza().zza((zzmf) this.zza).zza(this.zza, bArr, 0, i2, new zziy(zzjvVar));
                return this;
            } catch (zzkq e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw zzkq.zzi();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.google.android.gms.internal.measurement.zzis
        /* renamed from: zzc */
        public final BuilderType zzb(zzjl zzjlVar, zzjv zzjvVar) throws IOException {
            if (!this.zza.zzcs()) {
                zzam();
            }
            try {
                zzmf.zza().zza((zzmf) this.zza).zza(this.zza, zzjq.zza(zzjlVar), zzjvVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzis
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zzb zzbVar = (zzb) this.zzb.zza(zze.zze, null, null);
            zzbVar.zza = (MessageType) zzak();
            return zzbVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzis
        public final /* synthetic */ zzis zza(zzjl zzjlVar, zzjv zzjvVar) throws IOException {
            return (zzb) zzb(zzjlVar, zzjvVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzis
        public final /* synthetic */ zzis zza(byte[] bArr, int i, int i2) throws zzkq {
            return zzb(bArr, 0, i2, zzjv.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzis
        public final /* synthetic */ zzis zza(byte[] bArr, int i, int i2, zzjv zzjvVar) throws zzkq {
            return zzb(bArr, 0, i2, zzjvVar);
        }

        public final BuilderType zza(MessageType messagetype) {
            if (this.zzb.equals(messagetype)) {
                return this;
            }
            if (!this.zza.zzcs()) {
                zzam();
            }
            zza(this.zza, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.measurement.zzis
        public final /* synthetic */ zzis zzag() {
            return (zzb) clone();
        }

        @Override // com.google.android.gms.internal.measurement.zzlq
        /* renamed from: zzah */
        public final MessageType zzaj() {
            MessageType messagetype = (MessageType) zzak();
            if (messagetype.zzcr()) {
                return messagetype;
            }
            throw new zzmw(messagetype);
        }

        @Override // com.google.android.gms.internal.measurement.zzlq
        /* renamed from: zzai */
        public MessageType zzak() {
            if (this.zza.zzcs()) {
                this.zza.zzcp();
                return this.zza;
            }
            return this.zza;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void zzal() {
            if (this.zza.zzcs()) {
                return;
            }
            zzam();
        }

        protected void zzam() {
            MessageType messagetype = (MessageType) this.zzb.zzci();
            zza(messagetype, this.zza);
            this.zza = messagetype;
        }

        @Override // com.google.android.gms.internal.measurement.zzlt
        public final /* synthetic */ zzlr zzco() {
            return this.zzb;
        }

        @Override // com.google.android.gms.internal.measurement.zzlt
        public final boolean zzcr() {
            return zzki.zzb(this.zza, false);
        }
    }

    /* loaded from: classes.dex */
    static final class zzc implements zzkd<zzc> {
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkd
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkd
        public final zzlq zza(zzlq zzlqVar, zzlr zzlrVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkd
        public final zzlw zza(zzlw zzlwVar, zzlw zzlwVar2) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkd
        public final zznh zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkd
        public final zzno zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkd
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzkd
        public final boolean zze() {
            throw new NoSuchMethodError();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType> extends zzki<MessageType, BuilderType> implements zzlt {
        protected zzkb<zzc> zzc = zzkb.zzb();

        /* JADX INFO: Access modifiers changed from: package-private */
        public final zzkb<zzc> zza() {
            if (this.zzc.zzf()) {
                this.zzc = (zzkb) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    /* loaded from: classes.dex */
    public enum zze {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        private static final /* synthetic */ int[] zzh = {1, 2, 3, 4, 5, 6, 7};

        public static int[] zza() {
            return (int[]) zzh.clone();
        }
    }

    /* loaded from: classes.dex */
    public static class zzf<ContainingType extends zzlr, Type> extends zzjw<ContainingType, Type> {
    }

    private final int zza() {
        return zzmf.zza().zza((zzmf) this).zzb(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends zzki<?, ?>> T zza(Class<T> cls) {
        zzki<?, ?> zzkiVar = zzc.get(cls);
        if (zzkiVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzkiVar = zzc.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzkiVar == null) {
            zzkiVar = (T) ((zzki) zzna.zza(cls)).zza(zze.zzf, (Object) null, (Object) null);
            if (zzkiVar == null) {
                throw new IllegalStateException();
            }
            zzc.put(cls, zzkiVar);
        }
        return (T) zzkiVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzko zza(zzko zzkoVar) {
        return zzkoVar.zzc(zzkoVar.size() << 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <E> zzkr<E> zza(zzkr<E> zzkrVar) {
        return zzkrVar.zza(zzkrVar.size() << 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object zza(zzlr zzlrVar, String str, Object[] objArr) {
        return new zzmh(zzlrVar, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zza(Method method, Object obj, Object... objArr) {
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
    public static <T extends zzki<?, ?>> void zza(Class<T> cls, T t) {
        t.zzcq();
        zzc.put(cls, t);
    }

    private final int zzb(zzmj<?> zzmjVar) {
        return zzmjVar == null ? zzmf.zza().zza((zzmf) this).zza(this) : zzmjVar.zza(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends zzki<T, ?>> boolean zzb(T t, boolean z) {
        byte byteValue = ((Byte) t.zza(zze.zza, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zze2 = zzmf.zza().zza((zzmf) t).zze(t);
        if (z) {
            t.zza(zze.zzb, zze2 ? t : null, null);
        }
        return zze2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzkp zzcj() {
        return zzkl.zzd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzko zzck() {
        return zzlc.zzd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <E> zzkr<E> zzcl() {
        return zzme.zzd();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzmf.zza().zza((zzmf) this).zzb(this, (zzki) obj);
        }
        return false;
    }

    public int hashCode() {
        if (zzcs()) {
            return zza();
        }
        if (this.zza == 0) {
            this.zza = zza();
        }
        return this.zza;
    }

    public String toString() {
        return zzls.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    final int zza(zzmj zzmjVar) {
        if (!zzcs()) {
            if (zzcc() != Integer.MAX_VALUE) {
                return zzcc();
            }
            int zzb2 = zzb(zzmjVar);
            zzc(zzb2);
            return zzb2;
        }
        int zzb3 = zzb(zzmjVar);
        if (zzb3 >= 0) {
            return zzb3;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + zzb3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <MessageType extends zzki<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zza(MessageType messagetype) {
        return (BuilderType) zzcg().zza(messagetype);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Object zza(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final void zza(zzjr zzjrVar) throws IOException {
        zzmf.zza().zza((zzmf) this).zza((zzmj) this, (zznq) zzju.zza(zzjrVar));
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    final void zzc(int i) {
        if (i >= 0) {
            this.zzd = (i & Integer.MAX_VALUE) | (this.zzd & LinearLayoutManager.INVALID_OFFSET);
            return;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + i);
    }

    @Override // com.google.android.gms.internal.measurement.zziq
    final int zzcc() {
        return this.zzd & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final int zzcf() {
        return zza((zzmj) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <MessageType extends zzki<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zzcg() {
        return (BuilderType) zza(zze.zze, (Object) null, (Object) null);
    }

    public final BuilderType zzch() {
        return (BuilderType) ((zzb) zza(zze.zze, (Object) null, (Object) null)).zza((zzb) this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final MessageType zzci() {
        return (MessageType) zza(zze.zzd, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final /* synthetic */ zzlq zzcm() {
        return (zzb) zza(zze.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlr
    public final /* synthetic */ zzlq zzcn() {
        return ((zzb) zza(zze.zze, (Object) null, (Object) null)).zza((zzb) this);
    }

    @Override // com.google.android.gms.internal.measurement.zzlt
    public final /* synthetic */ zzlr zzco() {
        return (zzki) zza(zze.zzf, (Object) null, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzcp() {
        zzmf.zza().zza((zzmf) this).zzd(this);
        zzcq();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzcq() {
        this.zzd &= Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzlt
    public final boolean zzcr() {
        return zzb(this, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzcs() {
        return (this.zzd & LinearLayoutManager.INVALID_OFFSET) != 0;
    }
}
