package com.crazymaple.apm.transport;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"com/crazymaple/apm/transport/ApmConfigRefreshResult$Status", "", "Lcom/crazymaple/apm/transport/ApmConfigRefreshResult$Status;", "<init>", "(Ljava/lang/String;I)V", "UPDATED_FOR_NEXT_START", "NOT_MODIFIED", "THROTTLED", "IN_FLIGHT", "FAILED", "NOT_STARTED", "observability-transport"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ApmConfigRefreshResult$Status {
    UPDATED_FOR_NEXT_START,
    NOT_MODIFIED,
    THROTTLED,
    IN_FLIGHT,
    FAILED,
    NOT_STARTED;

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
