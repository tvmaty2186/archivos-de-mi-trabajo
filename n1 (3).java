package io.adjoe.foundation;

import io.adjoe.internal.lifecycle.AppState;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n1 extends Lambda implements Function1 {
    public final /* synthetic */ w1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(w1 w1Var) {
        super(1);
        this.a = w1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AppState appState = (AppState) obj;
        appState.getClass();
        int i2 = m1.a[appState.ordinal()];
        if (i2 == 1) {
            w1 w1Var = this.a;
            w1Var.getClass();
            Time timeNow = TimeKt.now();
            w1Var.g = timeNow;
            w1Var.e.cpu(w1.f3076h, new r1(w1Var, timeNow));
        } else if (i2 == 2) {
            w1 w1Var2 = this.a;
            w1Var2.g = null;
            w1.a(w1Var2, null, 3);
        }
        return Unit.a;
    }
}
