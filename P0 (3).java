package io.adjoe.foundation;

import io.adjoe.johttp.Request;
import io.adjoe.monitoring.dto.BatchSDKMetricRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class P0 extends Lambda implements Function1 {
    public final /* synthetic */ N0 a;
    public final /* synthetic */ BatchSDKMetricRequest b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(N0 n0, BatchSDKMetricRequest batchSDKMetricRequest) {
        super(1);
        this.a = n0;
        this.b = batchSDKMetricRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Request.PostBuilder postBuilder = (Request.PostBuilder) obj;
        postBuilder.getClass();
        postBuilder.body(new O0(this.b));
        this.a.getClass();
        return Unit.a;
    }
}
