package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.PasskeyData;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n4 extends Lambda implements Function1 {
    public final /* synthetic */ q4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(q4 q4Var) {
        super(1);
        this.a = q4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PasskeyData passkeyData = (PasskeyData) obj;
        passkeyData.getClass();
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("A new passkey was successfully created.");
        logTrace.withTag(f7.e);
        logTrace.withData(new Pair("RewardsConnectUUID", passkeyData.getUuid()));
        logTrace.log();
        i7 i7Var = this.a.c;
        i7Var.getClass();
        i7Var.a.trySetObject("rcp", passkeyData, (Class<PasskeyData>) PasskeyData.class, false);
        i7Var.b = passkeyData;
        return Unit.a;
    }
}
