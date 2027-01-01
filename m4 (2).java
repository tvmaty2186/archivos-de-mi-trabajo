package io.adjoe.core.net;

import io.adjoe.passkey.LoginFinish;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m4 extends Lambda implements Function1 {
    public final /* synthetic */ k4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(k4 k4Var) {
        super(1);
        this.a = k4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((LoginFinish) obj).getClass();
        this.a.invoke();
        return Unit.a;
    }
}
