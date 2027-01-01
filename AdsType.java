package io.bidmachine;

import android.content.Context;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.adcom.ApiFramework;
import com.explorestack.protobuf.adcom.Placement;
import com.explorestack.protobuf.adcom.PlacementPosition;
import com.explorestack.protobuf.adcom.SizeUnit;
import com.explorestack.protobuf.adcom.VideoCreativeType;
import com.explorestack.protobuf.adcom.VideoPlacementType;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.az5;
import defpackage.br7;
import defpackage.md;
import defpackage.pra;
import defpackage.t0c;
import defpackage.tw2;
import defpackage.yg;
import defpackage.zg;
import io.bidmachine.AdContentType;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdsType;
import io.bidmachine.Constants;
import io.bidmachine.ContextProvider;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Interstitial' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class AdsType {
    public static final AdsType Interstitial;
    public static final AdsType Rewarded;

    @NonNull
    private final ApiRequest.ApiAuctionDataBinder binder;

    @NonNull
    private final String name;

    @NonNull
    private final br7[] placementBuilders;

    @NonNull
    private final Executor placementCreateExecutor;
    public static final AdsType Banner = new AdsType("Banner", 0, "banner", new ApiRequest.ApiAuctionDataBinder(), new br7[]{new yg(false)});
    public static final AdsType Native = new AdsType("Native", 3, "native", new ApiRequest.ApiAuctionDataBinder(), new br7[]{new io.bidmachine.displays.a(AdContentType.All)});
    private static final /* synthetic */ AdsType[] $VALUES = $values();

    private static /* synthetic */ AdsType[] $values() {
        return new AdsType[]{Banner, Interstitial, Rewarded, Native};
    }

    static {
        final boolean z = false;
        final boolean z2 = true;
        Interstitial = new AdsType("Interstitial", 1, "interstitial", new ApiRequest.ApiAuctionDataBinder(), new br7[]{new tw2(true), new br7(z2) { // from class: m5b
            public final boolean c;

            {
                super(AdContentType.Video);
                this.c = z2;
            }

            @Override // defpackage.br7
            public final md a(Ad ad) {
                if (!ad.hasVideo()) {
                    return null;
                }
                nyb nybVarB = b(ad);
                if (nybVarB != null) {
                    return nybVarB;
                }
                Ad.Video video = ad.getVideo();
                pw2 pw2Var = new pw2(ad);
                String adm = video.getAdm();
                if (adm == null || adm.length() == 0) {
                    ((ConcurrentHashMap) pw2Var.a()).remove("creativeAdm");
                    return pw2Var;
                }
                ((ConcurrentHashMap) pw2Var.a()).put("creativeAdm", adm);
                return pw2Var;
            }

            @Override // defpackage.br7
            public final Message.Builder d(ContextProvider contextProvider, pra praVar, AdsType adsType, Collection collection, List list, AdPlacementConfig adPlacementConfig, int i2) {
                Context context = contextProvider.getContext();
                context.getClass();
                Size sizeI = ci2.i(context);
                Placement.VideoPlacement.Builder linearValue = Placement.VideoPlacement.newBuilder().addApi(ApiFramework.API_FRAMEWORK_OMID_1_0).setSkip(this.c).setUnit(SizeUnit.SIZE_UNIT_DIPS).setPos(PlacementPosition.PLACEMENT_POSITION_FULLSCREEN).setW(sizeI.getWidth()).setH(sizeI.getHeight()).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_3_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_3_0).addAllMime(Constants.VIDEO_MIME_TYPES).setMinbitr(56).setMaxbitr(4096).setMindur(5).setMaxdur(30).setPtype(VideoPlacementType.VIDEO_PLACEMENT_TYPE_INTERSTITIAL).setLinearValue(1);
                HeaderBiddingPlacement.Builder builderC = c(contextProvider, praVar, adsType, collection, list, i2);
                if (adPlacementConfig == null && builderC != null) {
                    linearValue.addExtProto(Any.pack(builderC.build()));
                    return linearValue;
                }
                if (adPlacementConfig != null) {
                    linearValue.addExtProto(Any.pack(br7.e(adPlacementConfig, builderC)));
                }
                return linearValue;
            }
        }});
        Rewarded = new AdsType("Rewarded", 2, "rewarded", new ApiRequest.ApiAuctionDataBinder(), new br7[]{new tw2(true), new br7(z) { // from class: m5b
            public final boolean c;

            {
                super(AdContentType.Video);
                this.c = z;
            }

            @Override // defpackage.br7
            public final md a(Ad ad) {
                if (!ad.hasVideo()) {
                    return null;
                }
                nyb nybVarB = b(ad);
                if (nybVarB != null) {
                    return nybVarB;
                }
                Ad.Video video = ad.getVideo();
                pw2 pw2Var = new pw2(ad);
                String adm = video.getAdm();
                if (adm == null || adm.length() == 0) {
                    ((ConcurrentHashMap) pw2Var.a()).remove("creativeAdm");
                    return pw2Var;
                }
                ((ConcurrentHashMap) pw2Var.a()).put("creativeAdm", adm);
                return pw2Var;
            }

            @Override // defpackage.br7
            public final Message.Builder d(ContextProvider contextProvider, pra praVar, AdsType adsType, Collection collection, List list, AdPlacementConfig adPlacementConfig, int i2) {
                Context context = contextProvider.getContext();
                context.getClass();
                Size sizeI = ci2.i(context);
                Placement.VideoPlacement.Builder linearValue = Placement.VideoPlacement.newBuilder().addApi(ApiFramework.API_FRAMEWORK_OMID_1_0).setSkip(this.c).setUnit(SizeUnit.SIZE_UNIT_DIPS).setPos(PlacementPosition.PLACEMENT_POSITION_FULLSCREEN).setW(sizeI.getWidth()).setH(sizeI.getHeight()).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_3_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_3_0).addAllMime(Constants.VIDEO_MIME_TYPES).setMinbitr(56).setMaxbitr(4096).setMindur(5).setMaxdur(30).setPtype(VideoPlacementType.VIDEO_PLACEMENT_TYPE_INTERSTITIAL).setLinearValue(1);
                HeaderBiddingPlacement.Builder builderC = c(contextProvider, praVar, adsType, collection, list, i2);
                if (adPlacementConfig == null && builderC != null) {
                    linearValue.addExtProto(Any.pack(builderC.build()));
                    return linearValue;
                }
                if (adPlacementConfig != null) {
                    linearValue.addExtProto(Any.pack(br7.e(adPlacementConfig, builderC)));
                }
                return linearValue;
            }
        }});
    }

    private AdsType(@NonNull String str, @NonNull int i2, @NonNull String str2, ApiRequest.ApiAuctionDataBinder apiAuctionDataBinder, br7[] br7VarArr) {
        super(str, i2);
        this.name = str2;
        this.binder = apiAuctionDataBinder;
        this.placementBuilders = br7VarArr;
        this.placementCreateExecutor = Executors.newFixedThreadPool(Math.max(8, Runtime.getRuntime().availableProcessors() * 4));
    }

    public static AdsType valueOf(String str) {
        return (AdsType) Enum.valueOf(AdsType.class, str);
    }

    public static AdsType[] values() {
        return (AdsType[]) $VALUES.clone();
    }

    public void collectPlacements(@NonNull ContextProvider contextProvider, @NonNull AdRequest adRequest, @NonNull pra praVar, @NonNull Collection<NetworkConfig> collection, @NonNull List<Message.Builder> list, @NonNull List<NetworkAdUnit> list2, @Nullable AdPlacementConfig adPlacementConfig, int i2) {
        AdsType adsType = this;
        CountDownLatch countDownLatch = new CountDownLatch(adsType.placementBuilders.length);
        br7[] br7VarArr = adsType.placementBuilders;
        int length = br7VarArr.length;
        int i3 = 0;
        while (i3 < length) {
            br7 br7Var = br7VarArr[i3];
            if (adRequest.isPlacementBuilderMatch(br7Var)) {
                adsType.placementCreateExecutor.execute(new zg(adsType, br7Var, contextProvider, praVar, collection, list2, adPlacementConfig, i2, list, countDownLatch));
            } else {
                countDownLatch.countDown();
            }
            i3++;
            adsType = this;
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            az5.i(e);
        }
    }

    @Nullable
    public md createAdObjectParams(@NonNull String str, @NonNull Ad ad) {
        for (br7 br7Var : this.placementBuilders) {
            md mdVarA = br7Var.a(ad);
            if (mdVarA != null) {
                ((ConcurrentHashMap) mdVarA.a()).put("bidId", str);
                return mdVarA;
            }
        }
        return null;
    }

    @Nullable
    public NetworkAdapter findNetworkAdapter(@NonNull Ad ad) {
        HeaderBiddingAd headerBiddingAdObtainHeaderBiddingAd = obtainHeaderBiddingAd(ad);
        NetworkAdapter adapter = headerBiddingAdObtainHeaderBiddingAd != null ? NetworkRegistry.getAdapter(headerBiddingAdObtainHeaderBiddingAd.getBidder()) : null;
        if (adapter == null) {
            if (this == Native) {
                return NetworkRegistry.getAdapter("nast");
            }
            if (ad.hasDisplay()) {
                return NetworkRegistry.getAdapter(CampaignEx.JSON_KEY_MRAID);
            }
            if (ad.hasVideo()) {
                return NetworkRegistry.getAdapter("vast");
            }
        }
        return adapter;
    }

    @NonNull
    public ApiRequest.ApiAuctionDataBinder getBinder() {
        return this.binder;
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    public boolean isFullscreen() {
        return this == Interstitial || this == Rewarded;
    }

    @Nullable
    public HeaderBiddingAd obtainHeaderBiddingAd(@NonNull Ad ad) {
        for (br7 br7Var : this.placementBuilders) {
            t0c t0cVar = br7Var.b;
            HeaderBiddingAd headerBiddingAdB = t0c.b(ad);
            if (headerBiddingAdB != null) {
                return headerBiddingAdB;
            }
        }
        return null;
    }
}
