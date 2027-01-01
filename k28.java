package defpackage;

import com.alibaba.netspeed.network.Log;
import java.util.ArrayList;
import org.apache.http.HttpHost;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class k28 {
    public final int a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final String e;
    public final String f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3454i;
    public final int j;
    public final ArrayList k = new ArrayList();

    public k28(JSONObject jSONObject) {
        jSONObject.optString("siteId");
        jSONObject.optString("province");
        jSONObject.optString("city");
        jSONObject.optString("isp");
        jSONObject.optString("osType");
        jSONObject.optInt("ratio", 10);
        this.a = jSONObject.optInt("interval", 600);
        this.b = jSONObject.optBoolean("intervalPersistent", false);
        this.g = jSONObject.optInt("packetNum", 10);
        this.f3454i = jSONObject.optInt("packetSize", 16);
        this.j = jSONObject.optInt("packetTimeout", 2000);
        this.f3453h = jSONObject.optInt("packetInterval", 200);
        this.d = jSONObject.optBoolean("multiPort", true);
        boolean zOptBoolean = jSONObject.optBoolean("enablePolicyCallback", false);
        String strOptString = jSONObject.optString("policyContext", null);
        this.e = jSONObject.optString("ipaAid");
        this.f = jSONObject.optString("reportType");
        String lowerCase = jSONObject.optString("prefer", "preferV4").toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "preferv4":
                this.c = 0;
                break;
            case "preferv6":
                this.c = 1;
                break;
            case "onlyv4":
                this.c = 2;
                break;
            case "onlyv6":
                this.c = 3;
                break;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("target");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            try {
                String string = jSONArrayOptJSONArray.getString(i2);
                String[] strArrSplit = string.split("://");
                if (strArrSplit.length < 2) {
                    Log.b("ns-policy", "parse destination failed, target: " + string);
                } else {
                    String str = strArrSplit[0];
                    String str2 = strArrSplit[1];
                    if (str.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
                        str = HttpHost.DEFAULT_SCHEME_NAME;
                    } else {
                        string = str2;
                    }
                    String[] strArrSplit2 = string.split(",");
                    m28 m28Var = new m28();
                    m28Var.l = new ArrayList();
                    m28Var.b = this.d;
                    m28Var.a = str;
                    m28Var.c = this.c;
                    m28Var.d = this.e;
                    m28Var.e = this.f;
                    m28Var.f = this.g;
                    m28Var.g = this.f3453h;
                    m28Var.f3613h = this.f3454i;
                    m28Var.f3614i = this.j;
                    m28Var.k = strOptString;
                    m28Var.j = zOptBoolean;
                    for (String str3 : strArrSplit2) {
                        m28Var.l.add(str3);
                    }
                    if (m28Var.l.size() > 0) {
                        this.k.add(m28Var);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return;
            }
        }
    }
}
