package io.adjoe.core.net;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j1 extends g1 {
    public final /* synthetic */ Context b;

    public j1(Context context, String str) {
        this.b = context;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0131  */
    public static Unit a(Context context, JSONObject jSONObject) {
        String str;
        Unit unit;
        long jB;
        qg qgVar;
        long j;
        String strValueOf;
        String strValueOf2;
        Context context2 = context;
        String str2 = "usage-collection";
        LogTag logTag = k1.a;
        try {
            try {
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("handleUsageResponse");
                logDebug.withData("response", jSONObject);
                logDebug.withTag(k1.a);
                logDebug.log();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AppUsages");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("Notification");
                z6 z6Var = jSONObjectOptJSONObject2 != null ? new z6(jSONObjectOptJSONObject2) : null;
                if (jSONObjectOptJSONObject == null) {
                    unit = null;
                } else {
                    ArrayList arrayList = new ArrayList(jSONObjectOptJSONObject.length());
                    fe feVarA = fe.b.a(context2);
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        long jOptLong = jSONObjectOptJSONObject.optLong(next);
                        g7 g7VarC = feVarA.c(next);
                        if (g7VarC == null) {
                            u4 u4Var = new u4(str2);
                            u4Var.e = "Could not find partner app after sending usage " + k1.a(context2);
                            next.getClass();
                            u4Var.b.put("PartnerAppPackageName", next);
                            u4Var.b.put("Usage", Long.valueOf(jOptLong));
                            u4Var.a();
                        } else {
                            Lazy lazy = e7.a;
                            JoeLogger.Log logTrace = ((JoeLogger) lazy.getValue()).trace("One USAGE collection submitted");
                            logTrace.withData("appPackageName", next);
                            LogTag logTag2 = k1.a;
                            logTrace.withTag(logTag2);
                            logTrace.log();
                            long j2 = g7VarC.m;
                            JSONObject jSONObject2 = jSONObjectOptJSONObject;
                            unit = null;
                            try {
                                gd gdVarA = feVarA.a(next, j2 / 1000);
                                gd gdVarA2 = feVarA.a(next, jOptLong / 1000);
                                cf cfVar = (cf) z3.Z.getValue();
                                if (gdVarA2 == null || !((Boolean) cfVar.a("config_RepeatMaxLevel", Boolean.class, Boolean.FALSE)).booleanValue()) {
                                    jB = 0;
                                } else {
                                    gd gdVarB = feVarA.b(next);
                                    if (gdVarA2.equals(gdVarB)) {
                                        jB = ((((jOptLong / 1000) - (j2 / 1000)) - (feVarA.b(next, gdVarB.a) - feVarA.b(next, gdVarA.a))) / gdVarB.c) * gdVarB.d;
                                    } else {
                                        jB = 0;
                                    }
                                }
                                if (gdVarA2 != null || gdVarA == null) {
                                    int i2 = 0;
                                    int i3 = gdVarA == null ? 0 : gdVarA.a;
                                    if (gdVarA2 != null) {
                                        i2 = gdVarA2.a;
                                    }
                                    long j3 = gdVarA2 == null ? 0L : gdVarA2.c;
                                    Boolean bool = Boolean.FALSE;
                                    boolean zBooleanValue = ((Boolean) cfVar.a("config_SuppressRewardToast", Boolean.class, bool)).booleanValue();
                                    str = str2;
                                    try {
                                        ArrayList arrayList2 = arrayList;
                                        String str3 = (String) cfVar.a("config_Currency", String.class, "rewards");
                                        boolean zBooleanValue2 = ((Boolean) cfVar.a("config_IsCashCurrency", Boolean.class, bool)).booleanValue();
                                        qg qgVar2 = new qg(og.TIME_BASED);
                                        qgVar2.c = g7VarC.b;
                                        qgVar2.a = str3;
                                        qgVar2.d = g7VarC.a;
                                        if (z6Var != null) {
                                            qgVar2.b = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                            qgVar2.f = z6Var.b;
                                            k1.b(z6Var, qgVar2, context2);
                                        }
                                        if (zBooleanValue || i2 <= i3) {
                                            qgVar = qgVar2;
                                            j = j3;
                                        } else {
                                            z6 z6Var2 = z6Var;
                                            try {
                                                long jA = feVarA.a(next, i3, i2);
                                                if (jA > 0) {
                                                    if (zBooleanValue2) {
                                                        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getCurrencyInstance(io.adjoe.sdk.internal.o.d(context2));
                                                        DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                                                        decimalFormatSymbols.setCurrencySymbol("");
                                                        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
                                                        strValueOf2 = decimalFormat.format(jA / 100.0d);
                                                    } else {
                                                        strValueOf2 = String.valueOf(jA);
                                                    }
                                                    qgVar2.b = strValueOf2;
                                                    z6Var = z6Var2;
                                                    qgVar = qgVar2;
                                                    j = j3;
                                                    k1.b(z6Var, qgVar, context2, j, gdVarA2.e);
                                                } else {
                                                    z6Var = z6Var2;
                                                    qgVar = qgVar2;
                                                    j = j3;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                context2 = context;
                                                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Error in handleUsageResponse");
                                                logWarn.withTag(k1.a);
                                                logWarn.withError(e);
                                                logWarn.log();
                                                u4 u4Var2 = new u4(str);
                                                u4Var2.e = "Exception while processing usage response";
                                                u4Var2.b.put("Response", String.valueOf(jSONObject));
                                                u4Var2.f = e;
                                                u4Var2.a();
                                                fe.b.a(context2).a();
                                                return unit;
                                            } catch (Throwable th) {
                                                th = th;
                                                context2 = context;
                                                fe.b.a(context2).a();
                                                throw th;
                                            }
                                        }
                                        if (zBooleanValue || i3 != i2 || jB <= 0) {
                                            context2 = context;
                                        } else {
                                            if (zBooleanValue2) {
                                                DecimalFormat decimalFormat2 = (DecimalFormat) NumberFormat.getCurrencyInstance(io.adjoe.sdk.internal.o.d(context));
                                                DecimalFormatSymbols decimalFormatSymbols2 = decimalFormat2.getDecimalFormatSymbols();
                                                decimalFormatSymbols2.setCurrencySymbol("");
                                                decimalFormat2.setDecimalFormatSymbols(decimalFormatSymbols2);
                                                strValueOf = decimalFormat2.format(jB / 100.0d);
                                            } else {
                                                strValueOf = String.valueOf(jB);
                                            }
                                            qgVar.b = strValueOf;
                                            context2 = context;
                                            k1.b(z6Var, qgVar, context2, j, gdVarA2.e);
                                        }
                                        g7VarC.m = jOptLong;
                                        if (i3 < i2) {
                                            LogTag logTag3 = io.adjoe.sdk.internal.o.a;
                                            g7VarC.n = System.currentTimeMillis();
                                        }
                                        JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("Set last reward time of " + g7VarC.a + " to " + g7VarC.n + " and usage to " + g7VarC.m);
                                        logDebug2.withTag(logTag2);
                                        logDebug2.log();
                                        AtomicBoolean atomicBoolean = t4.a;
                                        if (g7VarC.e) {
                                            long j4 = 0;
                                            for (c0 c0Var : fe.b.a(context2).a(g7VarC.a)) {
                                                j4 += c0Var.c - c0Var.b;
                                            }
                                            if (j4 > 0) {
                                                t4.a(context2, g7VarC.a);
                                            }
                                        } else {
                                            t4.a(context2, g7VarC.a);
                                        }
                                        arrayList2.add(g7VarC);
                                        arrayList = arrayList2;
                                        jSONObjectOptJSONObject = jSONObject2;
                                        itKeys = itKeys;
                                        str2 = str;
                                    } catch (Exception e2) {
                                        e = e2;
                                    }
                                } else {
                                    u4 u4Var3 = new u4(str2);
                                    u4Var3.e = "Frontend has more usage than backend";
                                    u4Var3.b.put("BackendUsage", Long.valueOf(jOptLong));
                                    u4Var3.b.put("FrontendUsage", Long.valueOf(j2));
                                    u4Var3.b.put("CurrentRewardLevel", Integer.valueOf(gdVarA.a));
                                    next.getClass();
                                    u4Var3.b.put("UsageAppPackageName", next);
                                    u4Var3.a();
                                    itKeys = itKeys;
                                    jSONObjectOptJSONObject = jSONObject2;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                str = str2;
                            }
                        }
                    }
                    str = str2;
                    unit = null;
                    feVarA.b(arrayList);
                    LogTag logTag4 = io.adjoe.sdk.internal.o.a;
                    ((cf) z3.Z.getValue()).a("bg", Long.valueOf(System.currentTimeMillis()));
                }
            } catch (Exception e4) {
                e = e4;
                str = str2;
                unit = null;
            }
            fe.b.a(context2).a();
            return unit;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        g9.a(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d(4, this.b, jSONObject));
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        super.a(x5Var);
        throw null;
    }
}
