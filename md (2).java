package io.adjoe.core.net;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class md {
    public final String a;
    public final String b;
    public final Boolean c;
    public final String d;

    public md(JSONObject jSONObject) {
        this.a = jSONObject.getString("ClickUUID");
        this.b = jSONObject.getString("MarketLink");
        this.c = Boolean.valueOf(jSONObject.optBoolean("OpenInBrowser", false));
        this.d = jSONObject.optString("InlineInstallURL", null);
    }
}
