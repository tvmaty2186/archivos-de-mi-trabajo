package io.adjoe.core.net;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import io.adjoe.logger.JoeLogger;
import io.bidmachine.protobuf.EventTypeExtended;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class g1 {
    public final int a = 1;

    public g1() {
    }

    public void a(x5 x5Var) {
        v4 v4VarA;
        JoeLogger.Log logCritical = this.a == 2 ? ((JoeLogger) e7.a.getValue()).critical("Received a HTTP error") : ((JoeLogger) e7.a.getValue()).warn("Received a HTTP error");
        logCritical.withData("code", Integer.valueOf(x5Var.a));
        logCritical.withTag(c1.n);
        logCritical.withError(x5Var);
        logCritical.log();
        cf cfVar = (cf) z3.Z.getValue();
        int i2 = x5Var.a;
        if (i2 == -998) {
            throw new d1(EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_WIN_VALUE, x5Var.getMessage(), x5Var.getCause());
        }
        if (i2 != 403) {
            if (i2 != 406) {
                throw new d1(i2, x5Var.getMessage(), x5Var.getCause());
            }
            cfVar.a("m", 1);
            throw new d1("Not available for this user", TTAdConstant.LANDING_PAGE_TYPE_CODE);
        }
        try {
            v4VarA = w4.a(x5Var.b.getBytes());
        } catch (Exception unused) {
            v4VarA = null;
        }
        String str = (v4VarA == null || !v4VarA.a.equals("SDKHash is incorrect")) ? "Invalid api key or disabled SDK" : "Mismatched App ID and SDK hash";
        cfVar.a("w", Boolean.TRUE);
        throw new d1(str, TTAdConstant.DEEPLINK_UNAVAILABLE_CODE);
    }

    public g1(int i2) {
    }

    public void a(String str) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("String");
        logDebug.withTag(c1.n);
        logDebug.withData("response", str);
        logDebug.log();
    }

    public void a(JSONArray jSONArray) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONArray");
        logDebug.withTag(c1.n);
        logDebug.withData("response", jSONArray);
        logDebug.log();
    }

    public void a(JSONObject jSONObject) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
        logDebug.withTag(c1.n);
        logDebug.withData("response", jSONObject);
        logDebug.log();
    }
}
