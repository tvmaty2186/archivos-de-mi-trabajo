package com.google.common.collect;

import defpackage.rv;
import defpackage.yq6;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class Multisets$ImmutableEntry<E> extends yq6 implements Serializable {
    private static final long serialVersionUID = 0;
    private final int count;
    private final E element;

    public Multisets$ImmutableEntry(E e, int i2) {
        this.element = e;
        this.count = i2;
        rv.k(i2, "count");
    }

    @Override // defpackage.wq6
    public final int getCount() {
        return this.count;
    }

    @Override // defpackage.wq6
    public final E getElement() {
        return this.element;
    }

    public Multisets$ImmutableEntry<E> nextInBucket() {
        return null;
    }
}
