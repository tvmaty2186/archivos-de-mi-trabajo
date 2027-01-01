package io.adjoe.foundation;

import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r1 extends Lambda implements Function0 {
    public final /* synthetic */ w1 a;
    public final /* synthetic */ Time b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(w1 w1Var, Time time) {
        super(0);
        this.a = w1Var;
        this.b = time;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (Intrinsics.b(this.a.g, this.b)) {
            w1 w1Var = this.a;
            w1Var.g = null;
            w1.a(w1Var, null, 3);
            w1 w1Var2 = this.a;
            w1Var2.getClass();
            Time timeNow = TimeKt.now();
            w1Var2.g = timeNow;
            w1Var2.e.cpu(w1.f3076h, new r1(w1Var2, timeNow));
        }
        return Unit.a;
    }
}
