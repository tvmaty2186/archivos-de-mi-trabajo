package io.adjoe.core.net;

import com.tapjoy.TJKeyValueStorageKt;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.TelemetryConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a6 extends i1 {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final JSONArray g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3040i;
    public final String j;
    public final String k;
    public final JSONArray l;
    public final boolean m;
    public final String n;
    public final boolean o;
    public final int p;
    public final boolean q;
    public final String r;
    public final boolean s;
    public final boolean t;
    public final HashSet u;
    public final JSONObject v;
    public final HashMap w;
    public final ArrayList x;
    public final TelemetryConfig y;

    public a6(JSONObject jSONObject) {
        this.y = null;
        this.a = jSONObject.optString("ExternalUserID", null);
        this.b = jSONObject.optString("UserUUID", null);
        this.c = jSONObject.optBoolean("IntervalRewardEnabled", false);
        this.d = jSONObject.optBoolean("HasCampaigns", false);
        this.e = jSONObject.optBoolean("HasPIRCampaigns", false);
        this.f = jSONObject.optBoolean("IsNewUser", false);
        this.g = jSONObject.optJSONArray("Configs");
        this.f3039h = jSONObject.optBoolean("DownloadBundles", true);
        this.f3040i = jSONObject.optString("Gender", null);
        this.j = jSONObject.optString("DayOfBirth", null);
        String strOptString = jSONObject.optString("SDKFeatures", "");
        this.k = jSONObject.optString("HostedBundleUrl", "");
        this.p = jSONObject.optInt("TestGroup", -1);
        this.m = strOptString.contains("PostInstallRewards") || jSONObject.optBoolean("PIREnabled");
        this.n = jSONObject.optString("SentryLogLevel", "error");
        this.o = jSONObject.optBoolean("GetUsageCampaigns", true);
        this.q = jSONObject.optBoolean("PlaytimeStudioIntegration", false);
        this.s = jSONObject.optBoolean("IsPermanentFraudStatus", false);
        this.t = jSONObject.optBoolean("RewardsConnectExperimentIsNewUser", true);
        this.v = jSONObject.optJSONObject("Permission");
        this.r = jSONObject.optString("SDKHash");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Bundles");
        this.x = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                try {
                    this.x.add(new p1(jSONArrayOptJSONArray.getJSONObject(i2)));
                } catch (JSONException e) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Could not read bundles from SDK init Response");
                    logWarn.withTag(c1.n);
                    logWarn.withError(e);
                    logWarn.log();
                }
            }
        }
        this.l = jSONObject.optJSONArray("BundleConfigs");
        this.w = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Translations");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.w.put(next, jSONObjectOptJSONObject.getString(next));
                } catch (JSONException e2) {
                    JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Could not read translation");
                    logWarn2.withData(TJKeyValueStorageKt.KEY, next);
                    logWarn2.withTag(c1.n);
                    logWarn2.withError(e2);
                    logWarn2.log();
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("CampaignsState");
        this.u = new HashSet();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                try {
                    this.u.add(jSONArrayOptJSONArray2.getString(i3));
                } catch (JSONException e3) {
                    JoeLogger.Log logWarn3 = ((JoeLogger) e7.a.getValue()).warn("Could not read campaign state");
                    logWarn3.withData(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, Integer.valueOf(i3));
                    logWarn3.withTag(c1.n);
                    logWarn3.withError(e3);
                    logWarn3.log();
                }
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("TelemetryConfig");
        if (jSONObjectOptJSONObject2 != null) {
            boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("EnableSDKMetrics", false);
            boolean zOptBoolean2 = jSONObjectOptJSONObject2.optBoolean("EnableSDKLogs", false);
            boolean zOptBoolean3 = jSONObjectOptJSONObject2.optBoolean("EnableSoftwareLogging", false);
            boolean zOptBoolean4 = jSONObjectOptJSONObject2.optBoolean("EnableForceSendLogsEscalation", false);
            String strOptString2 = jSONObjectOptJSONObject2.optString("MinimalLogsLevel");
            String strOptString3 = jSONObjectOptJSONObject2.optString("MinimalEscalationLogsLevel");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("LogsPublicKey");
            this.y = new TelemetryConfig(Boolean.valueOf(zOptBoolean), Boolean.valueOf(zOptBoolean2), Boolean.valueOf(zOptBoolean3), Boolean.valueOf(zOptBoolean4), Integer.valueOf(jSONObjectOptJSONObject2.optInt("StackTraceMaxDepth", 3)), strOptString2, strOptString3, jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("Key", null) : null);
        }
    }
}
