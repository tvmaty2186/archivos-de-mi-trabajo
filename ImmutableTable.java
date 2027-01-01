package com.google.common.collect;

import com.google.common.collect.ImmutableTable;
import com.google.common.collect.z0;
import defpackage.cva;
import defpackage.f3;
import defpackage.o6a;
import defpackage.p6a;
import defpackage.qc1;
import defpackage.qhc;
import defpackage.rc1;
import defpackage.rv;
import defpackage.sc1;
import defpackage.tv;
import defpackage.xz8;
import defpackage.yu4;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ImmutableTable<R, C, V> extends f3 implements Serializable {
    private static final long serialVersionUID = 912559;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final Object[] cellValues;
        private final Object[] columnKeys;
        private final Object[] rowKeys;

        public SerializedForm(Object[] objArr, Object[] objArr2, Object[] objArr3, int[] iArr, int[] iArr2) {
            this.rowKeys = objArr;
            this.columnKeys = objArr2;
            this.cellValues = objArr3;
            this.cellRowIndices = iArr;
            this.cellColumnIndices = iArr2;
        }

        public static SerializedForm create(ImmutableTable<?, ?, ?> immutableTable, int[] iArr, int[] iArr2) {
            return new SerializedForm(immutableTable.rowKeySet().toArray(), immutableTable.columnKeySet().toArray(), immutableTable.values().toArray(), iArr, iArr2);
        }

        public Object readResolve() {
            Object[] objArr = this.cellValues;
            if (objArr.length == 0) {
                return ImmutableTable.of();
            }
            int i2 = 0;
            if (objArr.length == 1) {
                return ImmutableTable.of(this.rowKeys[0], this.columnKeys[0], objArr[0]);
            }
            int length = objArr.length;
            rv.k(length, "initialCapacity");
            Object[] objArrCopyOf = new Object[length];
            int i3 = 0;
            while (true) {
                Object[] objArr2 = this.cellValues;
                if (i2 >= objArr2.length) {
                    return RegularImmutableTable.forOrderedComponents(ImmutableList.asImmutableList(objArrCopyOf, i3), ImmutableSet.copyOf(this.rowKeys), ImmutableSet.copyOf(this.columnKeys));
                }
                o6a o6aVarCellOf = ImmutableTable.cellOf(this.rowKeys[this.cellRowIndices[i2]], this.columnKeys[this.cellColumnIndices[i2]], objArr2[i2]);
                o6aVarCellOf.getClass();
                int i4 = i3 + 1;
                int iC = yu4.c(objArrCopyOf.length, i4);
                if (iC > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                }
                objArrCopyOf[i3] = o6aVarCellOf;
                i2++;
                i3 = i4;
            }
        }
    }

    public static <R, C, V> z0 builder() {
        return new z0();
    }

    public static <R, C, V> o6a cellOf(R r, C c, V v) {
        xz8.o(r, "rowKey");
        xz8.o(c, "columnKey");
        xz8.o(v, "value");
        return new Tables$ImmutableCell(r, c, v);
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(Iterable<? extends o6a> iterable) {
        z0 z0VarBuilder = builder();
        for (o6a o6aVar : iterable) {
            z0VarBuilder.getClass();
            ArrayList arrayList = z0VarBuilder.a;
            if (o6aVar instanceof Tables$ImmutableCell) {
                xz8.o(o6aVar.getRowKey(), "row");
                xz8.o(o6aVar.getColumnKey(), "column");
                xz8.o(o6aVar.getValue(), "value");
                arrayList.add(o6aVar);
            } else {
                arrayList.add(cellOf(o6aVar.getRowKey(), o6aVar.getColumnKey(), o6aVar.getValue()));
            }
        }
        return z0VarBuilder.a();
    }

    public static <R, C, V> ImmutableTable<R, C, V> of(R r, C c, V v) {
        return new SingletonImmutableTable(r, c, v);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(final Function<? super T, ? extends R> function, final Function<? super T, ? extends C> function2, final Function<? super T, ? extends V> function3, final BinaryOperator<V> binaryOperator) {
        xz8.o(function, "rowFunction");
        xz8.o(function2, "columnFunction");
        xz8.o(function3, "valueFunction");
        xz8.o(binaryOperator, "mergeFunction");
        return Collector.of(new qc1(10), new BiConsumer() { // from class: r6a
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((u6a) obj).a(function.apply(obj2), function2.apply(obj2), function3.apply(obj2), binaryOperator);
            }
        }, new BinaryOperator() { // from class: s6a
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                u6a u6aVar = (u6a) obj;
                u6aVar.getClass();
                ArrayList arrayList = ((u6a) obj2).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    v6a v6aVar = (v6a) obj3;
                    u6aVar.a(v6aVar.a, v6aVar.b, v6aVar.c, binaryOperator);
                }
                return u6aVar;
            }
        }, new sc1(15), new Collector.Characteristics[0]);
    }

    @Override // defpackage.f3
    public final cva cellIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.f3, defpackage.p6a
    public ImmutableSet<o6a> cellSet() {
        return (ImmutableSet) super.cellSet();
    }

    @Override // defpackage.f3
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // 
    /* JADX INFO: renamed from: column, reason: merged with bridge method [inline-methods] */
    public ImmutableMap<R, V> mo451column(C c) {
        xz8.o(c, "columnKey");
        return (ImmutableMap) tv.n((ImmutableMap) columnMap().get(c), ImmutableMap.of());
    }

    @Override // defpackage.p6a
    public ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // defpackage.p6a
    public abstract ImmutableMap<C, Map<R, V>> columnMap();

    public boolean contains(Object obj, Object obj2) {
        return get(obj, obj2) != null;
    }

    public boolean containsColumn(Object obj) {
        return qhc.P(obj, columnMap());
    }

    public boolean containsRow(Object obj) {
        return qhc.P(obj, rowMap());
    }

    @Override // defpackage.f3
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // defpackage.f3
    public abstract ImmutableSet<o6a> createCellSet();

    @Override // defpackage.f3
    public abstract ImmutableCollection<V> createValues();

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.p6a
    public Object get(Object obj, Object obj2) {
        Map map = (Map) qhc.Q(obj, rowMap());
        if (map == null) {
            return null;
        }
        try {
            return map.get(obj2);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // defpackage.p6a
    @Deprecated
    public final V put(R r, C c, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.f3
    @Deprecated
    public final void putAll(p6a p6aVar) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: row, reason: merged with bridge method [inline-methods] */
    public ImmutableMap<C, V> m452row(R r) {
        xz8.o(r, "rowKey");
        return (ImmutableMap) tv.n((ImmutableMap) rowMap().get(r), ImmutableMap.of());
    }

    @Override // defpackage.p6a
    public ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // defpackage.p6a
    public abstract ImmutableMap<R, Map<C, V>> rowMap();

    @Override // defpackage.p6a
    public abstract /* synthetic */ int size();

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // defpackage.f3
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    @Override // defpackage.f3
    public final Iterator<V> valuesIterator() {
        throw new AssertionError("should never be called");
    }

    public abstract Object writeReplace();

    public static <R, C, V> ImmutableTable<R, C, V> of() {
        return (ImmutableTable<R, C, V>) SparseImmutableTable.EMPTY;
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(final Function<? super T, ? extends R> function, final Function<? super T, ? extends C> function2, final Function<? super T, ? extends V> function3) {
        xz8.o(function, "rowFunction");
        xz8.o(function2, "columnFunction");
        xz8.o(function3, "valueFunction");
        return Collector.of(new qc1(11), new BiConsumer() { // from class: t6a
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((z0) obj).a.add(ImmutableTable.cellOf(function.apply(obj2), function2.apply(obj2), function3.apply(obj2)));
            }
        }, new rc1(13), new sc1(16), new Collector.Characteristics[0]);
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(p6a p6aVar) {
        if (p6aVar instanceof ImmutableTable) {
            return (ImmutableTable) p6aVar;
        }
        return copyOf(p6aVar.cellSet());
    }
}
