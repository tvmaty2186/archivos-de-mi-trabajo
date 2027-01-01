package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.custom.PlaytimePayoutError;
import io.adjoe.sdk.custom.PlaytimePayoutListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m0 extends g1 {
    public final /* synthetic */ PlaytimePayoutListener b;

    public m0(PlaytimePayoutListener playtimePayoutListener) {
        this.b = playtimePayoutListener;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("JSONObject");
        logDebug.withData(io.adjoe.sdk.internal.o.a("response", jSONObject));
        logDebug.withTag(c1.n);
        logDebug.log();
        if (this.b != null) {
            try {
                this.b.onPayoutExecuted(jSONObject.getInt("Coins"));
            } catch (JSONException unused) {
                this.b.onPayoutError(new PlaytimePayoutError(bb.b.b()));
            }
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONArray jSONArray) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a JSON array response where a JSON object was expected");
        logWarn.withData(io.adjoe.sdk.internal.o.a("response", jSONArray));
        logWarn.withTag(c1.n);
        logWarn.log();
        PlaytimePayoutListener playtimePayoutListener = this.b;
        if (playtimePayoutListener != null) {
            playtimePayoutListener.onPayoutError(new PlaytimePayoutError(bb.a.b()));
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(String str) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a raw string response where a JSON object was expected");
        logWarn.withData(io.adjoe.sdk.internal.o.a("response", str));
        logWarn.withTag(c1.n);
        logWarn.log();
        PlaytimePayoutListener playtimePayoutListener = this.b;
        if (playtimePayoutListener != null) {
            playtimePayoutListener.onPayoutError(new PlaytimePayoutError(bb.c.b()));
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        try {
            super.a(x5Var);
            throw null;
        } catch (d1 unused) {
            PlaytimePayoutListener playtimePayoutListener = this.b;
            if (playtimePayoutListener != null) {
                int i2 = x5Var.a;
                int i3 = cb.d;
                playtimePayoutListener.onPayoutError(new PlaytimePayoutError(ga.a(i2, x5Var)));
            }
        }
    }
}
