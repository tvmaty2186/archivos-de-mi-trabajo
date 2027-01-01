package com.google.common.collect;

import defpackage.q44;
import defpackage.yia;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x1 extends yia {
    public final /* synthetic */ q44 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(Iterator it, q44 q44Var) {
        super(it);
        this.b = q44Var;
    }

    @Override // defpackage.yia
    public final Object a(Object obj) {
        return new ImmutableEntry(obj, this.b.apply(obj));
    }
}
