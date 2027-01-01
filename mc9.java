package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class mc9 {
    public static final lc9 a;
    public static final lc9 b;
    public static final xk7 c;
    public static final xk7 d;

    static {
        it8 it8Var = new it8(16);
        boolean z = xx0.a;
        a = z ? new e81(it8Var) : new j8c(it8Var);
        it8 it8Var2 = new it8(17);
        b = z ? new e81(it8Var2) : new j8c(it8Var2);
        lm4 lm4Var = new lm4(9);
        c = z ? new e81(lm4Var) : new pz((Function2) lm4Var);
        lm4 lm4Var2 = new lm4(10);
        d = z ? new e81(lm4Var2) : new pz((Function2) lm4Var2);
    }
}
