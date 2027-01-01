package com.google.common.base;

import defpackage.k48;
import defpackage.n48;
import defpackage.q44;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class Predicates$CompositionPredicate<A, B> implements k48, Serializable {
    private static final long serialVersionUID = 0;
    final q44 f;
    final k48 p;

    public Predicates$CompositionPredicate(k48 k48Var, q44 q44Var, n48 n48Var) {
        k48Var.getClass();
        this.p = k48Var;
        q44Var.getClass();
        this.f = q44Var;
    }

    @Override // defpackage.k48
    public boolean apply(A a) {
        return this.p.apply(this.f.apply(a));
    }

    @Override // defpackage.k48
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$CompositionPredicate) {
            Predicates$CompositionPredicate predicates$CompositionPredicate = (Predicates$CompositionPredicate) obj;
            if (this.f.equals(predicates$CompositionPredicate.f) && this.p.equals(predicates$CompositionPredicate.p)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.p.hashCode() ^ this.f.hashCode();
    }

    public String toString() {
        return this.p + "(" + this.f + ")";
    }
}
