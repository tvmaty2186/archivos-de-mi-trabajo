package com.google.common.base;

import defpackage.k48;
import defpackage.n48;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class Predicates$AndPredicate<T> implements k48, Serializable {
    private static final long serialVersionUID = 0;
    private final List<? extends k48> components;

    public Predicates$AndPredicate(List list, n48 n48Var) {
        this.components = list;
    }

    @Override // defpackage.k48
    public boolean apply(T t) {
        for (int i2 = 0; i2 < this.components.size(); i2++) {
            if (!this.components.get(i2).apply(t)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.k48
    public boolean equals(Object obj) {
        if (obj instanceof Predicates$AndPredicate) {
            return this.components.equals(((Predicates$AndPredicate) obj).components);
        }
        return false;
    }

    public int hashCode() {
        return this.components.hashCode() + 306654252;
    }

    public String toString() {
        List<? extends k48> list = this.components;
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (T t : list) {
            if (!z) {
                sb.append(',');
            }
            sb.append(t);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
