package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class NullsFirstOrdering<T> extends c2 implements Serializable {
    private static final long serialVersionUID = 0;
    final c2 ordering;

    public NullsFirstOrdering(c2 c2Var) {
        this.ordering = c2Var;
    }

    @Override // java.util.Comparator
    public int compare(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return this.ordering.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsFirstOrdering) {
            return this.ordering.equals(((NullsFirstOrdering) obj).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ 957692532;
    }

    @Override // com.google.common.collect.c2
    public <S extends T> c2 nullsLast() {
        return this.ordering.nullsLast();
    }

    @Override // com.google.common.collect.c2
    public <S extends T> c2 reverse() {
        return this.ordering.reverse().nullsLast();
    }

    public String toString() {
        return this.ordering + ".nullsFirst()";
    }

    @Override // com.google.common.collect.c2
    public <S extends T> c2 nullsFirst() {
        return this;
    }
}
