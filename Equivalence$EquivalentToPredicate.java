package com.google.common.base;

import defpackage.hya;
import defpackage.k48;
import defpackage.v10;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Equivalence$EquivalentToPredicate<T> implements k48, Serializable {
    private static final long serialVersionUID = 0;
    private final c equivalence;
    private final T target;

    public Equivalence$EquivalentToPredicate(c cVar, T t) {
        cVar.getClass();
        this.equivalence = cVar;
        this.target = t;
    }

    @Override // defpackage.k48
    public boolean apply(T t) {
        return this.equivalence.equivalent(t, this.target);
    }

    @Override // defpackage.k48
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Equivalence$EquivalentToPredicate) {
            Equivalence$EquivalentToPredicate equivalence$EquivalentToPredicate = (Equivalence$EquivalentToPredicate) obj;
            if (this.equivalence.equals(equivalence$EquivalentToPredicate.equivalence) && hya.y(this.target, equivalence$EquivalentToPredicate.target)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.equivalence, this.target});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.equivalence);
        sb.append(".equivalentTo(");
        return v10.f(this.target, ")", sb);
    }
}
