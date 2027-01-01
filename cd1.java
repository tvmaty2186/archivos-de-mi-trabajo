package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class cd1 extends a {
    public static ArrayList e(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new cy(objArr, true));
    }

    public static int f(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        arrayList.getClass();
        int size2 = arrayList.size();
        int i2 = 0;
        if (size < 0) {
            zg0.p(ij6.j(0, size, "fromIndex (", ") is greater than toIndex (", ")."));
            return 0;
        }
        if (size > size2) {
            l2c.i(ij6.j(size, size2, "toIndex (", ") is greater than size (", ")."));
            return 0;
        }
        int i3 = size - 1;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            int iB = ti1.b((Comparable) arrayList.get(i4), comparable);
            if (iB < 0) {
                i2 = i4 + 1;
            } else {
                if (iB <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static IntRange g(Collection collection) {
        collection.getClass();
        return new IntRange(0, collection.size() - 1, 1);
    }

    public static int h(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static List i(Object... objArr) {
        if (objArr.length <= 0) {
            return EmptyList.INSTANCE;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static List j(Object obj) {
        return obj != null ? a.b(obj) : EmptyList.INSTANCE;
    }

    public static ArrayList k(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new cy(objArr, true));
    }

    public static final List l(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : a.b(list.get(0));
        }
        return EmptyList.INSTANCE;
    }

    public static void m() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void n() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
