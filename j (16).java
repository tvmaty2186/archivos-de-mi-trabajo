package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j implements RewardsConnectRegistrationListener {
    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onFailure(RewardsConnectRegistrationFailureException rewardsConnectRegistrationFailureException) {
        JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Method showRegisterRewardsConnect is called unsuccessfully");
        logError.withTag(n.d);
        logError.withError(rewardsConnectRegistrationFailureException);
        logError.log();
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onSuccess() {
        JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("Method showRegisterRewardsConnect is called successfully");
        logTrace.withTag(n.d);
        logTrace.log();
    }
}
