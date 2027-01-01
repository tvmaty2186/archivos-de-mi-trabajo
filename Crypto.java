package com.alibaba.netspeed.network;

import android.util.Base64;
import defpackage.yk7;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Crypto {
    public static synchronized boolean a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(str.getBytes(StandardCharsets.UTF_8), 0)));
            String string = jSONObject.getString("aliyun_uid");
            String string2 = jSONObject.getString("ipa_app_id");
            if (verify(string + string2, jSONObject.getString("sec_key"), jSONObject.getString("sign")) == 0) {
                Log.a("ns-crypto", "verify secret success");
                yk7.j = string;
                yk7.k = string2;
                return true;
            }
        } catch (Throwable th) {
            Log.b("ns-crypto", "exception: " + th.getMessage());
            th.printStackTrace();
        }
        return false;
    }

    public static native String getPolicyKey();

    public static native int verify(String str, String str2, String str3);
}
