package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w72 {
    public static final sc2 a;

    static {
        String property;
        yg4 yg4Var;
        sc2 sc2Var;
        int i2 = v5a.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            pa2 pa2Var = ow2.a;
            yg4Var = b46.a;
            yg4 yg4Var2 = yg4Var.e;
            if (yg4Var == null) {
                sc2Var = yg4Var;
                sc2Var = v72.k;
            }
        } else {
            sc2Var = v72.k;
        }
        sc2Var = yg4Var;
        a = sc2Var;
    }
}
