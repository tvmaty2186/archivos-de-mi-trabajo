package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Collections;
import java.util.TreeSet;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y5 extends k1 {
    public static final LogTag b = f7.a;

    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0060 A[Catch: NullPointerException -> 0x0219, TRY_ENTER, TryCatch #5 {NullPointerException -> 0x0219, blocks: (B:3:0x000b, B:7:0x0014, B:16:0x008d, B:18:0x00ab, B:20:0x00af, B:15:0x0060), top: B:106:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0202 A[Catch: NullPointerException -> 0x014a, TRY_LEAVE, TryCatch #3 {NullPointerException -> 0x014a, blocks: (B:32:0x012e, B:37:0x013b, B:43:0x0152, B:59:0x01d4, B:61:0x01e6, B:63:0x01f0, B:65:0x01f6, B:71:0x0202, B:54:0x01cb, B:51:0x01c5), top: B:102:0x012e }] */
    public static TreeSet a(Context context, c0 c0Var, c0 c0Var2) {
        TreeSet treeSet;
        g7 g7VarC;
        String string;
        boolean z;
        try {
            String str = c0Var.a;
            String str2 = c0Var2.a;
            if (str == null && str2 == null) {
                return null;
            }
            td tdVar = fe.b;
            fe feVarA = tdVar.a(context);
            c0Var.c = c0Var2.b;
            feVarA.a(Collections.singletonList(c0Var));
            Lazy lazy = e7.a;
            JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("Cached last active app");
            logDebug.withData("lastActivePackage", str);
            logDebug.withData(io.adjoe.sdk.internal.o.a("lastActiveApp", c0Var));
            LogTag logTag = b;
            logDebug.withTag(logTag);
            logDebug.log();
            if (str == null) {
                feVarA.a(Collections.singletonList(c0Var2));
                JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("Cached current active app");
                logDebug2.withData("currentActivePackage", str2);
                logDebug2.withData(io.adjoe.sdk.internal.o.a("currentActiveApp", c0Var2));
                logDebug2.withTag(logTag);
                logDebug2.log();
                JoeLogger.Log logDebug3 = ((JoeLogger) lazy.getValue()).debug("Compare");
                logDebug3.withData("lastActivePackage", str);
                logDebug3.withData("currentActivePackage", str2);
                logDebug3.withTag(logTag);
                logDebug3.log();
                if (str != null) {
                }
                return null;
            }
            try {
                if (!str.equals(str2)) {
                    feVarA.a(Collections.singletonList(c0Var2));
                    JoeLogger.Log logDebug4 = ((JoeLogger) lazy.getValue()).debug("Cached current active app");
                    logDebug4.withData("currentActivePackage", str2);
                    logDebug4.withData(io.adjoe.sdk.internal.o.a("currentActiveApp", c0Var2));
                    logDebug4.withTag(logTag);
                    logDebug4.log();
                }
                JoeLogger.Log logDebug5 = ((JoeLogger) lazy.getValue()).debug("Compare");
                logDebug5.withData("lastActivePackage", str);
                logDebug5.withData("currentActivePackage", str2);
                logDebug5.withTag(logTag);
                logDebug5.log();
                if (str != null || !c0Var.d) {
                    return null;
                }
                JoeLogger.Log logDebug6 = ((JoeLogger) lazy.getValue()).debug("Checking for rewards");
                logDebug6.withTag(logTag);
                logDebug6.log();
                g7VarC = tdVar.a(context).c(str);
                try {
                    if (g7VarC == null) {
                        JoeLogger.Log logError = ((JoeLogger) lazy.getValue()).error("Partner App with Usage Missing from Device DB!");
                        logError.withTag(logTag);
                        logError.log();
                        return null;
                    }
                    TreeSet<c0> treeSetA = tdVar.a(context).a(str);
                    long j = g7VarC.n;
                    JoeLogger.Log logDebug7 = ((JoeLogger) lazy.getValue()).debug("Last reward time");
                    logDebug7.withData("lastRewardTime", Long.valueOf(j));
                    logDebug7.withTag(logTag);
                    logDebug7.log();
                    TreeSet treeSet2 = null;
                    long jMax = 0;
                    for (c0 c0Var3 : treeSetA) {
                        try {
                            treeSet = treeSet2;
                            LogTag logTag2 = logTag;
                            try {
                                long j2 = c0Var3.b;
                                long j3 = c0Var3.c;
                                if (j3 > j2 && j3 > j) {
                                    jMax += j3 - Math.max(j2, j);
                                }
                                logTag = logTag2;
                                treeSet2 = treeSet;
                            } catch (NullPointerException e) {
                                e = e;
                            }
                        } catch (NullPointerException e2) {
                            e = e2;
                            treeSet = treeSet2;
                        }
                    }
                    treeSet = treeSet2;
                    LogTag logTag3 = logTag;
                    long j4 = g7VarC.m;
                    JoeLogger.Log logDebug8 = ((JoeLogger) lazy.getValue()).debug("Usage: " + jMax + ", collected usage " + j4);
                    logDebug8.withTag(logTag3);
                    logDebug8.log();
                    gd gdVarA = tdVar.a(context).a(str, j4 / 1000);
                    gd gdVarA2 = tdVar.a(context).a(str, (j4 + jMax) / 1000);
                    cf cfVar = (cf) z3.Z.getValue();
                    boolean z2 = true;
                    if (jMax < ((Long) cfVar.a("config_UsageCollectionSendInterval", Long.class, 300000L)).longValue()) {
                        if (gdVarA == null && gdVarA2 == null) {
                            return treeSet;
                        }
                        if ((gdVarA2 == null ? 0 : gdVarA2.a) <= (gdVarA == null ? 0 : gdVarA.a)) {
                            z = false;
                        }
                        if (z && ((Boolean) cfVar.a("config_RepeatMaxLevel", Boolean.class, Boolean.FALSE)).booleanValue()) {
                            gd gdVarB = tdVar.a(context).b(str);
                            if (gdVarB == null || !gdVarB.equals(gdVarA2) || jMax < gdVarB.c) {
                                z2 = false;
                            }
                        } else {
                            z2 = z;
                        }
                        if (z2) {
                            return treeSet;
                        }
                        JoeLogger.Log logDebug9 = ((JoeLogger) lazy.getValue()).debug("Should send usage now");
                        logDebug9.withTag(logTag3);
                        logDebug9.log();
                        return treeSetA;
                    }
                    z = true;
                    if (z) {
                        z2 = z;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        return treeSet;
                    }
                    JoeLogger.Log logDebug10 = ((JoeLogger) lazy.getValue()).debug("Should send usage now");
                    logDebug10.withTag(logTag3);
                    logDebug10.log();
                    return treeSetA;
                } catch (NullPointerException e3) {
                    e = e3;
                    treeSet = null;
                }
            } catch (NullPointerException e4) {
                e = e4;
                g7VarC = null;
                treeSet = null;
            }
        } catch (NullPointerException e5) {
            e = e5;
            treeSet = null;
            g7VarC = null;
        }
        JSONObject jSONObject = new JSONObject();
        String string2 = "null";
        if (c0Var == null) {
            string = "null";
        } else {
            try {
                string = c0Var.toString();
            } catch (JSONException unused) {
            }
        }
        jSONObject.put("LastActiveApp", string);
        jSONObject.put("CurrentActiveApp", c0Var2.toString());
        if (g7VarC != null) {
            string2 = g7VarC.toString();
        }
        jSONObject.put("LastActivePartnerApp", string2);
        u4 u4Var = new u4("usage-collection");
        u4Var.e = "NPE in compareAppActivityLogEntries";
        u4Var.f = e;
        Object string3 = c0Var == null ? treeSet : c0Var.toString();
        string3.getClass();
        u4Var.b.put("LastActiveApp", string3);
        u4Var.b.put("CurrentActiveApp", c0Var2.toString());
        Object string4 = g7VarC == null ? treeSet : g7VarC.toString();
        string4.getClass();
        u4Var.b.put("LastActivePartnerApp", string4);
        u4Var.a();
        throw e;
    }

    public final void c(Context context) {
        if (context == null) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Null context passed to collectUsage");
            logWarn.withTag(b);
            logWarn.log();
            return;
        }
        if (!io.adjoe.sdk.internal.o.t(context)) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Not collecting usage, Permission not accepted");
            logWarn2.withTag(b);
            logWarn2.log();
            return;
        }
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("collect method called");
        LogTag logTag = b;
        logDebug.withTag(logTag);
        logDebug.log();
        Lazy lazy2 = z3.Z;
        he heVarA = ie.a((cf) lazy2.getValue());
        try {
            try {
                if (!k1.a(heVarA)) {
                    if (heVarA != null) {
                        heVarA.a((cf) lazy2.getValue());
                        return;
                    }
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strA = b0.a(context);
                if (strA == null) {
                    JoeLogger.Log logWarn3 = ((JoeLogger) lazy.getValue()).warn("collectUsageIndividual: no current active package; screen might be off.");
                    logWarn3.withTag(logTag);
                    logWarn3.log();
                    if (heVarA != null) {
                        heVarA.a((cf) lazy2.getValue());
                        return;
                    }
                    return;
                }
                c0 c0Var = new c0(strA, jCurrentTimeMillis, jCurrentTimeMillis);
                c0 c0VarB = k1.b(context);
                boolean zA = k1.a(context, strA);
                c0Var.d = zA;
                if (zA) {
                    JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("Active partner app");
                    logDebug2.withData("currentActivePackage", strA);
                    logDebug2.withTag(logTag);
                    logDebug2.log();
                }
                TreeSet treeSetA = a(context, c0VarB, c0Var);
                if (treeSetA != null) {
                    JoeLogger.Log logDebug3 = ((JoeLogger) lazy.getValue()).debug("IndividualAppTracker: Sending usage");
                    logDebug3.withData("currentActivePackage", strA);
                    logDebug3.withTag(logTag);
                    logDebug3.log();
                    k1.b(context, treeSetA);
                }
                ((cf) lazy2.getValue()).a("p", Boolean.valueOf(!io.adjoe.sdk.internal.o.s(context)));
                if (heVarA != null) {
                    heVarA.a((cf) lazy2.getValue());
                }
            } catch (Exception e) {
                u4 u4Var = new u4("usage-collection");
                u4Var.e = "Unhandled Exception in Individual App Tracker";
                u4Var.f = e;
                u4Var.a();
                JoeLogger.Log logWarn4 = ((JoeLogger) e7.a.getValue()).warn("Unhandled Exception in Usage Collection");
                logWarn4.withError(e);
                logWarn4.withTag(b);
                logWarn4.log();
                if (heVarA != null) {
                    heVarA.a((cf) z3.Z.getValue());
                }
            }
        } catch (Throwable th) {
            if (heVarA == null) {
                throw th;
            }
            heVarA.a((cf) z3.Z.getValue());
            throw th;
        }
    }
}
