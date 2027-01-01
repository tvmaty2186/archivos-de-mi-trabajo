package com.google.common.collect;

import defpackage.x2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e2 extends x2 {
    public final Comparable b;
    public final /* synthetic */ RegularContiguousSet c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(RegularContiguousSet regularContiguousSet, Comparable comparable) {
        super(comparable);
        this.c = regularContiguousSet;
        this.b = regularContiguousSet.first();
    }

    @Override // defpackage.x2
    public final Comparable a(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (RegularContiguousSet.access$000(comparable, this.b)) {
            return null;
        }
        return this.c.domain.previous(comparable);
    }
}
