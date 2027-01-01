package com.crazymaple.apm.runtime.incident;

import com.crazymaple.eventtracking.apm.EventEnvelope;
import defpackage.gq;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ApmLagReportPipeline$2 extends FunctionReferenceImpl implements Function1<EventEnvelope, Boolean> {
    public ApmLagReportPipeline$2(Object obj) {
        super(1, obj, gq.class, "shouldCollect", "shouldCollect(Lcom/crazymaple/eventtracking/apm/EventEnvelope;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(EventEnvelope eventEnvelope) {
        eventEnvelope.getClass();
        return Boolean.valueOf(((gq) this.receiver).q(eventEnvelope));
    }
}
