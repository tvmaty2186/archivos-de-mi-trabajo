package io.adjoe.executor;

import java.util.concurrent.TimeoutException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h extends Lambda implements Function0 {
    public final /* synthetic */ AsyncCall a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AsyncCall asyncCall) {
        super(0);
        this.a = asyncCall;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AsyncCall asyncCall = this.a;
        Function0 function0 = asyncCall.g;
        if (function0 != null) {
            function0.invoke();
        } else {
            Function1 function1 = asyncCall.f;
            if (function1 != null) {
                function1.invoke(new TimeoutException("Timed out after " + this.a.b.toMillis() + "ms"));
            }
        }
        return Unit.a;
    }
}
