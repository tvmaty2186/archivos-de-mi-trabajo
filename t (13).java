package io.adjoe.core.net;

import android.os.Handler;
import android.os.Looper;
import defpackage.u11;
import io.adjoe.logger.JoeLogger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t {
    public final w5 a;
    public final g1 b;

    public t(w5 w5Var, boolean z, g1 g1Var) {
        this.a = w5Var;
        this.b = g1Var;
    }

    public static boolean a(w5 w5Var, fd fdVar) {
        if (fdVar == null) {
            return true;
        }
        int i2 = fdVar.a;
        if (i2 == 406) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Response has code 406 (fraud), so don't retry");
            logDebug.withTag(c1.n);
            logDebug.log();
            return false;
        }
        if (i2 == 403) {
            JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Response has code 403 (disabled SDK or mismatched SDK), so don't retry");
            logDebug2.withTag(c1.n);
            logDebug2.log();
            return false;
        }
        String str = w5Var.b;
        if (str == null || !str.contains("payout")) {
            return !fdVar.a();
        }
        JoeLogger.Log logDebug3 = ((JoeLogger) e7.a.getValue()).debug("Response is from a payout request, so don't retry");
        logDebug3.withTag(c1.n);
        logDebug3.log();
        return false;
    }

    public final void a(int i2, fd fdVar, s sVar) {
        if (fdVar != null && fdVar.a == 425) {
            new Handler(Looper.getMainLooper()).postDelayed(new u11(this, i2, sVar, 26), 400L);
        } else {
            q.a(this.a, new r(this, i2, sVar));
        }
    }

    public final void a(int i2, s sVar) {
        q.a(this.a, new r(this, i2, sVar));
    }

    public final void a(int i2, fd fdVar, g1 g1Var, s sVar) {
        if (fdVar == null || !fdVar.a()) {
            i2++;
        }
        if (a(this.a, fdVar)) {
            if (i2 <= ((fdVar == null || fdVar.a != 425) ? 3 : 1)) {
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Retry for network request");
                logDebug.withTag(c1.n);
                logDebug.withData(io.adjoe.sdk.internal.o.a("endpoint", this.a.b, "counter", Integer.valueOf(i2)));
                logDebug.log();
                a(i2, fdVar, sVar);
                return;
            }
        }
        if (sVar != null) {
            sVar.a(fdVar, g1Var);
        }
    }
}
