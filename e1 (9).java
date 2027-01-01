package com.google.common.collect;

import defpackage.zia;
import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends zia {
    public final /* synthetic */ int b;
    public final /* synthetic */ AbstractList c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e1(AbstractList abstractList, ListIterator listIterator, int i2) {
        super(listIterator);
        this.b = i2;
        this.c = abstractList;
    }

    @Override // defpackage.yia
    public final Object a(Object obj) {
        int i2 = this.b;
        AbstractList abstractList = this.c;
        switch (i2) {
            case 0:
                return ((Lists$TransformingRandomAccessList) abstractList).function.apply(obj);
            default:
                return ((Lists$TransformingSequentialList) abstractList).function.apply(obj);
        }
    }
}
