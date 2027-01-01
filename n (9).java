package io.adjoe.johttp;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n extends Lambda implements Function0 {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ HttpError b;
    public final /* synthetic */ Call c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Function1 function1, HttpError httpError, Call call) {
        super(0);
        this.a = function1;
        this.b = httpError;
        this.c = call;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.a;
        if (function1 != null) {
            function1.invoke(this.b);
        }
        Call.access$clear(this.c);
        return Unit.a;
    }
}
