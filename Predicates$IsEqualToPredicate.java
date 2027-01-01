package com.google.common.base;

import defpackage.k48;
import defpackage.n48;
import defpackage.v10;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class Predicates$IsEqualToPredicate implements k48, Serializable {
    private static final long serialVersionUID = 0;
    private final Object target;

    public Predicates$IsEqualToPredicate(Object obj, n48 n48Var) {
        this.target = obj;
    }

    @Override // defpackage.k48
    public boolean apply(Object obj) {
        return this.target.equals(obj);
    }

    @Override // defpackage.k48
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$IsEqualToPredicate) {
            return this.target.equals(((Predicates$IsEqualToPredicate) obj).target);
        }
        return false;
    }

    public int hashCode() {
        return this.target.hashCode();
    }

    public String toString() {
        return v10.f(this.target, ")", new StringBuilder("Predicates.equalTo("));
    }

    public <T> k48 withNarrowedType() {
        return this;
    }
}
