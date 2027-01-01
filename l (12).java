package io.adjoe.sdk.internal;

import android.content.Context;
import io.adjoe.core.net.Cif;
import io.adjoe.core.net.c1;
import io.adjoe.core.net.ed;
import io.adjoe.core.net.g1;
import io.adjoe.core.net.n0;
import io.adjoe.core.net.nd;
import io.adjoe.core.net.o0;
import io.adjoe.core.net.r5;
import io.adjoe.core.net.u4;
import io.adjoe.core.net.w5;
import io.adjoe.core.net.z3;
import io.adjoe.passkey.PasskeyData;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class l {
    public static void a(Context context, String str, String str2, String str3, r5 r5Var, ed edVar) {
        if (Cif.a(str)) {
            u4 u4Var = new u4("s2s_tracking");
            u4Var.e = "s2sClickUrl is missing";
            str2.getClass();
            u4Var.b.put("creativeSetUUID", str2);
            u4Var.a();
            return;
        }
        c1 c1VarB = z3.b();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("CreativeSetUUID", str2);
        jSONObject.put("Timestamp", str3);
        String string = jSONObject.toString();
        nd ndVar = new nd(edVar, str2);
        HashMap mapA = c1VarB.a(context, r5Var);
        PasskeyData passkeyData = c1VarB.f3045h.b;
        if (passkeyData != null) {
            mapA.put("Adjoe-RewardsConnectUUID", passkeyData.getUuid());
        }
        w5 w5Var = new w5("POST", str, mapA, null);
        w5Var.c = string;
        c1VarB.b(w5Var, true, new n0(ndVar));
    }

    public static void a(Context context, String str, String str2, String str3, r5 r5Var, PlaytimePartnerApp.ViewListener viewListener) {
        if (Cif.a(str)) {
            u4 u4Var = new u4("s2s_tracking");
            u4Var.e = "s2sClickUrl is missing";
            str2.getClass();
            u4Var.b.put("creativeSetUUID", str2);
            u4Var.a();
            return;
        }
        g1 g1Var = new g1();
        if (viewListener != null) {
            g1Var = new k(viewListener);
        }
        c1 c1VarB = z3.b();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("CreativeSetUUID", str2);
        jSONObject.put("Timestamp", str3);
        String string = jSONObject.toString();
        w5 w5Var = new w5("POST", str, c1VarB.a(context, r5Var), null);
        w5Var.c = string;
        c1VarB.b(w5Var, true, new o0(g1Var));
    }
}
