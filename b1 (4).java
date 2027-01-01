package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.custom.PlaytimeRewardListener;
import io.adjoe.sdk.custom.PlaytimeRewardResponse;
import io.adjoe.sdk.custom.PlaytimeRewardResponseError;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b1 extends g1 {
    public final /* synthetic */ PlaytimeRewardListener b;

    public b1(PlaytimeRewardListener playtimeRewardListener) {
        this.b = playtimeRewardListener;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("JSONObject");
        logWarn.withData(io.adjoe.sdk.internal.o.a("response", jSONObject));
        logWarn.withTag(c1.n);
        logWarn.log();
        if (this.b != null) {
            try {
                this.b.onUserReceivesReward(new PlaytimeRewardResponse(jSONObject));
            } catch (JSONException unused) {
                this.b.onUserReceivesRewardError(new PlaytimeRewardResponseError(bb.b.b()));
            }
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONArray jSONArray) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a JSON array response where a JSON object was expected\"");
        logWarn.withData(io.adjoe.sdk.internal.o.a("response", jSONArray));
        logWarn.withTag(c1.n);
        logWarn.log();
        PlaytimeRewardListener playtimeRewardListener = this.b;
        if (playtimeRewardListener != null) {
            playtimeRewardListener.onUserReceivesRewardError(new PlaytimeRewardResponseError(bb.a.b()));
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(String str) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Received a raw string response where a JSON object was expected");
        logWarn.withData(io.adjoe.sdk.internal.o.a("response", str));
        logWarn.withTag(c1.n);
        logWarn.log();
        PlaytimeRewardListener playtimeRewardListener = this.b;
        if (playtimeRewardListener != null) {
            playtimeRewardListener.onUserReceivesRewardError(new PlaytimeRewardResponseError(bb.c.b()));
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        try {
            super.a(x5Var);
            throw null;
        } catch (d1 e) {
            PlaytimeRewardListener playtimeRewardListener = this.b;
            if (playtimeRewardListener != null) {
                int i2 = e.a;
                int i3 = cb.d;
                playtimeRewardListener.onUserReceivesRewardError(new PlaytimeRewardResponseError(ga.a(i2, e)));
            }
        }
    }
}
