package com.google.android.gms.internal.measurement;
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
public class zznh {
    public static final zznh zza;
    public static final zznh zzb;
    public static final zznh zzc;
    public static final zznh zzd;
    public static final zznh zze;
    public static final zznh zzf;
    public static final zznh zzg;
    public static final zznh zzh;
    public static final zznh zzi;
    public static final zznh zzj;
    public static final zznh zzk;
    public static final zznh zzl;
    public static final zznh zzm;
    public static final zznh zzn;
    public static final zznh zzo;
    public static final zznh zzp;
    public static final zznh zzq;
    public static final zznh zzr;
    private static final /* synthetic */ zznh[] zzs;
    private final zzno zzt;
    private final int zzu;

    static {
        zznh zznhVar = new zznh("DOUBLE", 0, zzno.DOUBLE, 1);
        zza = zznhVar;
        zznh zznhVar2 = new zznh("FLOAT", 1, zzno.FLOAT, 5);
        zzb = zznhVar2;
        zzno zznoVar = zzno.LONG;
        zznh zznhVar3 = new zznh("INT64", 2, zznoVar, 0);
        zzc = zznhVar3;
        zznh zznhVar4 = new zznh("UINT64", 3, zznoVar, 0);
        zzd = zznhVar4;
        zzno zznoVar2 = zzno.INT;
        zznh zznhVar5 = new zznh("INT32", 4, zznoVar2, 0);
        zze = zznhVar5;
        zznh zznhVar6 = new zznh("FIXED64", 5, zznoVar, 1);
        zzf = zznhVar6;
        zznh zznhVar7 = new zznh("FIXED32", 6, zznoVar2, 5);
        zzg = zznhVar7;
        zznh zznhVar8 = new zznh("BOOL", 7, zzno.BOOLEAN, 0);
        zzh = zznhVar8;
        zznk zznkVar = new zznk("STRING", zzno.STRING);
        zzi = zznkVar;
        zzno zznoVar3 = zzno.MESSAGE;
        zznj zznjVar = new zznj("GROUP", zznoVar3);
        zzj = zznjVar;
        zznm zznmVar = new zznm("MESSAGE", zznoVar3);
        zzk = zznmVar;
        zznl zznlVar = new zznl("BYTES", zzno.BYTE_STRING);
        zzl = zznlVar;
        zznh zznhVar9 = new zznh("UINT32", 12, zznoVar2, 0);
        zzm = zznhVar9;
        zznh zznhVar10 = new zznh("ENUM", 13, zzno.ENUM, 0);
        zzn = zznhVar10;
        zznh zznhVar11 = new zznh("SFIXED32", 14, zznoVar2, 5);
        zzo = zznhVar11;
        zznh zznhVar12 = new zznh("SFIXED64", 15, zznoVar, 1);
        zzp = zznhVar12;
        zznh zznhVar13 = new zznh("SINT32", 16, zznoVar2, 0);
        zzq = zznhVar13;
        zznh zznhVar14 = new zznh("SINT64", 17, zznoVar, 0);
        zzr = zznhVar14;
        zzs = new zznh[]{zznhVar, zznhVar2, zznhVar3, zznhVar4, zznhVar5, zznhVar6, zznhVar7, zznhVar8, zznkVar, zznjVar, zznmVar, zznlVar, zznhVar9, zznhVar10, zznhVar11, zznhVar12, zznhVar13, zznhVar14};
    }

    private zznh(String str, int i, zzno zznoVar, int i2) {
        this.zzt = zznoVar;
        this.zzu = i2;
    }

    public static zznh[] values() {
        return (zznh[]) zzs.clone();
    }

    public final int zza() {
        return this.zzu;
    }

    public final zzno zzb() {
        return this.zzt;
    }
}
