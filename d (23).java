package io.adjoe.sdk.internal;

import android.widget.FrameLayout;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.g1;
import io.adjoe.core.net.pf;
import io.adjoe.core.net.x5;
import io.adjoe.core.net.xf;
import io.adjoe.logger.JoeLogger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d extends g1 {
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ g c;

    public d(g gVar, FrameLayout frameLayout) {
        this.c = gVar;
        this.b = frameLayout;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
        logDebug.withData("response", jSONObject);
        logDebug.withTag(g.b0);
        logDebug.log();
        String strOptString = jSONObject.optString("TrackingLink", null);
        if (strOptString != null) {
            xf.a(strOptString, this.b, this.c.b, null, null, null, pf.AUTO, false, null);
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        try {
            super.a(x5Var);
            throw null;
        } catch (Exception unused) {
            g.c0.remove(this.c.b);
        }
    }
}
