package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class xb extends Lambda implements Function1 {
    public final /* synthetic */ RewardsConnectRegistrationListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(RewardsConnectRegistrationListener rewardsConnectRegistrationListener) {
        super(1);
        this.a = rewardsConnectRegistrationListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        exc.getClass();
        ((JoExecutorScope) g9.a.getValue()).ui(new wb(this.a, exc));
        return Unit.a;
    }
}
