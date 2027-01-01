package io.adjoe.core.net;

import android.graphics.Point;
import io.adjoe.localization.Localization;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.PlaytimeException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l2 extends Lambda implements Function0 {
    public static final l2 a = new l2();

    public l2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        c1 c1Var;
        Point pointM = io.adjoe.sdk.internal.o.m(z3.a());
        String packageName = z3.a().getPackageName();
        long jK = io.adjoe.sdk.internal.o.k(z3.a());
        int iO = io.adjoe.sdk.internal.o.o(z3.a());
        String strE = io.adjoe.sdk.internal.o.e(z3.a());
        packageName.getClass();
        h1 h1Var = new h1(pointM, jK, packageName, strE, iO);
        cf cfVar = (cf) z3.Z.getValue();
        i7 i7Var = (i7) z3.n.getValue();
        Localization localization = (Localization) z3.r.getValue();
        r6 r6Var = (r6) z3.f.getValue();
        ug ugVar = (ug) z3.I.getValue();
        j7 j7Var = (j7) z3.x.getValue();
        u5 u5Var = (u5) z3.U.getValue();
        synchronized (c1.class) {
            try {
                try {
                    if (c1.o == null) {
                        c1.o = new c1(cfVar, h1Var, i7Var, localization, r6Var, ugVar, j7Var, u5Var);
                    }
                    c1Var = c1.o;
                } catch (IllegalStateException e) {
                    JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Error while instantiating Backend API helper.");
                    logError.withTag(c1.n);
                    logError.withError(e);
                    logError.log();
                    throw new PlaytimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1Var;
    }
}
