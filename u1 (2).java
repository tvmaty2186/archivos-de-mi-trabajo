package io.adjoe.foundation;

import io.adjoe.monitoring.model.MetricRecord;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u1 extends Lambda implements Function0 {
    public final /* synthetic */ w1 a;
    public final /* synthetic */ Function0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(w1 w1Var, Function0 function0) {
        super(0);
        this.a = w1Var;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        M0 m0 = this.a.b;
        EmptyList emptyList = EmptyList.INSTANCE;
        m0.a.setObjectList("sdk-metrics-cache", emptyList, MetricRecord.class);
        m0.b = emptyList;
        this.b.invoke();
        return Unit.a;
    }
}
