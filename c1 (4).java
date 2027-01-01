package io.adjoe.core.net;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import defpackage.eya;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.qub;
import defpackage.yz0;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.InitType;
import io.adjoe.localization.Localization;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.PlaytimeUserProfile;
import io.adjoe.sdk.TelemetryConfig;
import io.adjoe.sdk.custom.CampaignEngagementType;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import io.adjoe.sdk.custom.PlaytimePayoutError;
import io.adjoe.sdk.custom.PlaytimePayoutListener;
import io.adjoe.sdk.custom.PlaytimeRewardListener;
import io.adjoe.sdk.custom.PlaytimeRewardResponseError;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import org.apache.http.HttpHost;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c1 {
    public static final LogTag n = f7.o;
    public static c1 o;
    public PlaytimeOptions a;
    public String b;
    public final String c;
    public final String d;
    public final HashMap e;
    public final String f;
    public final cf g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i7 f3045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Localization f3046i;
    public final r6 j;
    public final ug k;
    public final j7 l;
    public final u5 m;

    public c1(cf cfVar, h1 h1Var, i7 i7Var, Localization localization, r6 r6Var, ug ugVar, j7 j7Var, u5 u5Var) {
        this.g = cfVar;
        this.f3046i = localization;
        this.j = r6Var;
        this.k = ugVar;
        this.f3045h = i7Var;
        this.l = j7Var;
        this.m = u5Var;
        this.b = (String) cfVar.a("h", String.class, null);
        String str = (String) cfVar.a("c", String.class, null);
        this.c = str;
        String str2 = (String) cfVar.a("aj", String.class, null);
        this.f = str2;
        boolean zBooleanValue = ((Boolean) cfVar.a("ilate", Boolean.class, Boolean.FALSE)).booleanValue();
        if (!zBooleanValue && str != null && Cif.d(str)) {
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Non opt-out device has zero/null Google advertising id");
            logError.withData("gaid", str);
            logError.withTag(io.adjoe.sdk.internal.o.a);
            logError.withError(new IllegalStateException("Non opt-out device has zero/null Google advertising gaid"));
            logError.log();
        }
        if (Cif.a(str, str2) || "error_reading".equals(str)) {
            j2b.h("Preference Values not Ready.");
            throw null;
        }
        String strC = io.adjoe.sdk.internal.o.c(str);
        this.d = strC;
        Point point = h1Var.a;
        String str3 = point.x + "X" + point.y;
        HashMap map = new HashMap();
        this.e = map;
        StringBuilder sb = new StringBuilder("Adjoe SDK v4.5.2 (40502200) Android ");
        Playtime playtime = Playtime.INSTANCE;
        int i2 = Build.VERSION.SDK_INT;
        sb.append(i2);
        map.put("Adjoe-SDK-UserAgent", sb.toString());
        map.put("Adjoe-SDKVersion", String.valueOf(40502200));
        map.put("Adjoe-SDKPreReleaseVersion", String.valueOf(0));
        map.put("Adjoe-DeviceID-Hashed", strC);
        map.put("Adjoe-AppVersion", String.valueOf(h1Var.b));
        map.put("Adjoe-AppID", h1Var.c);
        map.put("Adjoe-DeviceType", h1Var.d);
        map.put("Adjoe-DeviceName", Build.DEVICE);
        map.put("Adjoe-ApiLevel", String.valueOf(i2));
        map.put("Adjoe-TestGroup", String.valueOf(io.adjoe.sdk.internal.o.b(str)));
        map.put("Adjoe-TargetSDKVersion", String.valueOf(h1Var.e));
        map.put("Adjoe-SystemUserAgent", String.valueOf(System.getProperty("http.agent")));
        map.put("Adjoe-DeviceModel", Build.MODEL);
        map.put("Adjoe-DisplayResolution", str3);
        map.put("Adjoe-SDKFeatures", "PostInstallRewards");
        map.put("Adjoe-SessionID", str2);
        map.put("Adjoe-IsLimitAdTrackingEnabled", String.valueOf(zBooleanValue));
        map.put("Accept-Encoding", "gzip");
    }

    public static void a(c1 c1Var, Context context, a6 a6Var, int i2, boolean z, String str) {
        int i3;
        c1Var.getClass();
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("init response");
        logDebug.withData(io.adjoe.sdk.internal.o.a("initResponse", a6Var));
        LogTag logTag = n;
        logDebug.withTag(logTag);
        logDebug.log();
        c1Var.g.a("w", Boolean.FALSE);
        JoeLogger.Log logTrace = ((JoeLogger) lazy.getValue()).trace("Comparing the External User Id between saved id");
        logTrace.withTag(logTag);
        String string = null;
        logTrace.withData(io.adjoe.sdk.internal.o.a("local", c1Var.g.a("g", String.class, null), "initResponse", a6Var.a));
        logTrace.log();
        if (!Cif.a(a6Var.a)) {
            c1Var.g.a("g", a6Var.a);
        }
        JoeLogger.Log logTrace2 = ((JoeLogger) lazy.getValue()).trace("Comparing the userUUID between saved id");
        logTrace2.withData(io.adjoe.sdk.internal.o.a("local", c1Var.g.a("f", String.class, null), "initResponse", a6Var.b));
        logTrace2.withTag(logTag);
        logTrace2.log();
        if (!Cif.a(a6Var.b)) {
            c1Var.g.a("f", a6Var.b);
        }
        if (a6Var.c) {
            JoeLogger.Log logTrace3 = ((JoeLogger) lazy.getValue()).trace("This user is a new user");
            logTrace3.withTag(logTag);
            logTrace3.log();
        }
        if (a6Var.m) {
            JoeLogger.Log logTrace4 = ((JoeLogger) lazy.getValue()).trace("This user supports pir rewards");
            logTrace4.withTag(logTag);
            logTrace4.log();
        }
        if (!Cif.a(a6Var.n)) {
            te teVar = (te) z3.P.getValue();
            ld ldVar = new ld(ne.a(context), a6Var.n, str);
            teVar.getClass();
            teVar.a.set(ldVar);
        }
        c1Var.g.a("bl", Boolean.valueOf(a6Var.m));
        c1Var.g.a("ad", Boolean.valueOf(a6Var.c));
        c1Var.g.a("ao", Boolean.valueOf(a6Var.d));
        c1Var.g.a("bm", Boolean.valueOf(a6Var.e));
        c1Var.g.a("am", Boolean.valueOf(a6Var.f));
        c1Var.g.a("bb", a6Var.f3040i);
        c1Var.g.a("bc", a6Var.j);
        c1Var.g.a("PlaytimeStudioIntegration", Boolean.valueOf(a6Var.q));
        int i4 = a6Var.p;
        if (i4 != -1) {
            c1Var.g.a("tg", Integer.valueOf(i4));
        }
        if (!Cif.a(a6Var.r)) {
            cf cfVar = c1Var.g;
            String str2 = a6Var.r;
            cfVar.getClass();
            str2.getClass();
            cfVar.a("h", str2);
            c1Var.b = a6Var.r;
        }
        HashMap map = a6Var.w;
        if (map != null) {
            c1Var.f3046i.updateContent(map);
        }
        c1Var.g.a("PermanentFraudStatus", Boolean.valueOf(a6Var.s));
        cf cfVar2 = c1Var.g;
        HashSet hashSet = a6Var.u;
        cfVar2.getClass();
        hashSet.getClass();
        cfVar2.a("CampaignsState", hashSet);
        c1Var.g.a("RewardsConnectExperimentIsNewUser", Boolean.valueOf(a6Var.t));
        c1Var.g.a("aucce", Boolean.valueOf(a6Var.o));
        c1Var.a("config_", a6Var.g);
        String str3 = (String) c1Var.g.a("config_EventsTrackingMap", String.class, "");
        try {
            if (!str3.isEmpty()) {
                JSONArray jSONArray = new JSONArray(str3);
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i5);
                    String strOptString = jSONObject.optString("adjoeEvent", "");
                    String strOptString2 = jSONObject.optString("publisherEvent", "");
                    if (!strOptString.isEmpty() && !strOptString2.isEmpty()) {
                        z4 z4Var = (z4) z3.G.getValue();
                        z4Var.getClass();
                        z4Var.c.put(strOptString, strOptString2);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!z) {
            try {
                JSONObject jSONObject2 = a6Var.v;
                if (jSONObject2 == null) {
                    throw new d1("Permission is not provided", EventTypeExtended.EVENT_TYPE_EXTENDED_NURL_VALUE);
                }
                boolean z2 = jSONObject2.getBoolean("Accepted");
                if (z2) {
                    string = jSONObject2.getString("AcceptanceDate");
                    i3 = jSONObject2.getInt("AcceptanceVersion");
                } else {
                    i3 = 0;
                }
                if (!z2) {
                    c1Var.g.a("i", Boolean.FALSE);
                }
                AdjoeProtectionLibrary.setTosAccepted(context, z2);
                if (z2) {
                    c1Var.g.a("j", string);
                    c1Var.g.a(CampaignEx.JSON_KEY_AD_K, Integer.valueOf(i3));
                }
                if (z2 && io.adjoe.sdk.internal.o.t(context)) {
                    c1Var.g.a("bd", 40502200);
                    c1Var.g.a("be", 0);
                }
            } catch (JSONException e2) {
                throw new d1(EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_VALUE, e2);
            }
        }
        c1Var.g.a("m", Integer.valueOf(f1.a(i2)));
        JSONArray jSONArray2 = a6Var.l;
        if (jSONArray2 != null) {
            c1Var.a("config_bundle_", jSONArray2);
            String str4 = (String) c1Var.g.a("config_bundle_overwriteTexts", String.class, "");
            try {
                if (!str4.isEmpty()) {
                    JSONObject jSONObject3 = new JSONObject(str4);
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject4 = jSONObject3.getJSONObject(next);
                        if (jSONObject4.has("playtime_reward_notification")) {
                            String string2 = jSONObject4.getString("playtime_reward_notification");
                            c1Var.g.a(next + "_playtime_reward_notification", string2);
                        }
                        if (jSONObject4.has("advance_reward_notification")) {
                            String string3 = jSONObject4.getString("advance_reward_notification");
                            c1Var.g.a(next + "_advance_reward_notification", string3);
                        }
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } else {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("No bundle configs in SDK init response");
            logWarn.withTag(n);
            logWarn.log();
        }
        hf hfVar = (hf) z3.O.getValue();
        TelemetryConfig telemetryConfig = a6Var.y;
        if (telemetryConfig == null) {
            hfVar.getClass();
        } else {
            hfVar.a.trySetObject("telemetry_config", telemetryConfig, (Class<TelemetryConfig>) TelemetryConfig.class, false);
            hfVar.b = telemetryConfig;
        }
    }

    public final void b(Context context) throws PlaytimeException {
        try {
            a(context);
            cf cfVar = this.g;
            cfVar.getClass();
            if (!cfVar.a.get("config_EnableEngageNotification", false)) {
                JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Skipping PIR Engagement Suppression Check, Engagement Notifications are disabled");
                logTrace.withTag(n);
                logTrace.log();
            } else {
                if (!((Boolean) this.g.a("bl", Boolean.class, Boolean.FALSE)).booleanValue()) {
                    JoeLogger.Log logTrace2 = ((JoeLogger) e7.a.getValue()).trace("Skipping PIR Engagement Suppression Check, PIR Disabled for SDK");
                    logTrace2.withTag(n);
                    logTrace2.log();
                    return;
                }
                String str = (String) this.g.a("f", String.class, null);
                String str2 = this.b;
                String str3 = this.c;
                StringBuilder sbO = dv9.o("v2/reward/advance/sdk/", str2, "/user/", str, "/device/");
                sbO.append(str3);
                sbO.append("/engagement");
                a(new w5("GET", "https://prod.adjoe.zone/".concat(sbO.toString()), a(context, (r5) null), null), true, (g1) new l0(context));
            }
        } catch (q8 e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception when getting PIR Engagement Suppression list");
            logWarn.withTag(n);
            logWarn.withError(e);
            logWarn.log();
        }
    }

    public final void c(Context context) throws PlaytimeException {
        try {
            a(context);
            cf cfVar = this.g;
            cfVar.getClass();
            if (!cfVar.a.get("config_EnableProgressNotification", true)) {
                JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Skipping progress check, Progress Notifications are disabled");
                logTrace.withTag(n);
                logTrace.log();
                return;
            }
            String str = (String) this.g.a("f", String.class, null);
            String str2 = this.b;
            String str3 = this.c;
            StringBuilder sbO = dv9.o("v2/reward/advance/sdk/", str2, "/user/", str, "/device/");
            sbO.append(str3);
            sbO.append("/progress");
            a(new w5("GET", "https://prod.adjoe.zone/".concat(sbO.toString()), a(context, (r5) null), null), true, (g1) new k0(this, context));
        } catch (q8 e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception when getting PIR Rewards");
            logWarn.withError(e);
            logWarn.withTag(n);
            logWarn.log();
        }
    }

    public final void d(Context context) throws PlaytimeException, InterruptedException {
        try {
            a(context);
            String str = (String) this.g.a("f", String.class, null);
            if (io.adjoe.sdk.internal.o.t(context)) {
                int i2 = 0;
                if (((Integer) this.g.a("l", Integer.class, 0)).intValue() != 0) {
                    return;
                }
                try {
                    UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
                    PackageManager packageManager = context.getPackageManager();
                    if (usageStatsManager == null) {
                        throw PlaytimeException.Errors.USAGE_PERMISSION_NOT_GIVEN.m669getThrowable();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Map<String, UsageStats> mapQueryAndAggregateUsageStats = usageStatsManager.queryAndAggregateUsageStats(jCurrentTimeMillis - 31536000000L, jCurrentTimeMillis);
                    if (mapQueryAndAggregateUsageStats == null) {
                        throw PlaytimeException.Errors.USAGE_PERMISSION_NOT_GIVEN.m669getThrowable();
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, UsageStats> entry : mapQueryAndAggregateUsageStats.entrySet()) {
                        arrayList.add(new zf(entry.getKey(), entry.getValue().getTotalTimeInForeground() / 1000, gf.a(packageManager, entry.getKey(), false)));
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("Platform", "android");
                    JSONArray jSONArray = new JSONArray();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        zf zfVar = (zf) obj;
                        zfVar.getClass();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("AppID", zfVar.a);
                        jSONObject2.put("SecondsCum", zfVar.b);
                        jSONObject2.put("IsSystemApp", zfVar.c);
                        jSONArray.put(jSONObject2);
                    }
                    jSONObject.put("userAppsUsageHistory", jSONArray);
                    String str2 = this.c;
                    String str3 = this.b;
                    StringBuilder sbO = dv9.o("v1/user/", str, "/device/", str2, "/sdk/");
                    sbO.append(str3);
                    sbO.append("/usage_history");
                    String strConcat = "https://prod.adjoe.zone/".concat(sbO.toString());
                    HashMap mapA = a(context, (r5) null);
                    String string = jSONObject.toString();
                    w5 w5Var = new w5("POST", strConcat, mapA, null);
                    w5Var.c = string;
                    b(w5Var, true, new y0(this));
                } catch (JSONException e) {
                    throw new d1(811, "Failed to build request body", e);
                }
            }
        } catch (q8 e2) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Cannot make backend request.");
            logWarn.withError(e2);
            logWarn.withTag(n);
            logWarn.log();
            throw e2;
        }
    }

    public final void a(w5 w5Var, boolean z, g1 g1Var) {
        String strReplaceFirst = w5Var.b;
        if (!strReplaceFirst.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
            if (strReplaceFirst.startsWith("/")) {
                strReplaceFirst = strReplaceFirst.replaceFirst("/", "");
            }
            w5Var.b = jl5.h("https://prod.adjoe.zone/", strReplaceFirst);
        }
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("HTTP GET");
        logDebug.withTag(n);
        logDebug.withData("endpoint", w5Var.b);
        logDebug.withData("queryParams", w5Var.e);
        logDebug.log();
        c(w5Var, z, g1Var);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0216  */
    /* JADX WARN: Code duplicated, block: B:61:0x0219  */
    /* JADX WARN: Code duplicated, block: B:64:0x023c  */
    public final void a(Context context, PlaytimeOptions playtimeOptions, boolean z, boolean z2, InitType initType) throws InterruptedException {
        boolean z3;
        j6 j6Var;
        String strConcat;
        boolean z4;
        q5 q5Var;
        w5 w5Var;
        Point pointM = io.adjoe.sdk.internal.o.m(context);
        if (z2) {
            cf cfVar = this.g;
            cfVar.getClass();
            String[] strArr = {"g", "f", "PlaytimeStudioIntegration", "i", "j", CampaignEx.JSON_KEY_AD_K};
            for (int i2 = 0; i2 < 6; i2++) {
                cfVar.a.remove(strArr[i2]);
            }
        }
        boolean zBooleanValue = ((Boolean) this.g.a("i", Boolean.class, Boolean.FALSE)).booleanValue();
        String str = (String) this.g.a("j", String.class, null);
        int iIntValue = ((Integer) this.g.a(CampaignEx.JSON_KEY_AD_K, Integer.class, 0)).intValue();
        String str2 = (String) this.g.a("g", String.class, null);
        String str3 = (String) this.g.a("f", String.class, null);
        boolean z5 = z | ((((long) ((Integer) this.g.a("bd", Integer.class, -1)).intValue()) == 40502200 && ((Integer) this.g.a("be", Integer.class, -1)).intValue() == 0) ? false : true);
        j6 j6Var2 = new j6();
        if (!Cif.a(this.c) && !"error_reading".equals(this.c)) {
            try {
                String str4 = pointM.x + "x" + pointM.y;
                String str5 = playtimeOptions.userId;
                String str6 = Cif.a(str5) ? !Cif.a(str2) ? str2 : null : str5;
                if (!Cif.a(str5) && !str5.equals(str2)) {
                    this.g.a("g", str5);
                }
                z5 z5Var = new z5(context, this.b, str4, this.d, this.c, str6, zBooleanValue);
                z5Var.C = playtimeOptions.getExtensions();
                PlaytimeUserProfile playtimeUserProfile = playtimeOptions.userProfile;
                if (playtimeUserProfile != null) {
                    Date birthday = playtimeUserProfile.getBirthday();
                    String strA = "0001-01-01T00:00:00Z";
                    if (birthday != null) {
                        long time = birthday.getTime();
                        if (time > 0) {
                            strA = io.adjoe.sdk.internal.o.a(time);
                        }
                    }
                    String backendGender = playtimeUserProfile.getBackendGender();
                    z5Var.A = true;
                    z5Var.s = backendGender;
                    z5Var.t = strA;
                }
                if (zBooleanValue) {
                    z3 = z5;
                    j6Var = j6Var2;
                    j6Var.a(context, z3);
                } else {
                    z3 = z5;
                    j6Var = j6Var2;
                }
                if (zBooleanValue) {
                    String str7 = this.c;
                    String strB = j6Var.b(context);
                    z5Var.B = true;
                    z5Var.u = str7;
                    z5Var.v = str;
                    z5Var.w = iIntValue;
                    z5Var.x = true;
                    z5Var.y = strB;
                    z5Var.z = z3;
                }
                JSONObject jSONObjectA = z5Var.a();
                if (str3 != null) {
                    String str8 = this.b;
                    if (zBooleanValue) {
                        String str9 = this.c;
                        StringBuilder sbO = dv9.o("v2/sdk/", str8, "/user/", str3, "/device/");
                        sbO.append(str9);
                        strConcat = "https://prod.adjoe.zone/".concat(sbO.toString());
                        z4 = true;
                    } else {
                        String str10 = this.d;
                        StringBuilder sbO2 = dv9.o("v1/sdk/", str8, "/user/", str3, "/devicehash/");
                        sbO2.append(str10);
                        strConcat = "https://prod.adjoe.zone/".concat(sbO2.toString());
                    }
                    HashMap mapB = w.b(playtimeOptions.getParams());
                    mapB.put("bundle-version", String.valueOf(((Integer) ((cf) z3.Z.getValue()).a("n", Integer.class, 0)).intValue()));
                    Playtime playtime = Playtime.INSTANCE;
                    mapB.put("sdk-version", String.valueOf(40502200));
                    if (io.adjoe.sdk.internal.o.q(context)) {
                        q5Var = q5.ADVANCED;
                    } else {
                        q5Var = q5.INITIALIZATION;
                    }
                    HashMap mapA = a(context, new r5(q5Var));
                    mapA.put("Adjoe-InitType", initType.getType());
                    String string = jSONObjectA.toString();
                    w5Var = new w5("POST", strConcat, mapA, mapB);
                    w5Var.c = string;
                    if (zBooleanValue) {
                        w5Var.d.put("content-encoding", "gzip");
                    }
                    b(w5Var, false, new s0(this, context, playtimeOptions, j6Var, z4));
                    return;
                }
                String str11 = this.b;
                if (zBooleanValue) {
                    strConcat = "https://prod.adjoe.zone/".concat("v1/sdk/" + str11 + "/device/" + this.c);
                } else {
                    strConcat = "https://prod.adjoe.zone/".concat("v1/sdk/" + str11 + "/devicehash/" + this.d);
                }
                z4 = false;
                HashMap mapB2 = w.b(playtimeOptions.getParams());
                mapB2.put("bundle-version", String.valueOf(((Integer) ((cf) z3.Z.getValue()).a("n", Integer.class, 0)).intValue()));
                Playtime playtime2 = Playtime.INSTANCE;
                mapB2.put("sdk-version", String.valueOf(40502200));
                if (io.adjoe.sdk.internal.o.q(context)) {
                    q5Var = q5.ADVANCED;
                } else {
                    q5Var = q5.INITIALIZATION;
                }
                HashMap mapA2 = a(context, new r5(q5Var));
                mapA2.put("Adjoe-InitType", initType.getType());
                String string2 = jSONObjectA.toString();
                w5Var = new w5("POST", strConcat, mapA2, mapB2);
                w5Var.c = string2;
                if (zBooleanValue) {
                    w5Var.d.put("content-encoding", "gzip");
                }
                b(w5Var, false, new s0(this, context, playtimeOptions, j6Var, z4));
                return;
            } catch (JSONException e) {
                throw new d1(EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_VALUE, "Failed to build the request body", e);
            }
        }
        throw new d1("Device Error.", EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE);
    }

    public final void c(w5 w5Var, boolean z, g1 g1Var) {
        fd fdVarC;
        t tVar = new t(w5Var, z, g1Var);
        eya eyaVar = new eya(this, 14);
        int i2 = 0;
        if (z) {
            q.a(w5Var, new r(tVar, 0, eyaVar));
            return;
        }
        do {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Retry for network request");
            logDebug.withTag(n);
            logDebug.withData(io.adjoe.sdk.internal.o.a("endpoint", tVar.a.b, "retryCount", Integer.valueOf(i2)));
            logDebug.log();
            fdVarC = q.c(tVar.a);
            if (!fdVarC.a()) {
                i2++;
            }
            if (!t.a(tVar.a, fdVarC)) {
                break;
            }
        } while (i2 < (fdVarC.a == 425 ? 1 : 3));
        ((c1) eyaVar.b).a(fdVarC, tVar.b);
    }

    public final void b(w5 w5Var, boolean z, g1 g1Var) {
        String strReplaceFirst = w5Var.b;
        if (!strReplaceFirst.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
            if (strReplaceFirst.startsWith("/")) {
                strReplaceFirst = strReplaceFirst.replaceFirst("/", "");
            }
            w5Var.b = jl5.h("https://prod.adjoe.zone/", strReplaceFirst);
        }
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("HTTP POST");
        logDebug.withData("endpoint", w5Var.b);
        logDebug.withData(TtmlNode.TAG_BODY, w5Var.c);
        logDebug.withTag(n);
        logDebug.log();
        w5Var.d.put("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        c(w5Var, z, g1Var);
    }

    public final void a(PlaytimeOptions playtimeOptions, boolean z) throws InterruptedException {
        q5 q5Var;
        Context contextA = z3.a();
        Point pointM = io.adjoe.sdk.internal.o.m(contextA);
        if (!Cif.a(this.c) && !"error_reading".equals(this.c)) {
            if (z) {
                cf cfVar = this.g;
                cfVar.getClass();
                String[] strArr = {"g", "f", "PlaytimeStudioIntegration", "i", "j", CampaignEx.JSON_KEY_AD_K};
                for (int i2 = 0; i2 < 6; i2++) {
                    cfVar.a.remove(strArr[i2]);
                }
            }
            String str = (String) this.g.a("g", String.class, null);
            try {
                String str2 = pointM.x + "x" + pointM.y;
                String str3 = playtimeOptions.userId;
                String str4 = Cif.a(str3) ? !Cif.a(str) ? str : null : str3;
                if (!Cif.a(str3) && !str3.equals(str)) {
                    this.g.a("g", str3);
                }
                z5 z5Var = new z5(contextA, this.b, str2, this.d, null, str4, false);
                z5Var.C = playtimeOptions.getExtensions();
                PlaytimeUserProfile playtimeUserProfile = playtimeOptions.userProfile;
                if (playtimeUserProfile != null) {
                    Date birthday = playtimeUserProfile.getBirthday();
                    String strA = "0001-01-01T00:00:00Z";
                    if (birthday != null) {
                        long time = birthday.getTime();
                        if (time > 0) {
                            strA = io.adjoe.sdk.internal.o.a(time);
                        }
                    }
                    String backendGender = playtimeUserProfile.getBackendGender();
                    z5Var.A = true;
                    z5Var.s = backendGender;
                    z5Var.t = strA;
                }
                JSONObject jSONObjectA = z5Var.a();
                String strConcat = "https://prod.adjoe.zone/".concat("v1/sdk/init");
                HashMap mapB = w.b(playtimeOptions.getParams());
                mapB.put("bundle-version", String.valueOf(((Integer) ((cf) z3.Z.getValue()).a("n", Integer.class, 0)).intValue()));
                Playtime playtime = Playtime.INSTANCE;
                mapB.put("sdk-version", String.valueOf(40502200));
                if (io.adjoe.sdk.internal.o.q(contextA)) {
                    q5Var = q5.ADVANCED;
                } else {
                    q5Var = q5.INITIALIZATION;
                }
                HashMap mapA = a(contextA, new r5(q5Var));
                mapA.put("Adjoe-InitType", InitType.AUTO.getType());
                String string = jSONObjectA.toString();
                w5 w5Var = new w5("POST", strConcat, mapA, mapB);
                w5Var.c = string;
                b(w5Var, false, new t0(this, contextA, playtimeOptions));
                return;
            } catch (JSONException e) {
                throw new d1(EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_VALUE, "Failed to build the request body", e);
            }
        }
        throw new d1("Device Error.", EventTypeExtended.EVENT_TYPE_EXTENDED_BURL_VALUE);
    }

    public static void a(c1 c1Var, Context context, a6 a6Var) {
        boolean zBooleanValue = ((Boolean) c1Var.g.a("config_UseHostedBundle", Boolean.class, Boolean.FALSE)).booleanValue();
        if (!a6Var.k.isEmpty() && zBooleanValue) {
            c1Var.g.a(CampaignEx.JSON_KEY_AD_AL, a6Var.k);
            ((z4) z3.G.getValue()).a(context, new c9("used_hosted_bundle", d9.PUBLISHER));
            return;
        }
        if (a6Var.f3039h && !a6Var.x.isEmpty()) {
            ArrayList arrayList = a6Var.x;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                p1 p1Var = (p1) obj;
                if (!p1Var.a.isEmpty()) {
                    try {
                        c1Var.a(context, p1Var.a, p1Var.b, p1Var.c);
                        z4 z4Var = (z4) z3.G.getValue();
                        c9 c9Var = new c9("used_downloaded_bundle", d9.PUBLISHER);
                        z4Var.getClass();
                        z4Var.a(context, c9Var, null);
                    } catch (Exception e) {
                        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception while downloading JS Bundle");
                        logWarn.withError(e);
                        logWarn.withTag(n);
                        logWarn.log();
                        throw new d1(822, "Exception while downloading JS Bundle", e);
                    }
                }
            }
            return;
        }
        JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("No bundles in SDK init response");
        logWarn2.withTag(n);
        logWarn2.log();
    }

    public final void a(String str, JSONArray jSONArray) {
        try {
            for (String str2 : this.g.a.getAllKeys()) {
                if (str2.startsWith(str)) {
                    cf cfVar = this.g;
                    cfVar.getClass();
                    cfVar.a.remove(str2);
                }
            }
            if (jSONArray != null && jSONArray.length() != 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String string = jSONObject.getString("Name");
                    Object obj = jSONObject.get("Value");
                    String str3 = str + string;
                    if (obj instanceof Integer) {
                        this.g.a(str3, obj);
                    } else if (obj instanceof Long) {
                        this.g.a(str3, obj);
                    } else if (obj instanceof Double) {
                        this.g.a(str3, obj);
                    } else if (obj instanceof String) {
                        this.g.a(str3, obj);
                    } else if (obj instanceof Boolean) {
                        this.g.a(str3, obj);
                    }
                }
            }
        } catch (JSONException e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("JSONException");
            logWarn.withError(e);
            logWarn.withTag(n);
            logWarn.log();
        }
    }

    public final void a(Context context, c9 c9Var, r5 r5Var) throws PlaytimeNotInitializedException, InterruptedException {
        String str;
        Context applicationContext = context.getApplicationContext();
        String str2 = (String) this.g.a("f", String.class, null);
        if (str2 != null && (str = this.b) != null && !str.isEmpty()) {
            HashMap mapB = w.b(c9Var.e);
            Map map = c9Var.d;
            Map map2 = c9Var.c;
            try {
                String str3 = c9Var.a;
                String lowerCase = c9Var.b.toString().toLowerCase();
                String str4 = this.f;
                String strL = io.adjoe.sdk.internal.o.l(applicationContext);
                if ("unknown".equals(strL)) {
                    strL = io.adjoe.sdk.internal.o.h(applicationContext);
                }
                a5 a5Var = new a5(str3, lowerCase, str4, strL, applicationContext.getPackageName(), c9Var.f);
                a5Var.f3037h = map;
                a5Var.j = map2;
                JSONObject jSONObjectA = a5Var.a();
                String str5 = ((Boolean) this.g.a("i", Boolean.class, Boolean.FALSE)).booleanValue() ? this.c : this.d;
                String str6 = this.b;
                StringBuilder sbO = dv9.o("v1/user/", str2, "/device/", str5, "/sdk/");
                sbO.append(str6);
                sbO.append("/event");
                String strConcat = "https://prod.adjoe.zone/".concat(sbO.toString());
                HashMap mapA = a(applicationContext, r5Var);
                String string = jSONObjectA.toString();
                w5 w5Var = new w5("POST", strConcat, mapA, mapB);
                w5Var.c = string;
                try {
                    b(w5Var, true, new g1());
                    return;
                } catch (Exception e) {
                    qub.r(((JoeLogger) e7.a.getValue()).error("Event Error"), new LogTag[]{n}, e);
                    return;
                }
            } catch (JSONException e2) {
                throw new d1(810, "Failed to build the request body", e2);
            }
        }
        throw PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable();
    }

    public final void a(Context context, PlaytimeParams playtimeParams, r5 r5Var, w8 w8Var) throws PlaytimeException {
        try {
            boolean zT = io.adjoe.sdk.internal.o.t(context);
            a(context);
            String str = (String) this.g.a("f", String.class, null);
            cf cfVar = this.g;
            Boolean bool = Boolean.FALSE;
            if (!(((Boolean) cfVar.a("ao", Boolean.class, bool)).booleanValue() || (((Boolean) this.g.a("bl", Boolean.class, bool)).booleanValue() && ((Boolean) this.g.a("bm", Boolean.class, bool)).booleanValue()) || !fe.b.a(context).c().isEmpty())) {
                w8Var.a(new x5("request blocked due to no available Campaigns", 820));
                return;
            }
            String str2 = this.c;
            String str3 = this.b;
            String language = Locale.getDefault().getLanguage();
            StringBuilder sbO = dv9.o("v2/campaign-distribution/user/", str, "/device/", str2, "/sdk/");
            sbO.append(str3);
            sbO.append("/");
            sbO.append(language);
            a(new w5("GET", "https://prod.adjoe.zone/".concat(sbO.toString()), a(context, r5Var), a(playtimeParams, Boolean.valueOf(zT), bool)), true, (g1) w8Var);
        } catch (q8 e) {
            w8Var.a(new x5(e));
        }
    }

    public final HashMap a(PlaytimeParams playtimeParams, Boolean bool, Boolean bool2) {
        HashMap mapB = w.b(playtimeParams);
        mapB.put("usage_access_allowed", String.valueOf(bool));
        mapB.put("internal", String.valueOf(bool2));
        if (this.l.a.get("config_UsePendingInstalls", false)) {
            mapB.put("filter", "available");
        }
        return mapB;
    }

    public final void a(Context context, FrameLayout frameLayout) throws PlaytimeException {
        try {
            a(context);
            if (!bd.a()) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("doGetAutoClickCampaigns called on non-main process.");
                logWarn.withTag(n);
                logWarn.log();
                return;
            }
            String str = (String) this.g.a("f", String.class, null);
            boolean z = ((Boolean) this.g.a("ao", Boolean.class, Boolean.FALSE)).booleanValue() || !fe.b.a(context).c().isEmpty();
            if (frameLayout == null || !z) {
                return;
            }
            String str2 = this.c;
            String str3 = this.b;
            String language = Locale.getDefault().getLanguage();
            StringBuilder sbO = dv9.o("v1/campaign-distribution/auto/user/", str, "/device/", str2, "/sdk/");
            sbO.append(str3);
            sbO.append("/");
            sbO.append(language);
            String strConcat = "https://prod.adjoe.zone/".concat(sbO.toString());
            r5 r5Var = new r5(q5.ADVANCED);
            a(new w5("GET", strConcat, a(context, r5Var), null), true, (g1) new v0(this, context, r5Var, frameLayout));
        } catch (q8 e) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Cannot make backend request.");
            logWarn2.withError(e);
            logWarn2.withTag(n);
            logWarn2.log();
        }
    }

    public final void a(Context context, r5 r5Var, PlaytimeCampaignListener playtimeCampaignListener) throws PlaytimeException {
        try {
            a(context);
            String str = (String) this.g.a("f", String.class, null);
            String str2 = this.b;
            String str3 = this.c;
            StringBuilder sbO = dv9.o("v1/reward/offerwall/sdk/", str2, "/user/", str, "/device/");
            sbO.append(str3);
            String strConcat = "https://prod.adjoe.zone/".concat(sbO.toString());
            HashMap map = new HashMap();
            if (this.l.a.get("config_UsePendingInstalls", false)) {
                map.put("include=cpa&include", "clicked");
            } else {
                map.put("include", "cpa");
            }
            a(new w5("GET", strConcat, a(context, r5Var), map), true, (g1) new w0(this, playtimeCampaignListener, context));
        } catch (q8 e) {
            if (playtimeCampaignListener != null) {
                playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(e));
            }
        }
    }

    public final void a(Context context, u uVar, Collection collection) throws PlaytimeException, InterruptedException {
        String str;
        g7 g7Var;
        try {
            a(context);
            String str2 = "list of installed apps is empty";
            if (!collection.isEmpty()) {
                String str3 = (String) this.g.a("f", String.class, null);
                try {
                    PackageManager packageManager = context.getPackageManager();
                    fe feVarA = fe.b.a(context);
                    Map mapD = feVarA.d();
                    JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Found partner apps");
                    logTrace.withData("count", Integer.valueOf(mapD.size()));
                    logTrace.withTag(n);
                    logTrace.log();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        h0 h0Var = (h0) it.next();
                        String str4 = h0Var.a;
                        String str5 = str2;
                        long j = h0Var.b;
                        String strA = io.adjoe.sdk.internal.o.a(j);
                        String strB = io.adjoe.sdk.internal.o.b();
                        if (!Cif.a(str4, strA) && Cif.b(str4)) {
                            if (mapD.get(str4) == null) {
                                str = strA;
                                if (h0Var.b != 0 || (h0Var.c & 2) == 0 || h0Var.d != 0) {
                                }
                            } else {
                                str = strA;
                            }
                            dg dgVar = new dg(str4, j, str, strB);
                            if (mapD.containsKey(str4) && (g7Var = (g7) mapD.get(str4)) != null) {
                                String str6 = g7Var.f;
                                String str7 = g7Var.g;
                                dgVar.e = str6;
                                dgVar.f = str7;
                                dgVar.g = "offerwall";
                            }
                            try {
                                boolean z = packageManager.getLaunchIntentForPackage(str4) != null;
                                dgVar.f3048i = z;
                                String strB2 = "unknown";
                                dgVar.f3047h = z ? io.adjoe.sdk.internal.o.a(packageManager, str4) : "unknown";
                                if (z) {
                                    strB2 = io.adjoe.sdk.internal.o.b(packageManager, str4);
                                    feVarA.a(str4, strB2);
                                }
                                dgVar.k = strB2;
                            } catch (IllegalArgumentException unused) {
                                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Package not found");
                                logDebug.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, str4);
                                logDebug.withTag(n);
                                logDebug.log();
                            }
                            dgVar.j = (h0Var.c & 4) != 0;
                            arrayList.add(dgVar);
                        }
                        str2 = str5;
                    }
                    String str8 = str2;
                    if (!arrayList.isEmpty()) {
                        JSONObject jSONObjectA = new eg(arrayList).a();
                        String str9 = this.c;
                        String str10 = this.b;
                        StringBuilder sbO = dv9.o("v1/user/", str3, "/device/", str9, "/sdk/");
                        sbO.append(str10);
                        sbO.append("/applist");
                        String strConcat = "https://prod.adjoe.zone/".concat(sbO.toString());
                        c9 c9Var = new c9("send_device_apps", d9.SYSTEM);
                        z4 z4Var = (z4) z3.G.getValue();
                        z4Var.getClass();
                        z4Var.a(context, c9Var, null);
                        HashMap mapA = a(context, (r5) null);
                        String string = jSONObjectA.toString();
                        w5 w5Var = new w5("POST", strConcat, mapA, null);
                        w5Var.c = string;
                        w5Var.d.put("content-encoding", "gzip");
                        b(w5Var, false, new z0(context, uVar, collection));
                        return;
                    }
                    JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Not sending app list: no apps remaining after filtering");
                    logDebug2.withTag(n);
                    logDebug2.log();
                    uVar.a(new x5(str8, 823));
                    throw null;
                } catch (JSONException e) {
                    throw new d1(812, "Failed to build the request body", e);
                }
            }
            JoeLogger.Log logDebug3 = ((JoeLogger) e7.a.getValue()).debug("Not sending app list");
            logDebug3.withData("reason", "list of installed apps is empty");
            logDebug3.withTag(n);
            logDebug3.log();
            uVar.a(new x5("list of installed apps is empty", 823));
            throw null;
        } catch (q8 e2) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Cannot make backend request.");
            logWarn.withError(e2);
            logWarn.withTag(n);
            logWarn.log();
            uVar.a(new x5(e2));
            throw null;
        }
    }

    public final void a(Context context, ig igVar) throws PlaytimeException {
        try {
            a(context);
            String str = (String) this.g.a("f", String.class, null);
            String str2 = this.c;
            String str3 = this.b;
            StringBuilder sbO = dv9.o("v1/user/", str, "/device/", str2, "/sdk/");
            sbO.append(str3);
            sbO.append("/usage");
            a(new w5("GET", "https://prod.adjoe.zone/".concat(sbO.toString()), a(context, (r5) null), null), false, (g1) igVar);
        } catch (q8 e) {
            igVar.a(new x5(e));
        }
    }

    public final void a(Context context, PlaytimeRewardListener playtimeRewardListener) throws PlaytimeException {
        try {
            a(context);
            String str = (String) this.g.a("f", String.class, null);
            String str2 = this.b;
            String str3 = this.c;
            StringBuilder sbO = dv9.o("v1/reward/offerwall/sdk/", str2, "/user/", str, "/device/");
            sbO.append(str3);
            a(new w5("GET", "https://prod.adjoe.zone/".concat(sbO.toString()), a(context, new r5(q5.ADVANCED)), null), true, (g1) new b1(playtimeRewardListener));
        } catch (q8 e) {
            if (playtimeRewardListener != null) {
                playtimeRewardListener.onUserReceivesRewardError(new PlaytimeRewardResponseError(e));
            }
        }
    }

    public final void a(Context context, PlaytimePayoutListener playtimePayoutListener) throws PlaytimeException, InterruptedException {
        String str = (String) this.g.a("f", String.class, null);
        boolean zBooleanValue = ((Boolean) this.g.a("i", Boolean.class, Boolean.FALSE)).booleanValue();
        try {
            a(context);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("DeviceID", this.c);
                String str2 = this.b;
                String str3 = this.c;
                StringBuilder sbO = dv9.o("v1/reward/sdk/", str2, "/user/", str, "/device/");
                sbO.append(str3);
                sbO.append("/payout");
                String strConcat = "https://prod.adjoe.zone/".concat(sbO.toString());
                HashMap mapA = a(context, new r5(q5.ADVANCED));
                String string = jSONObject.toString();
                w5 w5Var = new w5("POST", strConcat, mapA, null);
                w5Var.c = string;
                b(w5Var, true, new m0(playtimePayoutListener));
            } catch (JSONException e) {
                throw new d1(815, "Failed to build request body", e);
            }
        } catch (q8 e2) {
            if (playtimePayoutListener != null) {
                playtimePayoutListener.onPayoutError(new PlaytimePayoutError(!zBooleanValue ? 1 : 0, e2));
            }
        }
    }

    public final void a(Context context, String str, String str2, r5 r5Var, g1 g1Var) throws PlaytimeException, InterruptedException {
        try {
            a(context);
            if (str != null && str2 != null) {
                try {
                    String strA = io.adjoe.sdk.internal.o.a(System.currentTimeMillis());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("CreativeSetUUID", str2);
                    jSONObject.put("Timestamp", strA);
                    jSONObject.put("AdFormat", "offerwall");
                    String string = Uri.parse(str).buildUpon().appendQueryParameter("type", "1").toString();
                    HashMap mapA = a(context, r5Var);
                    String string2 = jSONObject.toString();
                    w5 w5Var = new w5("POST", string, mapA, null);
                    w5Var.c = string2;
                    b(w5Var, true, g1Var);
                    return;
                } catch (JSONException e) {
                    throw new d1(818, "Failed to build request body", e);
                }
            }
            g1Var.a(new x5("click url or creative set uuid is null", 824));
        } catch (q8 e2) {
            g1Var.a(new x5(e2));
        }
    }

    public final void a(Context context, io.adjoe.sdk.internal.g gVar, CampaignEngagementType campaignEngagementType, r5 r5Var, g1 g1Var) throws PlaytimeException, InterruptedException {
        try {
            a(context);
            if (gVar.p == null) {
                g1Var.a(new x5("package name " + gVar.getPackageName() + " does not belong to a partner app", 825));
                return;
            }
            try {
                String str = gVar.q;
                String strA = io.adjoe.sdk.internal.o.a(System.currentTimeMillis());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("CreativeSetUUID", str);
                jSONObject.put("Timestamp", strA);
                jSONObject.put("AdFormat", "offerwall");
                String string = Uri.parse(gVar.p).buildUpon().appendQueryParameter("type", MBridgeConstans.ENDCARD_URL_TYPE_PL).appendQueryParameter(CampaignEngagementType.PARAM_NAME, campaignEngagementType.type).toString();
                HashMap mapA = a(context, r5Var);
                String string2 = jSONObject.toString();
                w5 w5Var = new w5("POST", string, mapA, null);
                w5Var.c = string2;
                b(w5Var, true, g1Var);
            } catch (JSONException e) {
                throw new d1(818, "Failed to build request body", e);
            }
        } catch (q8 e2) {
            g1Var.a(new x5(e2));
        }
    }

    public final void a(Context context, String str, r5 r5Var, io.adjoe.sdk.internal.e eVar) throws PlaytimeException, InterruptedException {
        try {
            a(context);
            g7 g7VarC = fe.b.a(context).c(str);
            if (g7VarC == null) {
                eVar.a(new x5(yz0.h("package name ", str, " does not belong to a partner app"), 825));
                return;
            }
            try {
                String str2 = g7VarC.f3051h;
                String strA = io.adjoe.sdk.internal.o.a(System.currentTimeMillis());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("CreativeSetUUID", str2);
                jSONObject.put("Timestamp", strA);
                jSONObject.put("AdFormat", "offerwall");
                String str3 = g7VarC.k;
                HashMap mapA = a(context, r5Var);
                String string = jSONObject.toString();
                w5 w5Var = new w5("POST", str3, mapA, null);
                w5Var.c = string;
                b(w5Var, true, eVar);
            } catch (JSONException e) {
                throw new d1(818, "Failed to build request body", e);
            }
        } catch (q8 e2) {
            eVar.a(new x5(e2));
        }
    }

    public final void a(Context context, String str, d5 d5Var) throws InterruptedException {
        String strConcat = "https://prod.adjoe.zone/".concat("v1/campaign-view/studio-sdk/user/" + ((String) this.g.a("f", String.class, null)) + "/sdk/" + this.b);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Token", str);
            HashMap mapA = a(context, (r5) null);
            String string = jSONObject.toString();
            w5 w5Var = new w5("POST", strConcat, mapA, null);
            w5Var.c = string;
            b(w5Var, true, new p0(d5Var));
        } catch (JSONException e) {
            throw new d1(818, "Failed to build request body", e);
        }
    }

    public final void a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) throws PlaytimeException, InterruptedException {
        q5 q5Var;
        try {
            a(context);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ClickUUID", str2);
                jSONObject.put("AppID", str3);
                jSONObject.put("CampaignUUID", str4);
                jSONObject.put("Reason", str5);
                jSONObject.put("ResolvedURL", str6);
                jSONObject.put("TrackingLink", str7);
                String str8 = (String) this.g.a("f", String.class, null);
                String str9 = this.c;
                String str10 = this.b;
                StringBuilder sbO = dv9.o("v1/failed-campaign-click/targeting-group/", str, "/user/", str8, "/device/");
                sbO.append(str9);
                sbO.append("/sdk/");
                sbO.append(str10);
                String strConcat = "https://prod.adjoe.zone/".concat(sbO.toString());
                if (io.adjoe.sdk.internal.o.q(context)) {
                    q5Var = q5.ADVANCED;
                } else {
                    q5Var = q5.BASIC;
                }
                HashMap mapA = a(context, new r5(q5Var));
                String string = jSONObject.toString();
                w5 w5Var = new w5("POST", strConcat, mapA, null);
                w5Var.c = string;
                b(w5Var, true, new g1());
            } catch (JSONException e) {
                throw new d1(819, "Failed to build request body", e);
            }
        } catch (q8 e2) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Cannot make backend request");
            logWarn.withError(e2);
            logWarn.withTag(n);
            logWarn.log();
        }
    }

    public final void a(Context context, hg hgVar) throws PlaytimeException {
        try {
            a(context);
            String str = (String) this.g.a("f", String.class, null);
            String str2 = this.b;
            String str3 = this.c;
            StringBuilder sbO = dv9.o("v1/reward/offerwall/sdk/", str2, "/user/", str, "/device/");
            sbO.append(str3);
            a(new w5("GET", "https://prod.adjoe.zone/".concat(sbO.toString()), a(context, (r5) null), null), false, (g1) hgVar);
        } catch (q8 e) {
            hgVar.a(new x5(e));
            throw null;
        }
    }

    public final void a(Context context, String str, n1 n1Var) {
        try {
            StringBuilder sb = new StringBuilder("adjoe_icon_");
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            sb.append(System.currentTimeMillis());
            sb.append(".png");
            String string = sb.toString();
            String absolutePath = context.getCacheDir().getAbsolutePath();
            w5 w5Var = new w5("GET", str, this.e, null);
            w5Var.f3066h = false;
            if (w5Var.b.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
                fd fdVarA = q.a(w5Var, absolutePath, string, null);
                if (!fdVarA.a()) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Icon onError:");
                    logWarn.withError(fdVarA.c);
                    logWarn.withTag(n);
                    logWarn.log();
                    n1Var.a(fdVarA.c);
                    return;
                }
                File file = new File(context.getCacheDir(), string);
                if (!file.exists()) {
                    n1Var.a(new x5("No downloaded file found.", 704));
                    return;
                }
                try {
                    byte[] bArrA = o1.a(file);
                    if (!file.delete()) {
                        JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Icon onDownloadComplete: Could not delete downloaded image");
                        logWarn2.withTag(n);
                        logWarn2.log();
                    }
                    if (bArrA != null) {
                        n1Var.b.put(n1Var.c, bArrA);
                    }
                } catch (Exception e) {
                    JoeLogger.Log logWarn3 = ((JoeLogger) e7.a.getValue()).warn("Icon onDownloadComplete: ");
                    logWarn3.withError(e);
                    logWarn3.withTag(n);
                    logWarn3.log();
                    n1Var.a(new x5("Icon is not accessible.", e, 705));
                }
            }
        } catch (Exception e2) {
            JoeLogger.Log logWarn4 = ((JoeLogger) e7.a.getValue()).warn("unhandled error in doDownloadIconData");
            logWarn4.withError(e2);
            logWarn4.withTag(n);
            logWarn4.log();
            n1Var.a(new x5("An error occurred while downloading the icon.", e2, 704));
        }
    }

    public final void a(Context context, String str, int i2, String str2) {
        try {
            w5 w5Var = new w5("GET", str, a(context, (r5) null), null);
            w5Var.f3066h = false;
            String str3 = context.getFilesDir().getAbsolutePath() + "/adjoe/ow";
            q0 q0Var = new q0(this, context);
            this.g.a("ba", Boolean.TRUE);
            fd fdVarA = q.a(w5Var, str3, "ow.zip", q0Var);
            if (fdVarA.a()) {
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Bundle download complete. Unzipping now.");
                logDebug.withTag(n);
                logDebug.log();
                wg.a(context, i2, str2);
                this.g.a("ba", Boolean.FALSE);
                return;
            }
            x5 x5Var = fdVarA.c;
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received error");
            logWarn.withData("code", Integer.valueOf(fdVarA.a));
            logWarn.withError(x5Var);
            logWarn.withTag(n);
            logWarn.log();
            throw new d1(822, "Exception while downloading JS Bundle", x5Var);
        } catch (Exception e) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Received error");
            logError.withData("message", e.getMessage());
            logError.withError(e);
            logError.withTag(n);
            logError.log();
            this.g.a("ba", Boolean.FALSE);
            throw new d1(822, "Exception while downloading JS Bundle", e);
        }
    }

    public final void a(fd fdVar, g1 g1Var) {
        if (fdVar.a()) {
            String str = fdVar.b;
            if (str == null) {
                x5 x5Var = fdVar.c;
                int i2 = x5Var != null ? x5Var.a : 0;
                g1Var.a(x5Var);
                throw new d1(i2, "result == null", x5Var);
            }
            try {
                if (str.startsWith("{")) {
                    g1Var.a(new JSONObject(str));
                    return;
                } else if (str.startsWith("[")) {
                    g1Var.a(new JSONArray(str));
                    return;
                } else {
                    g1Var.a(str);
                    return;
                }
            } catch (JSONException e) {
                x5 x5Var2 = new x5("Error parsing JSON response ".concat(str), e, EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_LOSS_VALUE);
                g1Var.a(x5Var2);
                throw new d1(EventTypeExtended.EVENT_TYPE_EXTENDED_CUSTOM_LOSS_VALUE, x5Var2);
            }
        }
        g1Var.a(fdVar.c);
    }

    public final HashMap a(Context context, r5 r5Var) throws InterruptedException {
        String str;
        Context applicationContext = context.getApplicationContext();
        HashMap map = new HashMap(this.e);
        String str2 = (String) this.g.a("f", String.class, null);
        String str3 = (String) this.g.a("g", String.class, null);
        boolean zBooleanValue = ((Boolean) this.g.a("i", Boolean.class, Boolean.FALSE)).booleanValue();
        String str4 = (String) this.g.a("bb", String.class, null);
        String str5 = (String) this.g.a("bc", String.class, null);
        String strA = ge.a();
        map.put("Adjoe-Request-ID", UUID.randomUUID().toString());
        if (zBooleanValue && (str = this.c) != null) {
            map.put("Adjoe-DeviceID", str);
        }
        if (str2 != null) {
            map.put("Adjoe-UserUUID", str2);
        }
        if (str3 != null) {
            map.put("Adjoe-ExternalUserID", str3);
        }
        if (str4 != null) {
            map.put("Adjoe-Gender", str4);
        }
        if (str5 != null) {
            map.put("Adjoe-DayOfBirth", str5);
        }
        if (r5Var != null) {
            map.put("Adjoe-IntegrationType", r5Var.a.a);
        }
        map.put("Adjoe-ConnectionType", io.adjoe.sdk.internal.o.g(applicationContext));
        map.put("Adjoe-Locale", io.adjoe.sdk.internal.o.b(applicationContext));
        map.put("Adjoe-DeviceMarketingName", Build.BRAND + " " + Build.MODEL);
        if (!TextUtils.isEmpty(strA)) {
            map.put("Adjoe-SDKWrapper", strA);
        }
        String str6 = (String) this.g.a("AJDOE_BROWSER_USER_AGENT", String.class, null);
        if (str6 == null || str6.isEmpty()) {
            ug ugVar = this.k;
            String str7 = ugVar.a;
            if (str7 == null || str7.length() == 0) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ((JoExecutorScope) g9.a.getValue()).ui(new tg(ugVar, countDownLatch));
                countDownLatch.await();
                str6 = ugVar.a;
            } else {
                str6 = ugVar.a;
            }
            if (str6 != null) {
                cf cfVar = this.g;
                cfVar.getClass();
                cfVar.a("AJDOE_BROWSER_USER_AGENT", str6);
            }
        }
        if (str6 != null && !str6.isEmpty()) {
            map.put("Adjoe-BrowserUserAgent", str6);
        }
        String str8 = (String) this.g.a("ADJOE_APP_SET_IO", String.class, null);
        if (str8 != null && !str8.isEmpty()) {
            map.put("Adjoe-AppSetID", str8);
        }
        String str9 = (String) this.g.a("ADJOE_APP_SET_SCOPE", String.class, null);
        if (str9 != null && !str9.isEmpty()) {
            map.put("Adjoe-AppSetScope", str9);
        }
        map.put("Adjoe-Platform", "android");
        Playtime playtime = Playtime.INSTANCE;
        map.put("Adjoe-SDKVersionName", "4.5.2");
        String str10 = Build.VERSION.RELEASE;
        str10.getClass();
        map.put("Adjoe-OSVersion", str10);
        r6 r6Var = this.j;
        t6 t6Var = r6Var.a;
        t6Var.getClass();
        Bundle bundle = (Bundle) t6Var.b.getValue();
        boolean z = bundle != null ? bundle.getBoolean("io.adjoe.Playtime.AUTO_INIT_ENABLED", true) : true;
        t6 t6Var2 = r6Var.a;
        t6Var2.getClass();
        Bundle bundle2 = (Bundle) t6Var2.b.getValue();
        map.put("Adjoe-AutoInit", String.valueOf(z && !(bundle2 != null ? bundle2.getBoolean("io.adjoe.Playtime.DISABLE_SDK_WARM_UP", false) : false)));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str11 = (String) entry.getValue();
            if (str11 == null || str11.isEmpty()) {
                it.remove();
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("getRequestHeaders: Found Null/Empty Request Header");
                logWarn.withData("headerKey", entry.getKey());
                logWarn.withTag(n);
                logWarn.log();
            }
        }
        String strI = io.adjoe.sdk.internal.o.i(applicationContext);
        String strH = io.adjoe.sdk.internal.o.h(applicationContext);
        String strL = io.adjoe.sdk.internal.o.l(applicationContext);
        String strJ = io.adjoe.sdk.internal.o.j(applicationContext);
        String strN = io.adjoe.sdk.internal.o.n(applicationContext);
        int iF = io.adjoe.sdk.internal.o.f(applicationContext);
        map.put("Adjoe-NetworkOperator", strI);
        map.put("Adjoe-NetworkCountry", strH);
        map.put("Adjoe-SIMCountry", strL);
        map.put("Adjoe-PhoneType", strJ);
        map.put("Adjoe-SimOperator", strN);
        map.put("Adjoe-FlightMode", String.valueOf(iF));
        map.put("Adjoe-SDKHash", this.b);
        return map;
    }

    public final void a(Context context) throws PlaytimeException {
        if (context != null) {
            String str = this.b;
            if (str != null && !str.isEmpty()) {
                if (((Integer) this.g.a("m", Integer.class, 0)).intValue() != 1) {
                    cf cfVar = this.g;
                    Boolean bool = Boolean.FALSE;
                    if (((Boolean) cfVar.a("i", Boolean.class, bool)).booleanValue()) {
                        if (!io.adjoe.sdk.internal.o.t(context) && !((Boolean) this.g.a("bl", Boolean.class, bool)).booleanValue()) {
                            throw PlaytimeException.Errors.USAGE_PERMISSION_NOT_GIVEN.m669getThrowable();
                        }
                        return;
                    }
                    throw PlaytimeException.Errors.TOS_NOT_GIVEN.m669getThrowable();
                }
                throw bb.l.b();
            }
            throw PlaytimeException.Errors.INVALID_SDK_HASH.m669getThrowable();
        }
        throw PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable();
    }
}
