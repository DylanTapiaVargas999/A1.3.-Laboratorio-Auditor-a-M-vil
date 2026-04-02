package com.google.android.gms.internal.wearable;

import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
/* loaded from: classes.dex */
public final class zzw {
    public static DataMap zza(zzv zzvVar) {
        DataMap dataMap = new DataMap();
        for (zzaf zzafVar : zzvVar.zza.zze()) {
            zzd(zzvVar.zzb, dataMap, zzafVar.zzd(), zzafVar.zzb());
        }
        return dataMap;
    }

    public static zzv zzb(DataMap dataMap) {
        ArrayList arrayList = new ArrayList();
        zzx zza = zzah.zza();
        TreeSet treeSet = new TreeSet(dataMap.keySet());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = dataMap.get(str);
            zzy zza2 = zzaf.zza();
            zza2.zza(str);
            zza2.zzb(zzc(arrayList, obj));
            arrayList2.add((zzaf) zza2.zzr());
        }
        zza.zza(arrayList2);
        return new zzv((zzah) zza.zzr(), arrayList);
    }

    private static zzae zzc(List list, Object obj) {
        zzz zza = zzae.zza();
        zza.zzb(1);
        if (obj == null) {
            zza.zzb(14);
        } else {
            zzac zzh = zzad.zzh();
            if (obj instanceof String) {
                zza.zzb(2);
                zzh.zzn((String) obj);
            } else if (obj instanceof Integer) {
                zza.zzb(6);
                zzh.zzl(((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                zza.zzb(5);
                zzh.zzm(((Long) obj).longValue());
            } else if (obj instanceof Double) {
                zza.zzb(3);
                zzh.zzj(((Double) obj).doubleValue());
            } else if (obj instanceof Float) {
                zza.zzb(4);
                zzh.zzk(((Float) obj).floatValue());
            } else if (obj instanceof Boolean) {
                zza.zzb(8);
                zzh.zzg(((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                zza.zzb(7);
                zzh.zzh(((Byte) obj).byteValue());
            } else {
                int i = 0;
                if (obj instanceof byte[]) {
                    zza.zzb(1);
                    byte[] bArr = (byte[]) obj;
                    zzh.zzi(zzbp.zzk(bArr, 0, bArr.length));
                } else if (obj instanceof String[]) {
                    zza.zzb(11);
                    zzh.zzd(Arrays.asList((String[]) obj));
                } else if (obj instanceof long[]) {
                    zza.zzb(12);
                    zzh.zzc(zzay.zzb((long[]) obj));
                } else if (obj instanceof float[]) {
                    zza.zzb(15);
                    zzh.zzb(zzav.zzb((float[]) obj));
                } else if (obj instanceof Asset) {
                    zza.zzb(13);
                    list.add((Asset) obj);
                    zzh.zzf(list.size() - 1);
                } else if (obj instanceof DataMap) {
                    zza.zzb(9);
                    DataMap dataMap = (DataMap) obj;
                    TreeSet treeSet = new TreeSet(dataMap.keySet());
                    zzaf[] zzafVarArr = new zzaf[treeSet.size()];
                    Iterator it = treeSet.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        zzy zza2 = zzaf.zza();
                        zza2.zza(str);
                        zza2.zzb(zzc(list, dataMap.get(str)));
                        zzafVarArr[i] = (zzaf) zza2.zzr();
                        i++;
                    }
                    zzh.zza(Arrays.asList(zzafVarArr));
                } else if (!(obj instanceof ArrayList)) {
                    throw new RuntimeException("newFieldValueFromValue: unexpected value ".concat(obj.getClass().getSimpleName()));
                } else {
                    zza.zzb(10);
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    Object obj2 = null;
                    int i2 = 14;
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        zzae zzc = zzc(list, obj3);
                        if (zzc.zzf() != 14 && zzc.zzf() != 2 && zzc.zzf() != 6 && zzc.zzf() != 9) {
                            throw new IllegalArgumentException("The only ArrayList element types supported by DataBundleUtil are String, Integer, Bundle, and null, but this ArrayList contains a ".concat(String.valueOf(obj3.getClass())));
                        }
                        if (i2 == 14) {
                            if (zzc.zzf() != 14) {
                                i2 = zzc.zzf();
                                obj2 = obj3;
                                zzh.zze(zzc);
                                i++;
                            } else {
                                i2 = 14;
                            }
                        }
                        if (zzc.zzf() != i2) {
                            throw new IllegalArgumentException("ArrayList elements must all be of the sameclass, but this one contains a " + String.valueOf(obj2.getClass()) + " and a " + String.valueOf(obj3.getClass()));
                        }
                        zzh.zze(zzc);
                        i++;
                    }
                }
            }
            zza.zza(zzh);
        }
        return (zzae) zza.zzr();
    }

    private static void zzd(List list, DataMap dataMap, String str, zzae zzaeVar) {
        Object valueOf;
        int zzf = zzaeVar.zzf();
        if (zzf == 14) {
            dataMap.putString(str, null);
            return;
        }
        zzad zzb = zzaeVar.zzb();
        if (zzf == 1) {
            dataMap.putByteArray(str, zzb.zzk().zzl());
            return;
        }
        int i = 0;
        if (zzf == 11) {
            dataMap.putStringArray(str, (String[]) zzb.zzq().toArray(new String[0]));
        } else if (zzf == 12) {
            Object[] array = zzb.zzp().toArray();
            int length = array.length;
            long[] jArr = new long[length];
            while (i < length) {
                Object obj = array[i];
                obj.getClass();
                jArr[i] = ((Number) obj).longValue();
                i++;
            }
            dataMap.putLongArray(str, jArr);
        } else if (zzf == 15) {
            Object[] array2 = zzb.zzo().toArray();
            int length2 = array2.length;
            float[] fArr = new float[length2];
            while (i < length2) {
                Object obj2 = array2[i];
                obj2.getClass();
                fArr[i] = ((Number) obj2).floatValue();
                i++;
            }
            dataMap.putFloatArray(str, fArr);
        } else if (zzf == 2) {
            dataMap.putString(str, zzb.zzl());
        } else if (zzf == 3) {
            dataMap.putDouble(str, zzb.zza());
        } else if (zzf == 4) {
            dataMap.putFloat(str, zzb.zzb());
        } else if (zzf == 5) {
            dataMap.putLong(str, zzb.zzg());
        } else if (zzf == 6) {
            dataMap.putInt(str, zzb.zze());
        } else if (zzf == 7) {
            dataMap.putByte(str, (byte) zzb.zzd());
        } else if (zzf == 8) {
            dataMap.putBoolean(str, zzb.zzF());
        } else if (zzf == 13) {
            dataMap.putAsset(str, (Asset) list.get((int) zzb.zzf()));
        } else if (zzf != 9) {
            if (zzf != 10) {
                throw new RuntimeException("populateBundle: unexpected type ".concat(Integer.toString(zzf)));
            } else {
                do {
                    int i2 = 14;
                    for (zzae zzaeVar2 : zzb.zzm()) {
                        if (i2 == 14) {
                            if (zzaeVar2.zzf() == 9 || zzaeVar2.zzf() == 2 || zzaeVar2.zzf() == 6) {
                                i2 = zzaeVar2.zzf();
                            }
                        } else if (zzaeVar2.zzf() != i2) {
                            throw new IllegalArgumentException("The ArrayList elements should all be the same type, but ArrayList with key " + str + " contains items of type " + Integer.toString(i2) + " and " + Integer.toString(zzaeVar2.zzf()));
                        }
                    }
                    ArrayList arrayList = new ArrayList(zzb.zzc());
                    for (zzae zzaeVar3 : zzb.zzm()) {
                        if (zzaeVar3.zzf() == 14) {
                            arrayList.add(null);
                        } else if (i2 == 9) {
                            DataMap dataMap2 = new DataMap();
                            for (zzaf zzafVar : zzaeVar3.zzb().zzn()) {
                                zzd(list, dataMap2, zzafVar.zzd(), zzafVar.zzb());
                            }
                            arrayList.add(dataMap2);
                        } else {
                            if (i2 == 2) {
                                valueOf = zzaeVar3.zzb().zzl();
                            } else if (i2 != 6) {
                                throw new IllegalArgumentException("Unexpected typeOfArrayList: ".concat(Integer.toString(i2)));
                            } else {
                                valueOf = Integer.valueOf(zzaeVar3.zzb().zze());
                            }
                            arrayList.add(valueOf);
                        }
                    }
                    if (i2 == 14) {
                        dataMap.putStringArrayList(str, arrayList);
                        return;
                    } else if (i2 == 9) {
                        dataMap.putDataMapArrayList(str, arrayList);
                        return;
                    } else if (i2 == 2) {
                        dataMap.putStringArrayList(str, arrayList);
                        return;
                    } else if (i2 != 6) {
                        throw new IllegalStateException("Unexpected typeOfArrayList: ".concat(Integer.toString(i2)));
                    } else {
                        dataMap.putIntegerArrayList(str, arrayList);
                        return;
                    }
                } while (zzaeVar2.zzf() == 14);
                throw new IllegalArgumentException("Unexpected TypedValue type: " + Integer.toString(zzaeVar2.zzf()) + " for key " + str);
            }
        } else {
            DataMap dataMap3 = new DataMap();
            for (zzaf zzafVar2 : zzb.zzn()) {
                zzd(list, dataMap3, zzafVar2.zzd(), zzafVar2.zzb());
            }
            dataMap.putDataMap(str, dataMap3);
        }
    }
}
