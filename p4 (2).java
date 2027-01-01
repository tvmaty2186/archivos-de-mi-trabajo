package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.PasskeyException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p4 extends Lambda implements Function1 {
    public final /* synthetic */ g4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(g4 g4Var) {
        super(1);
        this.a = g4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PasskeyException passkeyException = (PasskeyException) obj;
        passkeyException.getClass();
        JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("User registration failed.");
        logError.withError(passkeyException);
        logError.log();
        this.a.onFailure(new RewardsConnectRegistrationFailureException(passkeyException));
        return Unit.a;
    }
}
