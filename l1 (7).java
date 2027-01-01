package com.google.common.collect;

import defpackage.o66;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l1 extends m1 {
    public final m1 c;

    public l1(Object obj, int i2, m1 m1Var) {
        super(obj, i2);
        this.c = m1Var;
    }

    @Override // defpackage.l66, defpackage.o66
    public final o66 b() {
        return this.c;
    }

    @Override // com.google.common.collect.m1, defpackage.o66
    public final Object getValue() {
        return MapMaker$Dummy.VALUE;
    }
}
