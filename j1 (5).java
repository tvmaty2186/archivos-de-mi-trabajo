package com.tapjoy.internal;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJSpendCurrencyListener;
import defpackage.do3;
import defpackage.k5c;
import java.util.HashMap;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j1 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f2481i;
    public final e2 j = new e2();

    public j1(Integer num) {
        this.f2481i = num;
    }

    public final void a(TJSpendCurrencyListener tJSpendCurrencyListener, SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        e2 e2Var = this.j;
        String strI = do3.i(this.f2487h, "managed_currency/spend/v2");
        HashMap mapM = k5c.m("accept", ApmOkHttpEventUploader.CONTENT_TYPE_JSON, "Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        String string = a().toString();
        e2Var.getClass();
        try {
            String str = e2.a(strI, mapM, string).b;
            if (str == null) {
                str = JsonUtils.EMPTY_JSON;
            }
            JSONObject jSONObject = new JSONObject(str);
            boolean zOptBoolean = jSONObject.optBoolean("success");
            String strOptString = jSONObject.optString("currency_name");
            int iOptInt = jSONObject.optInt("balance");
            String strOptString2 = jSONObject.optString("message");
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            if (!zOptBoolean && strOptString2.equals("BalanceTooLowError")) {
                n.a.c();
                if (tJSpendCurrencyListener != null) {
                    tJSpendCurrencyListener.onSpendCurrencyResponseFailure(strOptString2);
                    return;
                }
                return;
            }
            if (!zOptBoolean) {
                if (tJSpendCurrencyListener != null) {
                    tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Failed to spend currency");
                }
            } else {
                sharedPreferences.edit().putInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, iOptInt).apply();
                if (tJSpendCurrencyListener != null) {
                    tJSpendCurrencyListener.onSpendCurrencyResponse(strOptString, iOptInt);
                }
            }
        } catch (Exception unused) {
            if (tJSpendCurrencyListener != null) {
                tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Failed to spend currency");
            }
        }
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("amount", this.f2481i);
        Unit unit = Unit.a;
        jSONObjectA.put("currency", jSONObject);
        return jSONObjectA;
    }
}
