package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends p implements Set {
    public final /* synthetic */ AbstractSetMultimap f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AbstractSetMultimap abstractSetMultimap, Object obj, Set set) {
        super(abstractSetMultimap, obj, set, null);
        this.f = abstractSetMultimap;
    }

    @Override // com.google.common.collect.p, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zJ = a2.j((Set) this.b, collection);
        if (zJ) {
            AbstractMapBasedMultimap.access$212(this.f, this.b.size() - size);
            e();
        }
        return zJ;
    }
}
