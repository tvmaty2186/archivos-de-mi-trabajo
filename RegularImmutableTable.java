package com.google.common.collect;

import defpackage.nr8;
import defpackage.o6a;
import defpackage.yk7;
import defpackage.zg0;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class RegularImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class CellSet extends IndexedImmutableSet<o6a> {
        public CellSet(nr8 nr8Var) {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof o6a) {
                o6a o6aVar = (o6a) obj;
                Object obj2 = RegularImmutableTable.this.get(o6aVar.getRowKey(), o6aVar.getColumnKey());
                if (obj2 != null && obj2.equals(o6aVar.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public o6a get(int i2) {
            return RegularImmutableTable.this.getCell(i2);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableTable.this.size();
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class Values extends ImmutableList<V> {
        public Values(nr8 nr8Var) {
        }

        @Override // java.util.List
        public V get(int i2) {
            return (V) RegularImmutableTable.this.getValue(i2);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return RegularImmutableTable.this.size();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static RegularImmutableTable a(Iterable iterable, Comparator comparator, Comparator comparator2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            o6a o6aVar = (o6a) it.next();
            linkedHashSet.add(o6aVar.getRowKey());
            linkedHashSet2.add(o6aVar.getColumnKey());
        }
        return forOrderedComponents(immutableListCopyOf, comparator == null ? ImmutableSet.copyOf((Collection) linkedHashSet) : ImmutableSet.copyOf((Collection) ImmutableList.sortedCopyOf(comparator, linkedHashSet)), comparator2 == null ? ImmutableSet.copyOf((Collection) linkedHashSet2) : ImmutableSet.copyOf((Collection) ImmutableList.sortedCopyOf(comparator2, linkedHashSet2)));
    }

    public static <R, C, V> RegularImmutableTable<R, C, V> forCells(List<o6a> list, final Comparator<? super R> comparator, final Comparator<? super C> comparator2) {
        list.getClass();
        if (comparator != null || comparator2 != null) {
            Collections.sort(list, new Comparator() { // from class: mr8
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    o6a o6aVar = (o6a) obj;
                    o6a o6aVar2 = (o6a) obj2;
                    Comparator comparator3 = comparator;
                    int iCompare = comparator3 == null ? 0 : comparator3.compare(o6aVar.getRowKey(), o6aVar2.getRowKey());
                    if (iCompare != 0) {
                        return iCompare;
                    }
                    Comparator comparator4 = comparator2;
                    if (comparator4 == null) {
                        return 0;
                    }
                    return comparator4.compare(o6aVar.getColumnKey(), o6aVar2.getColumnKey());
                }
            });
        }
        return a(list, comparator, comparator2);
    }

    public static <R, C, V> RegularImmutableTable<R, C, V> forOrderedComponents(ImmutableList<o6a> immutableList, ImmutableSet<R> immutableSet, ImmutableSet<C> immutableSet2) {
        return ((long) immutableList.size()) > (((long) immutableSet.size()) * ((long) immutableSet2.size())) / 2 ? new DenseImmutableTable(immutableList, immutableSet, immutableSet2) : new SparseImmutableTable(immutableList, immutableSet, immutableSet2);
    }

    public final void checkNoDuplicate(R r, C c, V v, V v2) {
        if (v == null) {
            return;
        }
        zg0.p(yk7.B("Duplicate key: (row=%s, column=%s), values: [%s, %s].", r, c, v2, v));
    }

    @Override // com.google.common.collect.ImmutableTable, defpackage.f3
    public final ImmutableSet<o6a> createCellSet() {
        return isEmpty() ? ImmutableSet.of() : new CellSet(null);
    }

    @Override // com.google.common.collect.ImmutableTable, defpackage.f3
    public final ImmutableCollection<V> createValues() {
        return isEmpty() ? ImmutableList.of() : new Values(null);
    }

    public abstract o6a getCell(int i2);

    public abstract V getValue(int i2);

    @Override // com.google.common.collect.ImmutableTable, defpackage.p6a
    public abstract /* synthetic */ int size();

    @Override // com.google.common.collect.ImmutableTable
    public abstract Object writeReplace();

    public static <R, C, V> RegularImmutableTable<R, C, V> forCells(Iterable<o6a> iterable) {
        return a(iterable, null, null);
    }
}
