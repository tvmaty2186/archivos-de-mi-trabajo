package io.adjoe.sdk.internal;

import io.adjoe.core.net.g1;
import io.adjoe.core.net.x5;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k extends g1 {
    public final /* synthetic */ PlaytimePartnerApp.ViewListener b;

    public k(PlaytimePartnerApp.ViewListener viewListener) {
        this.b = viewListener;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        this.b.onFinished();
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        this.b.onError();
    }
}
