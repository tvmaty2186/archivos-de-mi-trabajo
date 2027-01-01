package com.google.common.collect;

import defpackage.p76;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g2 extends o2 implements SortedMap {
    public final /* synthetic */ StandardRowSortedTable e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(StandardRowSortedTable standardRowSortedTable) {
        super(standardRowSortedTable);
        this.e = standardRowSortedTable;
    }

    @Override // defpackage.r76
    public final Set b() {
        return new p76(this);
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return StandardRowSortedTable.access$100(this.e).comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return StandardRowSortedTable.access$100(this.e).firstKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        obj.getClass();
        StandardRowSortedTable standardRowSortedTable = this.e;
        return new StandardRowSortedTable(StandardRowSortedTable.access$100(standardRowSortedTable).headMap(obj), standardRowSortedTable.factory).rowMap();
    }

    @Override // defpackage.r76, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return (SortedSet) super.keySet();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return StandardRowSortedTable.access$100(this.e).lastKey();
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        StandardRowSortedTable standardRowSortedTable = this.e;
        return new StandardRowSortedTable(StandardRowSortedTable.access$100(standardRowSortedTable).subMap(obj, obj2), standardRowSortedTable.factory).rowMap();
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        StandardRowSortedTable standardRowSortedTable = this.e;
        return new StandardRowSortedTable(StandardRowSortedTable.access$100(standardRowSortedTable).tailMap(obj), standardRowSortedTable.factory).rowMap();
    }
}
