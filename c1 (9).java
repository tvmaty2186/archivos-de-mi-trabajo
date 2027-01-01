package com.google.common.collect;

import defpackage.cp;
import defpackage.gha;
import defpackage.mt5;
import defpackage.xz8;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c1 implements Iterator {
    public mt5 a;
    public LinkedHashMultimap.ValueEntry b;
    public int c;
    public final /* synthetic */ d1 d;

    public c1(d1 d1Var) {
        this.d = d1Var;
        this.a = d1Var.f;
        this.c = d1Var.e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        d1 d1Var = this.d;
        if (d1Var.e == this.c) {
            return this.a != d1Var;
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
        LinkedHashMultimap.ValueEntry valueEntry = (LinkedHashMultimap.ValueEntry) this.a;
        V value = valueEntry.getValue();
        this.b = valueEntry;
        this.a = valueEntry.getSuccessorInValueSet();
        return value;
    }

    @Override // java.util.Iterator
    public final void remove() {
        d1 d1Var = this.d;
        if (d1Var.e != this.c) {
            cp.m();
            return;
        }
        xz8.s("no calls to next() since the last call to remove()", this.b != null);
        d1Var.remove(this.b.getValue());
        this.c = d1Var.e;
        this.b = null;
    }
}
