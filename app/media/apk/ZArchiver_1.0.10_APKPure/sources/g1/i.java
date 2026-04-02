package g1;

import java.util.Collection;
import java.util.Iterator;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class i<T> implements Collection<T> {

    /* renamed from: a  reason: collision with root package name */
    public final WeakHashMap<T, Boolean> f945a = new WeakHashMap<>();

    @Override // java.util.Collection
    public final boolean add(T t2) {
        WeakHashMap<T, Boolean> weakHashMap = this.f945a;
        if (!weakHashMap.containsKey(t2)) {
            weakHashMap.put(t2, Boolean.TRUE);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        return false;
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f945a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f945a.containsKey(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        return false;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f945a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return this.f945a.keySet().iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.f945a.remove(obj) != null;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        return false;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        return false;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f945a.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return this.f945a.keySet().toArray();
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) this.f945a.keySet().toArray(tArr);
    }
}
