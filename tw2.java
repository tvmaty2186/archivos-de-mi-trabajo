package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Size;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.adcom.ApiFramework;
import com.explorestack.protobuf.adcom.Placement;
import com.explorestack.protobuf.adcom.PlacementPosition;
import com.explorestack.protobuf.adcom.SizeUnit;
import com.tapjoy.TJAdUnitConstants;
import io.bidmachine.AdContentType;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdsType;
import io.bidmachine.Constants;
import io.bidmachine.ContextProvider;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class tw2 extends br7 {
    public final boolean c;

    public tw2(boolean z) {
        super(AdContentType.Static);
        this.c = z;
    }

    @Override // defpackage.br7
    public final md a(Ad ad) {
        if (!ad.hasDisplay()) {
            return null;
        }
        Ad.Display display = ad.getDisplay();
        md mdVarB = b(ad);
        if (mdVarB == null) {
            if (TextUtils.isEmpty(display.getAdm())) {
                return null;
            }
            mdVarB = new pw2(ad);
            String adm = display.getAdm();
            if (adm == null || adm.length() == 0) {
                ((ConcurrentHashMap) mdVarB.a()).remove("creativeAdm");
            } else {
                ((ConcurrentHashMap) mdVarB.a()).put("creativeAdm", adm);
            }
        }
        int w = display.getW();
        ((ConcurrentHashMap) mdVarB.a()).put(TJAdUnitConstants.String.WIDTH, Integer.valueOf(w));
        int h2 = display.getH();
        ((ConcurrentHashMap) mdVarB.a()).put(TJAdUnitConstants.String.HEIGHT, Integer.valueOf(h2));
        return mdVarB;
    }

    @Override // defpackage.br7
    public final Message.Builder d(ContextProvider contextProvider, pra praVar, AdsType adsType, Collection collection, List list, AdPlacementConfig adPlacementConfig, int i2) {
        Size sizeF = f(contextProvider, praVar);
        Placement.DisplayPlacement.Builder h2 = Placement.DisplayPlacement.newBuilder().addApi(ApiFramework.API_FRAMEWORK_MRAID_2_0).addApi(ApiFramework.API_FRAMEWORK_OMID_1_0).setUnit(SizeUnit.SIZE_UNIT_DIPS).addAllMime(Constants.IMAGE_MIME_TYPES).setW(sizeF.getWidth()).setH(sizeF.getHeight());
        if (this.c) {
            h2.setInstl(true);
            h2.setPos(PlacementPosition.PLACEMENT_POSITION_FULLSCREEN);
        }
        HeaderBiddingPlacement.Builder builderC = c(contextProvider, praVar, adsType, collection, list, i2);
        if (adPlacementConfig == null && builderC != null) {
            h2.addExtProto(Any.pack(builderC.build()));
            return h2;
        }
        if (adPlacementConfig != null) {
            h2.addExtProto(Any.pack(br7.e(adPlacementConfig, builderC)));
        }
        return h2;
    }

    public Size f(ContextProvider contextProvider, pra praVar) {
        Context context = contextProvider.getContext();
        context.getClass();
        return ci2.i(context);
    }
}
