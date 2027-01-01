package defpackage;

import org.slf4j.event.Level;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface cz5 {
    default jz5 atDebug() {
        return isDebugEnabled() ? makeLoggingEventBuilder(Level.DEBUG) : mf9.e;
    }

    default jz5 atError() {
        return isErrorEnabled() ? makeLoggingEventBuilder(Level.ERROR) : mf9.e;
    }

    default jz5 atInfo() {
        return isInfoEnabled() ? makeLoggingEventBuilder(Level.INFO) : mf9.e;
    }

    default jz5 atLevel(Level level) {
        return isEnabledForLevel(level) ? makeLoggingEventBuilder(level) : mf9.e;
    }

    default jz5 atTrace() {
        return isTraceEnabled() ? makeLoggingEventBuilder(Level.TRACE) : mf9.e;
    }

    default jz5 atWarn() {
        return isWarnEnabled() ? makeLoggingEventBuilder(Level.WARN) : mf9.e;
    }

    void debug(String str, Throwable th);

    boolean isDebugEnabled();

    default boolean isEnabledForLevel(Level level) {
        int i2 = level.toInt();
        if (i2 == 0) {
            return isTraceEnabled();
        }
        if (i2 == 10) {
            return isDebugEnabled();
        }
        if (i2 == 20) {
            return isInfoEnabled();
        }
        if (i2 == 30) {
            return isWarnEnabled();
        }
        if (i2 == 40) {
            return isErrorEnabled();
        }
        my5.i("Level [", level, "] not recognized.");
        return false;
    }

    boolean isErrorEnabled();

    boolean isInfoEnabled();

    boolean isTraceEnabled();

    boolean isWarnEnabled();

    jz5 makeLoggingEventBuilder(Level level);

    void trace(String str);

    void warn(String str);
}
