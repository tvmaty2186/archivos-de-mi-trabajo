package defpackage;

import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Log;
import com.tiktok.util.UrlConst;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class iy5 implements Runnable {
    public volatile String a = "";
    public volatile String b = "";
    public final /* synthetic */ JSONArray c;
    public final /* synthetic */ boolean d;

    public iy5(JSONArray jSONArray, boolean z) {
        this.c = jSONArray;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = new Object();
        boolean z = false;
        for (int i2 = 0; i2 < this.c.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = this.c.optJSONObject(i2);
            String strOptString = jSONObjectOptJSONObject.optString("endpoint", "");
            String strOptString2 = jSONObjectOptJSONObject.optString("project", "");
            StringBuilder sbO = js1.o(UrlConst.HTTPS, strOptString2, ".");
            sbO.append(strOptString.replace(UrlConst.HTTPS, ""));
            sbO.append("/servertime");
            String string = sbO.toString();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endpoint", strOptString);
                jSONObject.put("project", strOptString2);
                jSONObject.put("ipaAid", "0000000000000000");
                jSONObject.put("reportType", "system");
                ul4 ul4Var = new ul4(null, string, new b72(this, 27, obj, z), jSONObject);
                HashMap map = new HashMap();
                ul4Var.t = map;
                map.put("x-log-apiversion", "0.6.0");
                Diagnosis.startHttpPing(ul4Var);
            } catch (JSONException e) {
                kd4.k(e);
                return;
            }
        }
        synchronized (obj) {
            try {
                try {
                    obj.wait(10000L);
                    if (!this.a.equalsIgnoreCase("") && !this.b.equalsIgnoreCase("")) {
                        Log.a("logger-debug", "endpoint race winner: " + this.a);
                        if (this.d) {
                            if (!Log.e.equalsIgnoreCase(this.a)) {
                                Log.a("logger-debug", "endpoint race from " + Log.e + " to " + this.a);
                                Log.e = this.a;
                                Log.f = this.b;
                                Log.e();
                            }
                        } else if (!Log.b.equalsIgnoreCase(this.a)) {
                            Log.a("logger-debug", "endpoint race from " + Log.b + " to " + this.a);
                            Log.b = this.a;
                            Log.c = this.b;
                            Log.e();
                        }
                    }
                } catch (InterruptedException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
