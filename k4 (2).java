package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k4 extends Lambda implements Function0 {
    public final /* synthetic */ g4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(g4 g4Var) {
        super(0);
        this.a = g4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("User was successfully logged in.");
        logDebug.withTag(f7.e);
        logDebug.log();
        this.a.onSuccess();
        return Unit.a;
    }
}
