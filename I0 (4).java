package io.adjoe.foundation;

import android.os.Build;
import io.adjoe.johttp.Call;
import io.adjoe.johttp.EmptyResponse;
import io.adjoe.johttp.JoHttp;
import io.adjoe.johttp.Request;
import io.adjoe.logging.backend.dto.BatchSDKLogsRequest;
import io.adjoe.logging.backend.dto.SDKLogRequest;
import io.adjoe.logging.backend.dto.SDKMetaDataRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class I0 {
    public final JoHttp a;
    public final K0 b;

    public I0(JoHttp joHttp, K0 k0) {
        joHttp.getClass();
        k0.getClass();
        this.a = joHttp;
        this.b = k0;
    }

    public final void a(C3049v0 c3049v0, C3034n0 c3034n0, C3036o0 c3036o0) {
        c3049v0.getClass();
        c3034n0.getClass();
        c3036o0.getClass();
        if (c3049v0.a.length == 0) {
            c3034n0.invoke();
            return;
        }
        K0 k0 = this.b;
        String sDKHash = k0.a.getSDKHash();
        if (sDKHash == null) {
            sDKHash = "";
        }
        String wrapper = k0.a.getWrapper();
        String sDKVersion = k0.a.getSDKVersion();
        k0.a.getOSVersion();
        String str = Build.VERSION.RELEASE;
        k0.a.getClass();
        String userUUID = k0.a.getUserUUID();
        String appID = k0.a.getAppID();
        k0.a.getDeviceModel();
        BatchSDKLogsRequest batchSDKLogsRequest = new BatchSDKLogsRequest(new SDKMetaDataRequest(sDKHash, wrapper, sDKVersion, str, "Android", appID, Build.MODEL, userUUID, k0.a.getExternalUserUUID(), k0.a.getRewardsConnectUUID(), k0.a.getDeviceID()), new SDKLogRequest("RSA-OAEP-256+AES-256-GCM", c3049v0.a()));
        JoHttp joHttp = this.a;
        Request.Companion companion = Request.INSTANCE;
        Call call = new Call(joHttp, companion.post(companion.stringToUrl("/v1/sdk-monitoring/log"), new F0(D0.a, batchSDKLogsRequest)), EmptyResponse.class, null, 8, null);
        call.onSuccess(new G0(c3034n0));
        call.onFailure(new H0(c3036o0));
        call.enqueue();
    }
}
