package com.google.common.collect;

import defpackage.o66;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r1 extends s1 {
    public final s1 b;

    public r1(ReferenceQueue referenceQueue, Object obj, int i2, s1 s1Var) {
        super(referenceQueue, obj, i2);
        this.b = s1Var;
    }

    @Override // defpackage.m66, defpackage.o66
    public final o66 b() {
        return this.b;
    }

    @Override // com.google.common.collect.s1, defpackage.o66
    public final Object getValue() {
        return MapMaker$Dummy.VALUE;
    }
}
