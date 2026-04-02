package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
/* loaded from: classes.dex */
abstract class AbstractMultimap implements Multimap {
    @Override // com.google.common.collect.Multimap
    public abstract Map asMap();

    public boolean containsValue(Object obj) {
        for (Collection collection : asMap().values()) {
            if (collection.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        return Multimaps.equalsImpl(this, obj);
    }

    public int hashCode() {
        return asMap().hashCode();
    }

    public String toString() {
        return asMap().toString();
    }
}
