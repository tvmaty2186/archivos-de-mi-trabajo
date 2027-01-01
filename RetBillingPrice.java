package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/RetBillingPrice;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "list", "", "Lcom/newleaf/app/android/victor/webReward/RetBillingPrice$BillingPrice;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "BillingPrice", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetBillingPrice extends BaseBean {

    @NotNull
    private final List<BillingPrice> list;

    public RetBillingPrice(@NotNull List<BillingPrice> list) {
        list.getClass();
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RetBillingPrice copy$default(RetBillingPrice retBillingPrice, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = retBillingPrice.list;
        }
        return retBillingPrice.copy(list);
    }

    @NotNull
    public final List<BillingPrice> component1() {
        return this.list;
    }

    @NotNull
    public final RetBillingPrice copy(@NotNull List<BillingPrice> list) {
        list.getClass();
        return new RetBillingPrice(list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RetBillingPrice) && Intrinsics.b(this.list, ((RetBillingPrice) other).list);
    }

    @NotNull
    public final List<BillingPrice> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return qub.g("RetBillingPrice(list=", ")", this.list);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JR\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/RetBillingPrice$BillingPrice;", "Lcom/newleaf/app/android/victor/base/BaseBean;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "price", TapjoyConstants.TJC_PLACEMENT_OFFER_ID, "disPrice", "priceNum", "", "disPriceNum", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getProductId", "()Ljava/lang/String;", "getPrice", "getOfferId", "getDisPrice", "getPriceNum", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDisPriceNum", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/newleaf/app/android/victor/webReward/RetBillingPrice$BillingPrice;", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BillingPrice extends BaseBean {

        @Nullable
        private final String disPrice;

        @Nullable
        private final Long disPriceNum;

        @Nullable
        private final String offerId;

        @NotNull
        private final String price;

        @Nullable
        private final Long priceNum;

        @NotNull
        private final String productId;

        public /* synthetic */ BillingPrice(String str, String str2, String str3, String str4, Long l, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? 0L : l, (i2 & 32) != 0 ? 0L : l2);
        }

        public static /* synthetic */ BillingPrice copy$default(BillingPrice billingPrice, String str, String str2, String str3, String str4, Long l, Long l2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = billingPrice.productId;
            }
            if ((i2 & 2) != 0) {
                str2 = billingPrice.price;
            }
            if ((i2 & 4) != 0) {
                str3 = billingPrice.offerId;
            }
            if ((i2 & 8) != 0) {
                str4 = billingPrice.disPrice;
            }
            if ((i2 & 16) != 0) {
                l = billingPrice.priceNum;
            }
            if ((i2 & 32) != 0) {
                l2 = billingPrice.disPriceNum;
            }
            Long l3 = l;
            Long l4 = l2;
            return billingPrice.copy(str, str2, str3, str4, l3, l4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDisPrice() {
            return this.disPrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getPriceNum() {
            return this.priceNum;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Long getDisPriceNum() {
            return this.disPriceNum;
        }

        @NotNull
        public final BillingPrice copy(@NotNull String productId, @NotNull String price, @Nullable String offerId, @Nullable String disPrice, @Nullable Long priceNum, @Nullable Long disPriceNum) {
            productId.getClass();
            price.getClass();
            return new BillingPrice(productId, price, offerId, disPrice, priceNum, disPriceNum);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BillingPrice)) {
                return false;
            }
            BillingPrice billingPrice = (BillingPrice) other;
            return Intrinsics.b(this.productId, billingPrice.productId) && Intrinsics.b(this.price, billingPrice.price) && Intrinsics.b(this.offerId, billingPrice.offerId) && Intrinsics.b(this.disPrice, billingPrice.disPrice) && Intrinsics.b(this.priceNum, billingPrice.priceNum) && Intrinsics.b(this.disPriceNum, billingPrice.disPriceNum);
        }

        @Nullable
        public final String getDisPrice() {
            return this.disPrice;
        }

        @Nullable
        public final Long getDisPriceNum() {
            return this.disPriceNum;
        }

        @Nullable
        public final String getOfferId() {
            return this.offerId;
        }

        @NotNull
        public final String getPrice() {
            return this.price;
        }

        @Nullable
        public final Long getPriceNum() {
            return this.priceNum;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        public int hashCode() {
            int iD = y02.d(this.productId.hashCode() * 31, 31, this.price);
            String str = this.offerId;
            int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.disPrice;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l = this.priceNum;
            int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.disPriceNum;
            return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            String str = this.productId;
            String str2 = this.price;
            String str3 = this.offerId;
            String str4 = this.disPrice;
            Long l = this.priceNum;
            Long l2 = this.disPriceNum;
            StringBuilder sbO = dv9.o("BillingPrice(productId=", str, ", price=", str2, ", offerId=");
            dv9.x(sbO, str3, ", disPrice=", str4, ", priceNum=");
            sbO.append(l);
            sbO.append(", disPriceNum=");
            sbO.append(l2);
            sbO.append(")");
            return sbO.toString();
        }

        public BillingPrice(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l, @Nullable Long l2) {
            str.getClass();
            str2.getClass();
            this.productId = str;
            this.price = str2;
            this.offerId = str3;
            this.disPrice = str4;
            this.priceNum = l;
            this.disPriceNum = l2;
        }
    }
}
