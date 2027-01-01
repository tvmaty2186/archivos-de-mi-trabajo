package com.crazymaple.apm.transport.internal;

import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/crazymaple/apm/transport/internal/ApmBatchRequestRejectedException;", "Ljava/io/IOException;", "<init>", "()V", "observability-transport"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ApmBatchRequestRejectedException extends IOException {
    public ApmBatchRequestRejectedException() {
        super("APM request rejected without per-event receipts");
    }
}
