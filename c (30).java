package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements ed {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ AdjoeActivity d;

    public c(AdjoeActivity adjoeActivity, String str, String str2, String str3) {
        this.d = adjoeActivity;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // io.adjoe.core.net.ed
    public final void a(md mdVar) {
        this.d.a(mdVar, this.a);
    }

    @Override // io.adjoe.core.net.ed
    public final void onError(Exception exc) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("unable to execute s2s Click");
        logWarn.withError(exc);
        logWarn.withTag(AdjoeActivity.s);
        logWarn.log();
        this.d.a(this.b, this.c, this.a, exc);
    }
}
