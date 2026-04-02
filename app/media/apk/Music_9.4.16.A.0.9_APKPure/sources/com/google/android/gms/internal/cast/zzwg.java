package com.google.android.gms.internal.cast;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum zzc uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class zzwg {
    public static final zzwg zza;
    public static final zzwg zzb;
    public static final zzwg zzc;
    public static final zzwg zzd;
    public static final zzwg zze;
    public static final zzwg zzf;
    public static final zzwg zzg;
    public static final zzwg zzh;
    public static final zzwg zzi;
    public static final zzwg zzj;
    public static final zzwg zzk;
    public static final zzwg zzl;
    public static final zzwg zzm;
    public static final zzwg zzn;
    public static final zzwg zzo;
    public static final zzwg zzp;
    public static final zzwg zzq;
    public static final zzwg zzr;
    private static final /* synthetic */ zzwg[] zzs;
    private final zzwh zzt;

    static {
        zzwg zzwgVar = new zzwg("DOUBLE", 0, zzwh.DOUBLE, 1);
        zza = zzwgVar;
        zzwg zzwgVar2 = new zzwg("FLOAT", 1, zzwh.FLOAT, 5);
        zzb = zzwgVar2;
        zzwh zzwhVar = zzwh.LONG;
        zzwg zzwgVar3 = new zzwg("INT64", 2, zzwhVar, 0);
        zzc = zzwgVar3;
        zzwg zzwgVar4 = new zzwg("UINT64", 3, zzwhVar, 0);
        zzd = zzwgVar4;
        zzwh zzwhVar2 = zzwh.INT;
        zzwg zzwgVar5 = new zzwg("INT32", 4, zzwhVar2, 0);
        zze = zzwgVar5;
        zzwg zzwgVar6 = new zzwg("FIXED64", 5, zzwhVar, 1);
        zzf = zzwgVar6;
        zzwg zzwgVar7 = new zzwg("FIXED32", 6, zzwhVar2, 5);
        zzg = zzwgVar7;
        zzwg zzwgVar8 = new zzwg("BOOL", 7, zzwh.BOOLEAN, 0);
        zzh = zzwgVar8;
        zzwg zzwgVar9 = new zzwg("STRING", 8, zzwh.STRING, 2);
        zzi = zzwgVar9;
        zzwh zzwhVar3 = zzwh.MESSAGE;
        zzwg zzwgVar10 = new zzwg("GROUP", 9, zzwhVar3, 3);
        zzj = zzwgVar10;
        zzwg zzwgVar11 = new zzwg("MESSAGE", 10, zzwhVar3, 2);
        zzk = zzwgVar11;
        zzwg zzwgVar12 = new zzwg("BYTES", 11, zzwh.BYTE_STRING, 2);
        zzl = zzwgVar12;
        zzwg zzwgVar13 = new zzwg("UINT32", 12, zzwhVar2, 0);
        zzm = zzwgVar13;
        zzwg zzwgVar14 = new zzwg("ENUM", 13, zzwh.ENUM, 0);
        zzn = zzwgVar14;
        zzwg zzwgVar15 = new zzwg("SFIXED32", 14, zzwhVar2, 5);
        zzo = zzwgVar15;
        zzwg zzwgVar16 = new zzwg("SFIXED64", 15, zzwhVar, 1);
        zzp = zzwgVar16;
        zzwg zzwgVar17 = new zzwg("SINT32", 16, zzwhVar2, 0);
        zzq = zzwgVar17;
        zzwg zzwgVar18 = new zzwg("SINT64", 17, zzwhVar, 0);
        zzr = zzwgVar18;
        zzs = new zzwg[]{zzwgVar, zzwgVar2, zzwgVar3, zzwgVar4, zzwgVar5, zzwgVar6, zzwgVar7, zzwgVar8, zzwgVar9, zzwgVar10, zzwgVar11, zzwgVar12, zzwgVar13, zzwgVar14, zzwgVar15, zzwgVar16, zzwgVar17, zzwgVar18};
    }

    private zzwg(String str, int i, zzwh zzwhVar, int i2) {
        this.zzt = zzwhVar;
    }

    public static zzwg[] values() {
        return (zzwg[]) zzs.clone();
    }

    public final zzwh zza() {
        return this.zzt;
    }
}
