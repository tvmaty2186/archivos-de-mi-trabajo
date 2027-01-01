package io.adjoe.executor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d extends Lambda implements Function0 {
    public final /* synthetic */ AsyncCall a;
    public final /* synthetic */ Exception b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AsyncCall asyncCall, Exception exc) {
        super(0);
        this.a = asyncCall;
        this.b = exc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.a.f;
        if (function1 != null) {
            function1.invoke(this.b);
        }
        return Unit.a;
    }
}
