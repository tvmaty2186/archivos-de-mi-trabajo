package io.adjoe.protection;

import android.app.Activity;
import com.facetec.sdk.FaceTecSessionActivity;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class b extends e.d {
    final /* synthetic */ int a;
    final /* synthetic */ s b;
    final /* synthetic */ AdjoeProtectionLibrary.FaceVerificationCallback c;
    final /* synthetic */ Activity d;
    final /* synthetic */ m e;
    final /* synthetic */ j f;

    public b(int i2, s sVar, AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback, Activity activity, m mVar, j jVar) {
        this.a = i2;
        this.b = sVar;
        this.c = faceVerificationCallback;
        this.d = activity;
        this.e = mVar;
        this.f = jVar;
    }

    @Override // io.adjoe.protection.e.d
    public final void a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("sessionToken");
            if (this.a != 2) {
                AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = this.c;
                if (faceVerificationCallback != null) {
                    faceVerificationCallback.onError(new AdjoeProtectionException("server error"));
                    return;
                }
                return;
            }
            e eVar = AdjoeProtectionLibrary.a;
            s sVar = this.b;
            io.adjoe.protection.core.u uVar = AdjoeProtectionLibrary.f;
            k kVar = new k(eVar, sVar, uVar, string, this.c);
            Activity activity = this.d;
            kVar.f = n.a(activity, sVar, uVar);
            FaceTecSessionActivity.createAndLaunchSession(activity, kVar, kVar.e);
        } catch (Exception e) {
            AdjoeProtectionLibrary.a.a("passport_verification_error_session", this.e, e);
            j jVar = this.f;
            AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback2 = this.c;
            AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("face verification error", e);
            jVar.getClass();
            if (faceVerificationCallback2 != null) {
                faceVerificationCallback2.onError(adjoeProtectionException);
            }
        }
    }

    @Override // io.adjoe.protection.e.c
    public final void a(Exception exc) {
        AdjoeProtectionLibrary.a.a("passport_verification_error_session", this.e, exc);
        j jVar = this.f;
        AdjoeProtectionLibrary.FaceVerificationCallback faceVerificationCallback = this.c;
        AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("Could not get the face verification session", exc);
        jVar.getClass();
        if (faceVerificationCallback != null) {
            faceVerificationCallback.onError(adjoeProtectionException);
        }
    }
}
