package defpackage;

import io.bidmachine.AdRequest;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.protobuf.ResponsePayload;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ex6 extends AdRequest {
    @Override // io.bidmachine.AdRequest
    public final pra createUnifiedAdRequestParams(AdRequestParameters adRequestParameters, u7a u7aVar, s12 s12Var) {
        return new dx6((hv6) adRequestParameters, u7aVar, s12Var);
    }

    @Override // io.bidmachine.AdRequest
    public final void processBidPayload(ResponsePayload responsePayload) {
        ((hv6) getAdRequestParameters()).b = false;
        super.processBidPayload(responsePayload);
    }
}
