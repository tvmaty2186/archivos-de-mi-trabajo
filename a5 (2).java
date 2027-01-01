package io.adjoe.core.net;

import defpackage.do3;
import io.adjoe.sdk.Playtime;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a5 extends i1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f3037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3038i;
    public Map j;

    public a5(String str, String str2, String str3, String str4, String str5, String str6) {
        do3.r(str, str2, str3, str4, str5);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        String id = TimeZone.getDefault().getID();
        id.getClass();
        this.g = id;
        Playtime playtime = Playtime.INSTANCE;
        this.f3038i = String.valueOf(40502200);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Platform", "android");
        jSONObject.put("EventSource", "MonetizeSDK");
        jSONObject.put("Message", this.a);
        jSONObject.put("Timestamp", this.f);
        jSONObject.put("Timezone", this.g);
        jSONObject.put("Country", this.d);
        jSONObject.put("Channel", this.b);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("AppId", this.e);
        jSONObject2.put("CampaignUUID", -1);
        Map map = this.f3037h;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
        }
        jSONObject.put("Context", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("SDKVersion", this.f3038i);
        jSONObject3.put("SessionID", this.c);
        Map map2 = this.j;
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                jSONObject3.put((String) entry2.getKey(), entry2.getValue());
            }
        }
        jSONObject.put("Extra", jSONObject3);
        return jSONObject;
    }
}
