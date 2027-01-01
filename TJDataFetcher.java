package com.tapjoy;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TJDataFetcher {
    public final JSONObject a = new JSONObject();

    public final JSONObject a(JSONArray jSONArray) throws JSONException {
        Object obj;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (jSONArray.get(i2).equals("USER_ID")) {
                String userID = TJUser.INSTANCE.getUserID();
                JSONObject jSONObject = this.a;
                if (userID == null || userID.isEmpty()) {
                    obj = userID;
                    obj = JSONObject.NULL;
                }
                obj = userID;
                jSONObject.put("USER_ID", obj);
            }
        }
        return this.a;
    }
}
