package io.adjoe.core.net;

import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.sdk.custom.PlaytimeCustom;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r8 implements AdjoeProtectionLibrary.FaceVerificationCallback {
    public final /* synthetic */ PlaytimeCustom.FaceVerificationCallback a;

    public r8(PlaytimeCustom.FaceVerificationCallback faceVerificationCallback) {
        this.a = faceVerificationCallback;
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationCallback
    public final void onAlreadyVerified() {
        this.a.onAlreadyVerified();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationCallback
    public final void onCancel() {
        this.a.onCancel();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationCallback
    public final void onError(Exception exc) {
        this.a.onError(exc);
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationCallback
    public final void onLivenessCheckFailed() {
        this.a.onLivenessCheckFailed();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationCallback
    public final void onMaxAttemptsReached() {
        this.a.onMaxAttemptsReached();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationCallback
    public final void onNotInitialized() {
        this.a.onNotInitialized();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationCallback
    public final void onPendingReview() {
        this.a.onPendingReview();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationCallback
    public final void onSuccess() {
        this.a.onSuccess();
    }

    @Override // io.adjoe.protection.AdjoeProtectionLibrary.FaceVerificationCallback
    public final void onTosIsNotAccepted() {
        this.a.onTosIsNotAccepted();
    }
}
