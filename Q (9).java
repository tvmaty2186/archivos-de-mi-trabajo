package io.adjoe.foundation;

import android.app.Activity;
import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class Q extends Lambda implements Function1 {
    public final /* synthetic */ Z a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(Z z, Activity activity, String str, String str2, Function1 function1, Function1 function2) {
        super(1);
        this.a = z;
        this.b = activity;
        this.c = str;
        this.d = str2;
        this.e = function1;
        this.f = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        J0 j0 = (J0) obj;
        j0.getClass();
        JoeLogger joeLogger = this.a.d;
        if (joeLogger != null) {
            JoeLogger.Log logTrace = joeLogger.trace("Login started successfully. Getting credential...");
            logTrace.withTag(AbstractC3010b0.b);
            logTrace.withData("Request", j0.a);
            logTrace.log();
        }
        Z z = this.a;
        Z.a(z, this.b, j0, new O(z, this.c, this.d, j0, this.e, this.f), new P(this.a, j0, this.f));
        return Unit.a;
    }
}
