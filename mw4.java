package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class mw4 {
    public static final List a = cd1.i(as4.b, wg6.d, wg6.c, wg6.e, wg6.f, new gh7(null, ss.d), new zk4(null));

    public static void a(gw4 gw4Var) {
        JSONObject jSONObject = gw4Var.d;
        for (lw4 lw4Var : a) {
            lw4Var.getClass();
            lw4Var.b(gw4Var);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("enrichment_stages");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONObject.put("enrichment_stages", jSONArrayOptJSONArray);
            }
            jSONArrayOptJSONArray.put(lw4Var.a);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("attachment_policy");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
                jSONObject.put("attachment_policy", jSONArrayOptJSONArray2);
            }
            Iterator it = lw4Var.a().iterator();
            while (it.hasNext()) {
                jSONArrayOptJSONArray2.put(it.next());
            }
        }
    }

    public static void b(JSONObject jSONObject) {
        jSONObject.getClass();
        String string = jSONObject.getString("id");
        string.getClass();
        String string2 = jSONObject.getString("launch_id");
        string2.getClass();
        a(new gw4(string, string2, jSONObject.optLong("occurred_at_ms"), jSONObject, null, null, false));
    }
}
