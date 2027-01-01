package io.adjoe.logging;

import io.adjoe.logger.JoeLogger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/adjoe/logging/SDKLogging;", "", "Lio/adjoe/logging/SDKLoggingService;", "sdkLoggingService", "<init>", "(Lio/adjoe/logging/SDKLoggingService;)V", "Lio/adjoe/logger/JoeLogger$LogItem;", "logItem", "", "recordLog", "(Lio/adjoe/logger/JoeLogger$LogItem;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SDKLogging {
    public final SDKLoggingService a;

    public SDKLogging(@NotNull SDKLoggingService sDKLoggingService) {
        sDKLoggingService.getClass();
        this.a = sDKLoggingService;
    }

    public final void recordLog(@NotNull JoeLogger.LogItem logItem) {
        logItem.getClass();
        this.a.recordLog(logItem);
    }
}
