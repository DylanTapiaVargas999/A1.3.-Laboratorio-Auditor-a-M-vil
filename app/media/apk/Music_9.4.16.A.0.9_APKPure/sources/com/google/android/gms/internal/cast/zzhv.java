package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Set;
/* loaded from: classes.dex */
public final class zzhv {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zza(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }
}
