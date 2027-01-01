package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n1 extends g1 {
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ String c;

    public n1(HashMap map, String str) {
        this.b = map;
        this.c = str;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("getAndSaveIcons onError");
        logWarn.withTag(o1.a);
        logWarn.withError(x5Var);
        logWarn.log();
    }
}
