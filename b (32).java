package io.adjoe.executor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends Lambda implements Function0 {
    public final /* synthetic */ Function2 a;
    public final /* synthetic */ g b;
    public final /* synthetic */ e c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Function2 function2, g gVar, e eVar) {
        super(0);
        this.a = function2;
        this.b = gVar;
        this.c = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            this.a.invoke(this.b, this.c);
        } catch (Exception e) {
            this.c.invoke(e);
        }
        return Unit.a;
    }
}
