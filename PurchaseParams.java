package com.newleaf.app.android.victor.webReward;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.do3;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/PurchaseParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "payType", "", "payParams", "Lcom/newleaf/app/android/victor/webReward/PurchaseParams$PayParams;", "<init>", "(Ljava/lang/String;Lcom/newleaf/app/android/victor/webReward/PurchaseParams$PayParams;)V", "getPayType", "()Ljava/lang/String;", "getPayParams", "()Lcom/newleaf/app/android/victor/webReward/PurchaseParams$PayParams;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "PayParams", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PurchaseParams extends BaseBean {

    @NotNull
    private final PayParams payParams;

    @NotNull
    private final String payType;

    public PurchaseParams(@NotNull String str, @NotNull PayParams payParams) {
        str.getClass();
        payParams.getClass();
        this.payType = str;
        this.payParams = payParams;
    }

    public static /* synthetic */ PurchaseParams copy$default(PurchaseParams purchaseParams, String str, PayParams payParams, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = purchaseParams.payType;
        }
        if ((i2 & 2) != 0) {
            payParams = purchaseParams.payParams;
        }
        return purchaseParams.copy(str, payParams);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayType() {
        return this.payType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PayParams getPayParams() {
        return this.payParams;
    }

    @NotNull
    public final PurchaseParams copy(@NotNull String payType, @NotNull PayParams payParams) {
        payType.getClass();
        payParams.getClass();
        return new PurchaseParams(payType, payParams);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseParams)) {
            return false;
        }
        PurchaseParams purchaseParams = (PurchaseParams) other;
        return Intrinsics.b(this.payType, purchaseParams.payType) && Intrinsics.b(this.payParams, purchaseParams.payParams);
    }

    @NotNull
    public final PayParams getPayParams() {
        return this.payParams;
    }

    @NotNull
    public final String getPayType() {
        return this.payType;
    }

    public int hashCode() {
        return this.payParams.hashCode() + (this.payType.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "PurchaseParams(payType=" + this.payType + ", payParams=" + this.payParams + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b7\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0014\u0012(\b\u0002\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\fHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00100J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00100J)\u0010L\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001cHÆ\u0003J\u0096\u0002\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00142(\b\u0002\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001cHÆ\u0001¢\u0006\u0002\u0010NJ\u0014\u0010O\u001a\u00020\f2\b\u0010P\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010Q\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010R\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010(R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00101\u001a\u0004\b5\u00100R1\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b\u0018\u0001`\u001c¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006S"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/PurchaseParams$PayParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", TapjoyConstants.TJC_PLACEMENT_OFFER_ID, "gid", "price", "orderSrc", "bookId", "tBookId", "source", "isSubscribe", "", "discountConfigId", "skuDetail", "pageName", "sceneName", "basePlanId", "chapId", "chapOrderId", "", "clipId", "playTraceId", "reportInfo", "scene", "additionalInfo", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/HashMap;)V", "getProductId", "()Ljava/lang/String;", "getOfferId", "getGid", "getPrice", "getOrderSrc", "getBookId", "getTBookId", "getSource", "()Z", "getDiscountConfigId", "getSkuDetail", "getPageName", "getSceneName", "getBasePlanId", "getChapId", "getChapOrderId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getClipId", "getPlayTraceId", "getReportInfo", "getScene", "getAdditionalInfo", "()Ljava/util/HashMap;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/HashMap;)Lcom/newleaf/app/android/victor/webReward/PurchaseParams$PayParams;", "equals", "other", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PayParams extends BaseBean {

        @Nullable
        private final HashMap<String, Object> additionalInfo;

        @Nullable
        private final String basePlanId;

        @NotNull
        private final String bookId;

        @Nullable
        private final String chapId;

        @Nullable
        private final Integer chapOrderId;

        @Nullable
        private final String clipId;

        @Nullable
        private final String discountConfigId;

        @NotNull
        private final String gid;
        private final boolean isSubscribe;

        @Nullable
        private final String offerId;

        @NotNull
        private final String orderSrc;

        @Nullable
        private final String pageName;

        @Nullable
        private final String playTraceId;

        @NotNull
        private final String price;

        @NotNull
        private final String productId;

        @Nullable
        private final String reportInfo;

        @Nullable
        private final Integer scene;

        @Nullable
        private final String sceneName;

        @NotNull
        private final String skuDetail;

        @NotNull
        private final String source;

        @NotNull
        private final String tBookId;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ PayParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, String str16, String str17, Integer num2, HashMap map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            Integer num3 = 0;
            String str18 = (i2 & 1) != 0 ? "" : str;
            String str19 = (i2 & 2) != 0 ? null : str2;
            int i3 = i2 & 4;
            String str20 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            this(str18, str19, i3 != 0 ? MBridgeConstans.ENDCARD_URL_TYPE_PL : str3, (i2 & 8) == 0 ? str4 : str20, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) == 0 ? z : false, (i2 & 512) != 0 ? "" : str9, (i2 & 1024) != 0 ? "" : str10, (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str11, (i2 & 4096) != 0 ? "" : str12, (i2 & 8192) != 0 ? "" : str13, (i2 & 16384) != 0 ? "" : str14, (i2 & 32768) != 0 ? num3 : num, (i2 & 65536) != 0 ? "" : str15, (i2 & 131072) != 0 ? "" : str16, (i2 & 262144) == 0 ? str17 : "", (i2 & 524288) == 0 ? num2 : 0, (i2 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PayParams copy$default(PayParams payParams, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, String str10, String str11, String str12, String str13, String str14, Integer num, String str15, String str16, String str17, Integer num2, HashMap map, int i2, Object obj) {
            HashMap map2;
            Integer num3;
            String str18 = (i2 & 1) != 0 ? payParams.productId : str;
            String str19 = (i2 & 2) != 0 ? payParams.offerId : str2;
            String str20 = (i2 & 4) != 0 ? payParams.gid : str3;
            String str21 = (i2 & 8) != 0 ? payParams.price : str4;
            String str22 = (i2 & 16) != 0 ? payParams.orderSrc : str5;
            String str23 = (i2 & 32) != 0 ? payParams.bookId : str6;
            String str24 = (i2 & 64) != 0 ? payParams.tBookId : str7;
            String str25 = (i2 & 128) != 0 ? payParams.source : str8;
            boolean z2 = (i2 & 256) != 0 ? payParams.isSubscribe : z;
            String str26 = (i2 & 512) != 0 ? payParams.discountConfigId : str9;
            String str27 = (i2 & 1024) != 0 ? payParams.skuDetail : str10;
            String str28 = (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? payParams.pageName : str11;
            String str29 = (i2 & 4096) != 0 ? payParams.sceneName : str12;
            String str30 = (i2 & 8192) != 0 ? payParams.basePlanId : str13;
            String str31 = str18;
            String str32 = (i2 & 16384) != 0 ? payParams.chapId : str14;
            Integer num4 = (i2 & 32768) != 0 ? payParams.chapOrderId : num;
            String str33 = (i2 & 65536) != 0 ? payParams.clipId : str15;
            String str34 = (i2 & 131072) != 0 ? payParams.playTraceId : str16;
            String str35 = (i2 & 262144) != 0 ? payParams.reportInfo : str17;
            Integer num5 = (i2 & 524288) != 0 ? payParams.scene : num2;
            if ((i2 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0) {
                num3 = num5;
                map2 = payParams.additionalInfo;
            } else {
                map2 = map;
                num3 = num5;
            }
            return payParams.copy(str31, str19, str20, str21, str22, str23, str24, str25, z2, str26, str27, str28, str29, str30, str32, num4, str33, str34, str35, num3, map2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getDiscountConfigId() {
            return this.discountConfigId;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getSkuDetail() {
            return this.skuDetail;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getSceneName() {
            return this.sceneName;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getBasePlanId() {
            return this.basePlanId;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getChapId() {
            return this.chapId;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final Integer getChapOrderId() {
            return this.chapOrderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final String getClipId() {
            return this.clipId;
        }

        @Nullable
        /* JADX INFO: renamed from: component18, reason: from getter */
        public final String getPlayTraceId() {
            return this.playTraceId;
        }

        @Nullable
        /* JADX INFO: renamed from: component19, reason: from getter */
        public final String getReportInfo() {
            return this.reportInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        @Nullable
        /* JADX INFO: renamed from: component20, reason: from getter */
        public final Integer getScene() {
            return this.scene;
        }

        @Nullable
        public final HashMap<String, Object> component21() {
            return this.additionalInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGid() {
            return this.gid;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getOrderSrc() {
            return this.orderSrc;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getBookId() {
            return this.bookId;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getTBookId() {
            return this.tBookId;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getIsSubscribe() {
            return this.isSubscribe;
        }

        @NotNull
        public final PayParams copy(@NotNull String productId, @Nullable String offerId, @NotNull String gid, @NotNull String price, @NotNull String orderSrc, @NotNull String bookId, @NotNull String tBookId, @NotNull String source, boolean isSubscribe, @Nullable String discountConfigId, @NotNull String skuDetail, @Nullable String pageName, @Nullable String sceneName, @Nullable String basePlanId, @Nullable String chapId, @Nullable Integer chapOrderId, @Nullable String clipId, @Nullable String playTraceId, @Nullable String reportInfo, @Nullable Integer scene, @Nullable HashMap<String, Object> additionalInfo) {
            do3.r(productId, gid, price, orderSrc, bookId);
            tBookId.getClass();
            source.getClass();
            skuDetail.getClass();
            return new PayParams(productId, offerId, gid, price, orderSrc, bookId, tBookId, source, isSubscribe, discountConfigId, skuDetail, pageName, sceneName, basePlanId, chapId, chapOrderId, clipId, playTraceId, reportInfo, scene, additionalInfo);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PayParams)) {
                return false;
            }
            PayParams payParams = (PayParams) other;
            return Intrinsics.b(this.productId, payParams.productId) && Intrinsics.b(this.offerId, payParams.offerId) && Intrinsics.b(this.gid, payParams.gid) && Intrinsics.b(this.price, payParams.price) && Intrinsics.b(this.orderSrc, payParams.orderSrc) && Intrinsics.b(this.bookId, payParams.bookId) && Intrinsics.b(this.tBookId, payParams.tBookId) && Intrinsics.b(this.source, payParams.source) && this.isSubscribe == payParams.isSubscribe && Intrinsics.b(this.discountConfigId, payParams.discountConfigId) && Intrinsics.b(this.skuDetail, payParams.skuDetail) && Intrinsics.b(this.pageName, payParams.pageName) && Intrinsics.b(this.sceneName, payParams.sceneName) && Intrinsics.b(this.basePlanId, payParams.basePlanId) && Intrinsics.b(this.chapId, payParams.chapId) && Intrinsics.b(this.chapOrderId, payParams.chapOrderId) && Intrinsics.b(this.clipId, payParams.clipId) && Intrinsics.b(this.playTraceId, payParams.playTraceId) && Intrinsics.b(this.reportInfo, payParams.reportInfo) && Intrinsics.b(this.scene, payParams.scene) && Intrinsics.b(this.additionalInfo, payParams.additionalInfo);
        }

        @Nullable
        public final HashMap<String, Object> getAdditionalInfo() {
            return this.additionalInfo;
        }

        @Nullable
        public final String getBasePlanId() {
            return this.basePlanId;
        }

        @NotNull
        public final String getBookId() {
            return this.bookId;
        }

        @Nullable
        public final String getChapId() {
            return this.chapId;
        }

        @Nullable
        public final Integer getChapOrderId() {
            return this.chapOrderId;
        }

        @Nullable
        public final String getClipId() {
            return this.clipId;
        }

        @Nullable
        public final String getDiscountConfigId() {
            return this.discountConfigId;
        }

        @NotNull
        public final String getGid() {
            return this.gid;
        }

        @Nullable
        public final String getOfferId() {
            return this.offerId;
        }

        @NotNull
        public final String getOrderSrc() {
            return this.orderSrc;
        }

        @Nullable
        public final String getPageName() {
            return this.pageName;
        }

        @Nullable
        public final String getPlayTraceId() {
            return this.playTraceId;
        }

        @NotNull
        public final String getPrice() {
            return this.price;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @Nullable
        public final String getReportInfo() {
            return this.reportInfo;
        }

        @Nullable
        public final Integer getScene() {
            return this.scene;
        }

        @Nullable
        public final String getSceneName() {
            return this.sceneName;
        }

        @NotNull
        public final String getSkuDetail() {
            return this.skuDetail;
        }

        @NotNull
        public final String getSource() {
            return this.source;
        }

        @NotNull
        public final String getTBookId() {
            return this.tBookId;
        }

        public int hashCode() {
            int iHashCode = this.productId.hashCode() * 31;
            String str = this.offerId;
            int iA = qub.a(y02.d(y02.d(y02.d(y02.d(y02.d(y02.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.gid), 31, this.price), 31, this.orderSrc), 31, this.bookId), 31, this.tBookId), 31, this.source), 31, this.isSubscribe);
            String str2 = this.discountConfigId;
            int iD = y02.d((iA + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.skuDetail);
            String str3 = this.pageName;
            int iHashCode2 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.sceneName;
            int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.basePlanId;
            int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.chapId;
            int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Integer num = this.chapOrderId;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            String str7 = this.clipId;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.playTraceId;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.reportInfo;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            Integer num2 = this.scene;
            int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
            HashMap<String, Object> map = this.additionalInfo;
            return iHashCode10 + (map != null ? map.hashCode() : 0);
        }

        public final boolean isSubscribe() {
            return this.isSubscribe;
        }

        @NotNull
        public String toString() {
            String str = this.productId;
            String str2 = this.offerId;
            String str3 = this.gid;
            String str4 = this.price;
            String str5 = this.orderSrc;
            String str6 = this.bookId;
            String str7 = this.tBookId;
            String str8 = this.source;
            boolean z = this.isSubscribe;
            String str9 = this.discountConfigId;
            String str10 = this.skuDetail;
            String str11 = this.pageName;
            String str12 = this.sceneName;
            String str13 = this.basePlanId;
            String str14 = this.chapId;
            Integer num = this.chapOrderId;
            String str15 = this.clipId;
            String str16 = this.playTraceId;
            String str17 = this.reportInfo;
            Integer num2 = this.scene;
            HashMap<String, Object> map = this.additionalInfo;
            StringBuilder sbO = dv9.o("PayParams(productId=", str, ", offerId=", str2, ", gid=");
            dv9.x(sbO, str3, ", price=", str4, ", orderSrc=");
            dv9.x(sbO, str5, ", bookId=", str6, ", tBookId=");
            dv9.x(sbO, str7, ", source=", str8, ", isSubscribe=");
            sbO.append(z);
            sbO.append(", discountConfigId=");
            sbO.append(str9);
            sbO.append(", skuDetail=");
            dv9.x(sbO, str10, ", pageName=", str11, ", sceneName=");
            dv9.x(sbO, str12, ", basePlanId=", str13, ", chapId=");
            sbO.append(str14);
            sbO.append(", chapOrderId=");
            sbO.append(num);
            sbO.append(", clipId=");
            dv9.x(sbO, str15, ", playTraceId=", str16, ", reportInfo=");
            sbO.append(str17);
            sbO.append(", scene=");
            sbO.append(num2);
            sbO.append(", additionalInfo=");
            sbO.append(map);
            sbO.append(")");
            return sbO.toString();
        }

        public PayParams(@NotNull String str, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, boolean z, @Nullable String str9, @NotNull String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable Integer num, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable Integer num2, @Nullable HashMap<String, Object> map) {
            do3.r(str, str3, str4, str5, str6);
            qub.D(str7, str8, str10);
            this.productId = str;
            this.offerId = str2;
            this.gid = str3;
            this.price = str4;
            this.orderSrc = str5;
            this.bookId = str6;
            this.tBookId = str7;
            this.source = str8;
            this.isSubscribe = z;
            this.discountConfigId = str9;
            this.skuDetail = str10;
            this.pageName = str11;
            this.sceneName = str12;
            this.basePlanId = str13;
            this.chapId = str14;
            this.chapOrderId = num;
            this.clipId = str15;
            this.playTraceId = str16;
            this.reportInfo = str17;
            this.scene = num2;
            this.additionalInfo = map;
        }

        public PayParams() {
            this(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        }
    }
}
