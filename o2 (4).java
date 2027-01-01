package com.google.common.collect;

import defpackage.r76;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class o2 extends r76 {
    public final /* synthetic */ StandardTable d;

    public o2(StandardTable standardTable) {
        this.d = standardTable;
    }

    @Override // defpackage.r76
    public final Set a() {
        return new k2(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.d.containsRow(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        StandardTable standardTable = this.d;
        if (!standardTable.containsRow(obj)) {
            return null;
        }
        Objects.requireNonNull(obj);
        return standardTable.row(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        return (Map) this.d.backingMap.remove(obj);
    }
}
