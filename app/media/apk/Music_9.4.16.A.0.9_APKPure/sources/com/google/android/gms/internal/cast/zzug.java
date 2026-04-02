package com.google.android.gms.internal.cast;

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
public final class zzug {
    public static final zzug zza;
    public static final zzug zzb;
    public static final zzug zzc;
    public static final zzug zzd;
    public static final zzug zze;
    public static final zzug zzf;
    public static final zzug zzg;
    public static final zzug zzh;
    public static final zzug zzi;
    public static final zzug zzj;
    private static final /* synthetic */ zzug[] zzk;
    private final Class zzl;

    static {
        zzug zzugVar = new zzug("VOID", 0, Void.class, Void.class, null);
        zza = zzugVar;
        Class cls = Integer.TYPE;
        zzug zzugVar2 = new zzug("INT", 1, cls, Integer.class, 0);
        zzb = zzugVar2;
        zzug zzugVar3 = new zzug("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzugVar3;
        zzug zzugVar4 = new zzug("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzugVar4;
        zzug zzugVar5 = new zzug("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzugVar5;
        zzug zzugVar6 = new zzug("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzugVar6;
        zzug zzugVar7 = new zzug("STRING", 6, String.class, String.class, GoogleAnalyticsConstants.EMPTY_LABEL);
        zzg = zzugVar7;
        zzug zzugVar8 = new zzug("BYTE_STRING", 7, zztc.class, zztc.class, zztc.zzb);
        zzh = zzugVar8;
        zzug zzugVar9 = new zzug("ENUM", 8, cls, Integer.class, null);
        zzi = zzugVar9;
        zzug zzugVar10 = new zzug("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzugVar10;
        zzk = new zzug[]{zzugVar, zzugVar2, zzugVar3, zzugVar4, zzugVar5, zzugVar6, zzugVar7, zzugVar8, zzugVar9, zzugVar10};
    }

    private zzug(String str, int i, Class cls, Class cls2, Object obj) {
        this.zzl = cls2;
    }

    public static zzug[] values() {
        return (zzug[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzl;
    }
}
