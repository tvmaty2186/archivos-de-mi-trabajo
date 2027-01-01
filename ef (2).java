package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.internal.StartupInitializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ef implements PlaytimeInitialisationListener {
    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationError(Exception exc) {
        JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Playtime auto init failed");
        logError.withTag(StartupInitializer.a);
        if (exc == null) {
            exc = new Exception("Unknown init error");
        }
        logError.withError(exc);
        logError.log();
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationFinished() {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Playtime auto init is done");
        logTrace.withTag(StartupInitializer.a);
        logTrace.log();
        d6.a = true;
    }
}
