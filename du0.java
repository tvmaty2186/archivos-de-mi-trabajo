package defpackage;

import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class du0 {
    public static final au0 a;
    public static final String b;

    static {
        Regex regex = au0.d;
        String strU = n39.u("cmsrn", "base");
        a = new au0("cmsrn", "base", "1.0.0");
        b = strU.concat("_1.0.0.bundle");
    }

    public static String a(au0 au0Var) {
        au0Var.getClass();
        return dv9.k(au0Var.b(), "_", au0Var.c, ".bundle");
    }
}
