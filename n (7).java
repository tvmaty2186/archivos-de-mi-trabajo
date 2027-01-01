package io.adjoe.executor;

import defpackage.u44;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n extends Lambda implements u44 {
    public final /* synthetic */ u44 a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u44 u44Var, String str) {
        super(3);
        this.a = u44Var;
        this.b = str;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Throwable th = (Throwable) obj3;
        ((JoExecutor.Type) obj).getClass();
        ((String) obj2).getClass();
        th.getClass();
        String name = Thread.currentThread().getName();
        this.a.invoke(m.a, this.b + " (" + name + ')', th);
        return Unit.a;
    }
}
