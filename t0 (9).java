package com.google.common.collect;

import defpackage.gha;
import defpackage.rv;
import defpackage.xz8;
import defpackage.yu4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 {
    public final ArrayList a = new ArrayList();

    public final ImmutableRangeMap a() {
        c2 c2VarOnKeys = Range.rangeLexOrdering().onKeys();
        ArrayList arrayList = this.a;
        Collections.sort(arrayList, c2VarOnKeys);
        int size = arrayList.size();
        rv.k(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        int size2 = arrayList.size();
        rv.k(size2, "initialCapacity");
        Object[] objArrCopyOf2 = new Object[size2];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < arrayList.size()) {
            Range range = (Range) ((Map.Entry) arrayList.get(i2)).getKey();
            if (i2 > 0) {
                Range range2 = (Range) ((Map.Entry) arrayList.get(i2 - 1)).getKey();
                if (range.isConnected(range2) && !range.intersection(range2).isEmpty()) {
                    gha.n("Overlapping ranges: range ", range2, " overlaps with entry ", range);
                    return null;
                }
            }
            range.getClass();
            int i5 = i3 + 1;
            int iC = yu4.c(objArrCopyOf.length, i5);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i3] = range;
            Object value = ((Map.Entry) arrayList.get(i2)).getValue();
            value.getClass();
            int i6 = i4 + 1;
            int iC2 = yu4.c(objArrCopyOf2.length, i6);
            if (iC2 > objArrCopyOf2.length) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iC2);
            }
            objArrCopyOf2[i4] = value;
            i2++;
            i4 = i6;
            i3 = i5;
        }
        return new ImmutableRangeMap(ImmutableList.asImmutableList(objArrCopyOf, i3), ImmutableList.asImmutableList(objArrCopyOf2, i4));
    }

    public final void b(Range range, Object obj) {
        range.getClass();
        obj.getClass();
        xz8.k(!range.isEmpty(), "Range must not be empty, but was %s", range);
        this.a.add(new ImmutableEntry(range, obj));
    }
}
