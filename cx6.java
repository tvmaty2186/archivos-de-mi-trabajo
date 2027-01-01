package defpackage;

import io.bidmachine.AdRequest;
import io.bidmachine.AdRequestParameters;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cx6 extends AdRequest.AdRequestBuilderImpl {
    @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
    public final AdRequest build(AdRequestParameters adRequestParameters) {
        return new ex6((hv6) adRequestParameters);
    }

    @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
    public final AdRequestParameters createAdRequestParameters() {
        return new hv6(this.adPlacementConfig);
    }
}
