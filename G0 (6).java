package io.adjoe.foundation;

import io.adjoe.johttp.Response;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class G0 extends Lambda implements Function1 {
    public final /* synthetic */ C3034n0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(C3034n0 c3034n0) {
        super(1);
        this.a = c3034n0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((Response) obj).getClass();
        this.a.invoke();
        return Unit.a;
    }
}
