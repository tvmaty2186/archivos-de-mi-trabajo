package defpackage;

import io.bidmachine.AdContentType;
import io.bidmachine.AdFormat;
import io.bidmachine.AdRequest;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.FullScreenAdRequest;
import io.bidmachine.FullScreenAdRequestParameters;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e55 extends FullScreenAdRequest.FullScreenRequestBuilder {
    @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
    public final AdRequest build(AdRequestParameters adRequestParameters) {
        return new f55((FullScreenAdRequestParameters) adRequestParameters);
    }

    @Override // io.bidmachine.AdRequest.AdRequestBuilderImpl
    public final AdRequestParameters createAdRequestParameters() {
        return new d55(this.adPlacementConfig, 0);
    }

    @Override // io.bidmachine.FullScreenAdRequest.FullScreenRequestBuilder
    public final FullScreenAdRequest.FullScreenRequestBuilder setAdContentType(AdContentType adContentType) {
        this.adPlacementConfig = this.adPlacementConfig.newBuilder(AdFormat.createInterstitial(adContentType)).build();
        return this;
    }
}
