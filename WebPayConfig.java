package com.newleaf.app.android.victor.paylib.webpay;

import android.text.TextUtils;
import com.android.billingclient.api.ProductDetails;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.PayPromotionItem;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.dv9;
import defpackage.ji1;
import defpackage.na4;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002UVB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010S\u001a\u00020\u0005J\u000e\u0010T\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001c\u0010'\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010*\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\u001c\u0010-\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R\u001e\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00107\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010=\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010>X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR:\u0010D\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020F\u0018\u00010Ej\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020F\u0018\u0001`GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001e\u0010L\u001a\u0004\u0018\u00010MX\u0086\u000e¢\u0006\u0010\n\u0002\u0010R\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006W"}, d2 = {"Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig;", "Ljava/io/Serializable;", "<init>", "()V", "TEST_API_URL", "", "RELEASE_API_URL", "reportConfig", "Lcom/newleaf/app/android/victor/bean/ReportBean;", "getReportConfig", "()Lcom/newleaf/app/android/victor/bean/ReportBean;", "setReportConfig", "(Lcom/newleaf/app/android/victor/bean/ReportBean;)V", "webSkuDetail", "Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig$WebSkuDetail;", "getWebSkuDetail", "()Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig$WebSkuDetail;", "setWebSkuDetail", "(Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig$WebSkuDetail;)V", "skuDetail", "Lcom/newleaf/app/android/victor/bean/SkuDetail;", "getSkuDetail", "()Lcom/newleaf/app/android/victor/bean/SkuDetail;", "setSkuDetail", "(Lcom/newleaf/app/android/victor/bean/SkuDetail;)V", "pausedSubInfo", "Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;", "getPausedSubInfo", "()Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;", "setPausedSubInfo", "(Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;)V", "thirdPayUrl", "getThirdPayUrl", "()Ljava/lang/String;", "setThirdPayUrl", "(Ljava/lang/String;)V", "showThirdPayUrl", "getShowThirdPayUrl", "setShowThirdPayUrl", "orderId", "getOrderId", "setOrderId", "externalTransactionToken", "getExternalTransactionToken", "setExternalTransactionToken", "complianceToken", "getComplianceToken", "setComplianceToken", "createOrderTime", "", "getCreateOrderTime", "()Ljava/lang/Long;", "setCreateOrderTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "purchaseItem", "Lcom/newleaf/app/android/victor/bean/PurchaseItem;", "getPurchaseItem", "()Lcom/newleaf/app/android/victor/bean/PurchaseItem;", "setPurchaseItem", "(Lcom/newleaf/app/android/victor/bean/PurchaseItem;)V", "discountChannelInfo", "", "Lcom/newleaf/app/android/victor/bean/PayPromotionItem;", "getDiscountChannelInfo", "()Ljava/util/List;", "setDiscountChannelInfo", "(Ljava/util/List;)V", "additionalInfo", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getAdditionalInfo", "()Ljava/util/HashMap;", "setAdditionalInfo", "(Ljava/util/HashMap;)V", "withCoupon", "", "getWithCoupon", "()Ljava/lang/Integer;", "setWithCoupon", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBaseUrl", "convertToWebSkuDetail", "WebSkuDetail", "DiscountInfo", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebPayConfig implements Serializable {

    @Nullable
    private HashMap<String, Object> additionalInfo;

    @Nullable
    private List<PayPromotionItem> discountChannelInfo;

    @Nullable
    private SubscriptionCouponInfo pausedSubInfo;

    @Nullable
    private PurchaseItem purchaseItem;

    @Nullable
    private ReportBean reportConfig;

    @Nullable
    private SkuDetail skuDetail;

    @Nullable
    private WebSkuDetail webSkuDetail;

    @Nullable
    private Integer withCoupon;

    @NotNull
    private final String TEST_API_URL = "";

    @NotNull
    private final String RELEASE_API_URL = "";

    @Nullable
    private String thirdPayUrl = "";

    @Nullable
    private String showThirdPayUrl = "";

    @Nullable
    private String orderId = "";

    @Nullable
    private String externalTransactionToken = "";

    @Nullable
    private String complianceToken = "";

    @Nullable
    private Long createOrderTime = 0L;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig$DiscountInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "origin_amount", "", "origin_promotion_amount", "third_amount", "thirdDiscount_promotion_amount", "thirdDiscount_discount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrigin_amount", "()Ljava/lang/String;", "setOrigin_amount", "(Ljava/lang/String;)V", "getOrigin_promotion_amount", "setOrigin_promotion_amount", "getThird_amount", "setThird_amount", "getThirdDiscount_promotion_amount", "setThirdDiscount_promotion_amount", "getThirdDiscount_discount", "setThirdDiscount_discount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DiscountInfo extends BaseBean {

        @Nullable
        private String origin_amount;

        @Nullable
        private String origin_promotion_amount;

        @Nullable
        private String thirdDiscount_discount;

        @Nullable
        private String thirdDiscount_promotion_amount;

        @Nullable
        private String third_amount;

        public DiscountInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.origin_amount = str;
            this.origin_promotion_amount = str2;
            this.third_amount = str3;
            this.thirdDiscount_promotion_amount = str4;
            this.thirdDiscount_discount = str5;
        }

        public static /* synthetic */ DiscountInfo copy$default(DiscountInfo discountInfo, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = discountInfo.origin_amount;
            }
            if ((i2 & 2) != 0) {
                str2 = discountInfo.origin_promotion_amount;
            }
            if ((i2 & 4) != 0) {
                str3 = discountInfo.third_amount;
            }
            if ((i2 & 8) != 0) {
                str4 = discountInfo.thirdDiscount_promotion_amount;
            }
            if ((i2 & 16) != 0) {
                str5 = discountInfo.thirdDiscount_discount;
            }
            String str6 = str5;
            String str7 = str3;
            return discountInfo.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrigin_amount() {
            return this.origin_amount;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrigin_promotion_amount() {
            return this.origin_promotion_amount;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getThird_amount() {
            return this.third_amount;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getThirdDiscount_promotion_amount() {
            return this.thirdDiscount_promotion_amount;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getThirdDiscount_discount() {
            return this.thirdDiscount_discount;
        }

        @NotNull
        public final DiscountInfo copy(@Nullable String origin_amount, @Nullable String origin_promotion_amount, @Nullable String third_amount, @Nullable String thirdDiscount_promotion_amount, @Nullable String thirdDiscount_discount) {
            return new DiscountInfo(origin_amount, origin_promotion_amount, third_amount, thirdDiscount_promotion_amount, thirdDiscount_discount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiscountInfo)) {
                return false;
            }
            DiscountInfo discountInfo = (DiscountInfo) other;
            return Intrinsics.b(this.origin_amount, discountInfo.origin_amount) && Intrinsics.b(this.origin_promotion_amount, discountInfo.origin_promotion_amount) && Intrinsics.b(this.third_amount, discountInfo.third_amount) && Intrinsics.b(this.thirdDiscount_promotion_amount, discountInfo.thirdDiscount_promotion_amount) && Intrinsics.b(this.thirdDiscount_discount, discountInfo.thirdDiscount_discount);
        }

        @Nullable
        public final String getOrigin_amount() {
            return this.origin_amount;
        }

        @Nullable
        public final String getOrigin_promotion_amount() {
            return this.origin_promotion_amount;
        }

        @Nullable
        public final String getThirdDiscount_discount() {
            return this.thirdDiscount_discount;
        }

        @Nullable
        public final String getThirdDiscount_promotion_amount() {
            return this.thirdDiscount_promotion_amount;
        }

        @Nullable
        public final String getThird_amount() {
            return this.third_amount;
        }

        public int hashCode() {
            String str = this.origin_amount;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.origin_promotion_amount;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.third_amount;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.thirdDiscount_promotion_amount;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.thirdDiscount_discount;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public final void setOrigin_amount(@Nullable String str) {
            this.origin_amount = str;
        }

        public final void setOrigin_promotion_amount(@Nullable String str) {
            this.origin_promotion_amount = str;
        }

        public final void setThirdDiscount_discount(@Nullable String str) {
            this.thirdDiscount_discount = str;
        }

        public final void setThirdDiscount_promotion_amount(@Nullable String str) {
            this.thirdDiscount_promotion_amount = str;
        }

        public final void setThird_amount(@Nullable String str) {
            this.third_amount = str;
        }

        @NotNull
        public String toString() {
            String str = this.origin_amount;
            String str2 = this.origin_promotion_amount;
            String str3 = this.third_amount;
            String str4 = this.thirdDiscount_promotion_amount;
            String str5 = this.thirdDiscount_discount;
            StringBuilder sbO = dv9.o("DiscountInfo(origin_amount=", str, ", origin_promotion_amount=", str2, ", third_amount=");
            dv9.x(sbO, str3, ", thirdDiscount_promotion_amount=", str4, ", thirdDiscount_discount=");
            return dv9.l(sbO, str5, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0019\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R\u001e\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0010\"\u0004\b8\u0010\u0012R\u001a\u00109\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0007\"\u0004\b;\u0010\tR\u001a\u0010<\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0007\"\u0004\b>\u0010\tR\u001c\u0010?\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0010\"\u0004\bA\u0010\u0012R\u001c\u0010B\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0010\"\u0004\bD\u0010\u0012R\u001c\u0010E\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0010\"\u0004\bG\u0010\u0012R\u001c\u0010H\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0010\"\u0004\bJ\u0010\u0012¨\u0006K"}, d2 = {"Lcom/newleaf/app/android/victor/paylib/webpay/WebPayConfig$WebSkuDetail;", "Ljava/io/Serializable;", "<init>", "()V", "coins", "", "getCoins", "()I", "setCoins", "(I)V", "bonus", "getBonus", "setBonus", "vipSubTitle", "", "getVipSubTitle", "()Ljava/lang/String;", "setVipSubTitle", "(Ljava/lang/String;)V", "vipType", "getVipType", "()Ljava/lang/Integer;", "setVipType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "discountPrice", "getDiscountPrice", "setDiscountPrice", TapjoyConstants.TJC_PLACEMENT_OFFER_ID, "getOfferId", "setOfferId", "showPrice", "getShowPrice", "setShowPrice", "reportPrice", "getReportPrice", "setReportPrice", "gid", "getGid", "setGid", "currency", "getCurrency", "setCurrency", "priceMicros", "", "getPriceMicros", "()J", "setPriceMicros", "(J)V", "isSub", "", "()Z", "setSub", "(Z)V", InAppPurchaseMetaData.KEY_PRODUCT_ID, "getProductId", "setProductId", "promotionNum", "getPromotionNum", "setPromotionNum", "payChannel", "getPayChannel", "setPayChannel", "basePlanId", "getBasePlanId", "setBasePlanId", "createOrderSrc", "getCreateOrderSrc", "setCreateOrderSrc", "discountId", "getDiscountId", "setDiscountId", "createOrderReport", "getCreateOrderReport", "setCreateOrderReport", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WebSkuDetail implements Serializable {
        private int bonus;
        private int coins;
        private int gid;
        private boolean isSub;
        private int payChannel;
        private int promotionNum;

        @Nullable
        private String vipSubTitle = "";

        @Nullable
        private Integer vipType = 0;

        @Nullable
        private String discountPrice = "";

        @Nullable
        private String offerId = "";

        @Nullable
        private String showPrice = "";

        @Nullable
        private Integer reportPrice = 0;

        @Nullable
        private String currency = "";
        private long priceMicros = -1;

        @Nullable
        private String productId = "";

        @Nullable
        private String basePlanId = "";

        @Nullable
        private String createOrderSrc = "";

        @Nullable
        private String discountId = "";

        @Nullable
        private String createOrderReport = "";

        @Nullable
        public final String getBasePlanId() {
            return this.basePlanId;
        }

        public final int getBonus() {
            return this.bonus;
        }

        public final int getCoins() {
            return this.coins;
        }

        @Nullable
        public final String getCreateOrderReport() {
            return this.createOrderReport;
        }

        @Nullable
        public final String getCreateOrderSrc() {
            return this.createOrderSrc;
        }

        @Nullable
        public final String getCurrency() {
            return this.currency;
        }

        @Nullable
        public final String getDiscountId() {
            return this.discountId;
        }

        @Nullable
        public final String getDiscountPrice() {
            return this.discountPrice;
        }

        public final int getGid() {
            return this.gid;
        }

        @Nullable
        public final String getOfferId() {
            return this.offerId;
        }

        public final int getPayChannel() {
            return this.payChannel;
        }

        public final long getPriceMicros() {
            return this.priceMicros;
        }

        @Nullable
        public final String getProductId() {
            return this.productId;
        }

        public final int getPromotionNum() {
            return this.promotionNum;
        }

        @Nullable
        public final Integer getReportPrice() {
            return this.reportPrice;
        }

        @Nullable
        public final String getShowPrice() {
            return this.showPrice;
        }

        @Nullable
        public final String getVipSubTitle() {
            return this.vipSubTitle;
        }

        @Nullable
        public final Integer getVipType() {
            return this.vipType;
        }

        /* JADX INFO: renamed from: isSub, reason: from getter */
        public final boolean getIsSub() {
            return this.isSub;
        }

        public final void setBasePlanId(@Nullable String str) {
            this.basePlanId = str;
        }

        public final void setBonus(int i2) {
            this.bonus = i2;
        }

        public final void setCoins(int i2) {
            this.coins = i2;
        }

        public final void setCreateOrderReport(@Nullable String str) {
            this.createOrderReport = str;
        }

        public final void setCreateOrderSrc(@Nullable String str) {
            this.createOrderSrc = str;
        }

        public final void setCurrency(@Nullable String str) {
            this.currency = str;
        }

        public final void setDiscountId(@Nullable String str) {
            this.discountId = str;
        }

        public final void setDiscountPrice(@Nullable String str) {
            this.discountPrice = str;
        }

        public final void setGid(int i2) {
            this.gid = i2;
        }

        public final void setOfferId(@Nullable String str) {
            this.offerId = str;
        }

        public final void setPayChannel(int i2) {
            this.payChannel = i2;
        }

        public final void setPriceMicros(long j) {
            this.priceMicros = j;
        }

        public final void setProductId(@Nullable String str) {
            this.productId = str;
        }

        public final void setPromotionNum(int i2) {
            this.promotionNum = i2;
        }

        public final void setReportPrice(@Nullable Integer num) {
            this.reportPrice = num;
        }

        public final void setShowPrice(@Nullable String str) {
            this.showPrice = str;
        }

        public final void setSub(boolean z) {
            this.isSub = z;
        }

        public final void setVipSubTitle(@Nullable String str) {
            this.vipSubTitle = str;
        }

        public final void setVipType(@Nullable Integer num) {
            this.vipType = num;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0107 A[EDGE_INSN: B:30:0x0107->B:45:0x0135 BREAK  A[LOOP:0: B:20:0x00d9->B:116:?]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0133 -> B:45:0x0135). Please report as a decompilation issue!!! */
    @NotNull
    public final WebSkuDetail convertToWebSkuDetail(@NotNull SkuDetail skuDetail) {
        String priceCurrencyCode;
        long jLongValue;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails;
        ProductDetails.PricingPhases pricingPhases;
        List<ProductDetails.PricingPhase> pricingPhaseList;
        ProductDetails.PricingPhase pricingPhase;
        Object next;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2;
        ProductDetails.PricingPhases pricingPhases2;
        List<ProductDetails.PricingPhase> pricingPhaseList2;
        ProductDetails.PricingPhase pricingPhase2;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails3;
        ProductDetails.PricingPhases pricingPhases3;
        List<ProductDetails.PricingPhase> pricingPhaseList3;
        ProductDetails.PricingPhase pricingPhase3;
        skuDetail.getClass();
        WebSkuDetail webSkuDetail = new WebSkuDetail();
        webSkuDetail.setGid(skuDetail.getGid());
        webSkuDetail.setProductId(skuDetail.getProduct_id());
        webSkuDetail.setCoins(skuDetail.getCoins());
        webSkuDetail.setBonus(skuDetail.getBonus());
        webSkuDetail.setVipSubTitle(skuDetail.getVip_sub());
        webSkuDetail.setOfferId(skuDetail.getIdentifier());
        webSkuDetail.setBasePlanId(skuDetail.getBasePlanId());
        webSkuDetail.setSub(skuDetail.getVip_type() > 0);
        b bVar = na4.a;
        webSkuDetail.setDiscountPrice(bVar.m(skuDetail.getProduct_id(), skuDetail.getBasePlanId(), skuDetail.getIdentifier(), false));
        if (TextUtils.isEmpty(webSkuDetail.getDiscountPrice()) && !TextUtils.isEmpty(skuDetail.getPromotion_price())) {
            webSkuDetail.setDiscountPrice("$" + skuDetail.getPromotion_price());
        }
        Long lValueOf = null;
        webSkuDetail.setShowPrice(b.n(bVar, skuDetail.getProduct_id(), skuDetail.getBasePlanId(), null, 4));
        if (TextUtils.isEmpty(webSkuDetail.getShowPrice())) {
            webSkuDetail.setShowPrice("$" + skuDetail.getPrice());
        }
        webSkuDetail.setReportPrice(Integer.valueOf(skuDetail.calculatePriceAmount()));
        String product_id = skuDetail.getProduct_id();
        ArrayList arrayList = bVar.e;
        product_id.getClass();
        try {
            if (!ji1.s(arrayList) && !TextUtils.isEmpty(product_id)) {
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        priceCurrencyCode = AppConstants.CURRENCY_TYPE;
                        break;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    ProductDetails productDetails = (ProductDetails) obj;
                    productDetails.getClass();
                    if (TextUtils.equals(productDetails.getProductId(), product_id)) {
                        if (!Intrinsics.b(productDetails.getProductType(), "inapp")) {
                            List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails4 = productDetails.getSubscriptionOfferDetails();
                            if (subscriptionOfferDetails4 != null && (subscriptionOfferDetails3 = (ProductDetails.SubscriptionOfferDetails) CollectionsKt.firstOrNull(subscriptionOfferDetails4)) != null && (pricingPhases3 = subscriptionOfferDetails3.getPricingPhases()) != null && (pricingPhaseList3 = pricingPhases3.getPricingPhaseList()) != null && (pricingPhase3 = (ProductDetails.PricingPhase) CollectionsKt.firstOrNull(pricingPhaseList3)) != null) {
                                priceCurrencyCode = pricingPhase3.getPriceCurrencyCode();
                                break;
                            }
                            priceCurrencyCode = null;
                            break;
                        }
                        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                        if (oneTimePurchaseOfferDetails == null) {
                            priceCurrencyCode = null;
                            break;
                        }
                        priceCurrencyCode = oneTimePurchaseOfferDetails.getPriceCurrencyCode();
                        break;
                    }
                }
            } else {
                priceCurrencyCode = AppConstants.CURRENCY_TYPE;
                break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        webSkuDetail.setCurrency(priceCurrencyCode);
        b bVar2 = na4.a;
        String product_id2 = skuDetail.getProduct_id();
        String identifier = skuDetail.getIdentifier();
        ArrayList arrayList2 = bVar2.e;
        product_id2.getClass();
        try {
            if (!ji1.s(arrayList2) && !TextUtils.isEmpty(product_id2)) {
                int size2 = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size2) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        ProductDetails productDetails2 = (ProductDetails) obj2;
                        productDetails2.getClass();
                        if (TextUtils.equals(productDetails2.getProductId(), product_id2)) {
                            if (Intrinsics.b(productDetails2.getProductType(), "inapp")) {
                                ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails2 = productDetails2.getOneTimePurchaseOfferDetails();
                                if (oneTimePurchaseOfferDetails2 != null) {
                                    lValueOf = Long.valueOf(oneTimePurchaseOfferDetails2.getPriceAmountMicros());
                                }
                            } else if (TextUtils.isEmpty(identifier)) {
                                List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails5 = productDetails2.getSubscriptionOfferDetails();
                                if (subscriptionOfferDetails5 != null && (subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) CollectionsKt.firstOrNull(subscriptionOfferDetails5)) != null && (pricingPhases2 = subscriptionOfferDetails2.getPricingPhases()) != null && (pricingPhaseList2 = pricingPhases2.getPricingPhaseList()) != null && (pricingPhase2 = (ProductDetails.PricingPhase) CollectionsKt.firstOrNull(pricingPhaseList2)) != null) {
                                    lValueOf = Long.valueOf(pricingPhase2.getPriceAmountMicros());
                                }
                            } else {
                                List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails6 = productDetails2.getSubscriptionOfferDetails();
                                if (subscriptionOfferDetails6 != null) {
                                    Iterator<T> it = subscriptionOfferDetails6.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (!d.q(((ProductDetails.SubscriptionOfferDetails) next).getOfferId(), identifier, false));
                                    subscriptionOfferDetails = (ProductDetails.SubscriptionOfferDetails) next;
                                } else {
                                    subscriptionOfferDetails = null;
                                }
                                if (subscriptionOfferDetails != null && (pricingPhases = subscriptionOfferDetails.getPricingPhases()) != null && (pricingPhaseList = pricingPhases.getPricingPhaseList()) != null && (pricingPhase = (ProductDetails.PricingPhase) CollectionsKt.firstOrNull(pricingPhaseList)) != null) {
                                    lValueOf = Long.valueOf(pricingPhase.getPriceAmountMicros());
                                }
                            }
                            if (lValueOf != null) {
                                jLongValue = lValueOf.longValue();
                                break;
                            }
                        }
                    }
                    jLongValue = -1;
                    break;
                }
            } else {
                jLongValue = -1;
                break;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        webSkuDetail.setPriceMicros(jLongValue);
        if (webSkuDetail.getPriceMicros() == -1) {
            String price = skuDetail.getPrice();
            webSkuDetail.setPriceMicros(price != null ? (long) (Double.parseDouble(price) * 1000000.0d) : -1L);
        }
        webSkuDetail.setVipType(skuDetail instanceof VipSkuDetail ? Integer.valueOf(skuDetail.getVip_type()) : 0);
        webSkuDetail.setPromotionNum(skuDetail.getPromotion_num());
        webSkuDetail.setCreateOrderSrc(skuDetail.getOrder_source());
        webSkuDetail.setDiscountId(skuDetail.getPromotion_id());
        webSkuDetail.setCreateOrderReport(skuDetail.getCreate_order_report());
        return webSkuDetail;
    }

    @Nullable
    public final HashMap<String, Object> getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: getBaseUrl, reason: from getter */
    public final String getRELEASE_API_URL() {
        return this.RELEASE_API_URL;
    }

    @Nullable
    public final String getComplianceToken() {
        return this.complianceToken;
    }

    @Nullable
    public final Long getCreateOrderTime() {
        return this.createOrderTime;
    }

    @Nullable
    public final List<PayPromotionItem> getDiscountChannelInfo() {
        return this.discountChannelInfo;
    }

    @Nullable
    public final String getExternalTransactionToken() {
        return this.externalTransactionToken;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final SubscriptionCouponInfo getPausedSubInfo() {
        return this.pausedSubInfo;
    }

    @Nullable
    public final PurchaseItem getPurchaseItem() {
        return this.purchaseItem;
    }

    @Nullable
    public final ReportBean getReportConfig() {
        return this.reportConfig;
    }

    @Nullable
    public final String getShowThirdPayUrl() {
        return this.showThirdPayUrl;
    }

    @Nullable
    public final SkuDetail getSkuDetail() {
        return this.skuDetail;
    }

    @Nullable
    public final String getThirdPayUrl() {
        return this.thirdPayUrl;
    }

    @Nullable
    public final WebSkuDetail getWebSkuDetail() {
        return this.webSkuDetail;
    }

    @Nullable
    public final Integer getWithCoupon() {
        return this.withCoupon;
    }

    public final void setAdditionalInfo(@Nullable HashMap<String, Object> map) {
        this.additionalInfo = map;
    }

    public final void setComplianceToken(@Nullable String str) {
        this.complianceToken = str;
    }

    public final void setCreateOrderTime(@Nullable Long l) {
        this.createOrderTime = l;
    }

    public final void setDiscountChannelInfo(@Nullable List<PayPromotionItem> list) {
        this.discountChannelInfo = list;
    }

    public final void setExternalTransactionToken(@Nullable String str) {
        this.externalTransactionToken = str;
    }

    public final void setOrderId(@Nullable String str) {
        this.orderId = str;
    }

    public final void setPausedSubInfo(@Nullable SubscriptionCouponInfo subscriptionCouponInfo) {
        this.pausedSubInfo = subscriptionCouponInfo;
    }

    public final void setPurchaseItem(@Nullable PurchaseItem purchaseItem) {
        this.purchaseItem = purchaseItem;
    }

    public final void setReportConfig(@Nullable ReportBean reportBean) {
        this.reportConfig = reportBean;
    }

    public final void setShowThirdPayUrl(@Nullable String str) {
        this.showThirdPayUrl = str;
    }

    public final void setSkuDetail(@Nullable SkuDetail skuDetail) {
        this.skuDetail = skuDetail;
    }

    public final void setThirdPayUrl(@Nullable String str) {
        this.thirdPayUrl = str;
    }

    public final void setWebSkuDetail(@Nullable WebSkuDetail webSkuDetail) {
        this.webSkuDetail = webSkuDetail;
    }

    public final void setWithCoupon(@Nullable Integer num) {
        this.withCoupon = num;
    }
}
