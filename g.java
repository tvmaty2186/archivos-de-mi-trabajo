package defpackage;

import coil.size.Precision;
import coil.size.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final ma2 a = new ma2();

    public static final boolean a(vt4 vt4Var) {
        Precision precision = vt4Var.e;
        r7a r7aVar = vt4Var.c;
        rm9 rm9Var = vt4Var.v;
        int i2 = f.$EnumSwitchMapping$0[precision.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    l2c.g();
                    return false;
                }
                if ((vt4Var.y.a != null || !(rm9Var instanceof vw2)) && (!(r7aVar instanceof qu4) || !(rm9Var instanceof vdb) || ((qu4) r7aVar).b != ((a) ((vdb) rm9Var)).a)) {
                }
            }
            return true;
        }
        return false;
    }
}
