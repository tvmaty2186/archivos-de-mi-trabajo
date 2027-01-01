package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.qub;
import defpackage.rz6;
import defpackage.yz0;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bH\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010U\u001a\u00020\u000bHÆ\u0003J\t\u0010V\u001a\u00020\u000bHÆ\u0003J\t\u0010W\u001a\u00020\u000bHÆ\u0003J\t\u0010X\u001a\u00020\u000bHÆ\u0003J\t\u0010Y\u001a\u00020\u000bHÆ\u0003J\t\u0010Z\u001a\u00020\u000bHÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\\\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003J\t\u0010]\u001a\u00020\u0005HÆ\u0003J\u0011\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010b\u001a\u00020\u000bHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u001fHÆ\u0003Jï\u0001\u0010e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00052\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÆ\u0001J\u0014\u0010f\u001a\u00020\u000b2\b\u0010g\u001a\u0004\u0018\u00010hHÖ\u0083\u0004J\n\u0010i\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010j\u001a\u00020\u0014HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010&\"\u0004\b'\u0010(R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\u001a\u0010\u000e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010.\"\u0004\b9\u00100R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010&\"\u0004\b;\u0010(R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010\u0015\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010&\"\u0004\bA\u0010(R\u0019\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\bB\u0010=R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010&R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010\u001b\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010.\"\u0004\bJ\u00100R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010P¨\u0006k"}, d2 = {"Lcom/newleaf/app/android/victor/bean/UserSysConfigInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "gradePop", "Lcom/newleaf/app/android/victor/bean/AppRateConfig;", "isAllowUser", "", "watchVideoList", "Lcom/newleaf/app/android/victor/bean/WatchVideoTask;", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "watchVideoFloatSwitchForyou", "", "watchVideoFloatSwitchHall", "watchVideoFloatSwitchMylist", "watchVideoFloatSwitchVideoPlayer", "deepLinkRefreshHallSwitch", "network_monitor_switch", "network_monitor_count", "network_monitor_urls", "", "", "collectCount", "newWatchVideoList", "reward_guide_lottie", "defaultDpi", "app_pay_ways", "Lcom/newleaf/app/android/victor/bean/PayWays;", "is_third_pay_blocked", "third_pay_promo", "Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "openingAnimCfg", "Lcom/newleaf/app/android/victor/bean/OpeningAnimConfig;", "<init>", "(Lcom/newleaf/app/android/victor/bean/AppRateConfig;ILcom/newleaf/app/android/victor/bean/WatchVideoTask;Lcom/newleaf/app/android/victor/bean/Account;ZZZZZZILjava/util/List;ILjava/util/List;Ljava/lang/String;ILcom/newleaf/app/android/victor/bean/PayWays;ZLcom/newleaf/app/android/victor/bean/PayPromotionInfo;Lcom/newleaf/app/android/victor/bean/OpeningAnimConfig;)V", "getGradePop", "()Lcom/newleaf/app/android/victor/bean/AppRateConfig;", "setGradePop", "(Lcom/newleaf/app/android/victor/bean/AppRateConfig;)V", "()I", "setAllowUser", "(I)V", "getWatchVideoList", "()Lcom/newleaf/app/android/victor/bean/WatchVideoTask;", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getWatchVideoFloatSwitchForyou", "()Z", "setWatchVideoFloatSwitchForyou", "(Z)V", "getWatchVideoFloatSwitchHall", "setWatchVideoFloatSwitchHall", "getWatchVideoFloatSwitchMylist", "setWatchVideoFloatSwitchMylist", "getWatchVideoFloatSwitchVideoPlayer", "setWatchVideoFloatSwitchVideoPlayer", "getDeepLinkRefreshHallSwitch", "getNetwork_monitor_switch", "setNetwork_monitor_switch", "getNetwork_monitor_count", "setNetwork_monitor_count", "getNetwork_monitor_urls", "()Ljava/util/List;", "setNetwork_monitor_urls", "(Ljava/util/List;)V", "getCollectCount", "setCollectCount", "getNewWatchVideoList", "getReward_guide_lottie", "()Ljava/lang/String;", "getDefaultDpi", "getApp_pay_ways", "()Lcom/newleaf/app/android/victor/bean/PayWays;", "setApp_pay_ways", "(Lcom/newleaf/app/android/victor/bean/PayWays;)V", "set_third_pay_blocked", "getThird_pay_promo", "()Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;", "setThird_pay_promo", "(Lcom/newleaf/app/android/victor/bean/PayPromotionInfo;)V", "getOpeningAnimCfg", "()Lcom/newleaf/app/android/victor/bean/OpeningAnimConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserSysConfigInfo extends BaseBean {

    @Nullable
    private final Account account;

    @Nullable
    private PayWays app_pay_ways;
    private int collectCount;
    private final boolean deepLinkRefreshHallSwitch;
    private final int defaultDpi;

    @Nullable
    private AppRateConfig gradePop;
    private int isAllowUser;
    private boolean is_third_pay_blocked;
    private int network_monitor_count;
    private boolean network_monitor_switch;

    @Nullable
    private List<String> network_monitor_urls;

    @Nullable
    private final List<WatchVideoTask> newWatchVideoList;

    @SerializedName("play_start_anim")
    @Nullable
    private final OpeningAnimConfig openingAnimCfg;

    @Nullable
    private final String reward_guide_lottie;

    @Nullable
    private PayPromotionInfo third_pay_promo;
    private boolean watchVideoFloatSwitchForyou;
    private boolean watchVideoFloatSwitchHall;
    private boolean watchVideoFloatSwitchMylist;
    private boolean watchVideoFloatSwitchVideoPlayer;

    @Nullable
    private final WatchVideoTask watchVideoList;

    /* JADX WARN: Illegal instructions before constructor call */
    public UserSysConfigInfo(AppRateConfig appRateConfig, int i2, WatchVideoTask watchVideoTask, Account account, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i3, List list, int i4, List list2, String str, int i5, PayWays payWays, boolean z7, PayPromotionInfo payPromotionInfo, OpeningAnimConfig openingAnimConfig, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        List list3;
        AppRateConfig appRateConfig2 = (i6 & 1) != 0 ? null : appRateConfig;
        boolean z8 = (i6 & 512) != 0 ? false : z6;
        int i7 = (i6 & 1024) != 0 ? 30 : i3;
        if ((i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            Lazy lazy = rz6.a;
            list3 = rz6.b;
        } else {
            list3 = list;
        }
        this(appRateConfig2, i2, watchVideoTask, account, z, z2, z3, z4, z5, z8, i7, list3, (i6 & 4096) != 0 ? 0 : i4, list2, (i6 & 16384) != 0 ? null : str, (32768 & i6) != 0 ? 0 : i5, (65536 & i6) != 0 ? null : payWays, (131072 & i6) != 0 ? false : z7, (262144 & i6) != 0 ? null : payPromotionInfo, (i6 & 524288) != 0 ? null : openingAnimConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserSysConfigInfo copy$default(UserSysConfigInfo userSysConfigInfo, AppRateConfig appRateConfig, int i2, WatchVideoTask watchVideoTask, Account account, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i3, List list, int i4, List list2, String str, int i5, PayWays payWays, boolean z7, PayPromotionInfo payPromotionInfo, OpeningAnimConfig openingAnimConfig, int i6, Object obj) {
        OpeningAnimConfig openingAnimConfig2;
        PayPromotionInfo payPromotionInfo2;
        AppRateConfig appRateConfig2 = (i6 & 1) != 0 ? userSysConfigInfo.gradePop : appRateConfig;
        int i7 = (i6 & 2) != 0 ? userSysConfigInfo.isAllowUser : i2;
        WatchVideoTask watchVideoTask2 = (i6 & 4) != 0 ? userSysConfigInfo.watchVideoList : watchVideoTask;
        Account account2 = (i6 & 8) != 0 ? userSysConfigInfo.account : account;
        boolean z8 = (i6 & 16) != 0 ? userSysConfigInfo.watchVideoFloatSwitchForyou : z;
        boolean z9 = (i6 & 32) != 0 ? userSysConfigInfo.watchVideoFloatSwitchHall : z2;
        boolean z10 = (i6 & 64) != 0 ? userSysConfigInfo.watchVideoFloatSwitchMylist : z3;
        boolean z11 = (i6 & 128) != 0 ? userSysConfigInfo.watchVideoFloatSwitchVideoPlayer : z4;
        boolean z12 = (i6 & 256) != 0 ? userSysConfigInfo.deepLinkRefreshHallSwitch : z5;
        boolean z13 = (i6 & 512) != 0 ? userSysConfigInfo.network_monitor_switch : z6;
        int i8 = (i6 & 1024) != 0 ? userSysConfigInfo.network_monitor_count : i3;
        List list3 = (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? userSysConfigInfo.network_monitor_urls : list;
        int i9 = (i6 & 4096) != 0 ? userSysConfigInfo.collectCount : i4;
        List list4 = (i6 & 8192) != 0 ? userSysConfigInfo.newWatchVideoList : list2;
        AppRateConfig appRateConfig3 = appRateConfig2;
        String str2 = (i6 & 16384) != 0 ? userSysConfigInfo.reward_guide_lottie : str;
        int i10 = (i6 & 32768) != 0 ? userSysConfigInfo.defaultDpi : i5;
        PayWays payWays2 = (i6 & 65536) != 0 ? userSysConfigInfo.app_pay_ways : payWays;
        boolean z14 = (i6 & 131072) != 0 ? userSysConfigInfo.is_third_pay_blocked : z7;
        PayPromotionInfo payPromotionInfo3 = (i6 & 262144) != 0 ? userSysConfigInfo.third_pay_promo : payPromotionInfo;
        if ((i6 & 524288) != 0) {
            payPromotionInfo2 = payPromotionInfo3;
            openingAnimConfig2 = userSysConfigInfo.openingAnimCfg;
        } else {
            openingAnimConfig2 = openingAnimConfig;
            payPromotionInfo2 = payPromotionInfo3;
        }
        return userSysConfigInfo.copy(appRateConfig3, i7, watchVideoTask2, account2, z8, z9, z10, z11, z12, z13, i8, list3, i9, list4, str2, i10, payWays2, z14, payPromotionInfo2, openingAnimConfig2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AppRateConfig getGradePop() {
        return this.gradePop;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getNetwork_monitor_switch() {
        return this.network_monitor_switch;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getNetwork_monitor_count() {
        return this.network_monitor_count;
    }

    @Nullable
    public final List<String> component12() {
        return this.network_monitor_urls;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getCollectCount() {
        return this.collectCount;
    }

    @Nullable
    public final List<WatchVideoTask> component14() {
        return this.newWatchVideoList;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getReward_guide_lottie() {
        return this.reward_guide_lottie;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getDefaultDpi() {
        return this.defaultDpi;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final PayWays getApp_pay_ways() {
        return this.app_pay_ways;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIs_third_pay_blocked() {
        return this.is_third_pay_blocked;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final PayPromotionInfo getThird_pay_promo() {
        return this.third_pay_promo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIsAllowUser() {
        return this.isAllowUser;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final OpeningAnimConfig getOpeningAnimCfg() {
        return this.openingAnimCfg;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WatchVideoTask getWatchVideoList() {
        return this.watchVideoList;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getWatchVideoFloatSwitchForyou() {
        return this.watchVideoFloatSwitchForyou;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getWatchVideoFloatSwitchHall() {
        return this.watchVideoFloatSwitchHall;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getWatchVideoFloatSwitchMylist() {
        return this.watchVideoFloatSwitchMylist;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getWatchVideoFloatSwitchVideoPlayer() {
        return this.watchVideoFloatSwitchVideoPlayer;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getDeepLinkRefreshHallSwitch() {
        return this.deepLinkRefreshHallSwitch;
    }

    @NotNull
    public final UserSysConfigInfo copy(@Nullable AppRateConfig gradePop, int isAllowUser, @Nullable WatchVideoTask watchVideoList, @Nullable Account account, boolean watchVideoFloatSwitchForyou, boolean watchVideoFloatSwitchHall, boolean watchVideoFloatSwitchMylist, boolean watchVideoFloatSwitchVideoPlayer, boolean deepLinkRefreshHallSwitch, boolean network_monitor_switch, int network_monitor_count, @Nullable List<String> network_monitor_urls, int collectCount, @Nullable List<WatchVideoTask> newWatchVideoList, @Nullable String reward_guide_lottie, int defaultDpi, @Nullable PayWays app_pay_ways, boolean is_third_pay_blocked, @Nullable PayPromotionInfo third_pay_promo, @Nullable OpeningAnimConfig openingAnimCfg) {
        return new UserSysConfigInfo(gradePop, isAllowUser, watchVideoList, account, watchVideoFloatSwitchForyou, watchVideoFloatSwitchHall, watchVideoFloatSwitchMylist, watchVideoFloatSwitchVideoPlayer, deepLinkRefreshHallSwitch, network_monitor_switch, network_monitor_count, network_monitor_urls, collectCount, newWatchVideoList, reward_guide_lottie, defaultDpi, app_pay_ways, is_third_pay_blocked, third_pay_promo, openingAnimCfg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserSysConfigInfo)) {
            return false;
        }
        UserSysConfigInfo userSysConfigInfo = (UserSysConfigInfo) other;
        return Intrinsics.b(this.gradePop, userSysConfigInfo.gradePop) && this.isAllowUser == userSysConfigInfo.isAllowUser && Intrinsics.b(this.watchVideoList, userSysConfigInfo.watchVideoList) && Intrinsics.b(this.account, userSysConfigInfo.account) && this.watchVideoFloatSwitchForyou == userSysConfigInfo.watchVideoFloatSwitchForyou && this.watchVideoFloatSwitchHall == userSysConfigInfo.watchVideoFloatSwitchHall && this.watchVideoFloatSwitchMylist == userSysConfigInfo.watchVideoFloatSwitchMylist && this.watchVideoFloatSwitchVideoPlayer == userSysConfigInfo.watchVideoFloatSwitchVideoPlayer && this.deepLinkRefreshHallSwitch == userSysConfigInfo.deepLinkRefreshHallSwitch && this.network_monitor_switch == userSysConfigInfo.network_monitor_switch && this.network_monitor_count == userSysConfigInfo.network_monitor_count && Intrinsics.b(this.network_monitor_urls, userSysConfigInfo.network_monitor_urls) && this.collectCount == userSysConfigInfo.collectCount && Intrinsics.b(this.newWatchVideoList, userSysConfigInfo.newWatchVideoList) && Intrinsics.b(this.reward_guide_lottie, userSysConfigInfo.reward_guide_lottie) && this.defaultDpi == userSysConfigInfo.defaultDpi && Intrinsics.b(this.app_pay_ways, userSysConfigInfo.app_pay_ways) && this.is_third_pay_blocked == userSysConfigInfo.is_third_pay_blocked && Intrinsics.b(this.third_pay_promo, userSysConfigInfo.third_pay_promo) && Intrinsics.b(this.openingAnimCfg, userSysConfigInfo.openingAnimCfg);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final PayWays getApp_pay_ways() {
        return this.app_pay_ways;
    }

    public final int getCollectCount() {
        return this.collectCount;
    }

    public final boolean getDeepLinkRefreshHallSwitch() {
        return this.deepLinkRefreshHallSwitch;
    }

    public final int getDefaultDpi() {
        return this.defaultDpi;
    }

    @Nullable
    public final AppRateConfig getGradePop() {
        return this.gradePop;
    }

    public final int getNetwork_monitor_count() {
        return this.network_monitor_count;
    }

    public final boolean getNetwork_monitor_switch() {
        return this.network_monitor_switch;
    }

    @Nullable
    public final List<String> getNetwork_monitor_urls() {
        return this.network_monitor_urls;
    }

    @Nullable
    public final List<WatchVideoTask> getNewWatchVideoList() {
        return this.newWatchVideoList;
    }

    @Nullable
    public final OpeningAnimConfig getOpeningAnimCfg() {
        return this.openingAnimCfg;
    }

    @Nullable
    public final String getReward_guide_lottie() {
        return this.reward_guide_lottie;
    }

    @Nullable
    public final PayPromotionInfo getThird_pay_promo() {
        return this.third_pay_promo;
    }

    public final boolean getWatchVideoFloatSwitchForyou() {
        return this.watchVideoFloatSwitchForyou;
    }

    public final boolean getWatchVideoFloatSwitchHall() {
        return this.watchVideoFloatSwitchHall;
    }

    public final boolean getWatchVideoFloatSwitchMylist() {
        return this.watchVideoFloatSwitchMylist;
    }

    public final boolean getWatchVideoFloatSwitchVideoPlayer() {
        return this.watchVideoFloatSwitchVideoPlayer;
    }

    @Nullable
    public final WatchVideoTask getWatchVideoList() {
        return this.watchVideoList;
    }

    public int hashCode() {
        AppRateConfig appRateConfig = this.gradePop;
        int iD = ij6.d(this.isAllowUser, (appRateConfig == null ? 0 : appRateConfig.hashCode()) * 31, 31);
        WatchVideoTask watchVideoTask = this.watchVideoList;
        int iHashCode = (iD + (watchVideoTask == null ? 0 : watchVideoTask.hashCode())) * 31;
        Account account = this.account;
        int iD2 = ij6.d(this.network_monitor_count, qub.a(qub.a(qub.a(qub.a(qub.a(qub.a((iHashCode + (account == null ? 0 : account.hashCode())) * 31, 31, this.watchVideoFloatSwitchForyou), 31, this.watchVideoFloatSwitchHall), 31, this.watchVideoFloatSwitchMylist), 31, this.watchVideoFloatSwitchVideoPlayer), 31, this.deepLinkRefreshHallSwitch), 31, this.network_monitor_switch), 31);
        List<String> list = this.network_monitor_urls;
        int iD3 = ij6.d(this.collectCount, (iD2 + (list == null ? 0 : list.hashCode())) * 31, 31);
        List<WatchVideoTask> list2 = this.newWatchVideoList;
        int iHashCode2 = (iD3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.reward_guide_lottie;
        int iD4 = ij6.d(this.defaultDpi, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31);
        PayWays payWays = this.app_pay_ways;
        int iA = qub.a((iD4 + (payWays == null ? 0 : payWays.hashCode())) * 31, 31, this.is_third_pay_blocked);
        PayPromotionInfo payPromotionInfo = this.third_pay_promo;
        int iHashCode3 = (iA + (payPromotionInfo == null ? 0 : payPromotionInfo.hashCode())) * 31;
        OpeningAnimConfig openingAnimConfig = this.openingAnimCfg;
        return iHashCode3 + (openingAnimConfig != null ? openingAnimConfig.hashCode() : 0);
    }

    public final int isAllowUser() {
        return this.isAllowUser;
    }

    public final boolean is_third_pay_blocked() {
        return this.is_third_pay_blocked;
    }

    public final void setAllowUser(int i2) {
        this.isAllowUser = i2;
    }

    public final void setApp_pay_ways(@Nullable PayWays payWays) {
        this.app_pay_ways = payWays;
    }

    public final void setCollectCount(int i2) {
        this.collectCount = i2;
    }

    public final void setGradePop(@Nullable AppRateConfig appRateConfig) {
        this.gradePop = appRateConfig;
    }

    public final void setNetwork_monitor_count(int i2) {
        this.network_monitor_count = i2;
    }

    public final void setNetwork_monitor_switch(boolean z) {
        this.network_monitor_switch = z;
    }

    public final void setNetwork_monitor_urls(@Nullable List<String> list) {
        this.network_monitor_urls = list;
    }

    public final void setThird_pay_promo(@Nullable PayPromotionInfo payPromotionInfo) {
        this.third_pay_promo = payPromotionInfo;
    }

    public final void setWatchVideoFloatSwitchForyou(boolean z) {
        this.watchVideoFloatSwitchForyou = z;
    }

    public final void setWatchVideoFloatSwitchHall(boolean z) {
        this.watchVideoFloatSwitchHall = z;
    }

    public final void setWatchVideoFloatSwitchMylist(boolean z) {
        this.watchVideoFloatSwitchMylist = z;
    }

    public final void setWatchVideoFloatSwitchVideoPlayer(boolean z) {
        this.watchVideoFloatSwitchVideoPlayer = z;
    }

    public final void set_third_pay_blocked(boolean z) {
        this.is_third_pay_blocked = z;
    }

    @NotNull
    public String toString() {
        AppRateConfig appRateConfig = this.gradePop;
        int i2 = this.isAllowUser;
        WatchVideoTask watchVideoTask = this.watchVideoList;
        Account account = this.account;
        boolean z = this.watchVideoFloatSwitchForyou;
        boolean z2 = this.watchVideoFloatSwitchHall;
        boolean z3 = this.watchVideoFloatSwitchMylist;
        boolean z4 = this.watchVideoFloatSwitchVideoPlayer;
        boolean z5 = this.deepLinkRefreshHallSwitch;
        boolean z6 = this.network_monitor_switch;
        int i3 = this.network_monitor_count;
        List<String> list = this.network_monitor_urls;
        int i4 = this.collectCount;
        List<WatchVideoTask> list2 = this.newWatchVideoList;
        String str = this.reward_guide_lottie;
        int i5 = this.defaultDpi;
        PayWays payWays = this.app_pay_ways;
        boolean z7 = this.is_third_pay_blocked;
        PayPromotionInfo payPromotionInfo = this.third_pay_promo;
        OpeningAnimConfig openingAnimConfig = this.openingAnimCfg;
        StringBuilder sb = new StringBuilder("UserSysConfigInfo(gradePop=");
        sb.append(appRateConfig);
        sb.append(", isAllowUser=");
        sb.append(i2);
        sb.append(", watchVideoList=");
        sb.append(watchVideoTask);
        sb.append(", account=");
        sb.append(account);
        sb.append(", watchVideoFloatSwitchForyou=");
        sb.append(z);
        sb.append(", watchVideoFloatSwitchHall=");
        sb.append(z2);
        sb.append(", watchVideoFloatSwitchMylist=");
        sb.append(z3);
        sb.append(", watchVideoFloatSwitchVideoPlayer=");
        sb.append(z4);
        sb.append(", deepLinkRefreshHallSwitch=");
        sb.append(z5);
        sb.append(", network_monitor_switch=");
        sb.append(z6);
        sb.append(", network_monitor_count=");
        sb.append(i3);
        sb.append(", network_monitor_urls=");
        sb.append(list);
        sb.append(", collectCount=");
        sb.append(i4);
        sb.append(", newWatchVideoList=");
        sb.append(list2);
        sb.append(", reward_guide_lottie=");
        yz0.l(i5, str, ", defaultDpi=", ", app_pay_ways=", sb);
        sb.append(payWays);
        sb.append(", is_third_pay_blocked=");
        sb.append(z7);
        sb.append(", third_pay_promo=");
        sb.append(payPromotionInfo);
        sb.append(", openingAnimCfg=");
        sb.append(openingAnimConfig);
        sb.append(")");
        return sb.toString();
    }

    public UserSysConfigInfo(@Nullable AppRateConfig appRateConfig, int i2, @Nullable WatchVideoTask watchVideoTask, @Nullable Account account, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i3, @Nullable List<String> list, int i4, @Nullable List<WatchVideoTask> list2, @Nullable String str, int i5, @Nullable PayWays payWays, boolean z7, @Nullable PayPromotionInfo payPromotionInfo, @Nullable OpeningAnimConfig openingAnimConfig) {
        this.gradePop = appRateConfig;
        this.isAllowUser = i2;
        this.watchVideoList = watchVideoTask;
        this.account = account;
        this.watchVideoFloatSwitchForyou = z;
        this.watchVideoFloatSwitchHall = z2;
        this.watchVideoFloatSwitchMylist = z3;
        this.watchVideoFloatSwitchVideoPlayer = z4;
        this.deepLinkRefreshHallSwitch = z5;
        this.network_monitor_switch = z6;
        this.network_monitor_count = i3;
        this.network_monitor_urls = list;
        this.collectCount = i4;
        this.newWatchVideoList = list2;
        this.reward_guide_lottie = str;
        this.defaultDpi = i5;
        this.app_pay_ways = payWays;
        this.is_third_pay_blocked = z7;
        this.third_pay_promo = payPromotionInfo;
        this.openingAnimCfg = openingAnimConfig;
    }
}
