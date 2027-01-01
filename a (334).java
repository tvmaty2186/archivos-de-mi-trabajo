package com.google.common.collect;

import defpackage.j2b;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Iterator {
    public Map.Entry a;
    public final /* synthetic */ Iterator b;
    public final /* synthetic */ AbstractBiMap c;

    public a(AbstractBiMap abstractBiMap, Iterator it) {
        this.b = it;
        this.c = abstractBiMap;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.b.next();
        this.a = entry;
        return new b(this.c, entry);
    }

    @Override // java.util.Iterator
    public final void remove() {
        Map.Entry entry = this.a;
        if (entry == null) {
            j2b.h("no calls to next() since the last call to remove()");
            return;
        }
        Object value = entry.getValue();
        this.b.remove();
        ((AbstractBiMap) this.c.inverse).delegate.remove(value);
        this.a = null;
    }
}
