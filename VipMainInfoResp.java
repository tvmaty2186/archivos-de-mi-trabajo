package com.newleaf.app.android.victor.vip;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.PayPromotionInfo;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import defpackage.ij6;
import defpackage.qub;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bX\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010\"\u001a\u00020\u0005\u0012\b\b\u0002\u0010#\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001a\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b'\u0010(J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0013HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010r\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aHÆ\u0003J\u0011\u0010s\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001aHÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010!HÆ\u0003J\t\u0010v\u001a\u00020\u0005HÆ\u0003J\t\u0010w\u001a\u00020\u0005HÆ\u0003J\u0011\u0010x\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001aHÆ\u0003J\u0010\u0010y\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010bJ \u0002\u0010z\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00052\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001a2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010{J\u0014\u0010|\u001a\u00020\u00052\b\u0010}\u001a\u0004\u0018\u00010~HÖ\u0083\u0004J\n\u0010\u007f\u001a\u00020\u0013HÖ\u0081\u0004J\u000b\u0010\u0080\u0001\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00109\"\u0004\b=\u0010;R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010*\"\u0004\bG\u0010,R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010*R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR \u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u00109\"\u0004\bP\u0010;R \u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u00109\"\u0004\bR\u0010;R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010TR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0018\u0010 \u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0011\u0010\"\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010-R\u0011\u0010#\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b]\u0010-R\"\u0010$\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010T\"\u0004\b_\u0010`R\u001a\u0010&\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010c\u001a\u0004\ba\u0010b¨\u0006\u0081\u0001"}, d2 = {"Lcom/newleaf/app/android/victor/vip/VipMainInfoResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "page_name", "", "is_third_pay_blocked", "", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "vip_module", "Lcom/newleaf/app/android/victor/vip/VipInfo;", "benefits_list", "Lcom/newleaf/app/android/victor/vip/InterestInfo;", "upcoming_benefits_list", "recommend", "Lcom/newleaf/app/android/victor/vip/RecommendInfo;", "coming_soon", "Lcom/newleaf/app/android/victor/vip/ComingSoonInfo;", "store_tips", "hasDiscount", "", "expiresTitle", "newsubBulletinContent", "Lcom/newleaf/app/android/victor/vip/NewsubBulletinContent;", "adBenefitsList", "adUpcomingBenefitsList", "replaceableMap", "", "Lcom/newleaf/app/android/victor/vip/ReplaceableBean;", "bookshelfList", "Lcom/newleaf/app/android/victor/vip/BookshelfInfo;", "third_pay_promo", "Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "novelVipBenefitPopup", "Lcom/newleaf/app/android/victor/vip/VipBenefitDialogConfig;", "sub_cancel_survey_switch", "sub_paused_switch", "claimable_subscription_coupons", "Lcom/newleaf/app/android/victor/bean/SubscriptionCouponInfo;", "popupBundleSwitch", "<init>", "(Ljava/lang/String;ZLcom/newleaf/app/android/victor/bean/Account;Lcom/newleaf/app/android/victor/vip/VipInfo;Lcom/newleaf/app/android/victor/vip/InterestInfo;Lcom/newleaf/app/android/victor/vip/InterestInfo;Lcom/newleaf/app/android/victor/vip/RecommendInfo;Lcom/newleaf/app/android/victor/vip/ComingSoonInfo;Ljava/lang/String;ILjava/lang/String;Lcom/newleaf/app/android/victor/vip/NewsubBulletinContent;Lcom/newleaf/app/android/victor/vip/InterestInfo;Lcom/newleaf/app/android/victor/vip/InterestInfo;Ljava/util/List;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;Lcom/newleaf/app/android/victor/vip/VipBenefitDialogConfig;ZZLjava/util/List;Ljava/lang/Integer;)V", "getPage_name", "()Ljava/lang/String;", "setPage_name", "(Ljava/lang/String;)V", "()Z", "set_third_pay_blocked", "(Z)V", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "getVip_module", "()Lcom/newleaf/app/android/victor/vip/VipInfo;", "setVip_module", "(Lcom/newleaf/app/android/victor/vip/VipInfo;)V", "getBenefits_list", "()Lcom/newleaf/app/android/victor/vip/InterestInfo;", "setBenefits_list", "(Lcom/newleaf/app/android/victor/vip/InterestInfo;)V", "getUpcoming_benefits_list", "setUpcoming_benefits_list", "getRecommend", "()Lcom/newleaf/app/android/victor/vip/RecommendInfo;", "setRecommend", "(Lcom/newleaf/app/android/victor/vip/RecommendInfo;)V", "getComing_soon", "()Lcom/newleaf/app/android/victor/vip/ComingSoonInfo;", "setComing_soon", "(Lcom/newleaf/app/android/victor/vip/ComingSoonInfo;)V", "getStore_tips", "setStore_tips", "getHasDiscount", "()I", "setHasDiscount", "(I)V", "getExpiresTitle", "getNewsubBulletinContent", "()Lcom/newleaf/app/android/victor/vip/NewsubBulletinContent;", "getAdBenefitsList", "setAdBenefitsList", "getAdUpcomingBenefitsList", "setAdUpcomingBenefitsList", "getReplaceableMap", "()Ljava/util/List;", "getBookshelfList", "getThird_pay_promo", "()Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "setThird_pay_promo", "(Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;)V", "getNovelVipBenefitPopup", "()Lcom/newleaf/app/android/victor/vip/VipBenefitDialogConfig;", "getSub_cancel_survey_switch", "getSub_paused_switch", "getClaimable_subscription_coupons", "setClaimable_subscription_coupons", "(Ljava/util/List;)V", "getPopupBundleSwitch", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Ljava/lang/String;ZLcom/newleaf/app/android/victor/bean/Account;Lcom/newleaf/app/android/victor/vip/VipInfo;Lcom/newleaf/app/android/victor/vip/InterestInfo;Lcom/newleaf/app/android/victor/vip/InterestInfo;Lcom/newleaf/app/android/victor/vip/RecommendInfo;Lcom/newleaf/app/android/victor/vip/ComingSoonInfo;Ljava/lang/String;ILjava/lang/String;Lcom/newleaf/app/android/victor/vip/NewsubBulletinContent;Lcom/newleaf/app/android/victor/vip/InterestInfo;Lcom/newleaf/app/android/victor/vip/InterestInfo;Ljava/util/List;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;Lcom/newleaf/app/android/victor/vip/VipBenefitDialogConfig;ZZLjava/util/List;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/vip/VipMainInfoResp;", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipMainInfoResp extends BaseBean {

    @Nullable
    private Account account;

    @SerializedName("ad_benefits_list")
    @Nullable
    private InterestInfo adBenefitsList;

    @SerializedName("ad_upcoming_benefits_list")
    @Nullable
    private InterestInfo adUpcomingBenefitsList;

    @Nullable
    private InterestInfo benefits_list;

    @SerializedName("bookshelf_list")
    @Nullable
    private final List<BookshelfInfo> bookshelfList;

    @Nullable
    private List<SubscriptionCouponInfo> claimable_subscription_coupons;

    @Nullable
    private ComingSoonInfo coming_soon;

    @SerializedName("expires_title")
    @Nullable
    private final String expiresTitle;

    @SerializedName("has_discount")
    private int hasDiscount;
    private boolean is_third_pay_blocked;

    @SerializedName("newsub_bulletin_content")
    @Nullable
    private final NewsubBulletinContent newsubBulletinContent;

    @SerializedName("novel_vip_benefit_popup")
    @Nullable
    private final VipBenefitDialogConfig novelVipBenefitPopup;

    @Nullable
    private String page_name;

    @SerializedName("popup_bundle_switch")
    @Nullable
    private final Integer popupBundleSwitch;

    @Nullable
    private RecommendInfo recommend;

    @SerializedName("replaceable_map")
    @Nullable
    private final List<ReplaceableBean> replaceableMap;

    @Nullable
    private String store_tips;
    private final boolean sub_cancel_survey_switch;
    private final boolean sub_paused_switch;

    @Nullable
    private PayPromotionInfo third_pay_promo;

    @Nullable
    private InterestInfo upcoming_benefits_list;

    @Nullable
    private VipInfo vip_module;

    public /* synthetic */ VipMainInfoResp(String str, boolean z, Account account, VipInfo vipInfo, InterestInfo interestInfo, InterestInfo interestInfo2, RecommendInfo recommendInfo, ComingSoonInfo comingSoonInfo, String str2, int i2, String str3, NewsubBulletinContent newsubBulletinContent, InterestInfo interestInfo3, InterestInfo interestInfo4, List list, List list2, PayPromotionInfo payPromotionInfo, VipBenefitDialogConfig vipBenefitDialogConfig, boolean z2, boolean z3, List list3, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? null : account, (i3 & 8) != 0 ? null : vipInfo, (i3 & 16) != 0 ? null : interestInfo, (i3 & 32) != 0 ? null : interestInfo2, (i3 & 64) != 0 ? null : recommendInfo, (i3 & 128) != 0 ? null : comingSoonInfo, (i3 & 256) != 0 ? null : str2, i2, str3, newsubBulletinContent, (i3 & 4096) != 0 ? null : interestInfo3, (i3 & 8192) != 0 ? null : interestInfo4, list, list2, (65536 & i3) != 0 ? null : payPromotionInfo, (131072 & i3) != 0 ? null : vipBenefitDialogConfig, (262144 & i3) != 0 ? false : z2, (524288 & i3) != 0 ? false : z3, (1048576 & i3) != 0 ? null : list3, (i3 & 2097152) != 0 ? null : num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipMainInfoResp copy$default(VipMainInfoResp vipMainInfoResp, String str, boolean z, Account account, VipInfo vipInfo, InterestInfo interestInfo, InterestInfo interestInfo2, RecommendInfo recommendInfo, ComingSoonInfo comingSoonInfo, String str2, int i2, String str3, NewsubBulletinContent newsubBulletinContent, InterestInfo interestInfo3, InterestInfo interestInfo4, List list, List list2, PayPromotionInfo payPromotionInfo, VipBenefitDialogConfig vipBenefitDialogConfig, boolean z2, boolean z3, List list3, Integer num, int i3, Object obj) {
        Integer num2;
        List list4;
        String str4 = (i3 & 1) != 0 ? vipMainInfoResp.page_name : str;
        boolean z4 = (i3 & 2) != 0 ? vipMainInfoResp.is_third_pay_blocked : z;
        Account account2 = (i3 & 4) != 0 ? vipMainInfoResp.account : account;
        VipInfo vipInfo2 = (i3 & 8) != 0 ? vipMainInfoResp.vip_module : vipInfo;
        InterestInfo interestInfo5 = (i3 & 16) != 0 ? vipMainInfoResp.benefits_list : interestInfo;
        InterestInfo interestInfo6 = (i3 & 32) != 0 ? vipMainInfoResp.upcoming_benefits_list : interestInfo2;
        RecommendInfo recommendInfo2 = (i3 & 64) != 0 ? vipMainInfoResp.recommend : recommendInfo;
        ComingSoonInfo comingSoonInfo2 = (i3 & 128) != 0 ? vipMainInfoResp.coming_soon : comingSoonInfo;
        String str5 = (i3 & 256) != 0 ? vipMainInfoResp.store_tips : str2;
        int i4 = (i3 & 512) != 0 ? vipMainInfoResp.hasDiscount : i2;
        String str6 = (i3 & 1024) != 0 ? vipMainInfoResp.expiresTitle : str3;
        NewsubBulletinContent newsubBulletinContent2 = (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? vipMainInfoResp.newsubBulletinContent : newsubBulletinContent;
        InterestInfo interestInfo7 = (i3 & 4096) != 0 ? vipMainInfoResp.adBenefitsList : interestInfo3;
        InterestInfo interestInfo8 = (i3 & 8192) != 0 ? vipMainInfoResp.adUpcomingBenefitsList : interestInfo4;
        String str7 = str4;
        List list5 = (i3 & 16384) != 0 ? vipMainInfoResp.replaceableMap : list;
        List list6 = (i3 & 32768) != 0 ? vipMainInfoResp.bookshelfList : list2;
        PayPromotionInfo payPromotionInfo2 = (i3 & 65536) != 0 ? vipMainInfoResp.third_pay_promo : payPromotionInfo;
        VipBenefitDialogConfig vipBenefitDialogConfig2 = (i3 & 131072) != 0 ? vipMainInfoResp.novelVipBenefitPopup : vipBenefitDialogConfig;
        boolean z5 = (i3 & 262144) != 0 ? vipMainInfoResp.sub_cancel_survey_switch : z2;
        boolean z6 = (i3 & 524288) != 0 ? vipMainInfoResp.sub_paused_switch : z3;
        List list7 = (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? vipMainInfoResp.claimable_subscription_coupons : list3;
        if ((i3 & 2097152) != 0) {
            list4 = list7;
            num2 = vipMainInfoResp.popupBundleSwitch;
        } else {
            num2 = num;
            list4 = list7;
        }
        return vipMainInfoResp.copy(str7, z4, account2, vipInfo2, interestInfo5, interestInfo6, recommendInfo2, comingSoonInfo2, str5, i4, str6, newsubBulletinContent2, interestInfo7, interestInfo8, list5, list6, payPromotionInfo2, vipBenefitDialogConfig2, z5, z6, list4, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPage_name() {
        return this.page_name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getHasDiscount() {
        return this.hasDiscount;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getExpiresTitle() {
        return this.expiresTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final NewsubBulletinContent getNewsubBulletinContent() {
        return this.newsubBulletinContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final InterestInfo getAdBenefitsList() {
        return this.adBenefitsList;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final InterestInfo getAdUpcomingBenefitsList() {
        return this.adUpcomingBenefitsList;
    }

    @Nullable
    public final List<ReplaceableBean> component15() {
        return this.replaceableMap;
    }

    @Nullable
    public final List<BookshelfInfo> component16() {
        return this.bookshelfList;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final PayPromotionInfo getThird_pay_promo() {
        return this.third_pay_promo;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final VipBenefitDialogConfig getNovelVipBenefitPopup() {
        return this.novelVipBenefitPopup;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getSub_cancel_survey_switch() {
        return this.sub_cancel_survey_switch;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIs_third_pay_blocked() {
        return this.is_third_pay_blocked;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getSub_paused_switch() {
        return this.sub_paused_switch;
    }

    @Nullable
    public final List<SubscriptionCouponInfo> component21() {
        return this.claimable_subscription_coupons;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getPopupBundleSwitch() {
        return this.popupBundleSwitch;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VipInfo getVip_module() {
        return this.vip_module;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InterestInfo getBenefits_list() {
        return this.benefits_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InterestInfo getUpcoming_benefits_list() {
        return this.upcoming_benefits_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RecommendInfo getRecommend() {
        return this.recommend;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ComingSoonInfo getComing_soon() {
        return this.coming_soon;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStore_tips() {
        return this.store_tips;
    }

    @NotNull
    public final VipMainInfoResp copy(@Nullable String page_name, boolean is_third_pay_blocked, @Nullable Account account, @Nullable VipInfo vip_module, @Nullable InterestInfo benefits_list, @Nullable InterestInfo upcoming_benefits_list, @Nullable RecommendInfo recommend, @Nullable ComingSoonInfo coming_soon, @Nullable String store_tips, int hasDiscount, @Nullable String expiresTitle, @Nullable NewsubBulletinContent newsubBulletinContent, @Nullable InterestInfo adBenefitsList, @Nullable InterestInfo adUpcomingBenefitsList, @Nullable List<ReplaceableBean> replaceableMap, @Nullable List<BookshelfInfo> bookshelfList, @Nullable PayPromotionInfo third_pay_promo, @Nullable VipBenefitDialogConfig novelVipBenefitPopup, boolean sub_cancel_survey_switch, boolean sub_paused_switch, @Nullable List<SubscriptionCouponInfo> claimable_subscription_coupons, @Nullable Integer popupBundleSwitch) {
        return new VipMainInfoResp(page_name, is_third_pay_blocked, account, vip_module, benefits_list, upcoming_benefits_list, recommend, coming_soon, store_tips, hasDiscount, expiresTitle, newsubBulletinContent, adBenefitsList, adUpcomingBenefitsList, replaceableMap, bookshelfList, third_pay_promo, novelVipBenefitPopup, sub_cancel_survey_switch, sub_paused_switch, claimable_subscription_coupons, popupBundleSwitch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipMainInfoResp)) {
            return false;
        }
        VipMainInfoResp vipMainInfoResp = (VipMainInfoResp) other;
        return Intrinsics.b(this.page_name, vipMainInfoResp.page_name) && this.is_third_pay_blocked == vipMainInfoResp.is_third_pay_blocked && Intrinsics.b(this.account, vipMainInfoResp.account) && Intrinsics.b(this.vip_module, vipMainInfoResp.vip_module) && Intrinsics.b(this.benefits_list, vipMainInfoResp.benefits_list) && Intrinsics.b(this.upcoming_benefits_list, vipMainInfoResp.upcoming_benefits_list) && Intrinsics.b(this.recommend, vipMainInfoResp.recommend) && Intrinsics.b(this.coming_soon, vipMainInfoResp.coming_soon) && Intrinsics.b(this.store_tips, vipMainInfoResp.store_tips) && this.hasDiscount == vipMainInfoResp.hasDiscount && Intrinsics.b(this.expiresTitle, vipMainInfoResp.expiresTitle) && Intrinsics.b(this.newsubBulletinContent, vipMainInfoResp.newsubBulletinContent) && Intrinsics.b(this.adBenefitsList, vipMainInfoResp.adBenefitsList) && Intrinsics.b(this.adUpcomingBenefitsList, vipMainInfoResp.adUpcomingBenefitsList) && Intrinsics.b(this.replaceableMap, vipMainInfoResp.replaceableMap) && Intrinsics.b(this.bookshelfList, vipMainInfoResp.bookshelfList) && Intrinsics.b(this.third_pay_promo, vipMainInfoResp.third_pay_promo) && Intrinsics.b(this.novelVipBenefitPopup, vipMainInfoResp.novelVipBenefitPopup) && this.sub_cancel_survey_switch == vipMainInfoResp.sub_cancel_survey_switch && this.sub_paused_switch == vipMainInfoResp.sub_paused_switch && Intrinsics.b(this.claimable_subscription_coupons, vipMainInfoResp.claimable_subscription_coupons) && Intrinsics.b(this.popupBundleSwitch, vipMainInfoResp.popupBundleSwitch);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final InterestInfo getAdBenefitsList() {
        return this.adBenefitsList;
    }

    @Nullable
    public final InterestInfo getAdUpcomingBenefitsList() {
        return this.adUpcomingBenefitsList;
    }

    @Nullable
    public final InterestInfo getBenefits_list() {
        return this.benefits_list;
    }

    @Nullable
    public final List<BookshelfInfo> getBookshelfList() {
        return this.bookshelfList;
    }

    @Nullable
    public final List<SubscriptionCouponInfo> getClaimable_subscription_coupons() {
        return this.claimable_subscription_coupons;
    }

    @Nullable
    public final ComingSoonInfo getComing_soon() {
        return this.coming_soon;
    }

    @Nullable
    public final String getExpiresTitle() {
        return this.expiresTitle;
    }

    public final int getHasDiscount() {
        return this.hasDiscount;
    }

    @Nullable
    public final NewsubBulletinContent getNewsubBulletinContent() {
        return this.newsubBulletinContent;
    }

    @Nullable
    public final VipBenefitDialogConfig getNovelVipBenefitPopup() {
        return this.novelVipBenefitPopup;
    }

    @Nullable
    public final String getPage_name() {
        return this.page_name;
    }

    @Nullable
    public final Integer getPopupBundleSwitch() {
        return this.popupBundleSwitch;
    }

    @Nullable
    public final RecommendInfo getRecommend() {
        return this.recommend;
    }

    @Nullable
    public final List<ReplaceableBean> getReplaceableMap() {
        return this.replaceableMap;
    }

    @Nullable
    public final String getStore_tips() {
        return this.store_tips;
    }

    public final boolean getSub_cancel_survey_switch() {
        return this.sub_cancel_survey_switch;
    }

    public final boolean getSub_paused_switch() {
        return this.sub_paused_switch;
    }

    @Nullable
    public final PayPromotionInfo getThird_pay_promo() {
        return this.third_pay_promo;
    }

    @Nullable
    public final InterestInfo getUpcoming_benefits_list() {
        return this.upcoming_benefits_list;
    }

    @Nullable
    public final VipInfo getVip_module() {
        return this.vip_module;
    }

    public int hashCode() {
        String str = this.page_name;
        int iA = qub.a((str == null ? 0 : str.hashCode()) * 31, 31, this.is_third_pay_blocked);
        Account account = this.account;
        int iHashCode = (iA + (account == null ? 0 : account.hashCode())) * 31;
        VipInfo vipInfo = this.vip_module;
        int iHashCode2 = (iHashCode + (vipInfo == null ? 0 : vipInfo.hashCode())) * 31;
        InterestInfo interestInfo = this.benefits_list;
        int iHashCode3 = (iHashCode2 + (interestInfo == null ? 0 : interestInfo.hashCode())) * 31;
        InterestInfo interestInfo2 = this.upcoming_benefits_list;
        int iHashCode4 = (iHashCode3 + (interestInfo2 == null ? 0 : interestInfo2.hashCode())) * 31;
        RecommendInfo recommendInfo = this.recommend;
        int iHashCode5 = (iHashCode4 + (recommendInfo == null ? 0 : recommendInfo.hashCode())) * 31;
        ComingSoonInfo comingSoonInfo = this.coming_soon;
        int iHashCode6 = (iHashCode5 + (comingSoonInfo == null ? 0 : comingSoonInfo.hashCode())) * 31;
        String str2 = this.store_tips;
        int iD = ij6.d(this.hasDiscount, (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.expiresTitle;
        int iHashCode7 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        NewsubBulletinContent newsubBulletinContent = this.newsubBulletinContent;
        int iHashCode8 = (iHashCode7 + (newsubBulletinContent == null ? 0 : newsubBulletinContent.hashCode())) * 31;
        InterestInfo interestInfo3 = this.adBenefitsList;
        int iHashCode9 = (iHashCode8 + (interestInfo3 == null ? 0 : interestInfo3.hashCode())) * 31;
        InterestInfo interestInfo4 = this.adUpcomingBenefitsList;
        int iHashCode10 = (iHashCode9 + (interestInfo4 == null ? 0 : interestInfo4.hashCode())) * 31;
        List<ReplaceableBean> list = this.replaceableMap;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        List<BookshelfInfo> list2 = this.bookshelfList;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        PayPromotionInfo payPromotionInfo = this.third_pay_promo;
        int iHashCode13 = (iHashCode12 + (payPromotionInfo == null ? 0 : payPromotionInfo.hashCode())) * 31;
        VipBenefitDialogConfig vipBenefitDialogConfig = this.novelVipBenefitPopup;
        int iA2 = qub.a(qub.a((iHashCode13 + (vipBenefitDialogConfig == null ? 0 : vipBenefitDialogConfig.hashCode())) * 31, 31, this.sub_cancel_survey_switch), 31, this.sub_paused_switch);
        List<SubscriptionCouponInfo> list3 = this.claimable_subscription_coupons;
        int iHashCode14 = (iA2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.popupBundleSwitch;
        return iHashCode14 + (num != null ? num.hashCode() : 0);
    }

    public final boolean is_third_pay_blocked() {
        return this.is_third_pay_blocked;
    }

    public final void setAccount(@Nullable Account account) {
        this.account = account;
    }

    public final void setAdBenefitsList(@Nullable InterestInfo interestInfo) {
        this.adBenefitsList = interestInfo;
    }

    public final void setAdUpcomingBenefitsList(@Nullable InterestInfo interestInfo) {
        this.adUpcomingBenefitsList = interestInfo;
    }

    public final void setBenefits_list(@Nullable InterestInfo interestInfo) {
        this.benefits_list = interestInfo;
    }

    public final void setClaimable_subscription_coupons(@Nullable List<SubscriptionCouponInfo> list) {
        this.claimable_subscription_coupons = list;
    }

    public final void setComing_soon(@Nullable ComingSoonInfo comingSoonInfo) {
        this.coming_soon = comingSoonInfo;
    }

    public final void setHasDiscount(int i2) {
        this.hasDiscount = i2;
    }

    public final void setPage_name(@Nullable String str) {
        this.page_name = str;
    }

    public final void setRecommend(@Nullable RecommendInfo recommendInfo) {
        this.recommend = recommendInfo;
    }

    public final void setStore_tips(@Nullable String str) {
        this.store_tips = str;
    }

    public final void setThird_pay_promo(@Nullable PayPromotionInfo payPromotionInfo) {
        this.third_pay_promo = payPromotionInfo;
    }

    public final void setUpcoming_benefits_list(@Nullable InterestInfo interestInfo) {
        this.upcoming_benefits_list = interestInfo;
    }

    public final void setVip_module(@Nullable VipInfo vipInfo) {
        this.vip_module = vipInfo;
    }

    public final void set_third_pay_blocked(boolean z) {
        this.is_third_pay_blocked = z;
    }

    @NotNull
    public String toString() {
        String str = this.page_name;
        boolean z = this.is_third_pay_blocked;
        Account account = this.account;
        VipInfo vipInfo = this.vip_module;
        InterestInfo interestInfo = this.benefits_list;
        InterestInfo interestInfo2 = this.upcoming_benefits_list;
        RecommendInfo recommendInfo = this.recommend;
        ComingSoonInfo comingSoonInfo = this.coming_soon;
        String str2 = this.store_tips;
        int i2 = this.hasDiscount;
        String str3 = this.expiresTitle;
        NewsubBulletinContent newsubBulletinContent = this.newsubBulletinContent;
        InterestInfo interestInfo3 = this.adBenefitsList;
        InterestInfo interestInfo4 = this.adUpcomingBenefitsList;
        List<ReplaceableBean> list = this.replaceableMap;
        List<BookshelfInfo> list2 = this.bookshelfList;
        PayPromotionInfo payPromotionInfo = this.third_pay_promo;
        VipBenefitDialogConfig vipBenefitDialogConfig = this.novelVipBenefitPopup;
        boolean z2 = this.sub_cancel_survey_switch;
        boolean z3 = this.sub_paused_switch;
        List<SubscriptionCouponInfo> list3 = this.claimable_subscription_coupons;
        Integer num = this.popupBundleSwitch;
        StringBuilder sb = new StringBuilder("VipMainInfoResp(page_name=");
        sb.append(str);
        sb.append(", is_third_pay_blocked=");
        sb.append(z);
        sb.append(", account=");
        sb.append(account);
        sb.append(", vip_module=");
        sb.append(vipInfo);
        sb.append(", benefits_list=");
        sb.append(interestInfo);
        sb.append(", upcoming_benefits_list=");
        sb.append(interestInfo2);
        sb.append(", recommend=");
        sb.append(recommendInfo);
        sb.append(", coming_soon=");
        sb.append(comingSoonInfo);
        sb.append(", store_tips=");
        yz0.l(i2, str2, ", hasDiscount=", ", expiresTitle=", sb);
        sb.append(str3);
        sb.append(", newsubBulletinContent=");
        sb.append(newsubBulletinContent);
        sb.append(", adBenefitsList=");
        sb.append(interestInfo3);
        sb.append(", adUpcomingBenefitsList=");
        sb.append(interestInfo4);
        sb.append(", replaceableMap=");
        sb.append(list);
        sb.append(", bookshelfList=");
        sb.append(list2);
        sb.append(", third_pay_promo=");
        sb.append(payPromotionInfo);
        sb.append(", novelVipBenefitPopup=");
        sb.append(vipBenefitDialogConfig);
        sb.append(", sub_cancel_survey_switch=");
        sb.append(z2);
        sb.append(", sub_paused_switch=");
        sb.append(z3);
        sb.append(", claimable_subscription_coupons=");
        sb.append(list3);
        sb.append(", popupBundleSwitch=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public VipMainInfoResp(@Nullable String str, boolean z, @Nullable Account account, @Nullable VipInfo vipInfo, @Nullable InterestInfo interestInfo, @Nullable InterestInfo interestInfo2, @Nullable RecommendInfo recommendInfo, @Nullable ComingSoonInfo comingSoonInfo, @Nullable String str2, int i2, @Nullable String str3, @Nullable NewsubBulletinContent newsubBulletinContent, @Nullable InterestInfo interestInfo3, @Nullable InterestInfo interestInfo4, @Nullable List<ReplaceableBean> list, @Nullable List<BookshelfInfo> list2, @Nullable PayPromotionInfo payPromotionInfo, @Nullable VipBenefitDialogConfig vipBenefitDialogConfig, boolean z2, boolean z3, @Nullable List<SubscriptionCouponInfo> list3, @Nullable Integer num) {
        this.page_name = str;
        this.is_third_pay_blocked = z;
        this.account = account;
        this.vip_module = vipInfo;
        this.benefits_list = interestInfo;
        this.upcoming_benefits_list = interestInfo2;
        this.recommend = recommendInfo;
        this.coming_soon = comingSoonInfo;
        this.store_tips = str2;
        this.hasDiscount = i2;
        this.expiresTitle = str3;
        this.newsubBulletinContent = newsubBulletinContent;
        this.adBenefitsList = interestInfo3;
        this.adUpcomingBenefitsList = interestInfo4;
        this.replaceableMap = list;
        this.bookshelfList = list2;
        this.third_pay_promo = payPromotionInfo;
        this.novelVipBenefitPopup = vipBenefitDialogConfig;
        this.sub_cancel_survey_switch = z2;
        this.sub_paused_switch = z3;
        this.claimable_subscription_coupons = list3;
        this.popupBundleSwitch = num;
    }
}
