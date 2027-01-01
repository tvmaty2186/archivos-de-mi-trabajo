package io.bidmachine.displays;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.adcom.NativeDataAssetType;
import com.explorestack.protobuf.adcom.NativeImageAssetType;
import com.explorestack.protobuf.adcom.Placement;
import com.explorestack.protobuf.adcom.SizeUnit;
import com.explorestack.protobuf.adcom.VideoCreativeType;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.br7;
import defpackage.dx6;
import defpackage.gv6;
import defpackage.md;
import defpackage.nyb;
import defpackage.pra;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdsType;
import io.bidmachine.Constants;
import io.bidmachine.ContextProvider;
import io.bidmachine.MediaAssetType;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends br7 {
    public static final Lazy c = kotlin.a.b(new Function0() { // from class: io.bidmachine.displays.NativePlacementBuilder$g
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder invoke() {
            return Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE).setReq(true).setTitle(Placement.DisplayPlacement.NativeFormat.AssetFormat.TitleAssetFormat.newBuilder().setLen(104).build());
        }
    });
    public static final Lazy d = kotlin.a.b(new Function0() { // from class: io.bidmachine.displays.NativePlacementBuilder$c
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder invoke() {
            return Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(127).setReq(true).setData(Placement.DisplayPlacement.NativeFormat.AssetFormat.DataAssetFormat.newBuilder().setType(NativeDataAssetType.NATIVE_DATA_ASSET_TYPE_DESC).build());
        }
    });
    public static final Lazy e = kotlin.a.b(new Function0() { // from class: io.bidmachine.displays.NativePlacementBuilder$b
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder invoke() {
            return Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(8).setReq(true).setData(Placement.DisplayPlacement.NativeFormat.AssetFormat.DataAssetFormat.newBuilder().setType(NativeDataAssetType.NATIVE_DATA_ASSET_TYPE_CTA_TEXT).build());
        }
    });
    public static final Lazy f = kotlin.a.b(new Function0() { // from class: io.bidmachine.displays.NativePlacementBuilder$f
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder invoke() {
            return Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(7).setReq(false).setData(Placement.DisplayPlacement.NativeFormat.AssetFormat.DataAssetFormat.newBuilder().setType(NativeDataAssetType.NATIVE_DATA_ASSET_TYPE_RATING).build());
        }
    });
    public static final Lazy g = kotlin.a.b(new Function0() { // from class: io.bidmachine.displays.NativePlacementBuilder$a
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder invoke() {
            return Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(101).setReq(false);
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f3157h = kotlin.a.b(new Function0() { // from class: io.bidmachine.displays.NativePlacementBuilder$e
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder invoke() {
            return Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(102).setReq(false);
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy f3158i = kotlin.a.b(new Function0() { // from class: io.bidmachine.displays.NativePlacementBuilder$d
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder invoke() {
            return Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(103).setReq(false);
        }
    });

    @Override // defpackage.br7
    public final md a(Ad ad) {
        ad.getClass();
        nyb nybVarB = b(ad);
        return (nybVarB == null && ad.hasDisplay() && ad.getDisplay().hasNative()) ? new gv6(ad) : nybVarB;
    }

    @Override // defpackage.br7
    public final Message.Builder d(ContextProvider contextProvider, pra praVar, AdsType adsType, Collection collection, List list, AdPlacementConfig adPlacementConfig, int i2) {
        dx6 dx6Var = (dx6) praVar;
        contextProvider.getClass();
        dx6Var.getClass();
        collection.getClass();
        list.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderNewBuilder = Placement.DisplayPlacement.NativeFormat.newBuilder();
        Object value = c.getValue();
        value.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset = builderNewBuilder.addAsset((Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder) value);
        Object value2 = d.getValue();
        value2.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset2 = builderAddAsset.addAsset((Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder) value2);
        Object value3 = e.getValue();
        value3.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset3 = builderAddAsset2.addAsset((Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder) value3);
        Object value4 = f.getValue();
        value4.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset4 = builderAddAsset3.addAsset((Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder) value4);
        Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder req = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE).setReq(dx6Var.a().a(MediaAssetType.Icon));
        Placement.DisplayPlacement.NativeFormat.AssetFormat.ImageAssetFormat.Builder type = Placement.DisplayPlacement.NativeFormat.AssetFormat.ImageAssetFormat.newBuilder().setType(NativeImageAssetType.NATIVE_IMAGE_ASSET_TYPE_ICON_IMAGE);
        List<String> list2 = Constants.IMAGE_MIME_TYPES;
        Placement.DisplayPlacement.NativeFormat.AssetFormat assetFormatBuild = req.setImg(type.addAllMime(list2).build()).build();
        assetFormatBuild.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset5 = builderAddAsset4.addAsset(assetFormatBuild);
        Placement.DisplayPlacement.NativeFormat.AssetFormat assetFormatBuild2 = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(128).setReq(dx6Var.a().a(MediaAssetType.Image)).setImg(Placement.DisplayPlacement.NativeFormat.AssetFormat.ImageAssetFormat.newBuilder().setType(NativeImageAssetType.NATIVE_IMAGE_ASSET_TYPE_MAIN_IMAGE).addAllMime(list2).build()).build();
        assetFormatBuild2.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset6 = builderAddAsset5.addAsset(assetFormatBuild2);
        Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder req2 = Placement.DisplayPlacement.NativeFormat.AssetFormat.newBuilder().setId(4).setReq(dx6Var.a().a(MediaAssetType.Video));
        Placement.VideoPlacement.Builder builderAddCtype = Placement.VideoPlacement.newBuilder().setSkip(false).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_3_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_2_0).addCtype(VideoCreativeType.VIDEO_CREATIVE_TYPE_VAST_WRAPPER_3_0);
        List<String> list3 = Constants.VIDEO_MIME_TYPES;
        Placement.DisplayPlacement.NativeFormat.AssetFormat assetFormatBuild3 = req2.setVideo(builderAddCtype.addAllMime(list3).setMinbitr(56).setMaxbitr(4096).setMindur(5).setMaxdur(30).setLinearValue(1).build()).build();
        assetFormatBuild3.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset7 = builderAddAsset6.addAsset(assetFormatBuild3);
        Object value5 = g.getValue();
        value5.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset8 = builderAddAsset7.addAsset((Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder) value5);
        Object value6 = f3157h.getValue();
        value6.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset9 = builderAddAsset8.addAsset((Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder) value6);
        Object value7 = f3158i.getValue();
        value7.getClass();
        Placement.DisplayPlacement.NativeFormat.Builder builderAddAsset10 = builderAddAsset9.addAsset((Placement.DisplayPlacement.NativeFormat.AssetFormat.Builder) value7);
        builderAddAsset10.getClass();
        Placement.DisplayPlacement.Builder nativefmt = Placement.DisplayPlacement.newBuilder().setInstl(false).setUnit(SizeUnit.SIZE_UNIT_DIPS).addAllMime(list2).addAllMime(list3).setNativefmt(builderAddAsset10);
        nativefmt.getClass();
        HeaderBiddingPlacement.Builder builderC = c(contextProvider, dx6Var, adsType, collection, list, i2);
        if (adPlacementConfig == null && builderC != null) {
            Message messageBuild = builderC.build();
            messageBuild.getClass();
            Any anyPack = Any.pack(messageBuild);
            anyPack.getClass();
            nativefmt.addExtProto(anyPack);
            return nativefmt;
        }
        if (adPlacementConfig != null) {
            io.bidmachine.protobuf.sdk.Placement placementE = br7.e(adPlacementConfig, builderC);
            placementE.getClass();
            Any anyPack2 = Any.pack(placementE);
            anyPack2.getClass();
            nativefmt.addExtProto(anyPack2);
        }
        return nativefmt;
    }
}
