package com.google.common.collect;

import defpackage.gha;
import defpackage.p76;
import defpackage.xz8;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class p2 extends n2 implements SortedMap {
    public final Object d;
    public final Object e;
    public transient SortedMap f;
    public final /* synthetic */ TreeBasedTable g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(TreeBasedTable treeBasedTable, Object obj, Object obj2, Object obj3) {
        super(treeBasedTable, obj);
        this.g = treeBasedTable;
        this.d = obj2;
        this.e = obj3;
        xz8.i(obj2 == null || obj3 == null || treeBasedTable.columnComparator().compare(obj2, obj3) <= 0);
    }

    @Override // com.google.common.collect.n2
    public final Map b() {
        f();
        SortedMap sortedMapTailMap = this.f;
        if (sortedMapTailMap == null) {
            return null;
        }
        Object obj = this.d;
        if (obj != null) {
            sortedMapTailMap = sortedMapTailMap.tailMap(obj);
        }
        Object obj2 = this.e;
        return obj2 != null ? sortedMapTailMap.headMap(obj2) : sortedMapTailMap;
    }

    @Override // com.google.common.collect.n2
    public final void c() {
        f();
        SortedMap sortedMap = this.f;
        if (sortedMap == null || !sortedMap.isEmpty()) {
            return;
        }
        this.g.backingMap.remove(this.a);
        this.f = null;
        this.b = null;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.g.columnComparator();
    }

    @Override // com.google.common.collect.n2, java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return e(obj) && super.containsKey(obj);
    }

    public final boolean e(Object obj) {
        if (obj == null) {
            return false;
        }
        TreeBasedTable treeBasedTable = this.g;
        Object obj2 = this.d;
        if (obj2 != null && treeBasedTable.columnComparator().compare(obj2, obj) > 0) {
            return false;
        }
        Object obj3 = this.e;
        return obj3 == null || treeBasedTable.columnComparator().compare(obj3, obj) > 0;
    }

    public final void f() {
        SortedMap sortedMap = this.f;
        Object obj = this.a;
        TreeBasedTable treeBasedTable = this.g;
        if (sortedMap == null || (sortedMap.isEmpty() && treeBasedTable.backingMap.containsKey(obj))) {
            this.f = (SortedMap) treeBasedTable.backingMap.get(obj);
        }
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        d();
        Map map = this.b;
        if (map != null) {
            return ((SortedMap) map).firstKey();
        }
        gha.e();
        return null;
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        obj.getClass();
        xz8.i(e(obj));
        return new p2(this.g, this.a, this.d, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return new p76(this);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        d();
        Map map = this.b;
        if (map != null) {
            return ((SortedMap) map).lastKey();
        }
        gha.e();
        return null;
    }

    @Override // com.google.common.collect.n2, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        xz8.i(e(obj));
        return super.put(obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        boolean z;
        obj.getClass();
        if (e(obj)) {
            obj2.getClass();
            if (e(obj2)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        xz8.i(z);
        return new p2(this.g, this.a, obj, obj2);
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        xz8.i(e(obj));
        return new p2(this.g, this.a, obj, this.e);
    }
}
