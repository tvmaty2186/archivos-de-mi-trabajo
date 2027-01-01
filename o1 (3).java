package io.adjoe.foundation;

import io.adjoe.monitoring.model.MetricRecord;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o1 extends Lambda implements Function1 {
    public final /* synthetic */ w1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(w1 w1Var) {
        super(1);
        this.a = w1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MetricRecord metricRecord = (MetricRecord) obj;
        metricRecord.getClass();
        w1 w1Var = this.a;
        q1 q1Var = q1.a;
        M0 m0 = w1Var.b;
        ArrayList arrayListR0 = CollectionsKt.r0(m0.b);
        arrayListR0.add(metricRecord);
        m0.a.setObjectList("sdk-metrics-cache", arrayListR0, MetricRecord.class);
        m0.b = arrayListR0;
        if (w1Var.b.b.size() >= 100) {
            w1.a(w1Var, q1Var, 2);
        }
        return Unit.a;
    }
}
