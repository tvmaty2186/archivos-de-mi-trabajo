package io.adjoe.core.net;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d2 extends Lambda implements Function0 {
    public static final d2 a = new d2();

    public d2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        z4 z4Var;
        y4 y4Var = z4.d;
        c1 c1VarB = z3.b();
        c1VarB.getClass();
        z4 z4Var2 = z4.g;
        if (z4Var2 != null) {
            return z4Var2;
        }
        synchronized (y4Var) {
            z4Var = new z4(c1VarB);
            z4.g = z4Var;
        }
        return z4Var;
    }
}
