package com.google.android.gms.internal.measurement;

import com.sonymobile.music.common.GoogleAnalyticsConstants;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum zzb uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class zzks {
    public static final zzks zza;
    public static final zzks zzb;
    public static final zzks zzc;
    public static final zzks zzd;
    public static final zzks zze;
    public static final zzks zzf;
    public static final zzks zzg;
    public static final zzks zzh;
    public static final zzks zzi;
    public static final zzks zzj;
    private static final /* synthetic */ zzks[] zzk;
    private final Class<?> zzl;

    static {
        zzks zzksVar = new zzks("VOID", 0, Void.class, Void.class, null);
        zza = zzksVar;
        Class cls = Integer.TYPE;
        zzks zzksVar2 = new zzks("INT", 1, cls, Integer.class, 0);
        zzb = zzksVar2;
        zzks zzksVar3 = new zzks("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzksVar3;
        zzks zzksVar4 = new zzks("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzksVar4;
        zzks zzksVar5 = new zzks("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzksVar5;
        zzks zzksVar6 = new zzks("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzksVar6;
        zzks zzksVar7 = new zzks("STRING", 6, String.class, String.class, GoogleAnalyticsConstants.EMPTY_LABEL);
        zzg = zzksVar7;
        zzks zzksVar8 = new zzks("BYTE_STRING", 7, zziz.class, zziz.class, zziz.zza);
        zzh = zzksVar8;
        zzks zzksVar9 = new zzks("ENUM", 8, cls, Integer.class, null);
        zzi = zzksVar9;
        zzks zzksVar10 = new zzks("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzksVar10;
        zzk = new zzks[]{zzksVar, zzksVar2, zzksVar3, zzksVar4, zzksVar5, zzksVar6, zzksVar7, zzksVar8, zzksVar9, zzksVar10};
    }

    private zzks(String str, int i, Class cls, Class cls2, Object obj) {
        this.zzl = cls2;
    }

    public static zzks[] values() {
        return (zzks[]) zzk.clone();
    }

    public final Class<?> zza() {
        return this.zzl;
    }
}
