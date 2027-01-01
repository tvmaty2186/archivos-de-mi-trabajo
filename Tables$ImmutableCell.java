package com.google.common.collect;

import defpackage.a7a;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class Tables$ImmutableCell<R, C, V> extends a7a implements Serializable {
    private static final long serialVersionUID = 0;
    private final C columnKey;
    private final R rowKey;
    private final V value;

    public Tables$ImmutableCell(R r, C c, V v) {
        this.rowKey = r;
        this.columnKey = c;
        this.value = v;
    }

    @Override // defpackage.o6a
    public C getColumnKey() {
        return this.columnKey;
    }

    @Override // defpackage.o6a
    public R getRowKey() {
        return this.rowKey;
    }

    @Override // defpackage.o6a
    public V getValue() {
        return this.value;
    }
}
