package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.PasskeyData;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o4 extends Lambda implements Function1 {
    public final /* synthetic */ q4 a;
    public final /* synthetic */ g4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(q4 q4Var, g4 g4Var) {
        super(1);
        this.a = q4Var;
        this.b = g4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((String) obj).getClass();
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("User was successfully registered.");
        logDebug.withTag(f7.e);
        PasskeyData passkeyData = this.a.c.b;
        logDebug.withData(new Pair("RewardsConnectUUID", passkeyData != null ? passkeyData.getUuid() : null));
        logDebug.log();
        this.b.onSuccess();
        return Unit.a;
    }
}
