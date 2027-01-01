package io.adjoe.core.net;

import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.sdk.custom.PlaytimeCustom;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s8 implements AdjoeProtectionLibrary.FaceVerificationStatusCallback {
    public final /* synthetic */ PlaytimeCustom.FaceVerificationStatusCallback a;

    public s8(PlaytimeCustom.FaceVerificationStatusCallback faceVerificationStatusCallback) {
        this.a = faceVerificationStatusCallback;
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationStatusCallback
    public final void onError(Exception exc) {
        this.a.onError(exc);
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationStatusCallback
    public final void onMaxAttemptsReached() {
        this.a.onMaxAttemptsReached();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationStatusCallback
    public final void onNotInitialized() {
        this.a.onNotInitialized();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationStatusCallback
    public final void onNotVerified() {
        this.a.onNotVerified();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationStatusCallback
    public final void onPendingReview() {
        this.a.onPendingReview();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationStatusCallback
    public final void onTosIsNotAccepted() {
        this.a.onTosIsNotAccepted();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationStatusCallback
    public final void onVerified() {
        this.a.onVerified();
    }
}
