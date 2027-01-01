package com.google.common.collect;

import defpackage.ag9;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h2 extends ag9 {
    public final /* synthetic */ j2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(j2 j2Var) {
        super(0);
        this.b = j2Var;
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.b.d(com.google.common.base.e.a());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        j2 j2Var = this.b;
        return StandardTable.access$300(j2Var.e, entry.getKey(), j2Var.d, entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        j2 j2Var = this.b;
        return !j2Var.e.containsColumn(j2Var.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new a1(this.b);
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        j2 j2Var = this.b;
        return StandardTable.access$400(j2Var.e, entry.getKey(), j2Var.d, entry.getValue());
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        return this.b.d(com.google.common.base.e.g(com.google.common.base.e.e(collection)));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        j2 j2Var = this.b;
        Iterator it = j2Var.e.backingMap.values().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((Map) it.next()).containsKey(j2Var.d)) {
                i2++;
            }
        }
        return i2;
    }
}
