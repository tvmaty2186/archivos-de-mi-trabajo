package io.adjoe.protection;

import com.facetec.sdk.FaceTecFaceScanResultCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k extends a {
    private final j g;

    public k(e eVar, s sVar, io.adjoe.protection.core.u uVar, String str, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback) {
        super(eVar, sVar, uVar, str, faceVerificationCallback);
        this.g = new j();
    }

    @Override // io.adjoe.protection.a
    public final void a(FaceTecFaceScanResultCallback faceTecFaceScanResultCallback, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback) {
        faceTecFaceScanResultCallback.succeed();
        this.g.getClass();
        if (faceVerificationCallback != null) {
            faceVerificationCallback.onSuccess();
        }
    }
}
