package io.adjoe.foundation;

import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class T extends Lambda implements Function1 {
    public final /* synthetic */ Z a;
    public final /* synthetic */ U0 b;
    public final /* synthetic */ Function1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(Z z, U0 u0, Function1 function1) {
        super(1);
        this.a = z;
        this.b = u0;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        JoeLogger joeLogger = this.a.d;
        if (joeLogger != null) {
            JoeLogger.Log logTrace = joeLogger.trace("Registration finished successfully.");
            logTrace.withTag(AbstractC3010b0.a);
            logTrace.withData("RewardsConnectUUID", this.b.b);
            logTrace.withData("Message", str);
            logTrace.log();
        }
        this.c.invoke("User was successfully registered.");
        return Unit.a;
    }
}
