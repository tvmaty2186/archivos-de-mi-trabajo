package com.google.common.collect;

import defpackage.cp;
import defpackage.gha;
import defpackage.rv;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 implements Iterator {
    public int a;
    public int b;
    public int c;
    public int d;
    public final /* synthetic */ k0 e;

    public j0(k0 k0Var) {
        this.e = k0Var;
        HashBiMap hashBiMap = k0Var.a;
        this.a = hashBiMap.firstInInsertionOrder;
        this.b = -1;
        this.c = hashBiMap.modCount;
        this.d = hashBiMap.size;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.e.a.modCount == this.c) {
            return this.a != -2 && this.d > 0;
        }
        cp.m();
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            gha.e();
            return null;
        }
        int i2 = this.a;
        k0 k0Var = this.e;
        Object objB = k0Var.b(i2);
        this.b = this.a;
        this.a = k0Var.a.nextInInsertionOrder[this.a];
        this.d--;
        return objB;
    }

    @Override // java.util.Iterator
    public final void remove() {
        k0 k0Var = this.e;
        HashBiMap hashBiMap = k0Var.a;
        if (k0Var.a.modCount != this.c) {
            cp.m();
            return;
        }
        rv.o(this.b != -1);
        hashBiMap.removeEntry(this.b);
        if (this.a == hashBiMap.size) {
            this.a = this.b;
        }
        this.b = -1;
        this.c = hashBiMap.modCount;
    }
}
