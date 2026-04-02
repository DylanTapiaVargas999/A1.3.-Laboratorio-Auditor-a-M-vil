package androidx.core.util;

import kotlin.jvm.internal.Intrinsics;
/* loaded from: classes.dex */
public class Pools$SimplePool implements Pools$Pool {
    private final Object[] pool;
    private int poolSize;

    public Pools$SimplePool(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0".toString());
        }
        this.pool = new Object[i];
    }

    private final boolean isInPool(Object obj) {
        int i = this.poolSize;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.pool[i2] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.util.Pools$Pool
    public Object acquire() {
        int i = this.poolSize;
        if (i > 0) {
            int i2 = i - 1;
            Object obj = this.pool[i2];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
            this.pool[i2] = null;
            this.poolSize--;
            return obj;
        }
        return null;
    }

    @Override // androidx.core.util.Pools$Pool
    public boolean release(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (!isInPool(instance)) {
            int i = this.poolSize;
            Object[] objArr = this.pool;
            if (i < objArr.length) {
                objArr[i] = instance;
                this.poolSize = i + 1;
                return true;
            }
            return false;
        }
        throw new IllegalStateException("Already in the pool!".toString());
    }
}
