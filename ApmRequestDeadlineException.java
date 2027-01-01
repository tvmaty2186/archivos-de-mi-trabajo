package com.crazymaple.apm.transport.internal;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/apm/transport/internal/ApmRequestDeadlineException;", "Ljava/io/IOException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "observability-transport"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ApmRequestDeadlineException extends IOException {
    public /* synthetic */ ApmRequestDeadlineException(Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : th);
    }

    public ApmRequestDeadlineException(@Nullable Throwable th) {
        super("APM request total deadline exceeded", th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApmRequestDeadlineException() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
