package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.custom.PlaytimeCampaignResponse;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.internal.PlaytimePromoEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w8 extends g1 {
    public final /* synthetic */ PlaytimeCampaignListener b;
    public final /* synthetic */ Context c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(Context context, PlaytimeCampaignListener playtimeCampaignListener) {
        super(0);
        this.b = playtimeCampaignListener;
        this.c = context;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        jSONObject.getClass();
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Got campaigns");
        logTrace.withData(new Pair("response", jSONObject));
        logTrace.withTag(f7.a);
        logTrace.log();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("Campaigns");
            if (jSONObject.getBoolean("VpnUsageDetected")) {
                this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.k.b()));
                return;
            }
            ArrayList arrayList = new ArrayList(jSONArray.length());
            HashMap map = new HashMap();
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                PlaytimePartnerApp playtimePartnerAppB = io.adjoe.sdk.internal.h.b(jSONArray.getJSONObject(i2));
                arrayList.add(playtimePartnerAppB);
                String str = playtimePartnerAppB.f;
                String str2 = playtimePartnerAppB.b;
                str.getClass();
                if (str.length() != 0) {
                    str2.getClass();
                    map.put(str2, str);
                }
            }
            io.adjoe.sdk.internal.o.b(this.c, jSONArray);
            o1.a(this.c, map);
            double dOptDouble = jSONObject.optDouble("EventBoostFactor", 1.0d);
            PlaytimePromoEvent playtimePromoEvent = null;
            Date dateG = io.adjoe.sdk.internal.o.g(jSONObject.optString("EventBoostStartDate", null));
            Date dateG2 = io.adjoe.sdk.internal.o.g(jSONObject.optString("EventBoostStopDate", null));
            if (dOptDouble > 1.0d && dateG != null && dateG2 != null) {
                playtimePromoEvent = new PlaytimePromoEvent(dOptDouble, dateG, dateG2);
            }
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Successfully fetched campaigns.");
            logInfo.withTag(f7.a);
            logInfo.log();
            this.b.onCampaignsReceived(new PlaytimeCampaignResponse(arrayList, 0, playtimePromoEvent));
        } catch (JSONException e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Error parsing campaigns");
            LogTag logTag = f7.a;
            logWarn.withTag(logTag);
            logWarn.withError(e);
            logWarn.log();
            JoeLogger.Log logInfo2 = ((JoeLogger) lazy.getValue()).info("An error occurred while fetching the campaigns (1).");
            logInfo2.withTag(logTag);
            logInfo2.log();
            this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.b.a(e)));
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONArray jSONArray) {
        jSONArray.getClass();
        Lazy lazy = e7.a;
        JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Received JSON array response where a JSON object was expected");
        LogTag logTag = f7.a;
        logWarn.withTag(logTag);
        logWarn.withData("response", jSONArray);
        logWarn.log();
        JoeLogger.Log logInfo = ((JoeLogger) lazy.getValue()).info("An error occurred while fetching the campaigns (3).");
        logInfo.withTag(logTag);
        logInfo.log();
        this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.a.b()));
    }

    @Override // io.adjoe.core.net.g1
    public final void a(String str) {
        str.getClass();
        Lazy lazy = e7.a;
        JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Received raw string response where a JSON object was expected");
        LogTag logTag = f7.a;
        logWarn.withTag(logTag);
        logWarn.withData("response", str);
        logWarn.log();
        JoeLogger.Log logInfo = ((JoeLogger) lazy.getValue()).info("An error occurred while fetching the campaigns (2).");
        logInfo.withTag(logTag);
        logInfo.log();
        this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(bb.c.b()));
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        x5Var.getClass();
        try {
            super.a(x5Var);
            throw null;
        } catch (d1 e) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("An error occurred while fetching the campaigns (5).");
            logInfo.withTag(f7.a);
            logInfo.log();
            this.b.onCampaignsReceivedError(new PlaytimeCampaignResponseError(e1.a(e)));
        }
    }
}
