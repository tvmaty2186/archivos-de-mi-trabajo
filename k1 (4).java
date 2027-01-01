package io.adjoe.core.net;

import android.content.Context;
import android.database.Cursor;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.l8c;
import defpackage.ov7;
import defpackage.qub;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.R;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class k1 {
    public static final LogTag a = f7.a;

    public static void a(Context context, TreeSet treeSet) {
        boolean zEquals;
        Iterator it = treeSet.iterator();
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        long j = cfVar.a.get("bg", 0L);
        c0 c0Var = null;
        while (it.hasNext()) {
            c0 c0Var2 = (c0) it.next();
            String str = c0Var2.a;
            if (c0Var2.a() && a(context, str)) {
                LogTag logTag = io.adjoe.sdk.internal.o.a;
                boolean z = false;
                if (str == null) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Context or package name is null in Util.isPLaytimeApp");
                    logWarn.withTag(io.adjoe.sdk.internal.o.a);
                    logWarn.withError(new Exception("Package Name null OR context is null"));
                    logWarn.log();
                    zEquals = true;
                } else {
                    g7 g7VarC = fe.b.a(context).c(str);
                    if (g7VarC == null) {
                        JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Partner App were Null, can't detect the campaign type for usage collection");
                        logWarn2.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, str);
                        logWarn2.withTag(io.adjoe.sdk.internal.o.a);
                        logWarn2.withError(PlaytimeException.Errors.PARTNER_APP_IS_NULL.m669getThrowable());
                        logWarn2.log();
                        zEquals = false;
                    } else {
                        zEquals = "offerwall".equals(g7VarC.c);
                    }
                }
                if (zEquals && c0Var2.b > j && c0Var2.c > j) {
                    c0Var2.d = true;
                    if (c0Var != null && c0Var2.a.equals(c0Var.a) && c0Var2.c / 1000 == c0Var.b / 1000) {
                        c0Var2.c = c0Var.c;
                        z = true;
                    }
                    if (z) {
                        it.remove();
                    }
                    if (!z) {
                        c0Var = c0Var2;
                    }
                }
            }
            it.remove();
        }
    }

    public static void b(Context context, TreeSet treeSet) throws PlaytimeException, InterruptedException {
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        int i2 = 0;
        if (cfVar.a.get("w", false)) {
            return;
        }
        String string = UUID.randomUUID().toString();
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            fe.b.a(context).a();
            Iterator it = treeSet.iterator();
            while (it.hasNext()) {
                c0 c0Var = (c0) it.next();
                c0Var.f = string;
                c0Var.g = jCurrentTimeMillis;
            }
            a(context, treeSet);
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Could not get/store unsent usage entries in DB (Not Aborting)");
            logWarn.withTag(a);
            logWarn.withError(e);
            logWarn.log();
            a(e, "Could not get/store unsent usage entries in DB (Not Aborting)");
        }
        if (treeSet.isEmpty()) {
            return;
        }
        c1 c1VarB = z3.b();
        j1 j1Var = new j1(context, string);
        c1VarB.getClass();
        try {
            c1VarB.a(context);
            if (treeSet.isEmpty()) {
                j1Var.a(new x5("Usage argument is empty", 821));
                throw null;
            }
            Map mapD = fe.b.a(context).d();
            HashMap map = new HashMap();
            for (g7 g7Var : mapD.values()) {
                map.put(g7Var.a, Boolean.valueOf(g7Var.e));
            }
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = treeSet.iterator();
                while (true) {
                    boolean z = true;
                    if (!it2.hasNext()) {
                        break;
                    }
                    c0 c0Var2 = (c0) it2.next();
                    if (c0Var2.b == c0Var2.c) {
                        u4 u4Var = new u4("usage-collection");
                        u4Var.e = "Found app usage with start == stop";
                        u4Var.b.put("UsageStart", Long.valueOf(c0Var2.b));
                        u4Var.b.put("UsageStop", Long.valueOf(c0Var2.c));
                        String str = c0Var2.a;
                        str.getClass();
                        u4Var.b.put("UsagePackage", str);
                        u4Var.b.put("UsageIsPartnerApp", Boolean.valueOf(c0Var2.d));
                        String string2 = treeSet.toString();
                        string2.getClass();
                        u4Var.b.put("AllUsage", string2);
                        u4Var.a();
                    } else {
                        if (!map.containsKey(c0Var2.a) || io.adjoe.sdk.internal.o.a(map.get(c0Var2.a))) {
                            z = false;
                        }
                        arrayList.add(new fg(c0Var2.a, io.adjoe.sdk.internal.o.a(c0Var2.b), io.adjoe.sdk.internal.o.a(c0Var2.c), z));
                    }
                }
                if (arrayList.isEmpty()) {
                    u4 u4Var2 = new u4("usage-collection");
                    u4Var2.e = "aborted (empty) usage request.";
                    u4Var2.a();
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Platform", "android");
                JSONArray jSONArray = new JSONArray();
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    fg fgVar = (fg) obj;
                    fgVar.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("AppID", fgVar.a);
                    jSONObject2.put("StartAt", fgVar.b);
                    jSONObject2.put("StopAt", fgVar.c);
                    jSONObject2.put("CampaignApp", fgVar.d);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("UserAppUsages", jSONArray);
                String str2 = (String) c1VarB.g.a("f", String.class, null);
                String str3 = c1VarB.c;
                String str4 = c1VarB.b;
                StringBuilder sbO = dv9.o("v1/user/", str2, "/device/", str3, "/sdk/");
                sbO.append(str4);
                sbO.append("/usage");
                String strConcat = "https://prod.adjoe.zone/".concat(sbO.toString());
                c9 c9Var = new c9("send_usage", d9.SYSTEM);
                z4 z4Var = (z4) z3.G.getValue();
                z4Var.getClass();
                z4Var.a(context, c9Var, null);
                HashMap mapA = c1VarB.a(context, (r5) null);
                String string3 = jSONObject.toString();
                w5 w5Var = new w5("POST", strConcat, mapA, null);
                w5Var.c = string3;
                if (!((Boolean) c1VarB.g.a("config_SendPlayIntegrityToken", Boolean.class, Boolean.FALSE)).booleanValue()) {
                    c1VarB.b(w5Var, true, j1Var);
                    return;
                }
                a1 a1Var = new a1(c1VarB, j1Var);
                StringBuilder sbS = ij6.s("POST", "\n");
                String strA = "";
                sbS.append(w5Var.b.replaceFirst("https://prod.adjoe.zone/", ""));
                sbS.append("\n");
                Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                TreeMap treeMap = new TreeMap(comparator);
                treeMap.putAll(w5Var.e);
                for (Map.Entry entry : treeMap.entrySet()) {
                    sbS.append((String) entry.getKey());
                    sbS.append("=");
                    sbS.append((String) entry.getValue());
                    sbS.append("\n");
                }
                TreeMap treeMap2 = new TreeMap(comparator);
                treeMap2.putAll(w5Var.d);
                for (Map.Entry entry2 : treeMap2.entrySet()) {
                    if (((String) entry2.getKey()).startsWith("Adjoe-") && entry2.getValue() != null) {
                        sbS.append(((String) entry2.getKey()).toLowerCase());
                        sbS.append(": ");
                        sbS.append(((String) entry2.getValue()).toLowerCase());
                        sbS.append("\n");
                    }
                }
                sbS.append("\n");
                sbS.append(w5Var.c);
                try {
                    strA = q1.a(q1.a(sbS.toString()));
                } catch (NoSuchAlgorithmException e2) {
                    JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("getRequestHash");
                    logTrace.withData("message", e2.getMessage());
                    logTrace.withError(e2);
                    logTrace.withTag(c1.n);
                    logTrace.log();
                }
                AdjoeProtectionLibrary.requestVerification(context, strA, new r0(w5Var, a1Var));
            } catch (JSONException e3) {
                throw new d1(813, "Failed to build request body", e3);
            }
        } catch (q8 e4) {
            j1Var.a(new x5(e4));
            throw null;
        }
    }

    public static boolean a(Context context, String str) {
        fe feVarA = fe.b.a(context);
        g7 g7Var = null;
        if (str != null) {
            try {
                Cursor cursorQuery = ((sd) feVarA.a.getValue()).getReadableDatabase().query("PartnerApp", null, "package_name = ? AND installed = 1 AND post_install_reward_coins = 0", new String[]{str}, null, null, null);
                try {
                    g7 g7Var2 = (g7) CollectionsKt.Q(fe.c(cursorQuery).values());
                    l8c.b(cursorQuery, null);
                    g7Var = g7Var2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(cursorQuery, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{fe.c}, e);
            }
        }
        return g7Var != null;
    }

    public static String a(Context context) {
        Map mapD = fe.b.a(context).d();
        StringBuilder sb = new StringBuilder();
        Iterator it = mapD.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(" ");
        }
        return sb.toString();
    }

    public static boolean a(he heVar) {
        cf cfVar = (cf) z3.Z.getValue();
        ((Long) cfVar.a("bh", Long.class, 0L)).getClass();
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        cfVar.a("bh", Long.valueOf(System.currentTimeMillis()));
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("App Tracker Semaphore Status");
        logDebug.withData("usageSem", heVar);
        logDebug.withTag(a);
        logDebug.log();
        if (heVar == null) {
            a((Exception) null, "Could not acquire Usage Sem");
        }
        return heVar != null && System.currentTimeMillis() < heVar.b;
    }

    public static /* synthetic */ Unit a(z6 z6Var, qg qgVar, Context context) {
        String str;
        if (z6Var == null || (str = z6Var.a) == null || !str.equals(qgVar.d)) {
            return null;
        }
        y6.b(context, qgVar);
        return null;
    }

    public static Unit a(z6 z6Var, qg qgVar, Context context, long j, String str) {
        String string;
        String str2;
        if (z6Var != null && (str2 = z6Var.a) != null && str2.equals(qgVar.d)) {
            qgVar.f = z6Var.b;
            y6.b(context, qgVar);
            return null;
        }
        if (io.adjoe.sdk.internal.o.r(context)) {
            long j2 = j / 60;
            int i2 = j2 > 0 ? (int) j2 : 1;
            if (j <= 0 || i2 >= 60) {
                string = context.getResources().getString(R.string.fg_notification_2_text_more_general, qgVar.a);
            } else if (j > 0) {
                string = context.getResources().getQuantityString(R.plurals.fg_notification_2_text_with_time, i2, qgVar.a, Integer.valueOf(i2));
            } else {
                string = "";
            }
            qgVar.f = string;
            y6.b(context, qgVar);
            return null;
        }
        qgVar.a = str;
        kf.a(context, qgVar);
        return null;
    }

    public static void a(Exception exc, String str) {
        try {
            if ("yes".equals(((cf) z3.Z.getValue()).a("VerboseUsageLogging", String.class, null))) {
                u4 u4Var = new u4("usage-collection");
                u4Var.e = str;
                if (exc != null) {
                    u4Var.f = exc;
                }
                u4Var.a();
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("sendReport: Failed to send usage error report"), new LogTag[]{a}, e);
        }
    }

    public static c0 b(Context context) {
        c0 c0Var;
        if (((Boolean) ((cf) z3.Z.getValue()).a("p", Boolean.class, Boolean.FALSE)).booleanValue()) {
            return new c0((String) null, 0L, 0L);
        }
        try {
            Cursor cursorQuery = ((sd) fe.b.a(context).a.getValue()).getReadableDatabase().query("AppActivityLog", null, null, null, null, null, "start DESC LIMIT 1");
            try {
                TreeSet treeSetA = fe.a(cursorQuery);
                if (treeSetA.isEmpty()) {
                    c0Var = new c0((String) null, 0L, 0L);
                } else {
                    Object objLast = treeSetA.last();
                    objLast.getClass();
                    c0Var = (c0) objLast;
                }
                l8c.b(cursorQuery, null);
                return c0Var;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Database operation failed");
            logWarn.withTag(fe.c);
            logWarn.withError(e);
            logWarn.log();
            return new c0((String) null, 0L, 0L);
        }
    }

    public static void b(z6 z6Var, qg qgVar, Context context) {
        ((JoExecutorScope) g9.a.getValue()).ui(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.t(z6Var, qgVar, context));
    }

    public static void b(z6 z6Var, qg qgVar, Context context, long j, String str) {
        ((JoExecutorScope) g9.a.getValue()).ui(new ov7(1, j, z6Var, qgVar, context, str));
    }
}
