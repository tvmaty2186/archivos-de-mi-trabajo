package io.adjoe.foundation;

import io.adjoe.johttp.HttpError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class R0 extends Lambda implements Function1 {
    public final /* synthetic */ v1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(v1 v1Var) {
        super(1);
        this.a = v1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HttpError httpError = (HttpError) obj;
        httpError.getClass();
        this.a.invoke(new T0(httpError));
        return Unit.a;
    }
}
