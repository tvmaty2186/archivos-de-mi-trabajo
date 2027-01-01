package com.google.common.collect;

import defpackage.r76;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m2 extends r76 {
    public final /* synthetic */ StandardTable d;

    public m2(StandardTable standardTable) {
        this.d = standardTable;
    }

    @Override // defpackage.r76
    public final Set a() {
        return new k2(this);
    }

    @Override // defpackage.r76
    public final Collection c() {
        return new i2(this, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.d.containsColumn(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        StandardTable standardTable = this.d;
        if (!standardTable.containsColumn(obj)) {
            return null;
        }
        Objects.requireNonNull(obj);
        return standardTable.column(obj);
    }

    @Override // defpackage.r76, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return this.d.columnKeySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        StandardTable standardTable = this.d;
        if (standardTable.containsColumn(obj)) {
            return StandardTable.access$1000(standardTable, obj);
        }
        return null;
    }
}
