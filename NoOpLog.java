package org.apache.commons.logging.impl;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class NoOpLog implements Serializable {
    private static final long serialVersionUID = 561423906191706148L;

    public NoOpLog() {
    }

    public final boolean isDebugEnabled() {
        return false;
    }

    public final boolean isErrorEnabled() {
        return false;
    }

    public final boolean isFatalEnabled() {
        return false;
    }

    public final boolean isInfoEnabled() {
        return false;
    }

    public final boolean isTraceEnabled() {
        return false;
    }

    public final boolean isWarnEnabled() {
        return false;
    }

    public void debug(Object obj, Throwable th) {
    }

    public void error(Object obj, Throwable th) {
    }

    public void fatal(Object obj, Throwable th) {
    }

    public void info(Object obj, Throwable th) {
    }

    public void trace(Object obj, Throwable th) {
    }

    public void warn(Object obj, Throwable th) {
    }

    public NoOpLog(String str) {
    }

    public void debug(Object obj) {
    }

    public void error(Object obj) {
    }

    public void fatal(Object obj) {
    }

    public void info(Object obj) {
    }

    public void trace(Object obj) {
    }

    public void warn(Object obj) {
    }
}
