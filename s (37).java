package com.google.common.collect;

import defpackage.te6;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends u implements NavigableSet {
    public final /* synthetic */ AbstractSetMultimap g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AbstractSetMultimap abstractSetMultimap, Object obj, NavigableSet navigableSet, p pVar) {
        super(abstractSetMultimap, obj, navigableSet, pVar);
        this.g = abstractSetMultimap;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return f().ceiling(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return new h(this, f().descendingIterator());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return i(f().descendingSet());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return f().floor(obj);
    }

    @Override // com.google.common.collect.u
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final NavigableSet f() {
        return (NavigableSet) ((SortedSet) this.b);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        return i(f().headSet(obj, z));
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return f().higher(obj);
    }

    public final s i(NavigableSet navigableSet) {
        p pVar = this.c;
        if (pVar == null) {
            pVar = this;
        }
        return new s(this.g, this.a, navigableSet, pVar);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return f().lower(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return te6.v0(iterator());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return te6.v0(descendingIterator());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return i(f().subSet(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        return i(f().tailSet(obj, z));
    }
}
