package io.adjoe.core.net;

import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class we implements m6 {
    public final String a;
    public final String b;
    public final String c;
    public final Boolean d;

    public we(le leVar) {
        String property;
        leVar.getClass();
        String str = Build.VERSION.RELEASE;
        str.getClass();
        this.a = str;
        String str2 = Build.ID;
        str2.getClass();
        this.b = str2;
        try {
            property = System.getProperty("os.version");
        } catch (Exception unused) {
            property = null;
        }
        this.c = property;
        this.d = Boolean.valueOf(((me) leVar).f);
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "Android");
        String str = this.a;
        if (str != null && str.length() != 0) {
            jSONObject.put("version", this.a);
        }
        String str2 = this.b;
        if (str2 != null && str2.length() != 0) {
            jSONObject.put("build", this.b);
        }
        String str3 = this.c;
        if (str3 != null && str3.length() != 0) {
            jSONObject.put("kernel_version", this.c);
        }
        Boolean bool = this.d;
        if (bool != null) {
            jSONObject.put("rooted", bool.booleanValue());
        }
        return jSONObject;
    }
}
