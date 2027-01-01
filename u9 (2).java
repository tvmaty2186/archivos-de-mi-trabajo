package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u9 implements RewardsConnectRegistrationListener {
    public final /* synthetic */ RewardsConnectRegistrationListener a;

    public u9(RewardsConnectRegistrationListener rewardsConnectRegistrationListener) {
        this.a = rewardsConnectRegistrationListener;
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onFailure(RewardsConnectRegistrationFailureException rewardsConnectRegistrationFailureException) {
        rewardsConnectRegistrationFailureException.getClass();
        ((JoExecutorScope) g9.a.getValue()).ui(new s9(this.a, rewardsConnectRegistrationFailureException));
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onSuccess() {
        ((JoExecutorScope) g9.a.getValue()).ui(new t9(this.a));
    }
}
