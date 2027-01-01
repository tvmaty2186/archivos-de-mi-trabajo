package com.google.common.collect;

import defpackage.cp;
import defpackage.gha;
import defpackage.rv;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements Iterator {
    public int a;
    public int b;
    public int c = -1;
    public final /* synthetic */ CompactHashSet d;

    public c0(CompactHashSet compactHashSet) {
        this.d = compactHashSet;
        this.a = compactHashSet.c;
        this.b = compactHashSet.firstEntryIndex();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        CompactHashSet compactHashSet = this.d;
        if (compactHashSet.c != this.a) {
            cp.m();
            return null;
        }
        if (!hasNext()) {
            gha.e();
            return null;
        }
        int i2 = this.b;
        this.c = i2;
        Object objAccess$100 = CompactHashSet.access$100(compactHashSet, i2);
        this.b = compactHashSet.getSuccessor(this.b);
        return objAccess$100;
    }

    @Override // java.util.Iterator
    public final void remove() {
        CompactHashSet compactHashSet = this.d;
        if (compactHashSet.c != this.a) {
            cp.m();
            return;
        }
        rv.o(this.c >= 0);
        this.a += 32;
        compactHashSet.remove(CompactHashSet.access$100(compactHashSet, this.c));
        this.b = compactHashSet.adjustAfterRemove(this.b, this.c);
        this.c = -1;
    }
}
