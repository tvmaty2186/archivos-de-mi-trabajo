package defpackage;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.b;
import com.explorestack.protobuf.h5;
import com.explorestack.protobuf.l5;
import com.explorestack.protobuf.n;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s69 {
    public static final Class a = GeneratedMessageV3.class;
    public static final h5 b = x(false);
    public static final h5 c = x(true);
    public static final ysa d = new ysa();

    public static void a(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        n.t(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            n.e((ByteString) list.get(i3));
        }
    }

    public static void b(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        c(list);
        n.t(i2);
    }

    public static int c(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vz4)) {
            int iE = 0;
            while (i2 < size) {
                iE = ij6.e(iE, (Integer) list.get(i2));
                i2++;
            }
            return iE;
        }
        vz4 vz4Var = (vz4) list;
        int iM = 0;
        while (i2 < size) {
            iM += n.m(vz4Var.getInt(i2));
            i2++;
        }
        return iM;
    }

    public static void d(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        n.h(i2);
    }

    public static int e(List list) {
        return list.size() * 4;
    }

    public static void f(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        n.i(i2);
    }

    public static int g(List list) {
        return list.size() * 8;
    }

    public static void h(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        i(list);
        n.t(i2);
    }

    public static int i(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vz4)) {
            int iE = 0;
            while (i2 < size) {
                iE = ij6.e(iE, (Integer) list.get(i2));
                i2++;
            }
            return iE;
        }
        vz4 vz4Var = (vz4) list;
        int iM = 0;
        while (i2 < size) {
            iM += n.m(vz4Var.getInt(i2));
            i2++;
        }
        return iM;
    }

    public static void j(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        k(list);
        list.size();
        n.t(i2);
    }

    public static int k(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof i06)) {
            int iX = 0;
            while (i2 < size) {
                iX += n.x(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iX;
        }
        i06 i06Var = (i06) list;
        int iX2 = 0;
        while (i2 < size) {
            iX2 += n.x(i06Var.getLong(i2));
            i2++;
        }
        return iX2;
    }

    public static void l(int i2, Object obj, n69 n69Var) {
        n.t(i2);
        n.v(((b) ((MessageLite) obj)).getSerializedSize(n69Var));
    }

    public static void m(int i2, List list, n69 n69Var) {
        int size = list.size();
        if (size == 0) {
            return;
        }
        n.t(i2);
        for (int i3 = 0; i3 < size; i3++) {
            n.v(((b) ((MessageLite) list.get(i3))).getSerializedSize(n69Var));
        }
    }

    public static void n(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        o(list);
        n.t(i2);
    }

    public static int o(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vz4)) {
            int iV = 0;
            while (i2 < size) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iV += n.v((iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return iV;
        }
        vz4 vz4Var = (vz4) list;
        int iV2 = 0;
        while (i2 < size) {
            int i3 = vz4Var.getInt(i2);
            iV2 += n.v((i3 >> 31) ^ (i3 << 1));
            i2++;
        }
        return iV2;
    }

    public static void p(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        q(list);
        n.t(i2);
    }

    public static int q(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof i06)) {
            int iX = 0;
            while (i2 < size) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iX += n.x((jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return iX;
        }
        i06 i06Var = (i06) list;
        int iX2 = 0;
        while (i2 < size) {
            long j = i06Var.getLong(i2);
            iX2 += n.x((j >> 63) ^ (j << 1));
            i2++;
        }
        return iX2;
    }

    public static void r(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return;
        }
        n.t(i2);
        int i3 = 0;
        if (!(list instanceof iq5)) {
            while (i3 < size) {
                Object obj = list.get(i3);
                if (obj instanceof ByteString) {
                    n.v(((ByteString) obj).size());
                } else {
                    n.s((String) obj);
                }
                i3++;
            }
            return;
        }
        iq5 iq5Var = (iq5) list;
        while (i3 < size) {
            Object raw = iq5Var.getRaw(i3);
            if (raw instanceof ByteString) {
                n.v(((ByteString) raw).size());
            } else {
                n.s((String) raw);
            }
            i3++;
        }
    }

    public static void s(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        t(list);
        n.t(i2);
    }

    public static int t(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vz4)) {
            int iV = 0;
            while (i2 < size) {
                iV += n.v(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iV;
        }
        vz4 vz4Var = (vz4) list;
        int iV2 = 0;
        while (i2 < size) {
            iV2 += n.v(vz4Var.getInt(i2));
            i2++;
        }
        return iV2;
    }

    public static void u(int i2, List list) {
        if (list.size() == 0) {
            return;
        }
        v(list);
        n.t(i2);
    }

    public static int v(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof i06)) {
            int iX = 0;
            while (i2 < size) {
                iX += n.x(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iX;
        }
        i06 i06Var = (i06) list;
        int iX2 = 0;
        while (i2 < size) {
            iX2 += n.x(i06Var.getLong(i2));
            i2++;
        }
        return iX2;
    }

    public static Object w(int i2, List list, y35 y35Var, Object obj, h5 h5Var) {
        if (y35Var == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!y35Var.isInRange(iIntValue)) {
                    obj = y(i2, iIntValue, obj, h5Var);
                    it.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) list.get(i4);
            int iIntValue2 = num.intValue();
            if (y35Var.isInRange(iIntValue2)) {
                if (i4 != i3) {
                    list.set(i3, num);
                }
                i3++;
            } else {
                obj = y(i2, iIntValue2, obj, h5Var);
            }
        }
        if (i3 != size) {
            list.subList(i3, size).clear();
        }
        return obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static h5 x(boolean z) {
        if (zsa.class != 0) {
            try {
                return (h5) zsa.class.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static Object y(int i2, int i3, Object obj, h5 h5Var) {
        if (obj == null) {
            ((ysa) h5Var).getClass();
            obj = l5.a();
        }
        ((ysa) h5Var).getClass();
        ((l5) obj).b(i2 << 3, Long.valueOf(i3));
        return obj;
    }
}
