package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d79 extends ve {
    public long c;
    public long[] d;
    public long[] e;

    public static Serializable J(int i2, gl7 gl7Var) {
        if (i2 == 0) {
            return Double.valueOf(Double.longBitsToDouble(gl7Var.n()));
        }
        if (i2 == 1) {
            return Boolean.valueOf(gl7Var.t() == 1);
        }
        if (i2 == 2) {
            return L(gl7Var);
        }
        if (i2 != 3) {
            if (i2 == 8) {
                return K(gl7Var);
            }
            if (i2 != 10) {
                if (i2 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(gl7Var.n()));
                gl7Var.G(2);
                return date;
            }
            int iX = gl7Var.x();
            ArrayList arrayList = new ArrayList(iX);
            for (int i3 = 0; i3 < iX; i3++) {
                Serializable serializableJ = J(gl7Var.t(), gl7Var);
                if (serializableJ != null) {
                    arrayList.add(serializableJ);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strL = L(gl7Var);
            int iT = gl7Var.t();
            if (iT == 9) {
                return map;
            }
            Serializable serializableJ2 = J(iT, gl7Var);
            if (serializableJ2 != null) {
                map.put(strL, serializableJ2);
            }
        }
    }

    public static HashMap K(gl7 gl7Var) {
        int iX = gl7Var.x();
        HashMap map = new HashMap(iX);
        for (int i2 = 0; i2 < iX; i2++) {
            String strL = L(gl7Var);
            Serializable serializableJ = J(gl7Var.t(), gl7Var);
            if (serializableJ != null) {
                map.put(strL, serializableJ);
            }
        }
        return map;
    }

    public static String L(gl7 gl7Var) {
        int iZ = gl7Var.z();
        int i2 = gl7Var.b;
        gl7Var.G(iZ);
        return new String(gl7Var.a, i2, iZ);
    }
}
