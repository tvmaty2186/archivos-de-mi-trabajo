package com.google.common.collect;

import defpackage.k2a;
import defpackage.rv;
import java.io.Serializable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class MultimapBuilder$LinkedHashSetSupplier<V> implements k2a, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder$LinkedHashSetSupplier(int i2) {
        rv.k(i2, "expectedValuesPerKey");
        this.expectedValuesPerKey = i2;
    }

    @Override // defpackage.k2a
    public Set<V> get() {
        return CompactLinkedHashSet.createWithExpectedSize(this.expectedValuesPerKey);
    }
}
