package io.adjoe.foundation;

import android.os.CancellationSignal;
import io.adjoe.passkey.PasskeyException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class L extends Lambda implements Function0 {
    public final /* synthetic */ CancellationSignal a;
    public final /* synthetic */ Lambda b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public L(CancellationSignal cancellationSignal, Function1 function1) {
        super(0);
        this.a = cancellationSignal;
        this.b = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.cancel();
        this.b.invoke(new PasskeyException("User canceled.", null, 2, null));
        return Unit.a;
    }
}
