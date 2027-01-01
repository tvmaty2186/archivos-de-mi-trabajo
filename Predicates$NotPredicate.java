package com.google.common.base;

import defpackage.k48;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class Predicates$NotPredicate<T> implements k48, Serializable {
    private static final long serialVersionUID = 0;
    final k48 predicate;

    public Predicates$NotPredicate(k48 k48Var) {
        k48Var.getClass();
        this.predicate = k48Var;
    }

    @Override // defpackage.k48
    public boolean apply(T t) {
        return !this.predicate.apply(t);
    }

    @Override // defpackage.k48
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$NotPredicate) {
            return this.predicate.equals(((Predicates$NotPredicate) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return ~this.predicate.hashCode();
    }

    public String toString() {
        return "Predicates.not(" + this.predicate + ")";
    }
}
