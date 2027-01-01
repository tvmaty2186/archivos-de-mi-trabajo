package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p9 implements RewardsConnectRegistrationListener {
    public final /* synthetic */ u9 a;
    public final /* synthetic */ AsyncTimer b;

    public p9(u9 u9Var, AsyncTimer asyncTimer) {
        this.a = u9Var;
        this.b = asyncTimer;
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onFailure(RewardsConnectRegistrationFailureException rewardsConnectRegistrationFailureException) {
        rewardsConnectRegistrationFailureException.getClass();
        this.a.onFailure(rewardsConnectRegistrationFailureException);
        this.b.finish(true);
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onSuccess() {
        this.a.onSuccess();
        AsyncTimer.DefaultImpls.finish$default(this.b, false, 1, null);
    }
}
