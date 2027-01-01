package io.adjoe.core.net;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s6 extends Lambda implements Function0 {
    public final /* synthetic */ t6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(t6 t6Var) {
        super(0);
        this.a = t6Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return t6.a(this.a);
    }
}
