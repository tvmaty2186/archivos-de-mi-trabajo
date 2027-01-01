package io.adjoe.executor;

import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o extends Lambda implements Function0 {
    public final /* synthetic */ Future a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Function0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Future future, boolean z, Function0 function0) {
        super(0);
        this.a = future;
        this.b = z;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (!this.a.isDone()) {
            if (this.b) {
                this.a.cancel(true);
            }
            Function0 function0 = this.c;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.a;
    }
}
