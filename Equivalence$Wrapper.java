package com.google.common.base;

import defpackage.v10;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class Equivalence$Wrapper<T> implements Serializable {
    private static final long serialVersionUID = 0;
    private final c equivalence;
    private final T reference;

    private Equivalence$Wrapper(c cVar, T t) {
        cVar.getClass();
        this.equivalence = cVar;
        this.reference = t;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Equivalence$Wrapper)) {
            return false;
        }
        Equivalence$Wrapper equivalence$Wrapper = (Equivalence$Wrapper) obj;
        if (this.equivalence.equals(equivalence$Wrapper.equivalence)) {
            return this.equivalence.equivalent(this.reference, equivalence$Wrapper.reference);
        }
        return false;
    }

    public T get() {
        return this.reference;
    }

    public int hashCode() {
        return this.equivalence.hash(this.reference);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.equivalence);
        sb.append(".wrap(");
        return v10.f(this.reference, ")", sb);
    }
}
