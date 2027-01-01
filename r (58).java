package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class r extends p implements List {
    public final /* synthetic */ AbstractMapBasedMultimap f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, List list, p pVar) {
        super(abstractMapBasedMultimap, obj, list, pVar);
        this.f = abstractMapBasedMultimap;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        c();
        boolean zIsEmpty = this.b.isEmpty();
        ((List) this.b).add(i2, obj);
        AbstractMapBasedMultimap.access$208(this.f);
        if (zIsEmpty) {
            b();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.b).addAll(i2, collection);
        if (zAddAll) {
            AbstractMapBasedMultimap.access$212(this.f, this.b.size() - size);
            if (size == 0) {
                b();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        c();
        return ((List) this.b).get(i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        c();
        return ((List) this.b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        c();
        return ((List) this.b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        c();
        return new q(this);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        c();
        Object objRemove = ((List) this.b).remove(i2);
        AbstractMapBasedMultimap.access$210(this.f);
        e();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        c();
        return ((List) this.b).set(i2, obj);
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        c();
        List listSubList = ((List) this.b).subList(i2, i3);
        p pVar = this.c;
        if (pVar == null) {
            pVar = this;
        }
        return this.f.wrapList(this.a, listSubList, pVar);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        c();
        return new q(this, i2);
    }
}
