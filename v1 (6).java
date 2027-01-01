package com.google.common.collect;

import defpackage.m66;
import defpackage.v66;
import defpackage.w66;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class v1 extends m66 implements v66 {
    public volatile w66 b;

    public v1(ReferenceQueue referenceQueue, Object obj, int i2) {
        super(referenceQueue, obj, i2);
        this.b = MapMakerInternalMap.unsetWeakValueReference();
    }

    @Override // defpackage.v66
    public final w66 a() {
        return this.b;
    }

    @Override // defpackage.o66
    public final Object getValue() {
        return this.b.get();
    }
}
