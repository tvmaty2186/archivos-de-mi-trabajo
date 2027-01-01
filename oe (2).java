package io.adjoe.core.net;

import com.tiktok.open.sdk.auth.constants.Keys;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class oe implements m6 {
    public final od a = new od();

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Keys.WebAuth.QUERY_SDK_NAME, "android");
        jSONObject2.put("version_major", Integer.parseInt((String) this.a.a.get(0)));
        jSONObject2.put("version_minor", Integer.parseInt((String) this.a.a.get(1)));
        jSONObject2.put("version_patchlevel", Integer.parseInt(kotlin.text.d.u(kotlin.text.d.u((String) this.a.a.get(2), "-beta", "", false), "-alpha", "", false)));
        Unit unit = Unit.a;
        jSONObject.put("sdk_info", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(new JSONObject().put("uuid", "87f6f2b1-3ee3-5ac1-9a22-5fa958cbf669").put("type", "proguard"));
        jSONObject.put("images", jSONArray);
        return jSONObject;
    }
}
