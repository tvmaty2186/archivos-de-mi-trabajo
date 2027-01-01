package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xg5 extends ft3 {
    public final /* synthetic */ Iterable b;
    public final /* synthetic */ int c;

    public xg5(Collection collection, int i2) {
        this.b = collection;
        this.c = i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterable iterable = this.b;
        boolean z = iterable instanceof List;
        int i2 = this.c;
        if (z) {
            List list = (List) iterable;
            return list.subList(Math.min(list.size(), i2), list.size()).iterator();
        }
        Iterator it = iterable.iterator();
        it.getClass();
        xz8.j(i2 >= 0, "numberToAdvance must be nonnegative");
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            it.next();
        }
        return new wg5(it);
    }
}
