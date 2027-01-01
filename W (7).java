package io.adjoe.foundation;

import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.PasskeyException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class W extends Lambda implements Function1 {
    public final /* synthetic */ Z a;
    public final /* synthetic */ U0 b;
    public final /* synthetic */ Function1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(Z z, U0 u0, Function1 function1) {
        super(1);
        this.a = z;
        this.b = u0;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PasskeyException passkeyException = (PasskeyException) obj;
        passkeyException.getClass();
        JoeLogger joeLogger = this.a.d;
        if (joeLogger != null) {
            JoeLogger.Log logError = joeLogger.error("Creating credential failed");
            logError.withTag(AbstractC3010b0.a);
            logError.withData("Request", this.b.a);
            logError.withData("RewardsConnectUUID", this.b.b);
            logError.withError(passkeyException);
            logError.log();
        }
        this.c.invoke(passkeyException);
        return Unit.a;
    }
}
