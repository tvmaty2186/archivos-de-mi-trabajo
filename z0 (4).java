package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z0 extends g1 {
    public final /* synthetic */ u b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Collection d;

    public z0(Context context, u uVar, Collection collection) {
        this.b = uVar;
        this.c = context;
        this.d = collection;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
        logDebug.withData(io.adjoe.sdk.internal.o.a("response", jSONObject));
        logDebug.withTag(c1.n);
        logDebug.log();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Apps");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("RejectedClicks");
        HashSet hashSet = new HashSet();
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                hashSet.add(jSONArrayOptJSONArray.optString(i2));
            }
        }
        if (jSONObjectOptJSONObject == null) {
            this.b.a(jSONObject);
            return;
        }
        Map mapD = fe.b.a(this.c).d();
        Iterator it = mapD.values().iterator();
        while (it.hasNext()) {
            ((g7) it.next()).e = false;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            g7 g7Var = (g7) mapD.get(next);
            if (g7Var != null) {
                g7Var.e = true;
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null) {
                    g7Var.f = jSONObjectOptJSONObject2.optString("ClickUUID");
                }
                mapD.put(g7Var.a, g7Var);
            }
        }
        for (g7 g7Var2 : mapD.values()) {
            String str = g7Var2.f;
            if (str != null && hashSet.contains(str)) {
                g7Var2.f = "";
                g7Var2.e = false;
            }
        }
        for (h0 h0Var : this.d) {
            String str2 = h0Var.a;
            if (mapD.containsKey(str2)) {
                long j = h0Var.b;
                g7 g7Var3 = (g7) mapD.get(str2);
                if (g7Var3 != null && j != 0) {
                    g7Var3.o = j;
                }
            }
        }
        Context context = this.c;
        td tdVar = fe.b;
        tdVar.a(context).b(mapD.values());
        t4.a(this.c);
        tdVar.a(this.c).a(this.d);
        this.b.a(jSONObject);
    }
}
