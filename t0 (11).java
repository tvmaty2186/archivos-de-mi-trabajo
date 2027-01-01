package com.facebook;

import com.google.android.material.timepicker.TimeModel;
import defpackage.js1;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    public static final /* synthetic */ int e = 0;
    public final HttpURLConnection a;
    public final JSONObject b;
    public final FacebookRequestError c;
    public final JSONObject d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t0(q0 q0Var, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject) {
        this(q0Var, httpURLConnection, jSONObject, null, null);
        q0Var.getClass();
        str.getClass();
    }

    public final String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.a;
            str = String.format(locale, TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200)}, 1));
        } catch (IOException unused) {
            str = "unknown";
        }
        StringBuilder sbO = js1.o("{Response:  responseCode: ", str, ", graphObject: ");
        sbO.append(this.b);
        sbO.append(", error: ");
        sbO.append(this.c);
        sbO.append("}");
        return sbO.toString();
    }

    public t0(q0 q0Var, HttpURLConnection httpURLConnection, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        q0Var.getClass();
        this.a = httpURLConnection;
        this.b = jSONObject;
        this.c = facebookRequestError;
        this.d = jSONObject;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t0(q0 q0Var, HttpURLConnection httpURLConnection, FacebookRequestError facebookRequestError) {
        this(q0Var, httpURLConnection, null, null, facebookRequestError);
        q0Var.getClass();
    }
}
