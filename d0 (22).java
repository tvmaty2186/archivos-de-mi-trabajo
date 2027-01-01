package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends e {
    public final Iterator c;

    public d0(ConcurrentHashMultiset concurrentHashMultiset) {
        this.c = concurrentHashMultiset.countMap.entrySet().iterator();
    }

    @Override // com.google.common.collect.e
    public final Object a() {
        Map.Entry entry;
        int i2;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.a = AbstractIterator$State.DONE;
                return null;
            }
            entry = (Map.Entry) it.next();
            i2 = ((AtomicInteger) entry.getValue()).get();
        } while (i2 == 0);
        return new Multisets$ImmutableEntry(entry.getKey(), i2);
    }
}
