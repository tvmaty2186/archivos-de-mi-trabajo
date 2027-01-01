package com.google.common.collect;

import defpackage.ag9;
import defpackage.te6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class k2 extends ag9 {
    public final /* synthetic */ StandardTable b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k2(o2 o2Var) {
        this(o2Var.d, (byte) 0);
        this.c = 2;
        this.d = o2Var;
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.b.backingMap.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapColumn;
        boolean zContains;
        int i2 = this.c;
        Object obj2 = this.d;
        switch (i2) {
            case 0:
                return ((StandardTable) obj2).containsColumn(obj);
            case 1:
                StandardTable standardTable = ((m2) obj2).d;
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!standardTable.containsColumn(entry.getKey())) {
                    return false;
                }
                Object key = entry.getKey();
                if (standardTable.containsColumn(key)) {
                    Objects.requireNonNull(key);
                    mapColumn = standardTable.column(key);
                } else {
                    mapColumn = null;
                }
                Objects.requireNonNull(mapColumn);
                return mapColumn.equals(entry.getValue());
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                if (entry2.getKey() == null || !(entry2.getValue() instanceof Map)) {
                    return false;
                }
                Set setEntrySet = ((o2) obj2).d.backingMap.entrySet();
                setEntrySet.getClass();
                try {
                    zContains = setEntrySet.contains(entry2);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zContains = false;
                }
                return zContains;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.b.backingMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.c;
        Object obj = this.d;
        switch (i2) {
            case 0:
                return ((StandardTable) obj).createColumnKeyIterator();
            case 1:
                Set setColumnKeySet = ((m2) obj).d.columnKeySet();
                return new x1(setColumnKeySet.iterator(), new l2(this, 0));
            default:
                Set setKeySet = ((o2) obj).d.backingMap.keySet();
                return new x1(setKeySet.iterator(), new l2(this, 1));
        }
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i2 = this.c;
        Object obj2 = this.d;
        boolean z = false;
        switch (i2) {
            case 0:
                if (obj != null) {
                    Iterator it = ((StandardTable) obj2).backingMap.values().iterator();
                    while (it.hasNext()) {
                        Map map = (Map) it.next();
                        if (map.keySet().remove(obj)) {
                            if (map.isEmpty()) {
                                it.remove();
                            }
                            z = true;
                        }
                    }
                }
                return z;
            case 1:
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                StandardTable.access$1000(((m2) obj2).d, ((Map.Entry) obj).getKey());
                return true;
            default:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && ((o2) obj2).d.backingMap.entrySet().remove(entry)) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // defpackage.ag9, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.c) {
            case 0:
                collection.getClass();
                Iterator it = ((StandardTable) this.d).backingMap.values().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Map map = (Map) it.next();
                    if (te6.y0(collection, map.keySet().iterator())) {
                        if (map.isEmpty()) {
                            it.remove();
                        }
                        z = true;
                    }
                }
                return z;
            case 1:
                collection.getClass();
                return a2.k(this, collection.iterator());
            default:
                return super.removeAll(collection);
        }
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        int i2 = this.c;
        Object obj = this.d;
        boolean z = false;
        switch (i2) {
            case 0:
                collection.getClass();
                Iterator it = ((StandardTable) obj).backingMap.values().iterator();
                while (it.hasNext()) {
                    Map map = (Map) it.next();
                    if (map.keySet().retainAll(collection)) {
                        if (map.isEmpty()) {
                            it.remove();
                        }
                        z = true;
                    }
                }
                return z;
            case 1:
                collection.getClass();
                StandardTable standardTable = ((m2) obj).d;
                ArrayList arrayListB = f1.b(standardTable.columnKeySet().iterator());
                int size = arrayListB.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayListB.get(i3);
                    i3++;
                    if (!collection.contains(new ImmutableEntry(obj2, standardTable.column(obj2)))) {
                        StandardTable.access$1000(standardTable, obj2);
                        z = true;
                    }
                }
                return z;
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i2 = this.c;
        Object obj = this.d;
        switch (i2) {
            case 0:
                return te6.G0(((StandardTable) obj).createColumnKeyIterator());
            case 1:
                return ((m2) obj).d.columnKeySet().size();
            default:
                return ((o2) obj).d.backingMap.size();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k2(StandardTable standardTable) {
        this(standardTable, (byte) 0);
        this.c = 0;
        this.d = standardTable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(StandardTable standardTable, byte b) {
        super(0);
        this.b = standardTable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k2(m2 m2Var) {
        this(m2Var.d, (byte) 0);
        this.c = 1;
        this.d = m2Var;
    }
}
