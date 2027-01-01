package com.google.common.collect;

import defpackage.nb7;
import defpackage.ob7;
import defpackage.xz8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends w {
    public final /* synthetic */ int f;
    public final /* synthetic */ AbstractMapBasedMultiset g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(AbstractMapBasedMultiset abstractMapBasedMultiset, int i2) {
        super(abstractMapBasedMultiset);
        this.f = i2;
        this.g = abstractMapBasedMultiset;
    }

    @Override // com.google.common.collect.w
    public final Object b(int i2) {
        int i3 = this.f;
        AbstractMapBasedMultiset abstractMapBasedMultiset = this.g;
        switch (i3) {
            case 0:
                ob7 ob7Var = abstractMapBasedMultiset.backingMap;
                xz8.m(i2, ob7Var.c);
                return ob7Var.a[i2];
            default:
                ob7 ob7Var2 = abstractMapBasedMultiset.backingMap;
                xz8.m(i2, ob7Var2.c);
                return new nb7(ob7Var2, i2);
        }
    }
}
