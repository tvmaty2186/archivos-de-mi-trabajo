package com.explorestack.protobuf;

import defpackage.al3;
import defpackage.kd4;
import defpackage.m53;
import defpackage.my5;
import defpackage.oy;
import defpackage.sn9;
import defpackage.u35;
import defpackage.up5;
import defpackage.vp5;
import defpackage.zg0;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class l2 {
    public static final l2 d;
    public final sn9 a;
    public boolean b;
    public boolean c;

    static {
        l2 l2Var = new l2(new sn9(0));
        l2Var.v();
        d = l2Var;
    }

    public l2() {
        this.a = new sn9(16);
    }

    public static void A(n nVar, WireFormat$FieldType wireFormat$FieldType, int i2, Object obj) {
        if (wireFormat$FieldType != WireFormat$FieldType.GROUP) {
            nVar.T(i2, wireFormat$FieldType.getWireType());
            B(nVar, wireFormat$FieldType, obj);
        } else {
            nVar.T(i2, 3);
            ((MessageLite) obj).writeTo(nVar);
            nVar.T(i2, 4);
        }
    }

    public static void B(n nVar, WireFormat$FieldType wireFormat$FieldType, Object obj) throws IOException {
        switch (al3.b[wireFormat$FieldType.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                nVar.getClass();
                nVar.J(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                nVar.getClass();
                nVar.H(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                nVar.X(((Long) obj).longValue());
                break;
            case 4:
                nVar.X(((Long) obj).longValue());
                break;
            case 5:
                nVar.M(((Integer) obj).intValue());
                break;
            case 6:
                nVar.J(((Long) obj).longValue());
                break;
            case 7:
                nVar.H(((Integer) obj).intValue());
                break;
            case 8:
                nVar.A(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                nVar.getClass();
                ((MessageLite) obj).writeTo(nVar);
                break;
            case 10:
                nVar.O((MessageLite) obj);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    nVar.S((String) obj);
                } else {
                    nVar.E((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    byte[] bArr = (byte[]) obj;
                    nVar.getClass();
                    nVar.C(bArr.length, bArr);
                } else {
                    nVar.E((ByteString) obj);
                }
                break;
            case 13:
                nVar.V(((Integer) obj).intValue());
                break;
            case 14:
                nVar.H(((Integer) obj).intValue());
                break;
            case 15:
                nVar.J(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                Logger logger = n.a;
                nVar.V((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                Logger logger2 = n.a;
                nVar.X((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                if (!(obj instanceof u35)) {
                    nVar.M(((Integer) obj).intValue());
                } else {
                    nVar.M(((u35) obj).getNumber());
                }
                break;
        }
    }

    public static void C(k2 k2Var, Object obj, n nVar) throws IOException {
        WireFormat$FieldType liteType = k2Var.getLiteType();
        int number = k2Var.getNumber();
        if (!k2Var.isRepeated()) {
            A(nVar, liteType, number, obj);
            return;
        }
        List list = (List) obj;
        if (!k2Var.isPacked()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                A(nVar, liteType, number, it.next());
            }
            return;
        }
        nVar.T(number, 2);
        Iterator it2 = list.iterator();
        int iH = 0;
        while (it2.hasNext()) {
            iH += h(liteType, it2.next());
        }
        nVar.V(iH);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            B(nVar, liteType, it3.next());
        }
    }

    public static void D(Map.Entry entry, n nVar) throws IOException {
        k2 k2Var = (k2) entry.getKey();
        if (k2Var.getLiteJavaType() != WireFormat$JavaType.MESSAGE || k2Var.isRepeated() || k2Var.isPacked()) {
            C(k2Var, entry.getValue(), nVar);
        } else {
            nVar.P(((k2) entry.getKey()).getNumber(), (MessageLite) entry.getValue());
        }
    }

    public static sn9 d(sn9 sn9Var, boolean z) {
        sn9 sn9Var2 = new sn9(16);
        for (int i2 = 0; i2 < sn9Var.b.size(); i2++) {
            e(sn9Var2, sn9Var.c(i2), z);
        }
        Iterator it = sn9Var.d().iterator();
        while (it.hasNext()) {
            e(sn9Var2, (Map.Entry) it.next(), z);
        }
        return sn9Var2;
    }

    public static void e(sn9 sn9Var, Map.Entry entry, boolean z) {
        k2 k2Var = (k2) entry.getKey();
        Object value = entry.getValue();
        if (z && (value instanceof List)) {
            sn9Var.put(k2Var, new ArrayList((List) value));
        } else {
            sn9Var.put(k2Var, value);
        }
    }

    public static Object f(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static int g(WireFormat$FieldType wireFormat$FieldType, int i2, Object obj) {
        int iT = n.t(i2);
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            iT *= 2;
        }
        return h(wireFormat$FieldType, obj) + iT;
    }

    public static int h(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        int size;
        int iV;
        switch (al3.b[wireFormat$FieldType.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                Logger logger = n.a;
                return 8;
            case 2:
                ((Float) obj).getClass();
                Logger logger2 = n.a;
                return 4;
            case 3:
                return n.x(((Long) obj).longValue());
            case 4:
                return n.x(((Long) obj).longValue());
            case 5:
                return n.m(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                Logger logger3 = n.a;
                return 8;
            case 7:
                ((Integer) obj).getClass();
                Logger logger4 = n.a;
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                Logger logger5 = n.a;
                return 1;
            case 9:
                Logger logger6 = n.a;
                return ((MessageLite) obj).getSerializedSize();
            case 10:
                return n.p((MessageLite) obj);
            case 11:
                if (!(obj instanceof ByteString)) {
                    return n.s((String) obj);
                }
                Logger logger7 = n.a;
                size = ((ByteString) obj).size();
                iV = n.v(size);
                break;
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    Logger logger8 = n.a;
                    size = ((byte[]) obj).length;
                    iV = n.v(size);
                } else {
                    Logger logger9 = n.a;
                    size = ((ByteString) obj).size();
                    iV = n.v(size);
                }
                break;
            case 13:
                return n.v(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger10 = n.a;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger11 = n.a;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return n.v((iIntValue >> 31) ^ (iIntValue << 1));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return n.x((jLongValue >> 63) ^ (jLongValue << 1));
            case 18:
                return obj instanceof u35 ? n.m(((u35) obj).getNumber()) : n.m(((Integer) obj).intValue());
            default:
                my5.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return iV + size;
    }

    public static int i(k2 k2Var, Object obj) {
        WireFormat$FieldType liteType = k2Var.getLiteType();
        int number = k2Var.getNumber();
        if (!k2Var.isRepeated()) {
            return g(liteType, number, obj);
        }
        int iG = 0;
        if (!k2Var.isPacked()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iG += g(liteType, number, it.next());
            }
            return iG;
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iG += h(liteType, it2.next());
        }
        return n.v(iG) + n.t(number) + iG;
    }

    public static int m(Map.Entry entry) {
        k2 k2Var = (k2) entry.getKey();
        Object value = entry.getValue();
        if (k2Var.getLiteJavaType() != WireFormat$JavaType.MESSAGE || k2Var.isRepeated() || k2Var.isPacked()) {
            return i(k2Var, value);
        }
        int number = ((k2) entry.getKey()).getNumber();
        return n.o(3, (MessageLite) value) + n.u(2, number) + (n.t(1) * 2);
    }

    public static boolean s(Map.Entry entry) {
        k2 k2Var = (k2) entry.getKey();
        if (k2Var.getLiteJavaType() == WireFormat$JavaType.MESSAGE) {
            if (k2Var.isRepeated()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((MessageLite) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof MessageLite)) {
                    if (value instanceof vp5) {
                        return true;
                    }
                    zg0.p("Wrong object type used with protocol message reflection.");
                    return false;
                }
                if (!((MessageLite) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean t(WireFormat$FieldType wireFormat$FieldType, Object obj) {
        Charset charset = w3.a;
        obj.getClass();
        switch (al3.a[wireFormat$FieldType.getJavaType().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof ByteString) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof u35);
            case 9:
                return (obj instanceof MessageLite) || (obj instanceof vp5);
            default:
                return false;
        }
    }

    public static void z(k2 k2Var, Object obj) {
        if (t(k2Var.getLiteType(), obj)) {
            return;
        }
        m53.j("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(k2Var.getNumber()), k2Var.getLiteType().getJavaType(), obj.getClass().getName()});
    }

    public final void a(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        List arrayList;
        if (!fieldDescriptor.isRepeated()) {
            zg0.p("addRepeatedField() can only be called on repeated fields.");
            return;
        }
        z(fieldDescriptor, obj);
        Object objK = k(fieldDescriptor);
        if (objK == null) {
            arrayList = new ArrayList();
            this.a.put(fieldDescriptor, arrayList);
        } else {
            arrayList = (List) objK;
        }
        arrayList.add(obj);
    }

    public final void b(Descriptors.FieldDescriptor fieldDescriptor) {
        sn9 sn9Var = this.a;
        sn9Var.remove(fieldDescriptor);
        if (sn9Var.isEmpty()) {
            this.c = false;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final l2 clone() {
        sn9 sn9Var;
        l2 l2Var = new l2();
        int i2 = 0;
        while (true) {
            sn9Var = this.a;
            if (i2 >= sn9Var.b.size()) {
                break;
            }
            Map.Entry entryC = sn9Var.c(i2);
            l2Var.y((k2) entryC.getKey(), entryC.getValue());
            i2++;
        }
        for (Map.Entry entry : sn9Var.d()) {
            l2Var.y((k2) entry.getKey(), entry.getValue());
        }
        l2Var.c = this.c;
        return l2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l2) {
            return this.a.equals(((l2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final Map j() {
        boolean z = this.c;
        sn9 sn9Var = this.a;
        if (!z) {
            return sn9Var.d ? sn9Var : Collections.unmodifiableMap(sn9Var);
        }
        sn9 sn9VarD = d(sn9Var, false);
        if (sn9Var.d) {
            sn9VarD.f();
        }
        return sn9VarD;
    }

    public final Object k(k2 k2Var) {
        Object obj = this.a.get(k2Var);
        return obj instanceof vp5 ? ((vp5) obj).a() : obj;
    }

    public final int l() {
        sn9 sn9Var;
        int i2 = 0;
        int iM = 0;
        while (true) {
            sn9Var = this.a;
            if (i2 >= sn9Var.b.size()) {
                break;
            }
            iM += m(sn9Var.c(i2));
            i2++;
        }
        Iterator it = sn9Var.d().iterator();
        while (it.hasNext()) {
            iM += m((Map.Entry) it.next());
        }
        return iM;
    }

    public final Object n(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        if (!fieldDescriptor.isRepeated()) {
            zg0.p("getRepeatedField() can only be called on repeated fields.");
            return null;
        }
        Object objK = k(fieldDescriptor);
        if (objK != null) {
            return ((List) objK).get(i2);
        }
        kd4.l();
        return null;
    }

    public final int o(Descriptors.FieldDescriptor fieldDescriptor) {
        if (!fieldDescriptor.isRepeated()) {
            zg0.p("getRepeatedField() can only be called on repeated fields.");
            return 0;
        }
        Object objK = k(fieldDescriptor);
        if (objK == null) {
            return 0;
        }
        return ((List) objK).size();
    }

    public final int p() {
        sn9 sn9Var;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sn9Var = this.a;
            if (i2 >= sn9Var.b.size()) {
                break;
            }
            Map.Entry entryC = sn9Var.c(i2);
            i3 += i((k2) entryC.getKey(), entryC.getValue());
            i2++;
        }
        for (Map.Entry entry : sn9Var.d()) {
            i3 += i((k2) entry.getKey(), entry.getValue());
        }
        return i3;
    }

    public final boolean q(Descriptors.FieldDescriptor fieldDescriptor) {
        if (!fieldDescriptor.isRepeated()) {
            return this.a.get(fieldDescriptor) != null;
        }
        zg0.p("hasField() can only be called on non-repeated fields.");
        return false;
    }

    public final boolean r() {
        int i2 = 0;
        while (true) {
            sn9 sn9Var = this.a;
            if (i2 >= sn9Var.b.size()) {
                Iterator it = sn9Var.d().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        return true;
                    }
                    if (!s((Map.Entry) it.next())) {
                        return false;
                    }
                }
            } else {
                if (!s(sn9Var.c(i2))) {
                    return false;
                }
                i2++;
            }
        }
    }

    public final Iterator u() {
        boolean z = this.c;
        sn9 sn9Var = this.a;
        if (!z) {
            return ((oy) sn9Var.entrySet()).iterator();
        }
        Iterator it = ((oy) sn9Var.entrySet()).iterator();
        up5 up5Var = new up5(1);
        up5Var.b = it;
        return up5Var;
    }

    public final void v() {
        if (this.b) {
            return;
        }
        this.a.f();
        this.b = true;
    }

    public final void w(l2 l2Var) {
        sn9 sn9Var;
        int i2 = 0;
        while (true) {
            int size = l2Var.a.b.size();
            sn9Var = l2Var.a;
            if (i2 >= size) {
                break;
            }
            x(sn9Var.c(i2));
            i2++;
        }
        Iterator it = sn9Var.d().iterator();
        while (it.hasNext()) {
            x((Map.Entry) it.next());
        }
    }

    public final void x(Map.Entry entry) {
        k2 k2Var = (k2) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof vp5) {
            value = ((vp5) value).a();
        }
        boolean zIsRepeated = k2Var.isRepeated();
        sn9 sn9Var = this.a;
        if (zIsRepeated) {
            Object objK = k(k2Var);
            if (objK == null) {
                objK = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objK).add(f(it.next()));
            }
            sn9Var.put(k2Var, objK);
            return;
        }
        if (k2Var.getLiteJavaType() != WireFormat$JavaType.MESSAGE) {
            sn9Var.put(k2Var, f(value));
            return;
        }
        Object objK2 = k(k2Var);
        if (objK2 == null) {
            sn9Var.put(k2Var, f(value));
        } else {
            sn9Var.put(k2Var, k2Var.internalMergeFrom(((MessageLite) objK2).toBuilder(), (MessageLite) value).build());
        }
    }

    public final void y(k2 k2Var, Object obj) {
        if (!k2Var.isRepeated()) {
            z(k2Var, obj);
        } else {
            if (!(obj instanceof List)) {
                zg0.p("Wrong object type used with protocol message reflection.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                z(k2Var, obj2);
            }
            obj = arrayList;
        }
        this.a.put(k2Var, obj);
    }

    public l2(sn9 sn9Var) {
        this.a = sn9Var;
        v();
    }
}
