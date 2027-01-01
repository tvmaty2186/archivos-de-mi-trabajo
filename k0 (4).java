package io.adjoe.core.net;

import android.content.Context;
import defpackage.js1;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.R;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k0 extends g1 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ c1 c;

    public k0(c1 c1Var, Context context) {
        this.c = c1Var;
        this.b = context;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        String strValueOf;
        try {
            String str = (String) this.c.g.a("config_Currency", String.class, "rewards");
            boolean zBooleanValue = ((Boolean) this.c.g.a("config_IsCashCurrency", Boolean.class, Boolean.FALSE)).booleanValue();
            qg qgVar = new qg(og.EVENT_BASED);
            qgVar.a = str;
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
            logDebug.withData(io.adjoe.sdk.internal.o.a("response", jSONObject));
            logDebug.withTag(c1.n);
            logDebug.log();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Apps");
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    arrayList.add(new b7(jSONArrayOptJSONArray.getJSONObject(i3)));
                }
            }
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                b7 b7Var = (b7) obj;
                g7 g7VarC = fe.b.a(this.b).c(b7Var.a);
                if (g7VarC == null || g7VarC.a == null) {
                    JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Could not retrieve partner app for showing notification");
                    logWarn.withData("appID", b7Var.a);
                    logWarn.withTag(c1.n);
                    logWarn.log();
                } else {
                    hashSet.add(b7Var.a);
                    if (zBooleanValue) {
                        Locale localeD = io.adjoe.sdk.internal.o.d(this.b);
                        double d = ((double) b7Var.b) / 100.0d;
                        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getCurrencyInstance(localeD);
                        DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                        decimalFormatSymbols.setCurrencySymbol("");
                        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
                        strValueOf = decimalFormat.format(d);
                    } else {
                        strValueOf = String.valueOf(b7Var.b);
                    }
                    qgVar.b = strValueOf;
                    qgVar.c = b7Var.c;
                    qgVar.d = b7Var.a;
                    qgVar.f = this.b.getResources().getString(R.string.pir_reward_notification_text);
                    y6.b(this.b, qgVar);
                }
            }
            fe.b.a(this.b).a((Set) hashSet);
        } catch (Exception e) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Exception while parsing PIR Reward Progress Response.");
            logWarn2.withError(e);
            logWarn2.withTag(c1.n);
            logWarn2.log();
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(String str) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a raw string response where a JSON object was expected");
        logWarn.withData("response", str);
        logWarn.withTag(c1.n);
        logWarn.log();
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONArray jSONArray) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a JSON array response where a JSON object was expected");
        logWarn.withData(io.adjoe.sdk.internal.o.a("response", jSONArray));
        logWarn.withTag(c1.n);
        logWarn.log();
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Network error while retrieving PIR reward progress");
        logWarn.withTag(c1.n);
        logWarn.withError(new cb(x5Var, js1.k(new StringBuilder("A server error occurred (HTTP "), ")", x5Var.a)));
        logWarn.log();
    }
}
