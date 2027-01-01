package io.adjoe.core.net;

import android.content.Context;
import defpackage.js1;
import io.adjoe.logger.JoeLogger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l0 extends g1 {
    public final /* synthetic */ Context b;

    public l0(Context context) {
        this.b = context;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        try {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
            logDebug.withData(io.adjoe.sdk.internal.o.a("response", jSONObject));
            logDebug.withTag(c1.n);
            logDebug.log();
            fe.b.a(this.b).a(a7.a(jSONObject));
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception while parsing PIR Engagement Suppression list Response");
            logWarn.withError(e);
            logWarn.withTag(c1.n);
            logWarn.log();
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(String str) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a raw string response where a JSON object was expected");
        logWarn.withData(io.adjoe.sdk.internal.o.a("response", str));
        logWarn.withTag(c1.n);
        logWarn.log();
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONArray jSONArray) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a JSON array response where a JSON object was expected");
        logWarn.withData(io.adjoe.sdk.internal.o.a("response", jSONArray));
        logWarn.withTag(c1.n);
        logWarn.log();
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Network error while retrieving PIR Engagement Suppression list");
        logWarn.withTag(c1.n);
        logWarn.withError(new cb(x5Var, js1.k(new StringBuilder("A server error occurred (HTTP "), ")", x5Var.a)));
        logWarn.log();
    }
}
