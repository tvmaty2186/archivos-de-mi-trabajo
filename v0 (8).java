package com.google.common.collect;

import defpackage.bh5;
import defpackage.cva;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends e {
    public final cva c;
    public cva d = bh5.d;
    public final /* synthetic */ ImmutableRangeSet.AsSet e;

    public v0(ImmutableRangeSet.AsSet asSet) {
        this.e = asSet;
        this.c = ImmutableRangeSet.this.ranges.reverse().iterator();
    }

    @Override // com.google.common.collect.e
    public final Object a() {
        while (!this.d.hasNext()) {
            cva cvaVar = this.c;
            if (!cvaVar.hasNext()) {
                this.a = AbstractIterator$State.DONE;
                return null;
            }
            this.d = ContiguousSet.create((Range) cvaVar.next(), this.e.domain).descendingIterator();
        }
        return (Comparable) this.d.next();
    }
}
