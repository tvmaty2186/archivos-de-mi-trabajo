package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class u extends p implements SortedSet {
    public final /* synthetic */ AbstractSetMultimap f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AbstractSetMultimap abstractSetMultimap, Object obj, SortedSet sortedSet, p pVar) {
        super(abstractSetMultimap, obj, sortedSet, pVar);
        this.f = abstractSetMultimap;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return f().comparator();
    }

    public SortedSet f() {
        return (SortedSet) this.b;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        c();
        return f().first();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        c();
        SortedSet sortedSetHeadSet = f().headSet(obj);
        p pVar = this.c;
        if (pVar == null) {
            pVar = this;
        }
        return new u(this.f, this.a, sortedSetHeadSet, pVar);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        c();
        return f().last();
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        c();
        SortedSet sortedSetSubSet = f().subSet(obj, obj2);
        p pVar = this.c;
        if (pVar == null) {
            pVar = this;
        }
        return new u(this.f, this.a, sortedSetSubSet, pVar);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        c();
        SortedSet sortedSetTailSet = f().tailSet(obj);
        p pVar = this.c;
        if (pVar == null) {
            pVar = this;
        }
        return new u(this.f, this.a, sortedSetTailSet, pVar);
    }
}
