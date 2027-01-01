package com.newleaf.app.android.victor.bean;

import android.text.TextUtils;
import com.android.billingclient.api.ProductDetails;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.paylib.iap.b;
import defpackage.do3;
import defpackage.ij6;
import defpackage.mr6;
import defpackage.na4;
import defpackage.um9;
import defpackage.zy5;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b`\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 ¡\u00012\u00020\u0001:\u0002¢\u0001B\u008b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010#\u001a\u00020\u0017\u0012\b\b\u0002\u0010$\u001a\u00020\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010'\u001a\u00020\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010)\u001a\u00020\u0002\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010.\u001a\u00020\u0002\u0012\b\b\u0002\u0010/\u001a\u00020\u0017\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0002¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0017¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0002¢\u0006\u0004\b>\u00108J\r\u0010?\u001a\u00020\u0002¢\u0006\u0004\b?\u00108J\r\u0010@\u001a\u00020\u0017¢\u0006\u0004\b@\u0010:R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010A\u001a\u0004\bB\u00108\"\u0004\bC\u0010DR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010A\u001a\u0004\bE\u00108\"\u0004\bF\u0010DR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010G\u001a\u0004\bL\u0010I\"\u0004\bM\u0010KR\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010A\u001a\u0004\bN\u00108\"\u0004\bO\u0010DR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010A\u001a\u0004\bP\u00108\"\u0004\bQ\u0010DR\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010A\u001a\u0004\bR\u00108\"\u0004\bS\u0010DR\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010G\u001a\u0004\bT\u0010I\"\u0004\bU\u0010KR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010G\u001a\u0004\bV\u0010I\"\u0004\bW\u0010KR\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010G\u001a\u0004\bX\u0010I\"\u0004\bY\u0010KR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010A\u001a\u0004\bZ\u00108\"\u0004\b[\u0010DR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010A\u001a\u0004\b\u000f\u00108\"\u0004\b\\\u0010DR\"\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010G\u001a\u0004\b]\u0010I\"\u0004\b^\u0010KR\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010A\u001a\u0004\b_\u00108\"\u0004\b`\u0010DR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010A\u001a\u0004\ba\u00108\"\u0004\bb\u0010DR\"\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010G\u001a\u0004\bc\u0010I\"\u0004\bd\u0010KR\"\u0010\u0014\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010G\u001a\u0004\be\u0010I\"\u0004\bf\u0010KR\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010G\u001a\u0004\bg\u0010I\"\u0004\bh\u0010KR\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010A\u001a\u0004\bi\u00108\"\u0004\bj\u0010DR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010k\u001a\u0004\bl\u0010:R\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010k\u001a\u0004\bm\u0010:R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010A\u001a\u0004\bn\u00108\"\u0004\bo\u0010DR$\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010G\u001a\u0004\bp\u0010I\"\u0004\bq\u0010KR$\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010G\u001a\u0004\br\u0010I\"\u0004\bs\u0010KR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010G\u001a\u0004\bt\u0010IR\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010A\u001a\u0004\bu\u00108R$\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010G\u001a\u0004\bv\u0010I\"\u0004\bw\u0010KR$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010G\u001a\u0004\bx\u0010I\"\u0004\by\u0010KR\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010A\u001a\u0004\b!\u00108R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010G\u001a\u0004\bz\u0010IR\u0017\u0010#\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b#\u0010k\u001a\u0004\b{\u0010:R\u001a\u0010$\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010A\u001a\u0004\b|\u00108R\u001c\u0010%\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010G\u001a\u0004\b}\u0010IR\u001c\u0010&\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010G\u001a\u0004\b~\u0010IR#\u0010'\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b'\u0010A\u001a\u0004\b\u007f\u00108\"\u0005\b\u0080\u0001\u0010DR&\u0010(\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b(\u0010G\u001a\u0005\b\u0081\u0001\u0010I\"\u0005\b\u0082\u0001\u0010KR$\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b)\u0010A\u001a\u0005\b\u0083\u0001\u00108\"\u0005\b\u0084\u0001\u0010DR&\u0010*\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b*\u0010G\u001a\u0005\b\u0085\u0001\u0010I\"\u0005\b\u0086\u0001\u0010KR&\u0010+\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b+\u0010G\u001a\u0005\b\u0087\u0001\u0010I\"\u0005\b\u0088\u0001\u0010KR&\u0010,\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b,\u0010G\u001a\u0005\b\u0089\u0001\u0010I\"\u0005\b\u008a\u0001\u0010KR&\u0010-\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b-\u0010G\u001a\u0005\b\u008b\u0001\u0010I\"\u0005\b\u008c\u0001\u0010KR$\u0010.\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b.\u0010A\u001a\u0005\b\u008d\u0001\u00108\"\u0005\b\u008e\u0001\u0010DR%\u0010/\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b/\u0010k\u001a\u0005\b\u008f\u0001\u0010:\"\u0006\b\u0090\u0001\u0010\u0091\u0001R&\u00100\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b0\u0010G\u001a\u0005\b\u0092\u0001\u0010I\"\u0005\b\u0093\u0001\u0010KR&\u00101\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b1\u0010G\u001a\u0005\b\u0094\u0001\u0010I\"\u0005\b\u0095\u0001\u0010KR&\u00102\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b2\u0010G\u001a\u0005\b\u0096\u0001\u0010I\"\u0005\b\u0097\u0001\u0010KR&\u00103\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b3\u0010G\u001a\u0005\b\u0098\u0001\u0010I\"\u0005\b\u0099\u0001\u0010KR&\u00104\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b4\u0010G\u001a\u0005\b\u009a\u0001\u0010I\"\u0005\b\u009b\u0001\u0010KR#\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00170\u009c\u00018\u0006¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001¨\u0006£\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SkuDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "gid", "type", "", "channel_id", "gname", "coins", "bonus", "original_coins", "price", "product_id", "web_product_id", "rate_tag", "is_select", "pic", "days", "limit_times", "mark", "vip_desc", "vip_sub", "cancel_pay_retain_status", "", "unlock_show_subscribe", "recharge_show_subscribe", "count_down", "identifier", "basePlanId", "promotion_price", "discount_off", "order_source", "promotionText", "is_activity", "promotion_id", "highlight", "hasDiscount", "vipTitle", "vipSubtitle", "promotion_num", "report", "vip_type", "product_image", "immediately_text", "sign_reward_total_text", "iap_text", "discountScene", "flowing_light", "extra_daily_check_in_text", "iapTitle", "iapSubtitle", "unlockBenefitsTitle", "create_order_report", "<init>", "(IILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayAddCoins", "()I", "isLimitDiscount", "()Z", "Ljava/math/BigDecimal;", "getRealPayPrice", "()Ljava/math/BigDecimal;", "getRealRate", "calculatePriceAmount", "needShowToast", "I", "getGid", "setGid", "(I)V", "getType", "setType", "Ljava/lang/String;", "getChannel_id", "()Ljava/lang/String;", "setChannel_id", "(Ljava/lang/String;)V", "getGname", "setGname", "getCoins", "setCoins", "getBonus", "setBonus", "getOriginal_coins", "setOriginal_coins", "getPrice", "setPrice", "getProduct_id", "setProduct_id", "getWeb_product_id", "setWeb_product_id", "getRate_tag", "setRate_tag", "set_select", "getPic", "setPic", "getDays", "setDays", "getLimit_times", "setLimit_times", "getMark", "setMark", "getVip_desc", "setVip_desc", "getVip_sub", "setVip_sub", "getCancel_pay_retain_status", "setCancel_pay_retain_status", "Z", "getUnlock_show_subscribe", "getRecharge_show_subscribe", "getCount_down", "setCount_down", "getIdentifier", "setIdentifier", "getBasePlanId", "setBasePlanId", "getPromotion_price", "getDiscount_off", "getOrder_source", "setOrder_source", "getPromotionText", "setPromotionText", "getPromotion_id", "getHighlight", "getHasDiscount", "getVipTitle", "getVipSubtitle", "getPromotion_num", "setPromotion_num", "getReport", "setReport", "getVip_type", "setVip_type", "getProduct_image", "setProduct_image", "getImmediately_text", "setImmediately_text", "getSign_reward_total_text", "setSign_reward_total_text", "getIap_text", "setIap_text", "getDiscountScene", "setDiscountScene", "getFlowing_light", "setFlowing_light", "(Z)V", "getExtra_daily_check_in_text", "setExtra_daily_check_in_text", "getIapTitle", "setIapTitle", "getIapSubtitle", "setIapSubtitle", "getUnlockBenefitsTitle", "setUnlockBenefitsTitle", "getCreate_order_report", "setCreate_order_report", "Lmr6;", "itemSelectLiveData", "Lmr6;", "getItemSelectLiveData", "()Lmr6;", "Companion", "um9", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SkuDetail extends BaseBean {

    @NotNull
    public static final um9 Companion = new um9();
    public static final int LIMIT_DISCOUNT = 1;
    public static final int TYPE_MONTHLY = 3;
    public static final int TYPE_MONTHLY_AD = 12;
    public static final int TYPE_SEASONLY = 4;
    public static final int TYPE_SEASON_AD = 14;
    public static final int TYPE_WEEKLY = 1;
    public static final int TYPE_WEEKLY_AD = 11;
    public static final int TYPE_YEARLY = 2;
    public static final int TYPE_YEARLY_AD = 13;

    @SerializedName("product_id_base")
    @Nullable
    private String basePlanId;
    private int bonus;
    private int cancel_pay_retain_status;

    @NotNull
    private String channel_id;
    private int coins;
    private int count_down;

    @Nullable
    private String create_order_report;
    private int days;

    @SerializedName("discount_scene")
    private int discountScene;
    private final int discount_off;

    @Nullable
    private String extra_daily_check_in_text;
    private boolean flowing_light;
    private int gid;

    @NotNull
    private String gname;

    @SerializedName("has_discount")
    private final int hasDiscount;
    private final boolean highlight;

    @SerializedName("iap_subtitle")
    @Nullable
    private String iapSubtitle;

    @SerializedName("iap_title")
    @Nullable
    private String iapTitle;

    @Nullable
    private String iap_text;

    @Nullable
    private String identifier;

    @Nullable
    private String immediately_text;
    private final int is_activity;
    private int is_select;

    @NotNull
    private final transient mr6 itemSelectLiveData;
    private int limit_times;

    @NotNull
    private String mark;

    @Nullable
    private String order_source;
    private int original_coins;

    @NotNull
    private String pic;

    @NotNull
    private String price;

    @NotNull
    private String product_id;

    @Nullable
    private String product_image;

    @Nullable
    private String promotionText;

    @Nullable
    private final String promotion_id;
    private int promotion_num;

    @Nullable
    private final String promotion_price;
    private int rate_tag;
    private final boolean recharge_show_subscribe;

    @Nullable
    private String report;

    @Nullable
    private String sign_reward_total_text;
    private int type;

    @SerializedName("unlock_benefits_title")
    @Nullable
    private String unlockBenefitsTitle;
    private final boolean unlock_show_subscribe;

    @SerializedName("vip_subtitle")
    @Nullable
    private final String vipSubtitle;

    @SerializedName("vip_title")
    @Nullable
    private final String vipTitle;

    @NotNull
    private String vip_desc;

    @NotNull
    private String vip_sub;
    private int vip_type;

    @NotNull
    private String web_product_id;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SkuDetail(int i2, int i3, String str, String str2, int i4, int i5, int i6, String str3, String str4, String str5, int i7, int i8, String str6, int i9, int i10, String str7, String str8, String str9, int i11, boolean z, boolean z2, int i12, String str10, String str11, String str12, int i13, String str13, String str14, int i14, String str15, boolean z3, int i15, String str16, String str17, int i16, String str18, int i17, String str19, String str20, String str21, String str22, int i18, boolean z4, String str23, String str24, String str25, String str26, String str27, int i19, int i20, DefaultConstructorMarker defaultConstructorMarker) {
        int i21 = (i19 & 1) != 0 ? 0 : i2;
        this(i21, (i19 & 2) != 0 ? 0 : i3, (i19 & 4) != 0 ? "" : str, (i19 & 8) != 0 ? "" : str2, (i19 & 16) != 0 ? 0 : i4, (i19 & 32) != 0 ? 0 : i5, (i19 & 64) != 0 ? 0 : i6, (i19 & 128) != 0 ? "" : str3, (i19 & 256) != 0 ? "" : str4, (i19 & 512) != 0 ? "" : str5, (i19 & 1024) != 0 ? 0 : i7, (i19 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i8, (i19 & 4096) != 0 ? "" : str6, (i19 & 8192) != 0 ? 0 : i9, (i19 & 16384) != 0 ? 0 : i10, (i19 & 32768) != 0 ? "" : str7, (i19 & 65536) != 0 ? "" : str8, (i19 & 131072) != 0 ? "" : str9, (i19 & 262144) != 0 ? 0 : i11, (i19 & 524288) != 0 ? true : z, (i19 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) == 0 ? z2 : true, (i19 & 2097152) != 0 ? 0 : i12, (i19 & 4194304) != 0 ? null : str10, (i19 & 8388608) != 0 ? null : str11, (i19 & 16777216) != 0 ? null : str12, (i19 & 33554432) != 0 ? 0 : i13, (i19 & 67108864) != 0 ? "" : str13, (i19 & 134217728) != 0 ? "" : str14, (i19 & 268435456) != 0 ? 0 : i14, (i19 & 536870912) != 0 ? "" : str15, (i19 & 1073741824) != 0 ? false : z3, (i19 & Integer.MIN_VALUE) != 0 ? 0 : i15, (i20 & 1) != 0 ? "" : str16, (i20 & 2) != 0 ? "" : str17, (i20 & 4) != 0 ? 0 : i16, (i20 & 8) == 0 ? str18 : null, (i20 & 16) != 0 ? 0 : i17, (i20 & 32) != 0 ? "" : str19, (i20 & 64) != 0 ? "" : str20, (i20 & 128) != 0 ? "" : str21, (i20 & 256) != 0 ? "" : str22, (i20 & 512) != 0 ? 0 : i18, (i20 & 1024) != 0 ? false : z4, (i20 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str23, (i20 & 4096) != 0 ? "" : str24, (i20 & 8192) != 0 ? "" : str25, (i20 & 16384) != 0 ? "" : str26, (i20 & 32768) != 0 ? "" : str27);
    }

    public final int calculatePriceAmount() {
        try {
            String str = this.promotion_price;
            if (str == null || str.length() <= 0 || TextUtils.equals(this.promotion_price, "null")) {
                double d = Double.parseDouble(this.price);
                try {
                    return new BigDecimal(String.valueOf(d)).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
                } catch (Exception e) {
                    int i2 = (int) (d * 100.0d);
                    e.printStackTrace();
                    return i2;
                }
            }
            double d2 = Double.parseDouble(this.promotion_price);
            try {
                return new BigDecimal(String.valueOf(d2)).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
            } catch (Exception e2) {
                int i3 = (int) (d2 * 100.0d);
                e2.printStackTrace();
                return i3;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
        e3.printStackTrace();
        return 0;
    }

    @Nullable
    public final String getBasePlanId() {
        return this.basePlanId;
    }

    public final int getBonus() {
        return this.bonus;
    }

    public final int getCancel_pay_retain_status() {
        return this.cancel_pay_retain_status;
    }

    @NotNull
    public final String getChannel_id() {
        return this.channel_id;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getCount_down() {
        return this.count_down;
    }

    @Nullable
    public final String getCreate_order_report() {
        return this.create_order_report;
    }

    public final int getDays() {
        return this.days;
    }

    public final int getDiscountScene() {
        return this.discountScene;
    }

    public final int getDiscount_off() {
        return this.discount_off;
    }

    public final int getDisplayAddCoins() {
        return this.coins - this.original_coins;
    }

    @Nullable
    public final String getExtra_daily_check_in_text() {
        return this.extra_daily_check_in_text;
    }

    public final boolean getFlowing_light() {
        return this.flowing_light;
    }

    public final int getGid() {
        return this.gid;
    }

    @NotNull
    public final String getGname() {
        return this.gname;
    }

    public final int getHasDiscount() {
        return this.hasDiscount;
    }

    public final boolean getHighlight() {
        return this.highlight;
    }

    @Nullable
    public final String getIapSubtitle() {
        return this.iapSubtitle;
    }

    @Nullable
    public final String getIapTitle() {
        return this.iapTitle;
    }

    @Nullable
    public final String getIap_text() {
        return this.iap_text;
    }

    @Nullable
    public final String getIdentifier() {
        return this.identifier;
    }

    @Nullable
    public final String getImmediately_text() {
        return this.immediately_text;
    }

    @NotNull
    public final mr6 getItemSelectLiveData() {
        return this.itemSelectLiveData;
    }

    public final int getLimit_times() {
        return this.limit_times;
    }

    @NotNull
    public final String getMark() {
        return this.mark;
    }

    @Nullable
    public final String getOrder_source() {
        return this.order_source;
    }

    public final int getOriginal_coins() {
        return this.original_coins;
    }

    @NotNull
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    @NotNull
    public final String getProduct_id() {
        return this.product_id;
    }

    @Nullable
    public final String getProduct_image() {
        return this.product_image;
    }

    @Nullable
    public final String getPromotionText() {
        return this.promotionText;
    }

    @Nullable
    public final String getPromotion_id() {
        return this.promotion_id;
    }

    public final int getPromotion_num() {
        return this.promotion_num;
    }

    @Nullable
    public final String getPromotion_price() {
        return this.promotion_price;
    }

    public final int getRate_tag() {
        return this.rate_tag;
    }

    @Nullable
    public final BigDecimal getRealPayPrice() {
        try {
            b bVar = na4.a;
            ProductDetails.PricingPhase pricingPhaseO = bVar.o(this.product_id, null, this.basePlanId);
            ProductDetails.PricingPhase pricingPhaseO2 = bVar.o(this.product_id, this.identifier, this.basePlanId);
            zy5 zy5Var = zy5.a;
            zy5.a.f("reelshort", "getRealPayPrice(), originPhase=" + pricingPhaseO + ", offerPhase=" + pricingPhaseO2);
            if (pricingPhaseO2 != null && pricingPhaseO != null) {
                BigDecimal bigDecimalValueOf = BigDecimal.valueOf(pricingPhaseO.getPriceAmountMicros() > pricingPhaseO2.getPriceAmountMicros() ? pricingPhaseO2.getPriceAmountMicros() : pricingPhaseO.getPriceAmountMicros());
                bigDecimalValueOf.getClass();
                return bigDecimalValueOf;
            }
            String str = this.promotion_price;
            if (str != null && str.length() != 0) {
                return c.g(this.promotion_price);
            }
            return c.g(this.price);
        } catch (Exception e) {
            e.printStackTrace();
            return c.g(this.price);
        }
    }

    public final int getRealRate() {
        try {
            b bVar = na4.a;
            ProductDetails.PricingPhase pricingPhaseO = bVar.o(this.product_id, this.identifier, this.basePlanId);
            ProductDetails.PricingPhase pricingPhaseO2 = bVar.o(this.product_id, null, this.basePlanId);
            if (pricingPhaseO == null || pricingPhaseO2 == null) {
                return this.discount_off;
            }
            BigDecimal scale = new BigDecimal(String.valueOf((pricingPhaseO.getPriceAmountMicros() * 1.0d) / pricingPhaseO2.getPriceAmountMicros())).setScale(2, RoundingMode.DOWN);
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(100L);
            bigDecimalValueOf.getClass();
            return 100 - scale.multiply(bigDecimalValueOf).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return this.discount_off;
        }
    }

    public final boolean getRecharge_show_subscribe() {
        return this.recharge_show_subscribe;
    }

    @Nullable
    public final String getReport() {
        return this.report;
    }

    @Nullable
    public final String getSign_reward_total_text() {
        return this.sign_reward_total_text;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final String getUnlockBenefitsTitle() {
        return this.unlockBenefitsTitle;
    }

    public final boolean getUnlock_show_subscribe() {
        return this.unlock_show_subscribe;
    }

    @Nullable
    public final String getVipSubtitle() {
        return this.vipSubtitle;
    }

    @Nullable
    public final String getVipTitle() {
        return this.vipTitle;
    }

    @NotNull
    public final String getVip_desc() {
        return this.vip_desc;
    }

    @NotNull
    public final String getVip_sub() {
        return this.vip_sub;
    }

    public final int getVip_type() {
        return this.vip_type;
    }

    @NotNull
    public final String getWeb_product_id() {
        return this.web_product_id;
    }

    public final boolean isLimitDiscount() {
        return this.discountScene == 1 && this.discount_off > 0;
    }

    /* JADX INFO: renamed from: is_activity, reason: from getter */
    public final int getIs_activity() {
        return this.is_activity;
    }

    /* JADX INFO: renamed from: is_select, reason: from getter */
    public final int getIs_select() {
        return this.is_select;
    }

    public final boolean needShowToast() {
        return this.vip_type <= 0 && this.type != 19;
    }

    public final void setBasePlanId(@Nullable String str) {
        this.basePlanId = str;
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setCancel_pay_retain_status(int i2) {
        this.cancel_pay_retain_status = i2;
    }

    public final void setChannel_id(@NotNull String str) {
        str.getClass();
        this.channel_id = str;
    }

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public final void setCount_down(int i2) {
        this.count_down = i2;
    }

    public final void setCreate_order_report(@Nullable String str) {
        this.create_order_report = str;
    }

    public final void setDays(int i2) {
        this.days = i2;
    }

    public final void setDiscountScene(int i2) {
        this.discountScene = i2;
    }

    public final void setExtra_daily_check_in_text(@Nullable String str) {
        this.extra_daily_check_in_text = str;
    }

    public final void setFlowing_light(boolean z) {
        this.flowing_light = z;
    }

    public final void setGid(int i2) {
        this.gid = i2;
    }

    public final void setGname(@NotNull String str) {
        str.getClass();
        this.gname = str;
    }

    public final void setIapSubtitle(@Nullable String str) {
        this.iapSubtitle = str;
    }

    public final void setIapTitle(@Nullable String str) {
        this.iapTitle = str;
    }

    public final void setIap_text(@Nullable String str) {
        this.iap_text = str;
    }

    public final void setIdentifier(@Nullable String str) {
        this.identifier = str;
    }

    public final void setImmediately_text(@Nullable String str) {
        this.immediately_text = str;
    }

    public final void setLimit_times(int i2) {
        this.limit_times = i2;
    }

    public final void setMark(@NotNull String str) {
        str.getClass();
        this.mark = str;
    }

    public final void setOrder_source(@Nullable String str) {
        this.order_source = str;
    }

    public final void setOriginal_coins(int i2) {
        this.original_coins = i2;
    }

    public final void setPic(@NotNull String str) {
        str.getClass();
        this.pic = str;
    }

    public final void setPrice(@NotNull String str) {
        str.getClass();
        this.price = str;
    }

    public final void setProduct_id(@NotNull String str) {
        str.getClass();
        this.product_id = str;
    }

    public final void setProduct_image(@Nullable String str) {
        this.product_image = str;
    }

    public final void setPromotionText(@Nullable String str) {
        this.promotionText = str;
    }

    public final void setPromotion_num(int i2) {
        this.promotion_num = i2;
    }

    public final void setRate_tag(int i2) {
        this.rate_tag = i2;
    }

    public final void setReport(@Nullable String str) {
        this.report = str;
    }

    public final void setSign_reward_total_text(@Nullable String str) {
        this.sign_reward_total_text = str;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public final void setUnlockBenefitsTitle(@Nullable String str) {
        this.unlockBenefitsTitle = str;
    }

    public final void setVip_desc(@NotNull String str) {
        str.getClass();
        this.vip_desc = str;
    }

    public final void setVip_sub(@NotNull String str) {
        str.getClass();
        this.vip_sub = str;
    }

    public final void setVip_type(int i2) {
        this.vip_type = i2;
    }

    public final void setWeb_product_id(@NotNull String str) {
        str.getClass();
        this.web_product_id = str;
    }

    public final void set_select(int i2) {
        this.is_select = i2;
    }

    public SkuDetail(int i2, int i3, @NotNull String str, @NotNull String str2, int i4, int i5, int i6, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i7, int i8, @NotNull String str6, int i9, int i10, @NotNull String str7, @NotNull String str8, @NotNull String str9, int i11, boolean z, boolean z2, int i12, @Nullable String str10, @Nullable String str11, @Nullable String str12, int i13, @Nullable String str13, @Nullable String str14, int i14, @Nullable String str15, boolean z3, int i15, @Nullable String str16, @Nullable String str17, int i16, @Nullable String str18, int i17, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, int i18, boolean z4, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27) {
        do3.r(str, str2, str3, str4, str5);
        ij6.w(str6, str7, str8, str9);
        this.gid = i2;
        this.type = i3;
        this.channel_id = str;
        this.gname = str2;
        this.coins = i4;
        this.bonus = i5;
        this.original_coins = i6;
        this.price = str3;
        this.product_id = str4;
        this.web_product_id = str5;
        this.rate_tag = i7;
        this.is_select = i8;
        this.pic = str6;
        this.days = i9;
        this.limit_times = i10;
        this.mark = str7;
        this.vip_desc = str8;
        this.vip_sub = str9;
        this.cancel_pay_retain_status = i11;
        this.unlock_show_subscribe = z;
        this.recharge_show_subscribe = z2;
        this.count_down = i12;
        this.identifier = str10;
        this.basePlanId = str11;
        this.promotion_price = str12;
        this.discount_off = i13;
        this.order_source = str13;
        this.promotionText = str14;
        this.is_activity = i14;
        this.promotion_id = str15;
        this.highlight = z3;
        this.hasDiscount = i15;
        this.vipTitle = str16;
        this.vipSubtitle = str17;
        this.promotion_num = i16;
        this.report = str18;
        this.vip_type = i17;
        this.product_image = str19;
        this.immediately_text = str20;
        this.sign_reward_total_text = str21;
        this.iap_text = str22;
        this.discountScene = i18;
        this.flowing_light = z4;
        this.extra_daily_check_in_text = str23;
        this.iapTitle = str24;
        this.iapSubtitle = str25;
        this.unlockBenefitsTitle = str26;
        this.create_order_report = str27;
        this.itemSelectLiveData = new mr6(Boolean.valueOf(i8 == 1));
    }

    public SkuDetail() {
        this(0, 0, null, null, 0, 0, 0, null, null, null, 0, 0, null, 0, 0, null, null, null, 0, false, false, 0, null, null, null, 0, null, null, 0, null, false, 0, null, null, 0, null, 0, null, null, null, null, 0, false, null, null, null, null, null, -1, 65535, null);
    }
}
