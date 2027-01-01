package com.tapjoy.internal;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJEarnedCurrencyListener;
import com.tapjoy.TJGetCurrencyBalanceListener;
import defpackage.do3;
import defpackage.k5c;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a1 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e2 f2472i = new e2();

    public final void a(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener, TJEarnedCurrencyListener tJEarnedCurrencyListener, SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        e2 e2Var = this.f2472i;
        String strI = do3.i(this.f2487h, "managed_currency/get/v2");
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
            jSONObject.optString("message");
            String str2 = strOptString == null ? "" : strOptString;
            if (!zOptBoolean) {
                if (tJGetCurrencyBalanceListener != null) {
                    tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponseFailure("Failed to get currency balance");
                    return;
                }
                return;
            }
            int i2 = sharedPreferences.getInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, -9999);
            if (i2 != -9999 && iOptInt > i2 && tJEarnedCurrencyListener != null) {
                tJEarnedCurrencyListener.onEarnedCurrency(strOptString, iOptInt - i2);
            }
            sharedPreferences.edit().putInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, iOptInt).apply();
            if (tJGetCurrencyBalanceListener != null) {
                tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponse(str2, iOptInt);
            }
        } catch (Exception unused) {
            if (tJGetCurrencyBalanceListener != null) {
                tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponseFailure("Failed to get currency balance");
            }
        }
    }
}
