package androidx.datastore.preferences.protobuf;

import defpackage.aa4;
import defpackage.cp;
import defpackage.eq0;
import defpackage.g45;
import defpackage.gj6;
import defpackage.ib8;
import defpackage.j06;
import defpackage.jq5;
import defpackage.mq3;
import defpackage.p69;
import defpackage.wz4;
import defpackage.xx2;
import defpackage.z35;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static final Class a;
    public static final w b;
    public static final y c;

    static {
        Class<?> cls;
        Class<?> cls2;
        ib8 ib8Var = ib8.c;
        w wVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            ib8 ib8Var2 = ib8.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                wVar = (w) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = wVar;
        c = new y();
    }

    public static void A(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof wz4;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    int iIntValue = ((Integer) list.get(i3)).intValue();
                    lVar.A(i2, (iIntValue >> 31) ^ (iIntValue << 1));
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int iD = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iD += l.d(((Integer) list.get(i4)).intValue());
            }
            lVar.B(iD);
            while (i3 < list.size()) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                lVar.B((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                i3++;
            }
            return;
        }
        wz4 wz4Var = (wz4) list;
        if (!z) {
            while (i3 < wz4Var.size()) {
                int i5 = wz4Var.getInt(i3);
                lVar.A(i2, (i5 >> 31) ^ (i5 << 1));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int iD2 = 0;
        for (int i6 = 0; i6 < wz4Var.size(); i6++) {
            iD2 += l.d(wz4Var.getInt(i6));
        }
        lVar.B(iD2);
        while (i3 < wz4Var.size()) {
            int i7 = wz4Var.getInt(i3);
            lVar.B((i7 >> 31) ^ (i7 << 1));
            i3++;
        }
    }

    public static void B(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof j06;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    long jLongValue = ((Long) list.get(i3)).longValue();
                    lVar.C(i2, (jLongValue >> 63) ^ (jLongValue << 1));
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int iE = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iE += l.e(((Long) list.get(i4)).longValue());
            }
            lVar.B(iE);
            while (i3 < list.size()) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                lVar.D((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                i3++;
            }
            return;
        }
        j06 j06Var = (j06) list;
        if (!z) {
            while (i3 < j06Var.size()) {
                long j = j06Var.getLong(i3);
                lVar.C(i2, (j >> 63) ^ (j << 1));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int iE2 = 0;
        for (int i5 = 0; i5 < j06Var.size(); i5++) {
            iE2 += l.e(j06Var.getLong(i5));
        }
        lVar.B(iE2);
        while (i3 < j06Var.size()) {
            long j2 = j06Var.getLong(i3);
            lVar.D((j2 >> 63) ^ (j2 << 1));
            i3++;
        }
    }

    public static void C(int i2, List list, aa4 aa4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!(list instanceof jq5)) {
            while (i3 < list.size()) {
                lVar.x(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        jq5 jq5Var = (jq5) list;
        while (i3 < list.size()) {
            Object objK = jq5Var.k();
            if (objK instanceof String) {
                lVar.x(i2, (String) objK);
            } else {
                lVar.n(i2, (ByteString) objK);
            }
            i3++;
        }
    }

    public static void D(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof wz4;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.A(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int iH = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iH += l.h(((Integer) list.get(i4)).intValue());
            }
            lVar.B(iH);
            while (i3 < list.size()) {
                lVar.B(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        wz4 wz4Var = (wz4) list;
        if (!z) {
            while (i3 < wz4Var.size()) {
                lVar.A(i2, wz4Var.getInt(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int iH2 = 0;
        for (int i5 = 0; i5 < wz4Var.size(); i5++) {
            iH2 += l.h(wz4Var.getInt(i5));
        }
        lVar.B(iH2);
        while (i3 < wz4Var.size()) {
            lVar.B(wz4Var.getInt(i3));
            i3++;
        }
    }

    public static void E(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof j06;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.C(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += l.i(((Long) list.get(i5)).longValue());
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.D(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        j06 j06Var = (j06) list;
        if (!z) {
            while (i3 < j06Var.size()) {
                lVar.C(i2, j06Var.getLong(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < j06Var.size(); i7++) {
            i6 += l.i(j06Var.getLong(i7));
        }
        lVar.B(i6);
        while (i3 < j06Var.size()) {
            lVar.D(j06Var.getLong(i3));
            i3++;
        }
    }

    public static int a(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wz4)) {
            int i3 = 0;
            while (i2 < size) {
                i3 += l.i(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return i3;
        }
        wz4 wz4Var = (wz4) list;
        int i4 = 0;
        while (i2 < size) {
            i4 += l.i(wz4Var.getInt(i2));
            i2++;
        }
        return i4;
    }

    public static int b(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l.g(i2) + 4) * size;
    }

    public static int c(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (l.g(i2) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wz4)) {
            int i3 = 0;
            while (i2 < size) {
                i3 += l.i(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return i3;
        }
        wz4 wz4Var = (wz4) list;
        int i4 = 0;
        while (i2 < size) {
            i4 += l.i(wz4Var.getInt(i2));
            i2++;
        }
        return i4;
    }

    public static int e(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j06)) {
            int i3 = 0;
            while (i2 < size) {
                i3 += l.i(((Long) list.get(i2)).longValue());
                i2++;
            }
            return i3;
        }
        j06 j06Var = (j06) list;
        int i4 = 0;
        while (i2 < size) {
            i4 += l.i(j06Var.getLong(i2));
            i2++;
        }
        return i4;
    }

    public static int f(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wz4)) {
            int iD = 0;
            while (i2 < size) {
                iD += l.d(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iD;
        }
        wz4 wz4Var = (wz4) list;
        int iD2 = 0;
        while (i2 < size) {
            iD2 += l.d(wz4Var.getInt(i2));
            i2++;
        }
        return iD2;
    }

    public static int g(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j06)) {
            int iE = 0;
            while (i2 < size) {
                iE += l.e(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iE;
        }
        j06 j06Var = (j06) list;
        int iE2 = 0;
        while (i2 < size) {
            iE2 += l.e(j06Var.getLong(i2));
            i2++;
        }
        return iE2;
    }

    public static int h(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof wz4)) {
            int iH = 0;
            while (i2 < size) {
                iH += l.h(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iH;
        }
        wz4 wz4Var = (wz4) list;
        int iH2 = 0;
        while (i2 < size) {
            iH2 += l.h(wz4Var.getInt(i2));
            i2++;
        }
        return iH2;
    }

    public static int i(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof j06)) {
            int i3 = 0;
            while (i2 < size) {
                i3 += l.i(((Long) list.get(i2)).longValue());
                i2++;
            }
            return i3;
        }
        j06 j06Var = (j06) list;
        int i4 = 0;
        while (i2 < size) {
            i4 += l.i(j06Var.getLong(i2));
            i2++;
        }
        return i4;
    }

    public static Object j(Object obj, int i2, g45 g45Var, z35 z35Var, Object obj2, w wVar) {
        if (z35Var == null) {
            return obj2;
        }
        if (g45Var == null) {
            Iterator it = g45Var.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!z35Var.isInRange(iIntValue)) {
                    obj2 = m(obj, i2, iIntValue, obj2, wVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = g45Var.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) g45Var.get(i4);
            int iIntValue2 = num.intValue();
            if (z35Var.isInRange(iIntValue2)) {
                if (i4 != i3) {
                    g45Var.set(i3, num);
                }
                i3++;
            } else {
                obj2 = m(obj, i2, iIntValue2, obj2, wVar);
            }
        }
        if (i3 != size) {
            g45Var.subList(i3, size).clear();
        }
        return obj2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void k(w wVar, Object obj, Object obj2) {
        ((y) wVar).getClass();
        n nVar = (n) obj;
        x xVar = nVar.unknownFields;
        x xVar2 = ((n) obj2).unknownFields;
        x xVar3 = x.f;
        if (!xVar3.equals(xVar2)) {
            if (xVar3.equals(xVar)) {
                int i2 = xVar.a + xVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(xVar.b, i2);
                System.arraycopy(xVar2.b, 0, iArrCopyOf, xVar.a, xVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(xVar.c, i2);
                System.arraycopy(xVar2.c, 0, objArrCopyOf, xVar.a, xVar2.a);
                xVar = new x(i2, iArrCopyOf, objArrCopyOf, true);
            } else {
                xVar.getClass();
                if (!xVar2.equals(xVar3)) {
                    if (!xVar.e) {
                        cp.g();
                        return;
                    }
                    int i3 = xVar.a + xVar2.a;
                    xVar.a(i3);
                    System.arraycopy(xVar2.b, 0, xVar.b, xVar.a, xVar2.a);
                    System.arraycopy(xVar2.c, 0, xVar.c, xVar.a, xVar2.a);
                    xVar.a = i3;
                }
            }
        }
        nVar.unknownFields = xVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object m(Object obj, int i2, int i3, Object obj2, w wVar) {
        if (obj2 == null) {
            obj2 = wVar.a(obj);
        }
        ((y) wVar).getClass();
        ((x) obj2).d(i2 << 3, Long.valueOf(i3));
        return obj2;
    }

    public static void n(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof eq0;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.l(i2, ((Boolean) list.get(i3)).booleanValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Boolean) list.get(i5)).getClass();
                Logger logger = l.b;
                i4++;
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.k(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : (byte) 0);
                i3++;
            }
            return;
        }
        eq0 eq0Var = (eq0) list;
        if (!z) {
            while (i3 < eq0Var.size()) {
                lVar.l(i2, eq0Var.getBoolean(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < eq0Var.size(); i7++) {
            eq0Var.getBoolean(i7);
            Logger logger2 = l.b;
            i6++;
        }
        lVar.B(i6);
        while (i3 < eq0Var.size()) {
            lVar.k(eq0Var.getBoolean(i3) ? (byte) 1 : (byte) 0);
            i3++;
        }
    }

    public static void o(int i2, List list, aa4 aa4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aa4Var.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((l) aa4Var.b).n(i2, (ByteString) list.get(i3));
        }
    }

    public static void p(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof xx2;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    double dDoubleValue = ((Double) list.get(i3)).doubleValue();
                    lVar.getClass();
                    lVar.r(i2, Double.doubleToRawLongBits(dDoubleValue));
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Double) list.get(i5)).getClass();
                Logger logger = l.b;
                i4 += 8;
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.s(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
            return;
        }
        xx2 xx2Var = (xx2) list;
        if (!z) {
            while (i3 < xx2Var.size()) {
                double d = xx2Var.getDouble(i3);
                lVar.getClass();
                lVar.r(i2, Double.doubleToRawLongBits(d));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < xx2Var.size(); i7++) {
            xx2Var.getDouble(i7);
            Logger logger2 = l.b;
            i6 += 8;
        }
        lVar.B(i6);
        while (i3 < xx2Var.size()) {
            lVar.s(Double.doubleToRawLongBits(xx2Var.getDouble(i3)));
            i3++;
        }
    }

    public static void q(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof wz4;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.t(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += l.i(((Integer) list.get(i5)).intValue());
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.u(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        wz4 wz4Var = (wz4) list;
        if (!z) {
            while (i3 < wz4Var.size()) {
                lVar.t(i2, wz4Var.getInt(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < wz4Var.size(); i7++) {
            i6 += l.i(wz4Var.getInt(i7));
        }
        lVar.B(i6);
        while (i3 < wz4Var.size()) {
            lVar.u(wz4Var.getInt(i3));
            i3++;
        }
    }

    public static void r(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof wz4;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.p(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                Logger logger = l.b;
                i4 += 4;
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.q(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        wz4 wz4Var = (wz4) list;
        if (!z) {
            while (i3 < wz4Var.size()) {
                lVar.p(i2, wz4Var.getInt(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < wz4Var.size(); i7++) {
            wz4Var.getInt(i7);
            Logger logger2 = l.b;
            i6 += 4;
        }
        lVar.B(i6);
        while (i3 < wz4Var.size()) {
            lVar.q(wz4Var.getInt(i3));
            i3++;
        }
    }

    public static void s(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof j06;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.r(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                Logger logger = l.b;
                i4 += 8;
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.s(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        j06 j06Var = (j06) list;
        if (!z) {
            while (i3 < j06Var.size()) {
                lVar.r(i2, j06Var.getLong(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < j06Var.size(); i7++) {
            j06Var.getLong(i7);
            Logger logger2 = l.b;
            i6 += 8;
        }
        lVar.B(i6);
        while (i3 < j06Var.size()) {
            lVar.s(j06Var.getLong(i3));
            i3++;
        }
    }

    public static void t(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof mq3;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    float fFloatValue = ((Float) list.get(i3)).floatValue();
                    lVar.getClass();
                    lVar.p(i2, Float.floatToRawIntBits(fFloatValue));
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Float) list.get(i5)).getClass();
                Logger logger = l.b;
                i4 += 4;
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.q(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
            return;
        }
        mq3 mq3Var = (mq3) list;
        if (!z) {
            while (i3 < mq3Var.size()) {
                float f = mq3Var.getFloat(i3);
                lVar.getClass();
                lVar.p(i2, Float.floatToRawIntBits(f));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < mq3Var.size(); i7++) {
            mq3Var.getFloat(i7);
            Logger logger2 = l.b;
            i6 += 4;
        }
        lVar.B(i6);
        while (i3 < mq3Var.size()) {
            lVar.q(Float.floatToRawIntBits(mq3Var.getFloat(i3)));
            i3++;
        }
    }

    public static void u(int i2, List list, aa4 aa4Var, p69 p69Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aa4Var.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            aa4Var.s(i2, list.get(i3), p69Var);
        }
    }

    public static void v(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof wz4;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.t(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += l.i(((Integer) list.get(i5)).intValue());
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.u(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        wz4 wz4Var = (wz4) list;
        if (!z) {
            while (i3 < wz4Var.size()) {
                lVar.t(i2, wz4Var.getInt(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < wz4Var.size(); i7++) {
            i6 += l.i(wz4Var.getInt(i7));
        }
        lVar.B(i6);
        while (i3 < wz4Var.size()) {
            lVar.u(wz4Var.getInt(i3));
            i3++;
        }
    }

    public static void w(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof j06;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.C(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += l.i(((Long) list.get(i5)).longValue());
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.D(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        j06 j06Var = (j06) list;
        if (!z) {
            while (i3 < j06Var.size()) {
                lVar.C(i2, j06Var.getLong(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < j06Var.size(); i7++) {
            i6 += l.i(j06Var.getLong(i7));
        }
        lVar.B(i6);
        while (i3 < j06Var.size()) {
            lVar.D(j06Var.getLong(i3));
            i3++;
        }
    }

    public static void x(int i2, List list, aa4 aa4Var, p69 p69Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        aa4Var.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((l) aa4Var.b).v(i2, (gj6) list.get(i3), p69Var);
        }
    }

    public static void y(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof wz4;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.p(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                Logger logger = l.b;
                i4 += 4;
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.q(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        wz4 wz4Var = (wz4) list;
        if (!z) {
            while (i3 < wz4Var.size()) {
                lVar.p(i2, wz4Var.getInt(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < wz4Var.size(); i7++) {
            wz4Var.getInt(i7);
            Logger logger2 = l.b;
            i6 += 4;
        }
        lVar.B(i6);
        while (i3 < wz4Var.size()) {
            lVar.q(wz4Var.getInt(i3));
            i3++;
        }
    }

    public static void z(int i2, List list, aa4 aa4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z2 = list instanceof j06;
        l lVar = (l) aa4Var.b;
        int i3 = 0;
        if (!z2) {
            if (!z) {
                while (i3 < list.size()) {
                    lVar.r(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            lVar.z(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                Logger logger = l.b;
                i4 += 8;
            }
            lVar.B(i4);
            while (i3 < list.size()) {
                lVar.s(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        j06 j06Var = (j06) list;
        if (!z) {
            while (i3 < j06Var.size()) {
                lVar.r(i2, j06Var.getLong(i3));
                i3++;
            }
            return;
        }
        lVar.z(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < j06Var.size(); i7++) {
            j06Var.getLong(i7);
            Logger logger2 = l.b;
            i6 += 8;
        }
        lVar.B(i6);
        while (i3 < j06Var.size()) {
            lVar.s(j06Var.getLong(i3));
            i3++;
        }
    }
}
