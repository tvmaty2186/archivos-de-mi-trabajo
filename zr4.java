package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zr4 {
    public static final File a = new File("");

    public final boolean a(pz2 pz2Var) {
        if (!g().equals(pz2Var.c) || g().equals("") || e().equals(a)) {
            return false;
        }
        if (f().equals(pz2Var.s)) {
            return true;
        }
        if (!e().equals(pz2Var.t)) {
            return false;
        }
        String strB = b();
        String str = pz2Var.r.a;
        return (str == null || strB == null || !str.equals(strB)) ? false : true;
    }

    public abstract String b();

    public abstract int d();

    public abstract File e();

    public abstract File f();

    public abstract String g();
}
