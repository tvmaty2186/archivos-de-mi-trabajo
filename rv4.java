package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableRangeSet;
import com.google.common.collect.Range;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rv4 {
    public final ArrayList a = new ArrayList();

    public final ImmutableRangeSet a() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        rv.k(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        Collections.sort(arrayList, Range.rangeLexOrdering());
        dh5 dh5VarU0 = te6.u0(arrayList.iterator());
        int i2 = 0;
        while (dh5VarU0.hasNext()) {
            Range rangeSpan = (Range) dh5VarU0.next();
            while (dh5VarU0.hasNext()) {
                Range range = (Range) dh5VarU0.a();
                if (!rangeSpan.isConnected(range)) {
                    break;
                }
                xz8.l(rangeSpan.intersection(range).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", rangeSpan, range);
                rangeSpan = rangeSpan.span((Range) dh5VarU0.next());
            }
            rangeSpan.getClass();
            int i3 = i2 + 1;
            int iC = yu4.c(objArrCopyOf.length, i3);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i2] = rangeSpan;
            i2 = i3;
        }
        ImmutableList immutableListAsImmutableList = ImmutableList.asImmutableList(objArrCopyOf, i2);
        if (immutableListAsImmutableList.isEmpty()) {
            return ImmutableRangeSet.of();
        }
        return (immutableListAsImmutableList.size() == 1 && ((Range) l55.G(immutableListAsImmutableList)).equals(Range.all())) ? ImmutableRangeSet.all() : new ImmutableRangeSet(immutableListAsImmutableList);
    }
}
