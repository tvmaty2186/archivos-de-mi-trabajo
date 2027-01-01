package defpackage;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.c2;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class sma {
    public static final pma a = new pma(0);
    public static final pma b = new pma(1);

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(Object obj, HashMap map) {
        Integer num = (Integer) map.get(obj);
        if (num != null) {
            return num.intValue();
        }
        boolean zIsInterface = d(obj).isInterface();
        Iterator it = c(obj).iterator();
        int iMax = zIsInterface;
        while (it.hasNext()) {
            iMax = Math.max(iMax, a(it.next(), map));
        }
        Object objE = e(obj);
        int iMax2 = iMax;
        if (objE != null) {
            iMax2 = Math.max(iMax, a(objE, map));
        }
        int i2 = iMax2 + 1;
        map.put(obj, Integer.valueOf(i2));
        return i2;
    }

    public ImmutableList b(ImmutableCollection immutableCollection) {
        HashMap map = new HashMap();
        Iterator<E> it = immutableCollection.iterator();
        while (it.hasNext()) {
            a(it.next(), map);
        }
        return new rma(c2.natural().reverse(), map).immutableSortedCopy(map.keySet());
    }

    public abstract Iterable c(Object obj);

    public abstract Class d(Object obj);

    public abstract Object e(Object obj);
}
