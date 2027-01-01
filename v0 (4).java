package io.adjoe.core.net;

import android.content.Context;
import android.widget.FrameLayout;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v0 extends g1 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ r5 c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ c1 e;

    public v0(c1 c1Var, Context context, r5 r5Var, FrameLayout frameLayout) {
        this.e = c1Var;
        this.b = context;
        this.c = r5Var;
        this.d = frameLayout;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
        logDebug.withTag(c1.n);
        logDebug.withData(io.adjoe.sdk.internal.o.a("response", jSONObject));
        logDebug.log();
        try {
            if (jSONObject.has("Campaigns") && jSONObject.get("Campaigns") != JSONObject.NULL) {
                JSONArray jSONArray = jSONObject.getJSONArray("Campaigns");
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    arrayList.add(new lg(jSONArray.getJSONObject(i3)));
                }
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    lg lgVar = (lg) obj;
                    this.e.a(this.b, lgVar.b, lgVar.c, this.c, new u0(this, lgVar));
                }
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Pokemon"), new LogTag[]{c1.n}, e);
        }
    }
}
