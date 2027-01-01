package io.adjoe.core.net;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import io.adjoe.logger.JoeLogger;
import io.adjoe.protection.AdjoeProtectionLibrary;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r0 implements AdjoeProtectionLibrary.RequestVerificationCallback {
    public final /* synthetic */ w5 a;
    public final /* synthetic */ a1 b;

    public r0(w5 w5Var, a1 a1Var) {
        this.a = w5Var;
        this.b = a1Var;
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.RequestVerificationCallback
    public final void onError(Exception exc) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Unable to add token to header");
        logTrace.withData("message", exc.getMessage());
        logTrace.withError(exc);
        logTrace.withTag(c1.n);
        logTrace.log();
        a1 a1Var = this.b;
        try {
            a1Var.b.b(this.a, true, a1Var.a);
        } catch (Exception e) {
            throw new d1(807, "response == null", e);
        }
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.RequestVerificationCallback
    public final void onSuccess(String str) {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Add token to header");
        logTrace.withData(BidResponsed.KEY_TOKEN, str);
        logTrace.withTag(c1.n);
        logTrace.log();
        this.a.d.put("Adjoe-RequestToken", str);
        a1 a1Var = this.b;
        try {
            a1Var.b.b(this.a, true, a1Var.a);
        } catch (Exception e) {
            throw new d1(807, "response == null", e);
        }
    }
}
