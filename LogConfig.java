package io.adjoe.logger;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lio/adjoe/logger/LogConfig;", "", "logger", "Lio/adjoe/logger/JoeLogger;", "logTag", "Lio/adjoe/logger/LogTag;", "(Lio/adjoe/logger/JoeLogger;Lio/adjoe/logger/LogTag;)V", "getLogTag", "()Lio/adjoe/logger/LogTag;", "getLogger", "()Lio/adjoe/logger/JoeLogger;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "joelogger_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LogConfig {
    private final LogTag logTag;
    private final JoeLogger logger;

    public LogConfig(JoeLogger joeLogger, LogTag logTag) {
        joeLogger.getClass();
        logTag.getClass();
        this.logger = joeLogger;
        this.logTag = logTag;
    }

    public static /* synthetic */ LogConfig copy$default(LogConfig logConfig, JoeLogger joeLogger, LogTag logTag, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            joeLogger = logConfig.logger;
        }
        if ((i2 & 2) != 0) {
            logTag = logConfig.logTag;
        }
        return logConfig.copy(joeLogger, logTag);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JoeLogger getLogger() {
        return this.logger;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LogTag getLogTag() {
        return this.logTag;
    }

    public final LogConfig copy(JoeLogger logger, LogTag logTag) {
        logger.getClass();
        logTag.getClass();
        return new LogConfig(logger, logTag);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogConfig)) {
            return false;
        }
        LogConfig logConfig = (LogConfig) other;
        return Intrinsics.b(this.logger, logConfig.logger) && Intrinsics.b(this.logTag, logConfig.logTag);
    }

    public final LogTag getLogTag() {
        return this.logTag;
    }

    public final JoeLogger getLogger() {
        return this.logger;
    }

    public final int hashCode() {
        return this.logTag.hashCode() + (this.logger.hashCode() * 31);
    }

    public final String toString() {
        return "LogConfig(logger=" + this.logger + ", logTag=" + this.logTag + ')';
    }
}
