package io.adjoe.protection;

import com.facetec.sdk.FaceTecFaceScanProcessor;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.facetec.sdk.FaceTecSessionResult;
import com.facetec.sdk.FaceTecSessionStatus;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends io.adjoe.protection.core.q implements FaceTecFaceScanProcessor {
    protected e a;
    private final j b = new j();
    protected AdjoeProtectionLibrary.FaceVerificationCallback c;
    protected s d;
    protected String e;
    protected m f;

    public a(e eVar, s sVar, io.adjoe.protection.core.u uVar, String str, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback) {
        this.a = eVar;
        this.c = faceVerificationCallback;
        this.d = sVar;
        this.e = str;
    }

    public abstract void a(FaceTecFaceScanResultCallback faceTecFaceScanResultCallback, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback);

    public final void processSessionWhileFaceTecSDKWaits(FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        if (faceTecSessionResult == null) {
            this.a.b("passport_verification_null_session_result", this.f);
            faceTecFaceScanResultCallback.cancel();
            j jVar = this.b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = this.c;
            jVar.getClass();
            if (faceVerificationCallback != null) {
                faceVerificationCallback.onCancel();
                return;
            }
            return;
        }
        if (faceTecSessionResult.getStatus() != FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY) {
            e eVar = this.a;
            m mVar = this.f;
            mVar.a("reason", faceTecSessionResult.getStatus().toString());
            eVar.b("passport_verification_liveness_not_completed_successfully", mVar);
            faceTecFaceScanResultCallback.cancel();
            j jVar2 = this.b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback2 = this.c;
            jVar2.getClass();
            if (faceVerificationCallback2 != null) {
                faceVerificationCallback2.onCancel();
                return;
            }
            return;
        }
        try {
            JSONObject jSONObjectA = f.a(this.d, faceTecSessionResult);
            e eVar2 = this.a;
            if (jSONObjectA != null) {
                eVar2.b(jSONObjectA.toString(), (e.c) new C0411a(faceTecFaceScanResultCallback));
                return;
            }
            eVar2.b("passport_verification_error", this.f);
            faceTecFaceScanResultCallback.cancel();
            j jVar3 = this.b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback3 = this.c;
            jVar3.getClass();
            if (faceVerificationCallback3 != null) {
                faceVerificationCallback3.onCancel();
            }
        } catch (JSONException e) {
            this.a.a("passport_verification_error", this.f, e);
            faceTecFaceScanResultCallback.cancel();
            j jVar4 = this.b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback4 = this.c;
            jVar4.getClass();
            if (faceVerificationCallback4 != null) {
                faceVerificationCallback4.onLivenessCheckFailed();
            }
        }
    }

    /* JADX INFO: renamed from: io.adjoe.protection.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class C0411a extends e.d {
        final /* synthetic */ FaceTecFaceScanResultCallback a;

        public C0411a(FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
            this.a = faceTecFaceScanResultCallback;
        }

        @Override // io.adjoe.protection.e.d
        public final void a(JSONObject jSONObject) {
            try {
                boolean z = jSONObject.getBoolean("ok");
                boolean z2 = jSONObject.getBoolean("retry");
                boolean z3 = jSONObject.getBoolean("alreadyEnrolled");
                boolean z4 = jSONObject.getBoolean("maxAttemptsReached");
                boolean z5 = jSONObject.getBoolean("pendingReview");
                if (z4) {
                    a aVar = a.this;
                    aVar.a.a("passport_verification_max_attemtps", aVar.f);
                    this.a.cancel();
                    j jVar = a.this.b;
                    AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = a.this.c;
                    jVar.getClass();
                    if (faceVerificationCallback != null) {
                        faceVerificationCallback.onMaxAttemptsReached();
                        return;
                    }
                    return;
                }
                if (z5) {
                    a aVar2 = a.this;
                    aVar2.a.a("passport_verification_pending_review", aVar2.f);
                    this.a.cancel();
                    j jVar2 = a.this.b;
                    AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback2 = a.this.c;
                    jVar2.getClass();
                    if (faceVerificationCallback2 != null) {
                        faceVerificationCallback2.onPendingReview();
                        return;
                    }
                    return;
                }
                if (z3) {
                    a aVar3 = a.this;
                    aVar3.a.a("passport_verification_already_enrolled", aVar3.f);
                    this.a.cancel();
                    j jVar3 = a.this.b;
                    AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback3 = a.this.c;
                    jVar3.getClass();
                    if (faceVerificationCallback3 != null) {
                        faceVerificationCallback3.onAlreadyVerified();
                        return;
                    }
                    return;
                }
                a aVar4 = a.this;
                if (z2) {
                    aVar4.a.a("passport_verification_retry", aVar4.f);
                    this.a.retry();
                    return;
                }
                if (z) {
                    aVar4.a.a("passport_verification_success", aVar4.f);
                    a.this.getClass();
                    a aVar5 = a.this;
                    aVar5.a(this.a, aVar5.c);
                    return;
                }
                aVar4.a.a("passport_verification_failed", aVar4.f);
                this.a.cancel();
                j jVar4 = a.this.b;
                AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback4 = a.this.c;
                jVar4.getClass();
                if (faceVerificationCallback4 != null) {
                    faceVerificationCallback4.onLivenessCheckFailed();
                }
            } catch (Exception e) {
                a aVar6 = a.this;
                aVar6.a.a("passport_verification_error", aVar6.f, e);
                this.a.cancel();
                j jVar5 = a.this.b;
                AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback5 = a.this.c;
                jVar5.getClass();
                if (faceVerificationCallback5 != null) {
                    faceVerificationCallback5.onLivenessCheckFailed();
                }
            }
        }

        @Override // io.adjoe.protection.e.c
        public final void a(Exception exc) {
            a aVar = a.this;
            aVar.a.a("passport_verification_error", aVar.f, exc);
            this.a.cancel();
            j jVar = a.this.b;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = a.this.c;
            jVar.getClass();
            if (faceVerificationCallback != null) {
                faceVerificationCallback.onLivenessCheckFailed();
            }
        }
    }
}
