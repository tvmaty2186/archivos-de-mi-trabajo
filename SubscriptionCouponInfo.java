package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.dv9;
import defpackage.g1a;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b)\b\u0086\b\u0018\u0000 b2\u00020\u0001:\u0001cBù\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0010\u0010$\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0010\u0010*\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001eJ\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001eJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001eJ\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001eJ\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010\u001eJ\u0012\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010\u001eJ\u0012\u00105\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\b5\u00106J\u0082\u0002\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÆ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b9\u0010\u001eJ\u0010\u0010:\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b:\u0010 J\u001a\u0010=\u001a\u00020\u00192\b\u0010<\u001a\u0004\u0018\u00010;HÖ\u0003¢\u0006\u0004\b=\u0010>R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010 R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010A\u001a\u0004\bC\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010?\u001a\u0004\bD\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\bE\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bF\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010?\u001a\u0004\bG\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010?\u001a\u0004\bH\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\bI\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\bJ\u0010\u001eR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010?\u001a\u0004\bK\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010L\u001a\u0004\bM\u0010+R\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010A\u001a\u0004\bN\u0010 R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\bO\u0010\u001eR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010?\u001a\u0004\bP\u0010\u001eR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010?\u001a\u0004\bQ\u0010\u001e\"\u0004\bR\u0010SR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010?\u001a\u0004\bT\u0010\u001e\"\u0004\bU\u0010SR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010?\u001a\u0004\bV\u0010\u001e\"\u0004\bW\u0010SR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010X\u001a\u0004\bY\u00103\"\u0004\bZ\u0010[R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010?\u001a\u0004\b\\\u0010\u001e\"\u0004\b]\u0010SR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010^\u001a\u0004\b_\u00106\"\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, "", "type", "renewal_cycle", "currency_code", "currency_symbol", "discount_rate", "discount_text", "vip_text", "promotion_text", "promotion_desc_text", "vip_subtitle", "", "countdown_seconds", "vip_type", "amount", "discount_amount", "pay_channel_type", "merchant_notify_order_id", "merchant_order_id", "pause_duration_day", "amount_desc", "", "have_coupon", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()J", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "()Ljava/lang/Integer;", "component20", "component21", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOrder_id", "I", "getType", "getRenewal_cycle", "getCurrency_code", "getCurrency_symbol", "getDiscount_rate", "getDiscount_text", "getVip_text", "getPromotion_text", "getPromotion_desc_text", "getVip_subtitle", "J", "getCountdown_seconds", "getVip_type", "getAmount", "getDiscount_amount", "getPay_channel_type", "setPay_channel_type", "(Ljava/lang/String;)V", "getMerchant_notify_order_id", "setMerchant_notify_order_id", "getMerchant_order_id", "setMerchant_order_id", "Ljava/lang/Integer;", "getPause_duration_day", "setPause_duration_day", "(Ljava/lang/Integer;)V", "getAmount_desc", "setAmount_desc", "Ljava/lang/Boolean;", "getHave_coupon", "setHave_coupon", "(Ljava/lang/Boolean;)V", "Companion", "g1a", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubscriptionCouponInfo extends BaseBean {

    @NotNull
    public static final g1a Companion = new g1a();
    public static final int TYPE_RESUME_PAUSE = 2;

    @Nullable
    private final String amount;

    @Nullable
    private String amount_desc;
    private final long countdown_seconds;

    @Nullable
    private final String currency_code;

    @Nullable
    private final String currency_symbol;

    @Nullable
    private final String discount_amount;
    private final int discount_rate;

    @Nullable
    private final String discount_text;

    @Nullable
    private Boolean have_coupon;

    @Nullable
    private String merchant_notify_order_id;

    @Nullable
    private String merchant_order_id;

    @Nullable
    private final String order_id;

    @Nullable
    private Integer pause_duration_day;

    @Nullable
    private String pay_channel_type;

    @Nullable
    private final String promotion_desc_text;

    @Nullable
    private final String promotion_text;
    private final int renewal_cycle;
    private final int type;

    @Nullable
    private final String vip_subtitle;

    @Nullable
    private final String vip_text;
    private final int vip_type;

    public /* synthetic */ SubscriptionCouponInfo(String str, int i2, int i3, String str2, String str3, int i4, String str4, String str5, String str6, String str7, String str8, long j, int i5, String str9, String str10, String str11, String str12, String str13, Integer num, String str14, Boolean bool, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : str, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? null : str2, (i6 & 16) != 0 ? null : str3, (i6 & 32) != 0 ? 0 : i4, (i6 & 64) != 0 ? null : str4, (i6 & 128) != 0 ? null : str5, (i6 & 256) != 0 ? null : str6, (i6 & 512) != 0 ? null : str7, (i6 & 1024) != 0 ? null : str8, (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0L : j, (i6 & 4096) != 0 ? 0 : i5, (i6 & 8192) != 0 ? null : str9, (i6 & 16384) != 0 ? null : str10, (i6 & 32768) != 0 ? null : str11, (i6 & 65536) != 0 ? null : str12, (i6 & 131072) != 0 ? null : str13, (i6 & 262144) != 0 ? 0 : num, (i6 & 524288) != 0 ? "" : str14, (i6 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? Boolean.FALSE : bool);
    }

    public static /* synthetic */ SubscriptionCouponInfo copy$default(SubscriptionCouponInfo subscriptionCouponInfo, String str, int i2, int i3, String str2, String str3, int i4, String str4, String str5, String str6, String str7, String str8, long j, int i5, String str9, String str10, String str11, String str12, String str13, Integer num, String str14, Boolean bool, int i6, Object obj) {
        Boolean bool2;
        String str15;
        String str16 = (i6 & 1) != 0 ? subscriptionCouponInfo.order_id : str;
        int i7 = (i6 & 2) != 0 ? subscriptionCouponInfo.type : i2;
        int i8 = (i6 & 4) != 0 ? subscriptionCouponInfo.renewal_cycle : i3;
        String str17 = (i6 & 8) != 0 ? subscriptionCouponInfo.currency_code : str2;
        String str18 = (i6 & 16) != 0 ? subscriptionCouponInfo.currency_symbol : str3;
        int i9 = (i6 & 32) != 0 ? subscriptionCouponInfo.discount_rate : i4;
        String str19 = (i6 & 64) != 0 ? subscriptionCouponInfo.discount_text : str4;
        String str20 = (i6 & 128) != 0 ? subscriptionCouponInfo.vip_text : str5;
        String str21 = (i6 & 256) != 0 ? subscriptionCouponInfo.promotion_text : str6;
        String str22 = (i6 & 512) != 0 ? subscriptionCouponInfo.promotion_desc_text : str7;
        String str23 = (i6 & 1024) != 0 ? subscriptionCouponInfo.vip_subtitle : str8;
        long j2 = (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? subscriptionCouponInfo.countdown_seconds : j;
        int i10 = (i6 & 4096) != 0 ? subscriptionCouponInfo.vip_type : i5;
        String str24 = str16;
        String str25 = (i6 & 8192) != 0 ? subscriptionCouponInfo.amount : str9;
        String str26 = (i6 & 16384) != 0 ? subscriptionCouponInfo.discount_amount : str10;
        String str27 = (i6 & 32768) != 0 ? subscriptionCouponInfo.pay_channel_type : str11;
        String str28 = (i6 & 65536) != 0 ? subscriptionCouponInfo.merchant_notify_order_id : str12;
        String str29 = (i6 & 131072) != 0 ? subscriptionCouponInfo.merchant_order_id : str13;
        Integer num2 = (i6 & 262144) != 0 ? subscriptionCouponInfo.pause_duration_day : num;
        String str30 = (i6 & 524288) != 0 ? subscriptionCouponInfo.amount_desc : str14;
        if ((i6 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0) {
            str15 = str30;
            bool2 = subscriptionCouponInfo.have_coupon;
        } else {
            bool2 = bool;
            str15 = str30;
        }
        return subscriptionCouponInfo.copy(str24, i7, i8, str17, str18, i9, str19, str20, str21, str22, str23, j2, i10, str25, str26, str27, str28, str29, num2, str15, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrder_id() {
        return this.order_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPromotion_desc_text() {
        return this.promotion_desc_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVip_subtitle() {
        return this.vip_subtitle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getCountdown_seconds() {
        return this.countdown_seconds;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getVip_type() {
        return this.vip_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDiscount_amount() {
        return this.discount_amount;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPay_channel_type() {
        return this.pay_channel_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getMerchant_notify_order_id() {
        return this.merchant_notify_order_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getMerchant_order_id() {
        return this.merchant_order_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getPause_duration_day() {
        return this.pause_duration_day;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getAmount_desc() {
        return this.amount_desc;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Boolean getHave_coupon() {
        return this.have_coupon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRenewal_cycle() {
        return this.renewal_cycle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurrency_code() {
        return this.currency_code;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCurrency_symbol() {
        return this.currency_symbol;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDiscount_rate() {
        return this.discount_rate;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDiscount_text() {
        return this.discount_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVip_text() {
        return this.vip_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPromotion_text() {
        return this.promotion_text;
    }

    @NotNull
    public final SubscriptionCouponInfo copy(@Nullable String order_id, int type, int renewal_cycle, @Nullable String currency_code, @Nullable String currency_symbol, int discount_rate, @Nullable String discount_text, @Nullable String vip_text, @Nullable String promotion_text, @Nullable String promotion_desc_text, @Nullable String vip_subtitle, long countdown_seconds, int vip_type, @Nullable String amount, @Nullable String discount_amount, @Nullable String pay_channel_type, @Nullable String merchant_notify_order_id, @Nullable String merchant_order_id, @Nullable Integer pause_duration_day, @Nullable String amount_desc, @Nullable Boolean have_coupon) {
        return new SubscriptionCouponInfo(order_id, type, renewal_cycle, currency_code, currency_symbol, discount_rate, discount_text, vip_text, promotion_text, promotion_desc_text, vip_subtitle, countdown_seconds, vip_type, amount, discount_amount, pay_channel_type, merchant_notify_order_id, merchant_order_id, pause_duration_day, amount_desc, have_coupon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionCouponInfo)) {
            return false;
        }
        SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) other;
        return Intrinsics.b(this.order_id, subscriptionCouponInfo.order_id) && this.type == subscriptionCouponInfo.type && this.renewal_cycle == subscriptionCouponInfo.renewal_cycle && Intrinsics.b(this.currency_code, subscriptionCouponInfo.currency_code) && Intrinsics.b(this.currency_symbol, subscriptionCouponInfo.currency_symbol) && this.discount_rate == subscriptionCouponInfo.discount_rate && Intrinsics.b(this.discount_text, subscriptionCouponInfo.discount_text) && Intrinsics.b(this.vip_text, subscriptionCouponInfo.vip_text) && Intrinsics.b(this.promotion_text, subscriptionCouponInfo.promotion_text) && Intrinsics.b(this.promotion_desc_text, subscriptionCouponInfo.promotion_desc_text) && Intrinsics.b(this.vip_subtitle, subscriptionCouponInfo.vip_subtitle) && this.countdown_seconds == subscriptionCouponInfo.countdown_seconds && this.vip_type == subscriptionCouponInfo.vip_type && Intrinsics.b(this.amount, subscriptionCouponInfo.amount) && Intrinsics.b(this.discount_amount, subscriptionCouponInfo.discount_amount) && Intrinsics.b(this.pay_channel_type, subscriptionCouponInfo.pay_channel_type) && Intrinsics.b(this.merchant_notify_order_id, subscriptionCouponInfo.merchant_notify_order_id) && Intrinsics.b(this.merchant_order_id, subscriptionCouponInfo.merchant_order_id) && Intrinsics.b(this.pause_duration_day, subscriptionCouponInfo.pause_duration_day) && Intrinsics.b(this.amount_desc, subscriptionCouponInfo.amount_desc) && Intrinsics.b(this.have_coupon, subscriptionCouponInfo.have_coupon);
    }

    @Nullable
    public final String getAmount() {
        return this.amount;
    }

    @Nullable
    public final String getAmount_desc() {
        return this.amount_desc;
    }

    public final long getCountdown_seconds() {
        return this.countdown_seconds;
    }

    @Nullable
    public final String getCurrency_code() {
        return this.currency_code;
    }

    @Nullable
    public final String getCurrency_symbol() {
        return this.currency_symbol;
    }

    @Nullable
    public final String getDiscount_amount() {
        return this.discount_amount;
    }

    public final int getDiscount_rate() {
        return this.discount_rate;
    }

    @Nullable
    public final String getDiscount_text() {
        return this.discount_text;
    }

    @Nullable
    public final Boolean getHave_coupon() {
        return this.have_coupon;
    }

    @Nullable
    public final String getMerchant_notify_order_id() {
        return this.merchant_notify_order_id;
    }

    @Nullable
    public final String getMerchant_order_id() {
        return this.merchant_order_id;
    }

    @Nullable
    public final String getOrder_id() {
        return this.order_id;
    }

    @Nullable
    public final Integer getPause_duration_day() {
        return this.pause_duration_day;
    }

    @Nullable
    public final String getPay_channel_type() {
        return this.pay_channel_type;
    }

    @Nullable
    public final String getPromotion_desc_text() {
        return this.promotion_desc_text;
    }

    @Nullable
    public final String getPromotion_text() {
        return this.promotion_text;
    }

    public final int getRenewal_cycle() {
        return this.renewal_cycle;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final String getVip_subtitle() {
        return this.vip_subtitle;
    }

    @Nullable
    public final String getVip_text() {
        return this.vip_text;
    }

    public final int getVip_type() {
        return this.vip_type;
    }

    public int hashCode() {
        String str = this.order_id;
        int iD = ij6.d(this.renewal_cycle, ij6.d(this.type, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.currency_code;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.currency_symbol;
        int iD2 = ij6.d(this.discount_rate, (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.discount_text;
        int iHashCode2 = (iD2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vip_text;
        int iHashCode3 = (iHashCode2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.promotion_text;
        int iHashCode4 = (iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.promotion_desc_text;
        int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.vip_subtitle;
        int iD3 = ij6.d(this.vip_type, y02.c((iHashCode5 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.countdown_seconds), 31);
        String str9 = this.amount;
        int iHashCode6 = (iD3 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.discount_amount;
        int iHashCode7 = (iHashCode6 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.pay_channel_type;
        int iHashCode8 = (iHashCode7 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.merchant_notify_order_id;
        int iHashCode9 = (iHashCode8 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.merchant_order_id;
        int iHashCode10 = (iHashCode9 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Integer num = this.pause_duration_day;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        String str14 = this.amount_desc;
        int iHashCode12 = (iHashCode11 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Boolean bool = this.have_coupon;
        return iHashCode12 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setAmount_desc(@Nullable String str) {
        this.amount_desc = str;
    }

    public final void setHave_coupon(@Nullable Boolean bool) {
        this.have_coupon = bool;
    }

    public final void setMerchant_notify_order_id(@Nullable String str) {
        this.merchant_notify_order_id = str;
    }

    public final void setMerchant_order_id(@Nullable String str) {
        this.merchant_order_id = str;
    }

    public final void setPause_duration_day(@Nullable Integer num) {
        this.pause_duration_day = num;
    }

    public final void setPay_channel_type(@Nullable String str) {
        this.pay_channel_type = str;
    }

    @NotNull
    public String toString() {
        String str = this.order_id;
        int i2 = this.type;
        int i3 = this.renewal_cycle;
        String str2 = this.currency_code;
        String str3 = this.currency_symbol;
        int i4 = this.discount_rate;
        String str4 = this.discount_text;
        String str5 = this.vip_text;
        String str6 = this.promotion_text;
        String str7 = this.promotion_desc_text;
        String str8 = this.vip_subtitle;
        long j = this.countdown_seconds;
        int i5 = this.vip_type;
        String str9 = this.amount;
        String str10 = this.discount_amount;
        String str11 = this.pay_channel_type;
        String str12 = this.merchant_notify_order_id;
        String str13 = this.merchant_order_id;
        Integer num = this.pause_duration_day;
        String str14 = this.amount_desc;
        Boolean bool = this.have_coupon;
        StringBuilder sbL = v10.l(i2, "SubscriptionCouponInfo(order_id=", str, ", type=", ", renewal_cycle=");
        y02.p(i3, ", currency_code=", str2, ", currency_symbol=", sbL);
        yz0.l(i4, str3, ", discount_rate=", ", discount_text=", sbL);
        dv9.x(sbL, str4, ", vip_text=", str5, ", promotion_text=");
        dv9.x(sbL, str6, ", promotion_desc_text=", str7, ", vip_subtitle=");
        qub.y(sbL, str8, ", countdown_seconds=", j);
        v10.r(i5, ", vip_type=", ", amount=", str9, sbL);
        dv9.x(sbL, ", discount_amount=", str10, ", pay_channel_type=", str11);
        dv9.x(sbL, ", merchant_notify_order_id=", str12, ", merchant_order_id=", str13);
        sbL.append(", pause_duration_day=");
        sbL.append(num);
        sbL.append(", amount_desc=");
        sbL.append(str14);
        sbL.append(", have_coupon=");
        sbL.append(bool);
        sbL.append(")");
        return sbL.toString();
    }

    public SubscriptionCouponInfo(@Nullable String str, int i2, int i3, @Nullable String str2, @Nullable String str3, int i4, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, long j, int i5, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable Integer num, @Nullable String str14, @Nullable Boolean bool) {
        this.order_id = str;
        this.type = i2;
        this.renewal_cycle = i3;
        this.currency_code = str2;
        this.currency_symbol = str3;
        this.discount_rate = i4;
        this.discount_text = str4;
        this.vip_text = str5;
        this.promotion_text = str6;
        this.promotion_desc_text = str7;
        this.vip_subtitle = str8;
        this.countdown_seconds = j;
        this.vip_type = i5;
        this.amount = str9;
        this.discount_amount = str10;
        this.pay_channel_type = str11;
        this.merchant_notify_order_id = str12;
        this.merchant_order_id = str13;
        this.pause_duration_day = num;
        this.amount_desc = str14;
        this.have_coupon = bool;
    }

    public SubscriptionCouponInfo() {
        this(null, 0, 0, null, null, 0, null, null, null, null, null, 0L, 0, null, null, null, null, null, null, null, null, 2097151, null);
    }
}
