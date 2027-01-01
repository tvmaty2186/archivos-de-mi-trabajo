package io.adjoe.foundation;

import io.adjoe.passkey.PasskeyException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class H extends Lambda implements Function1 {
    public final /* synthetic */ K a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(K k) {
        super(1);
        this.a = k;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        exc.getClass();
        this.a.invoke(new PasskeyException(null, exc, 1, null));
        return Unit.a;
    }
}
