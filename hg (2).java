package io.adjoe.core.net;

import android.content.Context;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hg extends g1 {
    public final /* synthetic */ Context b;

    public hg(Context context) {
        this.b = context;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject response");
        logDebug.withData("response", jSONObject);
        logDebug.withTag(io.adjoe.sdk.internal.o.a);
        logDebug.log();
        HashSet hashSet = new HashSet();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Apps");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("RewardConfigs");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                fe feVarA = fe.b.a(this.b);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(next);
                    g7 g7VarC = feVarA.c(next);
                    if (g7VarC == null) {
                        g7VarC = new g7();
                        hashSet.add(next);
                        g7VarC.c = jSONObject2.optString("CampaignType");
                    }
                    g7VarC.a = next;
                    g7VarC.b = jSONObject2.getString("AppTitle");
                    g7VarC.e = true;
                    g7VarC.q = jSONObject2.optBoolean("HideEngagementNotification");
                    g7VarC.o = io.adjoe.sdk.internal.o.g(jSONObject2.getString("InstalledAt")).getTime();
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        int i2 = 0;
                        int i3 = -1;
                        while (i2 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i2);
                            gd gdVar = new gd();
                            gdVar.b = next;
                            JSONObject jSONObject3 = jSONObjectOptJSONObject2;
                            gdVar.a = jSONObjectOptJSONObject3.optInt("Level");
                            HashSet hashSet2 = hashSet;
                            gdVar.c = jSONObjectOptJSONObject3.optLong("Seconds");
                            gdVar.d = jSONObjectOptJSONObject3.optLong("Coins");
                            gdVar.e = jSONObjectOptJSONObject3.optString("Currency");
                            int i4 = gdVar.a;
                            if (i4 > i3) {
                                i3 = i4;
                            }
                            arrayList2.add(gdVar);
                            i2++;
                            jSONObjectOptJSONObject2 = jSONObject3;
                            hashSet = hashSet2;
                        }
                        JSONObject jSONObject4 = jSONObjectOptJSONObject2;
                        HashSet hashSet3 = hashSet;
                        if (i3 > -1) {
                            feVarA.a(next, i3);
                        }
                        arrayList.add(g7VarC);
                        jSONObjectOptJSONObject2 = jSONObject4;
                        hashSet = hashSet3;
                    }
                }
                feVarA.b(arrayList);
                feVarA.a(arrayList2);
                JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Created previously installed campaigns");
                logDebug2.withData("campaignCount", Integer.valueOf(arrayList.size()));
                logDebug2.withData("rewardLevelCount", Integer.valueOf(arrayList2.size()));
                logDebug2.withData("durationMs", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                logDebug2.withTag(io.adjoe.sdk.internal.o.a);
                logDebug2.log();
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error processing previously installed apps"), new LogTag[]{io.adjoe.sdk.internal.o.a}, e);
        }
    }
}
