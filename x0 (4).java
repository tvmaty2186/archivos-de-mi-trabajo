package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.custom.PlaytimeCampaignResponse;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x0 extends g1 {
    public final /* synthetic */ jc b;
    public final /* synthetic */ Context c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(jc jcVar, Context context) {
        super(0);
        this.b = jcVar;
        this.c = context;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
        logDebug.withData(io.adjoe.sdk.internal.o.a("response", jSONObject));
        logDebug.withTag(c1.n);
        logDebug.log();
        try {
            if (jSONObject.optBoolean("VpnUsageDetected")) {
                this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.k.b()));
                return;
            }
            ArrayList arrayListA = io.adjoe.sdk.internal.h.a(jSONObject);
            io.adjoe.sdk.internal.o.a(this.c, arrayListA);
            this.b.onCampaignsReceived(new PlaytimeCampaignResponse(arrayListA, 0, null));
        } catch (Exception e) {
            this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(p8.e.a(e)));
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONArray jSONArray) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a JSON array response where a JSON object was expected");
        logWarn.withData("response", jSONArray);
        logWarn.withTag(c1.n);
        logWarn.log();
        this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.a.b()));
    }

    @Override // io.adjoe.core.net.g1
    public final void a(String str) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a raw string response where a JSON object was expected");
        logWarn.withData("response", str);
        logWarn.withTag(c1.n);
        logWarn.log();
        this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.c.b()));
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        Exception excA;
        try {
            super.a(x5Var);
            throw null;
        } catch (Exception e) {
            if (e instanceof d1) {
                excA = e1.a((d1) e);
            } else {
                int i2 = x5Var.a;
                int i3 = cb.d;
                excA = ga.a(i2, x5Var);
            }
            this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(excA));
        }
    }
}
