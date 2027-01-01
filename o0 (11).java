package com.google.common.collect;

import defpackage.cva;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends cva {
    public final /* synthetic */ Iterator a;

    public o0(cva cvaVar) {
        this.a = cvaVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return new n0((Map.Entry) this.a.next());
    }
}
