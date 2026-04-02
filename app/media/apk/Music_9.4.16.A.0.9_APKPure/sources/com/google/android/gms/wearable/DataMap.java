package com.google.android.gms.wearable;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;
/* loaded from: classes.dex */
public class DataMap {
    private final HashMap zza = new HashMap();

    public boolean equals(Object obj) {
        if (obj instanceof DataMap) {
            DataMap dataMap = (DataMap) obj;
            if (size() != dataMap.size()) {
                return false;
            }
            for (String str : keySet()) {
                Object obj2 = get(str);
                Object obj3 = dataMap.get(str);
                if (obj2 instanceof Asset) {
                    if (!(obj3 instanceof Asset)) {
                        return false;
                    }
                    Asset asset = (Asset) obj2;
                    Asset asset2 = (Asset) obj3;
                    if (asset != null && asset2 != null) {
                        if (!(!TextUtils.isEmpty(asset.getDigest()) ? ((String) Preconditions.checkNotNull(asset.getDigest())).equals(asset2.getDigest()) : Arrays.equals(asset.zza(), asset2.zza()))) {
                            return false;
                        }
                    } else if (asset != asset2) {
                        return false;
                    }
                } else if (obj2 instanceof String[]) {
                    if (!(obj3 instanceof String[]) || !Arrays.equals((String[]) obj2, (String[]) obj3)) {
                        return false;
                    }
                } else if (obj2 instanceof long[]) {
                    if (!(obj3 instanceof long[]) || !Arrays.equals((long[]) obj2, (long[]) obj3)) {
                        return false;
                    }
                } else if (obj2 instanceof float[]) {
                    if (!(obj3 instanceof float[]) || !Arrays.equals((float[]) obj2, (float[]) obj3)) {
                        return false;
                    }
                } else if (obj2 instanceof byte[]) {
                    if (!(obj3 instanceof byte[]) || !Arrays.equals((byte[]) obj2, (byte[]) obj3)) {
                        return false;
                    }
                } else if (!Objects.equal(obj2, obj3)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public Object get(String str) {
        return this.zza.get(str);
    }

    public int hashCode() {
        return this.zza.hashCode() * 29;
    }

    public Set keySet() {
        return this.zza.keySet();
    }

    public void putAsset(String str, Asset asset) {
        this.zza.put(str, asset);
    }

    public void putBoolean(String str, boolean z) {
        this.zza.put(str, Boolean.valueOf(z));
    }

    public void putByte(String str, byte b) {
        this.zza.put(str, Byte.valueOf(b));
    }

    public void putByteArray(String str, byte[] bArr) {
        this.zza.put(str, bArr);
    }

    public void putDataMap(String str, DataMap dataMap) {
        this.zza.put(str, dataMap);
    }

    public void putDataMapArrayList(String str, ArrayList arrayList) {
        this.zza.put(str, arrayList);
    }

    public void putDouble(String str, double d) {
        this.zza.put(str, Double.valueOf(d));
    }

    public void putFloat(String str, float f) {
        this.zza.put(str, Float.valueOf(f));
    }

    public void putFloatArray(String str, float[] fArr) {
        this.zza.put(str, fArr);
    }

    public void putInt(String str, int i) {
        this.zza.put(str, Integer.valueOf(i));
    }

    public void putIntegerArrayList(String str, ArrayList arrayList) {
        this.zza.put(str, arrayList);
    }

    public void putLong(String str, long j) {
        this.zza.put(str, Long.valueOf(j));
    }

    public void putLongArray(String str, long[] jArr) {
        this.zza.put(str, jArr);
    }

    public void putString(String str, String str2) {
        this.zza.put(str, str2);
    }

    public void putStringArray(String str, String[] strArr) {
        this.zza.put(str, strArr);
    }

    public void putStringArrayList(String str, ArrayList arrayList) {
        this.zza.put(str, arrayList);
    }

    public int size() {
        return this.zza.size();
    }

    public String toString() {
        return this.zza.toString();
    }
}
