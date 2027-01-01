package com.google.common.collect;

import defpackage.az;
import defpackage.ez;
import defpackage.f3;
import defpackage.fz;
import defpackage.gz;
import defpackage.hya;
import defpackage.o6a;
import defpackage.p6a;
import defpackage.qhc;
import defpackage.xz8;
import defpackage.zy;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ArrayTable<R, C, V> extends f3 implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;
    private final ImmutableMap<C, Integer> columnKeyToIndex;
    private final ImmutableList<C> columnList;
    private transient fz columnMap;
    private final ImmutableMap<R, Integer> rowKeyToIndex;
    private final ImmutableList<R> rowList;
    private transient gz rowMap;

    private ArrayTable(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        ImmutableList<R> immutableListCopyOf = ImmutableList.copyOf(iterable);
        this.rowList = immutableListCopyOf;
        ImmutableList<C> immutableListCopyOf2 = ImmutableList.copyOf(iterable2);
        this.columnList = immutableListCopyOf2;
        xz8.i(immutableListCopyOf.isEmpty() == immutableListCopyOf2.isEmpty());
        this.rowKeyToIndex = qhc.D(immutableListCopyOf);
        this.columnKeyToIndex = qhc.D(immutableListCopyOf2);
        this.array = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableListCopyOf.size(), immutableListCopyOf2.size()));
        eraseAll();
    }

    public static <R, C, V> ArrayTable<R, C, V> create(p6a p6aVar) {
        return p6aVar instanceof ArrayTable ? new ArrayTable<>((ArrayTable) p6aVar) : new ArrayTable<>(p6aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o6a getCell(int i2) {
        return new az(this, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V getValue(int i2) {
        return at(i2 / this.columnList.size(), i2 % this.columnList.size());
    }

    public V at(int i2, int i3) {
        xz8.m(i2, this.rowList.size());
        xz8.m(i3, this.columnList.size());
        return this.array[i2][i3];
    }

    @Override // defpackage.f3
    public Iterator<o6a> cellIterator() {
        return new zy(this, size(), 0);
    }

    @Override // defpackage.f3, defpackage.p6a
    public Set<o6a> cellSet() {
        return super.cellSet();
    }

    @Override // defpackage.f3
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Map<R, V> column(C c) {
        c.getClass();
        Integer num = this.columnKeyToIndex.get(c);
        return num == null ? Collections.EMPTY_MAP : new ez(this, num.intValue(), 0);
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    @Override // defpackage.p6a
    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    @Override // defpackage.p6a
    public Map<C, Map<R, V>> columnMap() {
        fz fzVar = this.columnMap;
        if (fzVar != null) {
            return fzVar;
        }
        fz fzVar2 = new fz(this);
        this.columnMap = fzVar2;
        return fzVar2;
    }

    public boolean contains(Object obj, Object obj2) {
        return containsRow(obj) && containsColumn(obj2);
    }

    public boolean containsColumn(Object obj) {
        return this.columnKeyToIndex.containsKey(obj);
    }

    public boolean containsRow(Object obj) {
        return this.rowKeyToIndex.containsKey(obj);
    }

    @Override // defpackage.f3
    public boolean containsValue(Object obj) {
        for (V[] vArr : this.array) {
            for (V v : vArr) {
                if (hya.y(obj, v)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public V erase(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return set(num.intValue(), num2.intValue(), null);
    }

    public void eraseAll() {
        for (V[] vArr : this.array) {
            Arrays.fill(vArr, (Object) null);
        }
    }

    @Override // defpackage.p6a
    public V get(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return at(num.intValue(), num2.intValue());
    }

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isEmpty() {
        return this.rowList.isEmpty() || this.columnList.isEmpty();
    }

    @Override // defpackage.p6a
    public V put(R r, C c, V v) {
        r.getClass();
        c.getClass();
        Integer num = this.rowKeyToIndex.get(r);
        xz8.l(num != null, "Row %s not in %s", r, this.rowList);
        Integer num2 = this.columnKeyToIndex.get(c);
        xz8.l(num2 != null, "Column %s not in %s", c, this.columnList);
        return set(num.intValue(), num2.intValue(), v);
    }

    @Override // defpackage.f3
    public void putAll(p6a p6aVar) {
        super.putAll(p6aVar);
    }

    @Deprecated
    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    public Map<C, V> row(R r) {
        r.getClass();
        Integer num = this.rowKeyToIndex.get(r);
        return num == null ? Collections.EMPTY_MAP : new ez(this, num.intValue(), 1);
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    @Override // defpackage.p6a
    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    @Override // defpackage.p6a
    public Map<R, Map<C, V>> rowMap() {
        gz gzVar = this.rowMap;
        if (gzVar != null) {
            return gzVar;
        }
        gz gzVar2 = new gz(this);
        this.rowMap = gzVar2;
        return gzVar2;
    }

    public V set(int i2, int i3, V v) {
        xz8.m(i2, this.rowList.size());
        xz8.m(i3, this.columnList.size());
        V[] vArr = this.array[i2];
        V v2 = vArr[i3];
        vArr[i3] = v;
        return v2;
    }

    @Override // defpackage.p6a
    public int size() {
        return this.columnList.size() * this.rowList.size();
    }

    public V[][] toArray(Class<V> cls) {
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) cls, this.rowList.size(), this.columnList.size()));
        for (int i2 = 0; i2 < this.rowList.size(); i2++) {
            V[] vArr2 = this.array[i2];
            System.arraycopy(vArr2, 0, vArr[i2], 0, vArr2.length);
        }
        return vArr;
    }

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // defpackage.f3
    public Collection<V> values() {
        return super.values();
    }

    @Override // defpackage.f3
    public Iterator<V> valuesIterator() {
        return new zy(this, size(), 1);
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        return new ArrayTable<>(iterable, iterable2);
    }

    private ArrayTable(ArrayTable<R, C, V> arrayTable) {
        ImmutableList<R> immutableList = arrayTable.rowList;
        this.rowList = immutableList;
        ImmutableList<C> immutableList2 = arrayTable.columnList;
        this.columnList = immutableList2;
        this.rowKeyToIndex = arrayTable.rowKeyToIndex;
        this.columnKeyToIndex = arrayTable.columnKeyToIndex;
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableList.size(), immutableList2.size()));
        this.array = vArr;
        for (int i2 = 0; i2 < this.rowList.size(); i2++) {
            V[] vArr2 = arrayTable.array[i2];
            System.arraycopy(vArr2, 0, vArr[i2], 0, vArr2.length);
        }
    }

    private ArrayTable(p6a p6aVar) {
        this(p6aVar.rowKeySet(), p6aVar.columnKeySet());
        putAll(p6aVar);
    }
}
