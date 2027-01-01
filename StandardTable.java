package com.google.common.collect;

import defpackage.f3;
import defpackage.k2a;
import defpackage.o6a;
import defpackage.qhc;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class StandardTable<R, C, V> extends f3 implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> backingMap;
    private transient Set<C> columnKeySet;
    private transient m2 columnMap;
    final k2a factory;
    private transient Map<R, Map<C, V>> rowMap;

    public StandardTable(Map<R, Map<C, V>> map, k2a k2aVar) {
        this.backingMap = map;
        this.factory = k2aVar;
    }

    public static Map access$1000(StandardTable standardTable, Object obj) {
        standardTable.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it = standardTable.backingMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<R, Map<C, V>> next = it.next();
            V vRemove = next.getValue().remove(obj);
            if (vRemove != null) {
                linkedHashMap.put(next.getKey(), vRemove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    public static boolean access$300(StandardTable standardTable, Object obj, Object obj2, Object obj3) {
        if (obj3 != null) {
            return obj3.equals(standardTable.get(obj, obj2));
        }
        standardTable.getClass();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
    public static boolean access$400(StandardTable standardTable, Object obj, Object obj2, Object obj3) {
        boolean z;
        if (obj3 != null) {
            if (obj3.equals(standardTable.get(obj, obj2))) {
                z = true;
            }
            if (z) {
                return false;
            }
            standardTable.remove(obj, obj2);
            return true;
        }
        standardTable.getClass();
        z = false;
        if (z) {
            return false;
        }
        standardTable.remove(obj, obj2);
        return true;
    }

    @Override // defpackage.f3
    public Iterator<o6a> cellIterator() {
        return new h(this);
    }

    @Override // defpackage.f3, defpackage.p6a
    public Set<o6a> cellSet() {
        return super.cellSet();
    }

    @Override // defpackage.f3
    public void clear() {
        this.backingMap.clear();
    }

    public Map<R, V> column(C c) {
        return new j2(this, c);
    }

    @Override // defpackage.p6a
    public Set<C> columnKeySet() {
        Set<C> set = this.columnKeySet;
        if (set != null) {
            return set;
        }
        k2 k2Var = new k2(this);
        this.columnKeySet = k2Var;
        return k2Var;
    }

    @Override // defpackage.p6a
    public Map<C, Map<R, V>> columnMap() {
        m2 m2Var = this.columnMap;
        if (m2Var != null) {
            return m2Var;
        }
        m2 m2Var2 = new m2(this);
        this.columnMap = m2Var2;
        return m2Var2;
    }

    public boolean contains(Object obj, Object obj2) {
        Map map;
        boolean zContainsKey;
        if (obj == null || obj2 == null || (map = (Map) qhc.Q(obj, rowMap())) == null) {
            return false;
        }
        try {
            zContainsKey = map.containsKey(obj2);
        } catch (ClassCastException | NullPointerException unused) {
            zContainsKey = false;
        }
        return zContainsKey;
    }

    public boolean containsColumn(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        while (it.hasNext()) {
            if (qhc.P(obj, it.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean containsRow(Object obj) {
        return obj != null && qhc.P(obj, this.backingMap);
    }

    @Override // defpackage.f3
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<V> it = rowMap().values().iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsValue(obj)) {
                return true;
            }
        }
        return false;
    }

    public Iterator<C> createColumnKeyIterator() {
        return new f2(this);
    }

    public Map<R, Map<C, V>> createRowMap() {
        return new o2(this);
    }

    @Override // defpackage.p6a
    public V get(Object obj, Object obj2) {
        Map map;
        if (obj != null && obj2 != null && (map = (Map) qhc.Q(obj, rowMap())) != null) {
            try {
                return (V) map.get(obj2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    @Override // defpackage.p6a
    public V put(R r, C c, V v) {
        r.getClass();
        c.getClass();
        v.getClass();
        Map<C, V> map = this.backingMap.get(r);
        if (map == null) {
            map = (Map) this.factory.get();
            this.backingMap.put(r, map);
        }
        return map.put(c, v);
    }

    public V remove(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) qhc.Q(obj, this.backingMap)) == null) {
            return null;
        }
        V v = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.backingMap.remove(obj);
        }
        return v;
    }

    public Map<C, V> row(R r) {
        return new n2(this, r);
    }

    @Override // defpackage.p6a
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // defpackage.p6a
    public Map<R, Map<C, V>> rowMap() {
        Map<R, Map<C, V>> map = this.rowMap;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapCreateRowMap = createRowMap();
        this.rowMap = mapCreateRowMap;
        return mapCreateRowMap;
    }

    @Override // defpackage.p6a
    public int size() {
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @Override // defpackage.f3
    public Collection<V> values() {
        return super.values();
    }
}
