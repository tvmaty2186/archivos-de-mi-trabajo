package io.adjoe.foundation;

import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.LoginFinish;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class M extends Lambda implements Function1 {
    public final /* synthetic */ Z a;
    public final /* synthetic */ Function1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Z z, Function1 function1) {
        super(1);
        this.a = z;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LoginFinish loginFinish = (LoginFinish) obj;
        loginFinish.getClass();
        JoeLogger joeLogger = this.a.d;
        if (joeLogger != null) {
            JoeLogger.Log logTrace = joeLogger.trace("Login finished successfully.");
            logTrace.withTag(AbstractC3010b0.b);
            logTrace.withData("Message", loginFinish.getMessage());
            logTrace.log();
        }
        this.b.invoke(loginFinish);
        return Unit.a;
    }
}
