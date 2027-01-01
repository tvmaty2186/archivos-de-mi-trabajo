package defpackage;

import com.explorestack.protobuf.adcom.Placement;
import io.bidmachine.AdFormat;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.BannerAdSize;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gc0 extends AdRequestParameters {
    public final BannerAdSize a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc0(AdPlacementConfig adPlacementConfig) {
        super(adPlacementConfig);
        adPlacementConfig.getClass();
        AdFormat adFormat = adPlacementConfig.getAdFormat();
        if (adFormat instanceof AdFormat.Banner) {
            this.a = ((AdFormat.Banner) adFormat).getBannerAdSize();
        } else {
            this.a = BannerAdSize.Banner;
        }
    }

    @Override // io.bidmachine.AdRequestParameters
    public final eb0 checkPlacement(Placement placement) {
        placement.getClass();
        placement.getClass();
        BannerAdSize bannerAdSize = this.a;
        bannerAdSize.getClass();
        Placement.DisplayPlacement display = placement.getDisplay();
        display.getClass();
        if (display == Placement.DisplayPlacement.getDefaultInstance()) {
            return eb0.b("DisplayPlacement must not be a default instance");
        }
        if (display.getInstl()) {
            return eb0.b("It's is not banner placement. 'Instl' parameter in placement - true");
        }
        int w = display.getW();
        int h2 = display.getH();
        if (bannerAdSize.isSuitable(w, h2)) {
            return null;
        }
        return eb0.b("Incorrect DisplayPlacement size. Current size - " + bannerAdSize.getWidth() + 'x' + bannerAdSize.getHeight() + ", placement size - " + w + 'x' + h2);
    }

    @Override // io.bidmachine.AdRequestParameters
    public final boolean isParametersMatched(AdRequestParameters adRequestParameters) {
        adRequestParameters.getClass();
        if (super.isParametersMatched(adRequestParameters) && (adRequestParameters instanceof gc0)) {
            return this.a.isSuitable(((gc0) adRequestParameters).a);
        }
        return false;
    }
}
