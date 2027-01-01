package io.adjoe.foundation;

import io.adjoe.passkey.PasskeyException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class K extends Lambda implements Function1 {
    public final /* synthetic */ y1 a;
    public final /* synthetic */ Lambda b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public K(y1 y1Var, Function1 function1) {
        super(1);
        this.a = y1Var;
        this.b = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PasskeyException passkeyException = (PasskeyException) obj;
        passkeyException.getClass();
        if (this.a.a()) {
            this.b.invoke(passkeyException);
        }
        return Unit.a;
    }
}
