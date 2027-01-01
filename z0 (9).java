package com.google.common.collect;

import defpackage.l55;
import defpackage.o6a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 {
    public final ArrayList a = new ArrayList();

    public final ImmutableTable a() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? RegularImmutableTable.forCells(arrayList, null, null) : new SingletonImmutableTable((o6a) l55.G(arrayList));
        }
        return ImmutableTable.of();
    }
}
