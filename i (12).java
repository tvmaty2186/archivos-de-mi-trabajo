package io.adjoe.executor;

import defpackage.u44;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i extends Lambda implements Function1 {
    public final /* synthetic */ u44 a;
    public final /* synthetic */ JoExecutor.Type b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(u44 u44Var, JoExecutor.Type type) {
        super(1);
        this.a = u44Var;
        this.b = type;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        th.getClass();
        u44 u44Var = this.a;
        JoExecutor.Type type = this.b;
        String name = Thread.currentThread().getName();
        name.getClass();
        u44Var.invoke(type, name, th);
        return Unit.a;
    }
}
