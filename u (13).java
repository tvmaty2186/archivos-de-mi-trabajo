package io.bidmachine;

import android.content.Context;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.adcom.Placement;
import defpackage.az5;
import defpackage.cx6;
import defpackage.dz8;
import defpackage.e55;
import defpackage.lc0;
import defpackage.t57;
import defpackage.z5c;
import io.bidmachine.protobuf.RequestTokenPayload;
import io.bidmachine.protobuf.TokenConfiguration;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class u {
    public static final BidMachineTrackingObject a = new BidMachineTrackingObject();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    public static void a(Context context, RequestTokenPayload.Builder builder, AdPlacementConfig adPlacementConfig) {
        AdRequest.AdRequestBuilderImpl cx6Var;
        try {
            AdFormat adFormat = adPlacementConfig.getAdFormat();
            if (adFormat instanceof AdFormat.Banner) {
                cx6Var = new lc0(adPlacementConfig);
            } else if (adFormat instanceof AdFormat.Interstitial) {
                cx6Var = new e55(adPlacementConfig);
            } else if (adFormat instanceof AdFormat.Rewarded) {
                cx6Var = new dz8(adPlacementConfig);
            } else {
                cx6Var = adFormat instanceof AdFormat.Native ? new cx6(adPlacementConfig) : null;
            }
            AdRequest adRequestBuild = cx6Var == null ? null : cx6Var.build();
            if (adRequestBuild == null) {
                return;
            }
            NetworkRegistry.registerAndInitializeCoreNetworks(context);
            AdFormat adFormat2 = adPlacementConfig.getAdFormat();
            TokenConfiguration tokenConfigurationBuild = adFormat2 == null ? null : (TokenConfiguration) b.get(adFormat2);
            if (tokenConfigurationBuild == null) {
                tokenConfigurationBuild = TokenConfiguration.newBuilder().setExpirationTime(300).build();
            }
            HeaderBiddingPlacement.Builder builderNewBuilder = HeaderBiddingPlacement.newBuilder();
            for (Message.Builder builder2 : adRequestBuild.collectPlacementFormats(context, tokenConfigurationBuild.getAdNetworksList(), null)) {
                if (builder2 instanceof Placement.DisplayPlacement.Builder) {
                    b(builderNewBuilder, ((Placement.DisplayPlacement.Builder) builder2).getExtProtoList());
                } else if (builder2 instanceof Placement.VideoPlacement.Builder) {
                    b(builderNewBuilder, ((Placement.VideoPlacement.Builder) builder2).getExtProtoList());
                }
            }
            if (builderNewBuilder.getAdUnitsList().isEmpty()) {
                return;
            }
            BidToken bidToken = new BidToken(adRequestBuild, tokenConfigurationBuild.getExpirationTime(), new t57(18));
            c.put(bidToken.getId(), bidToken);
            bidToken.startExpiration();
            builder.getPlacementBuilder().setHbPlacement(builderNewBuilder);
            builder.setTokenHashValue(bidToken.getId());
            az5.b("BidTokenManager", new z5c(bidToken, 0));
        } catch (Throwable unused) {
            c(builder.getTokenHashValue());
        }
    }

    public static void b(HeaderBiddingPlacement.Builder builder, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                builder.addAllAdUnits(((HeaderBiddingPlacement) ((Any) it.next()).unpack(HeaderBiddingPlacement.class)).getAdUnitsList());
            } catch (Throwable unused) {
            }
        }
    }

    public static BidToken c(String str) {
        BidToken bidToken = (BidToken) c.remove(str);
        if (bidToken != null) {
            bidToken.stopExpiration();
        }
        return bidToken;
    }
}
