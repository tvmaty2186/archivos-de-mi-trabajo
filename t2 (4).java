package com.google.common.collect;

import defpackage.bh5;
import defpackage.dh5;
import defpackage.te6;
import defpackage.tv;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t2 extends defpackage.f2 {
    public final NavigableMap a;
    public final u2 b;
    public final Range c;

    public t2(NavigableMap navigableMap, Range range) {
        this.a = navigableMap;
        this.b = new u2(navigableMap);
        this.c = range;
    }

    @Override // defpackage.n76
    public final Iterator a() {
        Collection collectionValues;
        Cut cutBelowAll;
        Range range = this.c;
        boolean zHasLowerBound = range.hasLowerBound();
        u2 u2Var = this.b;
        if (zHasLowerBound) {
            collectionValues = u2Var.tailMap((Cut) range.lowerEndpoint(), range.lowerBoundType() == BoundType.CLOSED).values();
        } else {
            collectionValues = u2Var.values();
        }
        dh5 dh5VarU0 = te6.u0(collectionValues.iterator());
        if (range.contains(Cut.belowAll()) && (!dh5VarU0.hasNext() || ((Range) dh5VarU0.a()).lowerBound != Cut.belowAll())) {
            cutBelowAll = Cut.belowAll();
        } else {
            if (!dh5VarU0.hasNext()) {
                return bh5.d;
            }
            cutBelowAll = ((Range) dh5VarU0.next()).upperBound;
        }
        return new s2(this, cutBelowAll, dh5VarU0, 0);
    }

    @Override // defpackage.f2
    public final Iterator b() {
        Object obj;
        Range range = this.c;
        dh5 dh5VarU0 = te6.u0(this.b.headMap(range.hasUpperBound() ? (Cut) range.upperEndpoint() : Cut.aboveAll(), range.hasUpperBound() && range.upperBoundType() == BoundType.CLOSED).descendingMap().values().iterator());
        boolean zHasNext = dh5VarU0.hasNext();
        NavigableMap navigableMap = this.a;
        if (zHasNext) {
            obj = ((Range) dh5VarU0.a()).upperBound == Cut.aboveAll() ? ((Range) dh5VarU0.next()).lowerBound : (Cut) navigableMap.higherKey(((Range) dh5VarU0.a()).upperBound);
        } else {
            if (!range.contains(Cut.belowAll()) || navigableMap.containsKey(Cut.belowAll())) {
                return bh5.d;
            }
            obj = (Cut) navigableMap.higherKey(Cut.belowAll());
        }
        return new s2(this, (Cut) tv.n(obj, Cut.aboveAll()), dh5VarU0, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Range get(Object obj) {
        if (!(obj instanceof Cut)) {
            return null;
        }
        try {
            Cut cut = (Cut) obj;
            Map.Entry entryFirstEntry = d(Range.downTo(cut, BoundType.forBoolean(true))).firstEntry();
            if (entryFirstEntry == null || !((Cut) entryFirstEntry.getKey()).equals(cut)) {
                return null;
            }
            return (Range) entryFirstEntry.getValue();
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return c2.natural();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public final NavigableMap d(Range range) {
        Range range2 = this.c;
        if (!range2.isConnected(range)) {
            return ImmutableSortedMap.of();
        }
        return new t2(this.a, range.intersection(range2));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z) {
        return d(Range.upTo((Cut) obj, BoundType.forBoolean(z)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return te6.G0(a());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return d(Range.range((Cut) obj, BoundType.forBoolean(z), (Cut) obj2, BoundType.forBoolean(z2)));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z) {
        return d(Range.downTo((Cut) obj, BoundType.forBoolean(z)));
    }
}
