package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y0 extends g1 {
    public final /* synthetic */ c1 b;

    public y0(c1 c1Var) {
        this.b = c1Var;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        try {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
            logDebug.withData(io.adjoe.sdk.internal.o.a("response", jSONObject));
            logDebug.withTag(c1.n);
            logDebug.log();
            this.b.g.a("l", Integer.valueOf(((Integer) this.b.g.a("l", Integer.class, 0)).intValue() + 1));
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Pokemon");
            logWarn.withError(e);
            logWarn.withTag(c1.n);
            logWarn.log();
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        super.a(x5Var);
        throw null;
    }
}
