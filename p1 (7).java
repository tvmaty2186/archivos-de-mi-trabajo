package com.google.common.collect;

import defpackage.l66;
import defpackage.v66;
import defpackage.w66;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class p1 extends l66 implements v66 {
    public volatile w66 c;

    public p1(Object obj, int i2) {
        super(obj, i2);
        this.c = MapMakerInternalMap.unsetWeakValueReference();
    }

    @Override // defpackage.v66
    public final w66 a() {
        return this.c;
    }

    @Override // defpackage.o66
    public final Object getValue() {
        return this.c.get();
    }
}
