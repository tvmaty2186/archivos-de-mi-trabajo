package io.adjoe.core.net;

import com.applovin.sdk.AppLovinEventParameters;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class af implements m6 {
    public final String a;
    public final String b;
    public final HashMap c;

    public af(me meVar) {
        meVar.getClass();
        cf cfVar = meVar.a;
        cfVar.getClass();
        this.a = cfVar.a.get("f", "unknown");
        cf cfVar2 = meVar.a;
        cfVar2.getClass();
        this.b = cfVar2.a.get("c", "unknown");
        this.c = new HashMap();
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("id", this.a).put(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER, this.b);
        for (Map.Entry entry : this.c.entrySet()) {
            jSONObjectPut.put((String) entry.getKey(), (String) entry.getValue());
        }
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }
}
