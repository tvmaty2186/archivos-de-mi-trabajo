package com.google.common.base;

import defpackage.l93;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends a {
    public final Iterator c;

    public d(l93 l93Var) {
        Iterator it = ((Iterable) l93Var.b).iterator();
        it.getClass();
        this.c = it;
    }

    @Override // com.google.common.base.a
    public final Object a() {
        Optional optional;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.a = AbstractIterator$State.DONE;
                return null;
            }
            optional = (Optional) it.next();
        } while (!optional.isPresent());
        return optional.get();
    }
}
