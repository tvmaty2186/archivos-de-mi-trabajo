package com.tapjoy.internal;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJVerifierKt;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.do3;
import defpackage.k5c;
import java.util.HashMap;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s0 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f2486i;
    public final e2 j = new e2();

    public s0(Integer num) {
        this.f2486i = num;
    }

    public final void a(TJAwardCurrencyListener tJAwardCurrencyListener, SharedPreferences sharedPreferences, JSONObject jSONObject) throws JSONException {
        sharedPreferences.getClass();
        jSONObject.getClass();
        JSONObject jSONObjectA = a();
        try {
            q.a(jSONObjectA, "timestamp", Long.valueOf(jSONObject.getLong("timestamp")));
            JSONObject jSONObject2 = jSONObjectA.getJSONObject(ServiceProvider.NAMED_SDK);
            jSONObject2.getClass();
            q.a(jSONObject2, TJVerifierKt.TJC_VERIFIER, jSONObject.getString(TJVerifierKt.TJC_VERIFIER));
            JSONObject jSONObject3 = jSONObjectA.getJSONObject("currency");
            jSONObject3.getClass();
            q.a(jSONObject3, TJVerifierKt.TJC_GUID, jSONObject.getString(TJVerifierKt.TJC_GUID));
        } catch (JSONException unused) {
        }
        e2 e2Var = this.j;
        String strI = do3.i(this.f2487h, "managed_currency/award/v2");
        HashMap mapM = k5c.m("accept", ApmOkHttpEventUploader.CONTENT_TYPE_JSON, "Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        String string = jSONObjectA.toString();
        e2Var.getClass();
        try {
            String str = e2.a(strI, mapM, string).b;
            if (str == null) {
                str = JsonUtils.EMPTY_JSON;
            }
            JSONObject jSONObject4 = new JSONObject(str);
            boolean zOptBoolean = jSONObject4.optBoolean("success");
            String strOptString = jSONObject4.optString("currency_name");
            int iOptInt = jSONObject4.optInt("balance");
            String strOptString2 = jSONObject4.optString("message");
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            if (zOptBoolean) {
                sharedPreferences.edit().putInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, iOptInt).apply();
                if (tJAwardCurrencyListener != null) {
                    tJAwardCurrencyListener.onAwardCurrencyResponse(strOptString, iOptInt);
                }
            } else if (tJAwardCurrencyListener != null) {
                if (strOptString2.length() == 0) {
                    strOptString2 = "Failed to award currency";
                }
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure(strOptString2);
            }
        } catch (Exception unused2) {
            if (tJAwardCurrencyListener != null) {
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure("Failed to award currency");
            }
        }
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("amount", this.f2486i);
        Unit unit = Unit.a;
        jSONObjectA.put("currency", jSONObject);
        return jSONObjectA;
    }
}
