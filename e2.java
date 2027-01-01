package defpackage;

import com.google.common.collect.c2;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e2 extends cy3 implements NavigableMap {
    public transient c2 a;
    public transient l76 b;
    public transient o76 c;
    public final /* synthetic */ f2 d;

    public e2(f2 f2Var) {
        this.d = f2Var;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return this.d.floorEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return this.d.floorKey(obj);
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        c2 c2Var = this.a;
        if (c2Var != null) {
            return c2Var;
        }
        Comparator comparator = this.d.comparator();
        if (comparator == null) {
            comparator = c2.natural();
        }
        c2 c2VarReverse = c2.from(comparator).reverse();
        this.a = c2VarReverse;
        return c2VarReverse;
    }

    @Override // defpackage.ey3
    public final Object delegate() {
        return this.d;
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        f2 f2Var = this.d;
        f2Var.getClass();
        return new o76(f2Var);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        return this.d;
    }

    @Override // defpackage.cy3, java.util.Map
    public final Set entrySet() {
        l76 l76Var = this.b;
        if (l76Var != null) {
            return l76Var;
        }
        l76 l76Var2 = new l76(this, 0);
        this.b = l76Var2;
        return l76Var2;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        return this.d.lastEntry();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.d.lastKey();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return this.d.ceilingEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return this.d.ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z) {
        return this.d.tailMap(obj, z).descendingMap();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return this.d.lowerEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return this.d.lowerKey(obj);
    }

    @Override // defpackage.cy3, java.util.Map
    public final Set keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        return this.d.firstEntry();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.d.firstKey();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return this.d.higherEntry(obj);
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return this.d.higherKey(obj);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        o76 o76Var = this.c;
        if (o76Var != null) {
            return o76Var;
        }
        o76 o76Var2 = new o76(this);
        this.c = o76Var2;
        return o76Var2;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollFirstEntry() {
        return this.d.pollLastEntry();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry pollLastEntry() {
        return this.d.pollFirstEntry();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return this.d.subMap(obj2, z2, obj, z).descendingMap();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return this.d.headMap(obj, z).descendingMap();
    }

    @Override // defpackage.ey3
    public final String toString() {
        return standardToString();
    }

    @Override // defpackage.cy3, java.util.Map
    public final Collection values() {
        return new e3(this);
    }

    @Override // defpackage.cy3, defpackage.ey3
    public final Map delegate() {
        return this.d;
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
