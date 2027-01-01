package defpackage;

import com.google.common.collect.LinkedListMultimap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pq6 extends r76 {
    public final LinkedListMultimap d;

    public pq6(LinkedListMultimap linkedListMultimap) {
        this.d = linkedListMultimap;
    }

    @Override // defpackage.r76
    public final Set a() {
        return new l76(this, 2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.d.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.d.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        LinkedListMultimap linkedListMultimap = this.d;
        if (linkedListMultimap.containsKey(obj)) {
            return linkedListMultimap.get(obj);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // defpackage.r76, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return this.d.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        LinkedListMultimap linkedListMultimap = this.d;
        if (linkedListMultimap.containsKey(obj)) {
            return linkedListMultimap.removeAll(obj);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.d.keySet().size();
    }
}
