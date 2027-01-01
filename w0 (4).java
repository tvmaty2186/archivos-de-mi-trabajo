package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.custom.PlaytimeCampaignResponse;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import io.adjoe.sdk.internal.PlaytimePromoEvent;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w0 extends g1 {
    public final /* synthetic */ PlaytimeCampaignListener b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ c1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c1 c1Var, PlaytimeCampaignListener playtimeCampaignListener, Context context) {
        super(0);
        this.d = c1Var;
        this.b = playtimeCampaignListener;
        this.c = context;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
        logDebug.withTag(c1.n);
        logDebug.withData(io.adjoe.sdk.internal.o.a("response", jSONObject));
        logDebug.log();
        if (this.b != null) {
            try {
                int iOptInt = jSONObject.optInt("CoinsSum");
                ArrayList arrayListA = io.adjoe.sdk.internal.h.a(jSONObject, Boolean.valueOf(this.d.l.a.get("config_UsePendingInstalls", false)));
                PlaytimePromoEvent playtimePromoEvent = new PlaytimePromoEvent(jSONObject);
                if (playtimePromoEvent.a <= 1.0d || playtimePromoEvent.b == null || playtimePromoEvent.c == null) {
                    playtimePromoEvent = null;
                }
                io.adjoe.sdk.internal.o.a(this.c, arrayListA);
                this.b.onCampaignsReceived(new PlaytimeCampaignResponse(arrayListA, iOptInt, playtimePromoEvent));
            } catch (Exception unused) {
                this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.b.b()));
            }
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONArray jSONArray) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a JSON array response where a JSON object was expected");
        logWarn.withData("response", jSONArray);
        logWarn.withTag(c1.n);
        logWarn.log();
        PlaytimeCampaignListener playtimeCampaignListener = this.b;
        if (playtimeCampaignListener != null) {
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.a.b()));
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(String str) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a raw string response where a JSON object was expected\"");
        logWarn.withData("response", str);
        logWarn.withTag(c1.n);
        logWarn.log();
        PlaytimeCampaignListener playtimeCampaignListener = this.b;
        if (playtimeCampaignListener != null) {
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.c.b()));
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        Exception excA;
        try {
            super.a(x5Var);
            throw null;
        } catch (Exception e) {
            if (this.b != null) {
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
}
