package defpackage;

import com.crazymaple.apm.crash.internal.engine.NativeInterface;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class pt1 {
    public final wq a;

    public pt1(wq wqVar) {
        this.a = wqVar;
    }

    public final JSONObject a(long j, ms msVar) throws JSONException {
        msVar.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("severity", "error").put("unhandled", true).put("occurred_at_ms", j).put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, new JSONObject(NativeInterface.getApp()));
        JSONObject jSONObject = new JSONObject(NativeInterface.getDevice());
        jm jmVar = nw4.a;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("device", jSONObject.put("time", nw4.a(j))).put("metaData", new JSONObject(NativeInterface.INSTANCE.eventMetadata(msVar))).put("user", new JSONObject(NativeInterface.getUser())).put("context", NativeInterface.getContext()).put("breadcrumbs", this.a.invoke());
        jSONObjectPut2.getClass();
        return jSONObjectPut2;
    }
}
