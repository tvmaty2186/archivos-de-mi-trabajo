package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ig extends g1 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ cf c;

    public ig(Context context, cf cfVar) {
        this.b = context;
        this.c = cfVar;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject response");
        logDebug.withData("response", jSONObject);
        logDebug.withTag(io.adjoe.sdk.internal.o.a);
        logDebug.log();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AppUsages");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        fe feVarA = fe.b.a(this.b);
        ArrayList arrayList = new ArrayList(jSONObjectOptJSONObject.length());
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            long jOptLong = jSONObjectOptJSONObject.optLong(next);
            g7 g7VarC = feVarA.c(next);
            if (g7VarC != null) {
                g7VarC.m = jOptLong;
                arrayList.add(g7VarC);
            }
        }
        feVarA.b(arrayList);
        this.c.a("an", Boolean.TRUE);
        JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Requested data for previously installed apps");
        logDebug2.withTag(io.adjoe.sdk.internal.o.a);
        logDebug2.log();
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        if (x5Var.a == 404) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("No usages for this user");
            logWarn.withTag(io.adjoe.sdk.internal.o.a);
            logWarn.withError(x5Var);
            logWarn.log();
            this.c.a("an", Boolean.TRUE);
            return;
        }
        super.a(x5Var);
        throw null;
    }
}
