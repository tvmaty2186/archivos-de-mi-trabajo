package io.adjoe.core.net;

import io.adjoe.internal.lifecycle.AppState;
import io.adjoe.logger.JoeLogger;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e0 extends Lambda implements Function0 {
    public final /* synthetic */ f0 a;
    public final /* synthetic */ g0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, g0 g0Var) {
        super(0);
        this.a = f0Var;
        this.b = g0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        f0 f0Var = this.a;
        int i2 = f0Var.a - 1;
        f0Var.a = i2;
        if (i2 == 0) {
            g0 g0Var = this.b;
            g0Var.getClass();
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("App entered background.");
            logTrace.withTag(f7.k);
            logTrace.log();
            AppState appState = AppState.BACKGROUND;
            g0Var.d = appState;
            if (g0Var.b.get()) {
                Iterator it = g0Var.c.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(appState);
                }
            }
        }
        return Unit.a;
    }
}
