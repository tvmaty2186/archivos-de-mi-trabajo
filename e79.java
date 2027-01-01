package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e79 extends ve {
    public long c;
    public long[] d;
    public long[] e;

    public static Serializable J(int i2, hl7 hl7Var) {
        if (i2 == 0) {
            return Double.valueOf(Double.longBitsToDouble(hl7Var.k()));
        }
        if (i2 == 1) {
            return Boolean.valueOf(hl7Var.q() == 1);
        }
        if (i2 == 2) {
            return L(hl7Var);
        }
        if (i2 != 3) {
            if (i2 == 8) {
                return K(hl7Var);
            }
            if (i2 != 10) {
                if (i2 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(hl7Var.k()));
                hl7Var.B(2);
                return date;
            }
            int iT = hl7Var.t();
            ArrayList arrayList = new ArrayList(iT);
            for (int i3 = 0; i3 < iT; i3++) {
                Serializable serializableJ = J(hl7Var.q(), hl7Var);
                if (serializableJ != null) {
                    arrayList.add(serializableJ);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strL = L(hl7Var);
            int iQ = hl7Var.q();
            if (iQ == 9) {
                return map;
            }
            Serializable serializableJ2 = J(iQ, hl7Var);
            if (serializableJ2 != null) {
                map.put(strL, serializableJ2);
            }
        }
    }

    public static HashMap K(hl7 hl7Var) {
        int iT = hl7Var.t();
        HashMap map = new HashMap(iT);
        for (int i2 = 0; i2 < iT; i2++) {
            String strL = L(hl7Var);
            Serializable serializableJ = J(hl7Var.q(), hl7Var);
            if (serializableJ != null) {
                map.put(strL, serializableJ);
            }
        }
        return map;
    }

    public static String L(hl7 hl7Var) {
        int iV = hl7Var.v();
        int i2 = hl7Var.b;
        hl7Var.B(iV);
        return new String(hl7Var.a, i2, iV);
    }
}
