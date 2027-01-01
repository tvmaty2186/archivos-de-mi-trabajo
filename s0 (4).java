package io.adjoe.core.net;

import android.content.Context;
import defpackage.qub;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeOptions;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s0 extends g1 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ PlaytimeOptions c;
    public final /* synthetic */ j6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ c1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(c1 c1Var, Context context, PlaytimeOptions playtimeOptions, j6 j6Var, boolean z) {
        super(0);
        this.f = c1Var;
        this.b = context;
        this.c = playtimeOptions;
        this.d = j6Var;
        this.e = z;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        a6 a6Var = new a6(jSONObject);
        c1.a(this.f, this.b, a6Var, 1, false, this.c.wrapper);
        c1.a(this.f, this.b, a6Var);
        j6 j6Var = this.d;
        Context context = this.b;
        if (!j6Var.b.isEmpty()) {
            fe feVarA = fe.b.a(context);
            Set setKeySet = j6Var.b.keySet();
            if (setKeySet != null && !setKeySet.isEmpty()) {
                try {
                    ((JoExecutorScope) g9.a.getValue()).io(new wd(feVarA, setKeySet));
                } catch (Exception e) {
                    qub.r(((JoeLogger) e7.a.getValue()).warn("Database operation failed"), new LogTag[]{fe.c}, e);
                }
            }
        }
        if (!j6Var.a.isEmpty()) {
            fe.b.a(context).a(j6Var.a.values());
        }
        if (this.e) {
            u5 u5Var = this.f.m;
            u5Var.a.set("full-app-list-sent_state", true);
            u5Var.b = true;
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        if (x5Var.a == 406) {
            try {
                c1.a(this.f, this.b, new a6(new JSONObject(x5Var.b)), 2, true, this.c.wrapper);
            } catch (Exception e) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Exception while handling init response");
                logWarn.withError(e);
                logWarn.withTag(c1.n);
                logWarn.log();
            }
        }
        super.a(x5Var);
        throw null;
    }
}
