package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.sdk.PlaytimeOptions;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t0 extends g1 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ PlaytimeOptions c;
    public final /* synthetic */ c1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(c1 c1Var, Context context, PlaytimeOptions playtimeOptions) {
        super(0);
        this.d = c1Var;
        this.b = context;
        this.c = playtimeOptions;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        a6 a6Var = new a6(jSONObject);
        c1.a(this.d, this.b, a6Var, 1, true, this.c.wrapper);
        c1.a(this.d, this.b, a6Var);
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        super.a(x5Var);
        throw null;
    }
}
