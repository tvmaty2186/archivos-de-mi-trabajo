package defpackage;

import com.explorestack.protobuf.adcom.Placement;
import io.bidmachine.AdFormat;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.MediaAssetType;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hv6 extends AdRequestParameters {
    public final List a;
    public boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv6(AdPlacementConfig adPlacementConfig) {
        super(adPlacementConfig);
        adPlacementConfig.getClass();
        this.b = true;
        AdFormat adFormat = adPlacementConfig.getAdFormat();
        if (adFormat instanceof AdFormat.Native) {
            this.a = ((AdFormat.Native) adFormat).getMediaAssetTypes();
            return;
        }
        List<MediaAssetType> list = MediaAssetType.DEFAULT;
        list.getClass();
        this.a = list;
    }

    public final boolean a(MediaAssetType mediaAssetType) {
        mediaAssetType.getClass();
        List list = this.a;
        return list.isEmpty() || list.contains(mediaAssetType) || list.contains(MediaAssetType.All);
    }

    @Override // io.bidmachine.AdRequestParameters
    public final eb0 checkPlacement(Placement placement) {
        placement.getClass();
        placement.getClass();
        if (placement.getDisplay().getNativefmt().getAssetCount() <= 0) {
            return eb0.b("Native assets not found");
        }
        return null;
    }

    @Override // io.bidmachine.AdRequestParameters
    public final boolean isParametersMatched(AdRequestParameters adRequestParameters) {
        adRequestParameters.getClass();
        if (!super.isParametersMatched(adRequestParameters) || !(adRequestParameters instanceof hv6)) {
            return false;
        }
        List list = ((hv6) adRequestParameters).a;
        return MediaAssetType.isAll(list) || list.containsAll(this.a);
    }
}
