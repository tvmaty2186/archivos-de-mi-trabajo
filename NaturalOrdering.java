package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class NaturalOrdering extends c2 implements Serializable {
    static final NaturalOrdering INSTANCE = new NaturalOrdering();
    private static final long serialVersionUID = 0;
    public transient c2 a;
    public transient c2 b;

    private NaturalOrdering() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    @Override // com.google.common.collect.c2
    public <S extends Comparable<?>> c2 nullsFirst() {
        c2 c2Var = this.a;
        if (c2Var != null) {
            return c2Var;
        }
        c2 c2VarNullsFirst = super.nullsFirst();
        this.a = c2VarNullsFirst;
        return c2VarNullsFirst;
    }

    @Override // com.google.common.collect.c2
    public <S extends Comparable<?>> c2 nullsLast() {
        c2 c2Var = this.b;
        if (c2Var != null) {
            return c2Var;
        }
        c2 c2VarNullsLast = super.nullsLast();
        this.b = c2VarNullsLast;
        return c2VarNullsLast;
    }

    @Override // com.google.common.collect.c2
    public <S extends Comparable<?>> c2 reverse() {
        return ReverseNaturalOrdering.INSTANCE;
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
