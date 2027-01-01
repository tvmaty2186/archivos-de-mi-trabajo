package io.bidmachine.analytics.internal.G;

import com.mbridge.msdk.MBridgeConstans;
import io.bidmachine.analytics.internal.p008g.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class f {
    public static final JSONObject a(io.bidmachine.analytics.internal.g.e.a aVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (aVar instanceof io.bidmachine.analytics.internal.g.e.a.C0428a) {
            jSONObject.put("type", "gen");
            io.bidmachine.analytics.internal.g.e.a.C0428a c0428a = (io.bidmachine.analytics.internal.g.e.a.C0428a) aVar;
            jSONObject.put("tag", c0428a.b());
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, c0428a.a());
            return jSONObject;
        }
        if (aVar instanceof io.bidmachine.analytics.internal.g.e.a.b) {
            jSONObject.put("type", "pur");
            io.bidmachine.analytics.internal.g.e.a.b bVar = (io.bidmachine.analytics.internal.g.e.a.b) aVar;
            jSONObject.put("tag", bVar.d());
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, bVar.a());
            jSONObject.putOpt("query", bVar.b());
            jSONObject.put("shouldRep", bVar.c());
        }
        return jSONObject;
    }

    public static final io.bidmachine.analytics.internal.p008g.e a(e eVar) {
        return new io.bidmachine.analytics.internal.p008g.e(eVar.c(), eVar.d(), eVar.f(), eVar.a(), a(new JSONObject(eVar.e())), eVar.b().length == 0 ? null : g.a(new JSONObject(new String(eVar.b(), Charsets.UTF_8))), eVar.g());
    }

    public static final e a(io.bidmachine.analytics.internal.p008g.e eVar) {
        byte[] bytes;
        JSONObject jSONObjectA;
        String string;
        String strC = eVar.c();
        String strD = eVar.d();
        long jF = eVar.f();
        String strA = eVar.a();
        String string2 = a(eVar.e()).toString();
        h hVarB = eVar.b();
        if (hVarB == null || (jSONObjectA = g.a(hVarB)) == null || (string = jSONObjectA.toString()) == null || (bytes = string.getBytes(Charsets.UTF_8)) == null) {
            bytes = new byte[0];
        }
        return new e(strC, strD, jF, strA, string2, bytes, eVar.g());
    }

    public static final io.bidmachine.analytics.internal.g.e.a a(JSONObject jSONObject) {
        if (Intrinsics.b(jSONObject.optString("type", "gen"), "pur")) {
            return new io.bidmachine.analytics.internal.g.e.a.b(jSONObject.optString("tag"), jSONObject.optString(MBridgeConstans.DYNAMIC_VIEW_WX_PATH), jSONObject.has("query") ? jSONObject.optString("query") : null, jSONObject.optBoolean("shouldRep", true));
        }
        return new io.bidmachine.analytics.internal.g.e.a.C0428a(jSONObject.optString("tag"), jSONObject.optString(MBridgeConstans.DYNAMIC_VIEW_WX_PATH));
    }
}
