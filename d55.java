package defpackage;

import com.explorestack.protobuf.adcom.Placement;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.FullScreenAdRequestParameters;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d55 extends FullScreenAdRequestParameters {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d55(AdPlacementConfig adPlacementConfig, int i2) {
        super(adPlacementConfig);
        this.a = i2;
        adPlacementConfig.getClass();
        switch (i2) {
            case 1:
                super(adPlacementConfig);
                break;
            default:
                break;
        }
    }

    @Override // io.bidmachine.AdRequestParameters
    public final eb0 checkPlacement(Placement placement) {
        int i2 = this.a;
        placement.getClass();
        switch (i2) {
            case 0:
                placement.getClass();
                if (placement.getReward()) {
                    return eb0.b("Rewarded placement used for interstitial placement");
                }
                Placement.DisplayPlacement display = placement.getDisplay();
                display.getClass();
                if ((display == Placement.DisplayPlacement.getDefaultInstance() || !display.getInstl()) && placement.getVideo() == Placement.VideoPlacement.getDefaultInstance()) {
                    return eb0.b("DisplayPlacement must have 'Instl' parameter - true. Or VideoPlacement must not be a default instance");
                }
                return null;
            default:
                placement.getClass();
                if (placement.getReward()) {
                    return null;
                }
                return eb0.b("It's is not rewarded placement. 'Reward' parameter in placement must be true");
        }
    }
}
