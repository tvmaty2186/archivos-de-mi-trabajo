package com.google.common.collect;

import defpackage.j76;
import defpackage.jy3;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends jy3 {
    public final /* synthetic */ AbstractBiMap a;

    public d(AbstractBiMap abstractBiMap) {
        this.a = abstractBiMap;
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // defpackage.jy3, defpackage.tx3, defpackage.ey3
    public final Set delegate() {
        return this.a.delegate.keySet();
    }

    @Override // defpackage.tx3, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new j76(this.a.entrySet().iterator());
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        AbstractBiMap.access$200(this.a, obj);
        return true;
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        return standardRemoveAll(collection);
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        return standardRetainAll(collection);
    }
}
