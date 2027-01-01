package io.adjoe.johttp;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m extends Lambda implements Function0 {
    public final /* synthetic */ Call a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Call call, int i2, Function1 function1, Function1 function2) {
        super(0);
        this.a = call;
        this.b = i2;
        this.c = function1;
        this.d = function2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.a(this.b + 1, this.c, this.d);
        return Unit.a;
    }
}
