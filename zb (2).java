package io.adjoe.core.net;

import io.adjoe.sdk.connect.RewardsConnectResetFailureException;
import io.adjoe.sdk.connect.RewardsConnectResetListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zb extends Lambda implements Function1 {
    public final /* synthetic */ RewardsConnectResetListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(RewardsConnectResetListener rewardsConnectResetListener) {
        super(1);
        this.a = rewardsConnectResetListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        exc.getClass();
        this.a.onFailure(new RewardsConnectResetFailureException(exc.getMessage()));
        return Unit.a;
    }
}
