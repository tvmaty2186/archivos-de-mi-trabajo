package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b^\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bß\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0005\u0012\b\b\u0002\u0010 \u001a\u00020\u0005\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0018\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b(\u0010)J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0005HÆ\u0003J\t\u0010i\u001a\u00020\u0005HÆ\u0003J\u0011\u0010j\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010k\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010l\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0003J\u0011\u0010m\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0003J\u0011\u0010n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0011\u0010p\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0011\u0010t\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010w\u001a\u00020\u0005HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010z\u001a\u00020\u0005HÆ\u0003J\t\u0010{\u001a\u00020\u0005HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010$HÆ\u0003J\u0011\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0018HÆ\u0003J\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010eJì\u0002\u0010\u0081\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00182\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0003\u0010\u0082\u0001J\u0017\u0010\u0083\u0001\u001a\u00020\u00032\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001HÖ\u0083\u0004J\u000b\u0010\u0086\u0001\u001a\u00020\u0005HÖ\u0081\u0004J\u000b\u0010\u0087\u0001\u001a\u00020\u0010HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00104\"\u0004\b8\u00106R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00104\"\u0004\b:\u00106R&\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00104\"\u0004\b>\u00106R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00104\"\u0004\bD\u00106R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010@\"\u0004\bJ\u0010BR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u00104\"\u0004\bP\u00106R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010@R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bR\u0010@R\u0016\u0010\u001c\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010.R \u0010\u001d\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010@\"\u0004\bU\u0010BR \u0010\u001e\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010@\"\u0004\bW\u0010BR\u0016\u0010\u001f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010.R\u0016\u0010 \u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010.R\u001c\u0010!\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010@\"\u0004\b[\u0010BR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010@\"\u0004\b]\u0010BR\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u00104\"\u0004\bc\u00106R\u001a\u0010'\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010f\u001a\u0004\bd\u0010e¨\u0006\u0088\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/bean/StoreSkuInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "is_third_pay_blocked", "", "bonus", "", "coins", "list", "", "Lcom/newleaf/app/android/victor/bean/SkuDetail;", "new_list", "vip_list", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;", "adVipList", "list_paypal", "store_tips", "", "ads_free_list", "paypal_switch", "Lcom/newleaf/app/android/victor/bean/PaypalSwitch;", "earn_rewards_img", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "banner", "", "Lcom/newleaf/app/android/victor/bean/BannerDetail;", "activity_type", "activity_name", "defaultTab", "vipBenefitTitle", "adVipBenefitTitle", "uiStyle", "vipFoldLimit", "vip_shelf_id", "iap_shelf_id", "third_pay_promo", "Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "claimable_subscription_coupons", "Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;", "popupBundleSwitch", "<init>", "(ZIILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/PaypalSwitch;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/Account;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;Ljava/util/List;Ljava/lang/Integer;)V", "()Z", "set_third_pay_blocked", "(Z)V", "getBonus", "()I", "setBonus", "(I)V", "getCoins", "setCoins", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getNew_list", "setNew_list", "getVip_list", "setVip_list", "getAdVipList", "setAdVipList", "getList_paypal", "setList_paypal", "getStore_tips", "()Ljava/lang/String;", "setStore_tips", "(Ljava/lang/String;)V", "getAds_free_list", "setAds_free_list", "getPaypal_switch", "()Lcom/newleaf/app/android/victor/bean/PaypalSwitch;", "setPaypal_switch", "(Lcom/newleaf/app/android/victor/bean/PaypalSwitch;)V", "getEarn_rewards_img", "setEarn_rewards_img", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "getBanner", "setBanner", "getActivity_type", "getActivity_name", "getDefaultTab", "getVipBenefitTitle", "setVipBenefitTitle", "getAdVipBenefitTitle", "setAdVipBenefitTitle", "getUiStyle", "getVipFoldLimit", "getVip_shelf_id", "setVip_shelf_id", "getIap_shelf_id", "setIap_shelf_id", "getThird_pay_promo", "()Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "setThird_pay_promo", "(Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;)V", "getClaimable_subscription_coupons", "setClaimable_subscription_coupons", "getPopupBundleSwitch", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(ZIILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/PaypalSwitch;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/Account;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;Ljava/util/List;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/bean/StoreSkuInfo;", "equals", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StoreSkuInfo extends BaseBean {

    @Nullable
    private Account account;

    @Nullable
    private final String activity_name;

    @Nullable
    private final String activity_type;

    @SerializedName("ad_vip_benefit_title")
    @Nullable
    private String adVipBenefitTitle;

    @SerializedName("ad_vip_list")
    @Nullable
    private List<VipSkuDetail> adVipList;

    @Nullable
    private List<SkuDetail> ads_free_list;

    @Nullable
    private List<BannerDetail> banner;
    private int bonus;

    @Nullable
    private List<SubscriptionCouponInfo> claimable_subscription_coupons;
    private int coins;

    @SerializedName("vip_tab_location")
    private final int defaultTab;

    @Nullable
    private String earn_rewards_img;

    @Nullable
    private String iap_shelf_id;
    private boolean is_third_pay_blocked;

    @Nullable
    private List<SkuDetail> list;

    @Nullable
    private List<SkuDetail> list_paypal;

    @Nullable
    private List<SkuDetail> new_list;

    @Nullable
    private PaypalSwitch paypal_switch;

    @SerializedName("popup_bundle_switch")
    @Nullable
    private final Integer popupBundleSwitch;

    @Nullable
    private String store_tips;

    @Nullable
    private PayPromotionInfo third_pay_promo;

    @SerializedName("ui_style")
    private final int uiStyle;

    @SerializedName("vip_benefit_title")
    @Nullable
    private String vipBenefitTitle;

    @SerializedName("vip_fold_limit")
    private final int vipFoldLimit;

    @Nullable
    private List<VipSkuDetail> vip_list;

    @Nullable
    private String vip_shelf_id;

    public /* synthetic */ StoreSkuInfo(boolean z, int i2, int i3, List list, List list2, List list3, List list4, List list5, String str, List list6, PaypalSwitch paypalSwitch, String str2, Account account, List list7, String str3, String str4, int i4, String str5, String str6, int i5, int i6, String str7, String str8, PayPromotionInfo payPromotionInfo, List list8, Integer num, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z, i2, i3, (i7 & 8) != 0 ? null : list, (i7 & 16) != 0 ? null : list2, (i7 & 32) != 0 ? null : list3, (i7 & 64) != 0 ? null : list4, (i7 & 128) != 0 ? null : list5, (i7 & 256) != 0 ? null : str, (i7 & 512) != 0 ? null : list6, (i7 & 1024) != 0 ? null : paypalSwitch, (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str2, (i7 & 4096) != 0 ? null : account, (i7 & 8192) != 0 ? null : list7, (i7 & 16384) != 0 ? "" : str3, (32768 & i7) != 0 ? "" : str4, (65536 & i7) != 0 ? 1 : i4, (131072 & i7) != 0 ? "" : str5, (262144 & i7) != 0 ? "" : str6, (524288 & i7) != 0 ? 1 : i5, (1048576 & i7) != 0 ? 0 : i6, (2097152 & i7) != 0 ? "" : str7, (4194304 & i7) != 0 ? "" : str8, (8388608 & i7) != 0 ? null : payPromotionInfo, (16777216 & i7) != 0 ? null : list8, (i7 & 33554432) != 0 ? null : num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreSkuInfo copy$default(StoreSkuInfo storeSkuInfo, boolean z, int i2, int i3, List list, List list2, List list3, List list4, List list5, String str, List list6, PaypalSwitch paypalSwitch, String str2, Account account, List list7, String str3, String str4, int i4, String str5, String str6, int i5, int i6, String str7, String str8, PayPromotionInfo payPromotionInfo, List list8, Integer num, int i7, Object obj) {
        Integer num2;
        List list9;
        boolean z2 = (i7 & 1) != 0 ? storeSkuInfo.is_third_pay_blocked : z;
        int i8 = (i7 & 2) != 0 ? storeSkuInfo.bonus : i2;
        int i9 = (i7 & 4) != 0 ? storeSkuInfo.coins : i3;
        List list10 = (i7 & 8) != 0 ? storeSkuInfo.list : list;
        List list11 = (i7 & 16) != 0 ? storeSkuInfo.new_list : list2;
        List list12 = (i7 & 32) != 0 ? storeSkuInfo.vip_list : list3;
        List list13 = (i7 & 64) != 0 ? storeSkuInfo.adVipList : list4;
        List list14 = (i7 & 128) != 0 ? storeSkuInfo.list_paypal : list5;
        String str9 = (i7 & 256) != 0 ? storeSkuInfo.store_tips : str;
        List list15 = (i7 & 512) != 0 ? storeSkuInfo.ads_free_list : list6;
        PaypalSwitch paypalSwitch2 = (i7 & 1024) != 0 ? storeSkuInfo.paypal_switch : paypalSwitch;
        String str10 = (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? storeSkuInfo.earn_rewards_img : str2;
        Account account2 = (i7 & 4096) != 0 ? storeSkuInfo.account : account;
        List list16 = (i7 & 8192) != 0 ? storeSkuInfo.banner : list7;
        boolean z3 = z2;
        String str11 = (i7 & 16384) != 0 ? storeSkuInfo.activity_type : str3;
        String str12 = (i7 & 32768) != 0 ? storeSkuInfo.activity_name : str4;
        int i10 = (i7 & 65536) != 0 ? storeSkuInfo.defaultTab : i4;
        String str13 = (i7 & 131072) != 0 ? storeSkuInfo.vipBenefitTitle : str5;
        String str14 = (i7 & 262144) != 0 ? storeSkuInfo.adVipBenefitTitle : str6;
        int i11 = (i7 & 524288) != 0 ? storeSkuInfo.uiStyle : i5;
        int i12 = (i7 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? storeSkuInfo.vipFoldLimit : i6;
        String str15 = (i7 & 2097152) != 0 ? storeSkuInfo.vip_shelf_id : str7;
        String str16 = (i7 & 4194304) != 0 ? storeSkuInfo.iap_shelf_id : str8;
        PayPromotionInfo payPromotionInfo2 = (i7 & 8388608) != 0 ? storeSkuInfo.third_pay_promo : payPromotionInfo;
        List list17 = (i7 & 16777216) != 0 ? storeSkuInfo.claimable_subscription_coupons : list8;
        if ((i7 & 33554432) != 0) {
            list9 = list17;
            num2 = storeSkuInfo.popupBundleSwitch;
        } else {
            num2 = num;
            list9 = list17;
        }
        return storeSkuInfo.copy(z3, i8, i9, list10, list11, list12, list13, list14, str9, list15, paypalSwitch2, str10, account2, list16, str11, str12, i10, str13, str14, i11, i12, str15, str16, payPromotionInfo2, list9, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIs_third_pay_blocked() {
        return this.is_third_pay_blocked;
    }

    @Nullable
    public final List<SkuDetail> component10() {
        return this.ads_free_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PaypalSwitch getPaypal_switch() {
        return this.paypal_switch;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEarn_rewards_img() {
        return this.earn_rewards_img;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final List<BannerDetail> component14() {
        return this.banner;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getActivity_type() {
        return this.activity_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getActivity_name() {
        return this.activity_name;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getDefaultTab() {
        return this.defaultTab;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getUiStyle() {
        return this.uiStyle;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getVipFoldLimit() {
        return this.vipFoldLimit;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getVip_shelf_id() {
        return this.vip_shelf_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getIap_shelf_id() {
        return this.iap_shelf_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final PayPromotionInfo getThird_pay_promo() {
        return this.third_pay_promo;
    }

    @Nullable
    public final List<SubscriptionCouponInfo> component25() {
        return this.claimable_subscription_coupons;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Integer getPopupBundleSwitch() {
        return this.popupBundleSwitch;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCoins() {
        return this.coins;
    }

    @Nullable
    public final List<SkuDetail> component4() {
        return this.list;
    }

    @Nullable
    public final List<SkuDetail> component5() {
        return this.new_list;
    }

    @Nullable
    public final List<VipSkuDetail> component6() {
        return this.vip_list;
    }

    @Nullable
    public final List<VipSkuDetail> component7() {
        return this.adVipList;
    }

    @Nullable
    public final List<SkuDetail> component8() {
        return this.list_paypal;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStore_tips() {
        return this.store_tips;
    }

    @NotNull
    public final StoreSkuInfo copy(boolean is_third_pay_blocked, int bonus, int coins, @Nullable List<SkuDetail> list, @Nullable List<SkuDetail> new_list, @Nullable List<VipSkuDetail> vip_list, @Nullable List<VipSkuDetail> adVipList, @Nullable List<SkuDetail> list_paypal, @Nullable String store_tips, @Nullable List<SkuDetail> ads_free_list, @Nullable PaypalSwitch paypal_switch, @Nullable String earn_rewards_img, @Nullable Account account, @Nullable List<BannerDetail> banner, @Nullable String activity_type, @Nullable String activity_name, int defaultTab, @Nullable String vipBenefitTitle, @Nullable String adVipBenefitTitle, int uiStyle, int vipFoldLimit, @Nullable String vip_shelf_id, @Nullable String iap_shelf_id, @Nullable PayPromotionInfo third_pay_promo, @Nullable List<SubscriptionCouponInfo> claimable_subscription_coupons, @Nullable Integer popupBundleSwitch) {
        return new StoreSkuInfo(is_third_pay_blocked, bonus, coins, list, new_list, vip_list, adVipList, list_paypal, store_tips, ads_free_list, paypal_switch, earn_rewards_img, account, banner, activity_type, activity_name, defaultTab, vipBenefitTitle, adVipBenefitTitle, uiStyle, vipFoldLimit, vip_shelf_id, iap_shelf_id, third_pay_promo, claimable_subscription_coupons, popupBundleSwitch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreSkuInfo)) {
            return false;
        }
        StoreSkuInfo storeSkuInfo = (StoreSkuInfo) other;
        return this.is_third_pay_blocked == storeSkuInfo.is_third_pay_blocked && this.bonus == storeSkuInfo.bonus && this.coins == storeSkuInfo.coins && Intrinsics.b(this.list, storeSkuInfo.list) && Intrinsics.b(this.new_list, storeSkuInfo.new_list) && Intrinsics.b(this.vip_list, storeSkuInfo.vip_list) && Intrinsics.b(this.adVipList, storeSkuInfo.adVipList) && Intrinsics.b(this.list_paypal, storeSkuInfo.list_paypal) && Intrinsics.b(this.store_tips, storeSkuInfo.store_tips) && Intrinsics.b(this.ads_free_list, storeSkuInfo.ads_free_list) && Intrinsics.b(this.paypal_switch, storeSkuInfo.paypal_switch) && Intrinsics.b(this.earn_rewards_img, storeSkuInfo.earn_rewards_img) && Intrinsics.b(this.account, storeSkuInfo.account) && Intrinsics.b(this.banner, storeSkuInfo.banner) && Intrinsics.b(this.activity_type, storeSkuInfo.activity_type) && Intrinsics.b(this.activity_name, storeSkuInfo.activity_name) && this.defaultTab == storeSkuInfo.defaultTab && Intrinsics.b(this.vipBenefitTitle, storeSkuInfo.vipBenefitTitle) && Intrinsics.b(this.adVipBenefitTitle, storeSkuInfo.adVipBenefitTitle) && this.uiStyle == storeSkuInfo.uiStyle && this.vipFoldLimit == storeSkuInfo.vipFoldLimit && Intrinsics.b(this.vip_shelf_id, storeSkuInfo.vip_shelf_id) && Intrinsics.b(this.iap_shelf_id, storeSkuInfo.iap_shelf_id) && Intrinsics.b(this.third_pay_promo, storeSkuInfo.third_pay_promo) && Intrinsics.b(this.claimable_subscription_coupons, storeSkuInfo.claimable_subscription_coupons) && Intrinsics.b(this.popupBundleSwitch, storeSkuInfo.popupBundleSwitch);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final String getActivity_name() {
        return this.activity_name;
    }

    @Nullable
    public final String getActivity_type() {
        return this.activity_type;
    }

    @Nullable
    public final String getAdVipBenefitTitle() {
        return this.adVipBenefitTitle;
    }

    @Nullable
    public final List<VipSkuDetail> getAdVipList() {
        return this.adVipList;
    }

    @Nullable
    public final List<SkuDetail> getAds_free_list() {
        return this.ads_free_list;
    }

    @Nullable
    public final List<BannerDetail> getBanner() {
        return this.banner;
    }

    public final int getBonus() {
        return this.bonus;
    }

    @Nullable
    public final List<SubscriptionCouponInfo> getClaimable_subscription_coupons() {
        return this.claimable_subscription_coupons;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getDefaultTab() {
        return this.defaultTab;
    }

    @Nullable
    public final String getEarn_rewards_img() {
        return this.earn_rewards_img;
    }

    @Nullable
    public final String getIap_shelf_id() {
        return this.iap_shelf_id;
    }

    @Nullable
    public final List<SkuDetail> getList() {
        return this.list;
    }

    @Nullable
    public final List<SkuDetail> getList_paypal() {
        return this.list_paypal;
    }

    @Nullable
    public final List<SkuDetail> getNew_list() {
        return this.new_list;
    }

    @Nullable
    public final PaypalSwitch getPaypal_switch() {
        return this.paypal_switch;
    }

    @Nullable
    public final Integer getPopupBundleSwitch() {
        return this.popupBundleSwitch;
    }

    @Nullable
    public final String getStore_tips() {
        return this.store_tips;
    }

    @Nullable
    public final PayPromotionInfo getThird_pay_promo() {
        return this.third_pay_promo;
    }

    public final int getUiStyle() {
        return this.uiStyle;
    }

    @Nullable
    public final String getVipBenefitTitle() {
        return this.vipBenefitTitle;
    }

    public final int getVipFoldLimit() {
        return this.vipFoldLimit;
    }

    @Nullable
    public final List<VipSkuDetail> getVip_list() {
        return this.vip_list;
    }

    @Nullable
    public final String getVip_shelf_id() {
        return this.vip_shelf_id;
    }

    public int hashCode() {
        int iD = ij6.d(this.coins, ij6.d(this.bonus, Boolean.hashCode(this.is_third_pay_blocked) * 31, 31), 31);
        List<SkuDetail> list = this.list;
        int iHashCode = (iD + (list == null ? 0 : list.hashCode())) * 31;
        List<SkuDetail> list2 = this.new_list;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<VipSkuDetail> list3 = this.vip_list;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<VipSkuDetail> list4 = this.adVipList;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<SkuDetail> list5 = this.list_paypal;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str = this.store_tips;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        List<SkuDetail> list6 = this.ads_free_list;
        int iHashCode7 = (iHashCode6 + (list6 == null ? 0 : list6.hashCode())) * 31;
        PaypalSwitch paypalSwitch = this.paypal_switch;
        int iHashCode8 = (iHashCode7 + (paypalSwitch == null ? 0 : paypalSwitch.hashCode())) * 31;
        String str2 = this.earn_rewards_img;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Account account = this.account;
        int iHashCode10 = (iHashCode9 + (account == null ? 0 : account.hashCode())) * 31;
        List<BannerDetail> list7 = this.banner;
        int iHashCode11 = (iHashCode10 + (list7 == null ? 0 : list7.hashCode())) * 31;
        String str3 = this.activity_type;
        int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.activity_name;
        int iD2 = ij6.d(this.defaultTab, (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.vipBenefitTitle;
        int iHashCode13 = (iD2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.adVipBenefitTitle;
        int iD3 = ij6.d(this.vipFoldLimit, ij6.d(this.uiStyle, (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31, 31), 31);
        String str7 = this.vip_shelf_id;
        int iHashCode14 = (iD3 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.iap_shelf_id;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PayPromotionInfo payPromotionInfo = this.third_pay_promo;
        int iHashCode16 = (iHashCode15 + (payPromotionInfo == null ? 0 : payPromotionInfo.hashCode())) * 31;
        List<SubscriptionCouponInfo> list8 = this.claimable_subscription_coupons;
        int iHashCode17 = (iHashCode16 + (list8 == null ? 0 : list8.hashCode())) * 31;
        Integer num = this.popupBundleSwitch;
        return iHashCode17 + (num != null ? num.hashCode() : 0);
    }

    public final boolean is_third_pay_blocked() {
        return this.is_third_pay_blocked;
    }

    public final void setAccount(@Nullable Account account) {
        this.account = account;
    }

    public final void setAdVipBenefitTitle(@Nullable String str) {
        this.adVipBenefitTitle = str;
    }

    public final void setAdVipList(@Nullable List<VipSkuDetail> list) {
        this.adVipList = list;
    }

    public final void setAds_free_list(@Nullable List<SkuDetail> list) {
        this.ads_free_list = list;
    }

    public final void setBanner(@Nullable List<BannerDetail> list) {
        this.banner = list;
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setClaimable_subscription_coupons(@Nullable List<SubscriptionCouponInfo> list) {
        this.claimable_subscription_coupons = list;
    }

    public final void setCoins(int i2) {
        this.coins = i2;
    }

    public final void setEarn_rewards_img(@Nullable String str) {
        this.earn_rewards_img = str;
    }

    public final void setIap_shelf_id(@Nullable String str) {
        this.iap_shelf_id = str;
    }

    public final void setList(@Nullable List<SkuDetail> list) {
        this.list = list;
    }

    public final void setList_paypal(@Nullable List<SkuDetail> list) {
        this.list_paypal = list;
    }

    public final void setNew_list(@Nullable List<SkuDetail> list) {
        this.new_list = list;
    }

    public final void setPaypal_switch(@Nullable PaypalSwitch paypalSwitch) {
        this.paypal_switch = paypalSwitch;
    }

    public final void setStore_tips(@Nullable String str) {
        this.store_tips = str;
    }

    public final void setThird_pay_promo(@Nullable PayPromotionInfo payPromotionInfo) {
        this.third_pay_promo = payPromotionInfo;
    }

    public final void setVipBenefitTitle(@Nullable String str) {
        this.vipBenefitTitle = str;
    }

    public final void setVip_list(@Nullable List<VipSkuDetail> list) {
        this.vip_list = list;
    }

    public final void setVip_shelf_id(@Nullable String str) {
        this.vip_shelf_id = str;
    }

    public final void set_third_pay_blocked(boolean z) {
        this.is_third_pay_blocked = z;
    }

    @NotNull
    public String toString() {
        boolean z = this.is_third_pay_blocked;
        int i2 = this.bonus;
        int i3 = this.coins;
        List<SkuDetail> list = this.list;
        List<SkuDetail> list2 = this.new_list;
        List<VipSkuDetail> list3 = this.vip_list;
        List<VipSkuDetail> list4 = this.adVipList;
        List<SkuDetail> list5 = this.list_paypal;
        String str = this.store_tips;
        List<SkuDetail> list6 = this.ads_free_list;
        PaypalSwitch paypalSwitch = this.paypal_switch;
        String str2 = this.earn_rewards_img;
        Account account = this.account;
        List<BannerDetail> list7 = this.banner;
        String str3 = this.activity_type;
        String str4 = this.activity_name;
        int i4 = this.defaultTab;
        String str5 = this.vipBenefitTitle;
        String str6 = this.adVipBenefitTitle;
        int i5 = this.uiStyle;
        int i6 = this.vipFoldLimit;
        String str7 = this.vip_shelf_id;
        String str8 = this.iap_shelf_id;
        PayPromotionInfo payPromotionInfo = this.third_pay_promo;
        List<SubscriptionCouponInfo> list8 = this.claimable_subscription_coupons;
        Integer num = this.popupBundleSwitch;
        StringBuilder sb = new StringBuilder("StoreSkuInfo(is_third_pay_blocked=");
        sb.append(z);
        sb.append(", bonus=");
        sb.append(i2);
        sb.append(", coins=");
        sb.append(i3);
        sb.append(", list=");
        sb.append(list);
        sb.append(", new_list=");
        sb.append(list2);
        sb.append(", vip_list=");
        sb.append(list3);
        sb.append(", adVipList=");
        sb.append(list4);
        sb.append(", list_paypal=");
        sb.append(list5);
        sb.append(", store_tips=");
        js1.t(sb, str, ", ads_free_list=", list6, ", paypal_switch=");
        sb.append(paypalSwitch);
        sb.append(", earn_rewards_img=");
        sb.append(str2);
        sb.append(", account=");
        sb.append(account);
        sb.append(", banner=");
        sb.append(list7);
        sb.append(", activity_type=");
        dv9.x(sb, str3, ", activity_name=", str4, ", defaultTab=");
        y02.p(i4, ", vipBenefitTitle=", str5, ", adVipBenefitTitle=", sb);
        yz0.l(i5, str6, ", uiStyle=", ", vipFoldLimit=", sb);
        y02.p(i6, ", vip_shelf_id=", str7, ", iap_shelf_id=", sb);
        sb.append(str8);
        sb.append(", third_pay_promo=");
        sb.append(payPromotionInfo);
        sb.append(", claimable_subscription_coupons=");
        sb.append(list8);
        sb.append(", popupBundleSwitch=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public StoreSkuInfo(boolean z, int i2, int i3, @Nullable List<SkuDetail> list, @Nullable List<SkuDetail> list2, @Nullable List<VipSkuDetail> list3, @Nullable List<VipSkuDetail> list4, @Nullable List<SkuDetail> list5, @Nullable String str, @Nullable List<SkuDetail> list6, @Nullable PaypalSwitch paypalSwitch, @Nullable String str2, @Nullable Account account, @Nullable List<BannerDetail> list7, @Nullable String str3, @Nullable String str4, int i4, @Nullable String str5, @Nullable String str6, int i5, int i6, @Nullable String str7, @Nullable String str8, @Nullable PayPromotionInfo payPromotionInfo, @Nullable List<SubscriptionCouponInfo> list8, @Nullable Integer num) {
        this.is_third_pay_blocked = z;
        this.bonus = i2;
        this.coins = i3;
        this.list = list;
        this.new_list = list2;
        this.vip_list = list3;
        this.adVipList = list4;
        this.list_paypal = list5;
        this.store_tips = str;
        this.ads_free_list = list6;
        this.paypal_switch = paypalSwitch;
        this.earn_rewards_img = str2;
        this.account = account;
        this.banner = list7;
        this.activity_type = str3;
        this.activity_name = str4;
        this.defaultTab = i4;
        this.vipBenefitTitle = str5;
        this.adVipBenefitTitle = str6;
        this.uiStyle = i5;
        this.vipFoldLimit = i6;
        this.vip_shelf_id = str7;
        this.iap_shelf_id = str8;
        this.third_pay_promo = payPromotionInfo;
        this.claimable_subscription_coupons = list8;
        this.popupBundleSwitch = num;
    }
}
