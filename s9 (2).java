package io.adjoe.core.net;

import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s9 extends Lambda implements Function0 {
    public final /* synthetic */ RewardsConnectRegistrationListener a;
    public final /* synthetic */ RewardsConnectRegistrationFailureException b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(RewardsConnectRegistrationListener rewardsConnectRegistrationListener, RewardsConnectRegistrationFailureException rewardsConnectRegistrationFailureException) {
        super(0);
        this.a = rewardsConnectRegistrationListener;
        this.b = rewardsConnectRegistrationFailureException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.onFailure(this.b);
        return Unit.a;
    }
}
