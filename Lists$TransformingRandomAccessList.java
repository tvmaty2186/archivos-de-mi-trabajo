package com.google.common.collect;

import defpackage.q44;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class Lists$TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final List<F> fromList;
    final q44 function;

    public Lists$TransformingRandomAccessList(List<F> list, q44 q44Var) {
        list.getClass();
        this.fromList = list;
        q44Var.getClass();
        this.function = q44Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i2) {
        return (T) this.function.apply(this.fromList.get(i2));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.fromList.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<T> listIterator(int i2) {
        return new e1(this, this.fromList.listIterator(i2), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public T remove(int i2) {
        return (T) this.function.apply(this.fromList.remove(i2));
    }

    @Override // java.util.AbstractList
    public void removeRange(int i2, int i3) {
        this.fromList.subList(i2, i3).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.fromList.size();
    }
}
