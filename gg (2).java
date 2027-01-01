package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.protection.AdjoeProtectionLibrary;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gg implements AdjoeProtectionLibrary.Callback {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ cf b;

    public gg(boolean z, cf cfVar) {
        this.a = z;
        this.b = cfVar;
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.Callback
    public final void onError(Exception exc) {
        String message = exc.getMessage();
        if (message == null || !message.contains("already initializing")) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Error while initializing Adjoe protection library");
            logWarn.withTag(io.adjoe.sdk.internal.o.a);
            logWarn.withError(exc);
            logWarn.log();
            u4 u4Var = new u4("protection-init");
            u4Var.e = "Error Callback on Protection Init";
            u4Var.f = exc;
            u4Var.a();
        }
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.Callback
    public final void onFinished(String str, String str2) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Successfully initialized Adjoe protection library");
        logTrace.withTag(io.adjoe.sdk.internal.o.a);
        logTrace.log();
        if (this.a) {
            cf cfVar = this.b;
            cfVar.getClass();
            str2.getClass();
            if (str2.length() == 0) {
                return;
            }
            cfVar.a("f", str2);
        }
    }
}
