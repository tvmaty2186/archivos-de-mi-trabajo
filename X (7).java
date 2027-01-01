package io.adjoe.foundation;

import android.app.Activity;
import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class X extends Lambda implements Function1 {
    public final /* synthetic */ Z a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(Z z, Activity activity, Function1 function1, String str, Function1 function2, Function1 function3) {
        super(1);
        this.a = z;
        this.b = activity;
        this.c = function1;
        this.d = str;
        this.e = function2;
        this.f = function3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        U0 u0 = (U0) obj;
        u0.getClass();
        JoeLogger joeLogger = this.a.d;
        if (joeLogger != null) {
            JoeLogger.Log logTrace = joeLogger.trace("Registration started successfully. Creating credential...");
            logTrace.withTag(AbstractC3010b0.a);
            logTrace.withData("Request", u0.a);
            logTrace.withData("RewardsConnectUUID", u0.b);
            logTrace.log();
        }
        Z z = this.a;
        Z.a(z, this.b, u0, new V(z, u0, this.c, this.d, this.e, this.f), new W(this.a, u0, this.f));
        return Unit.a;
    }
}
