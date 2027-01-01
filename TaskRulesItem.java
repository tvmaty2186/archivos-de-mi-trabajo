package com.newleaf.app.android.victor.rewards.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.EarnRewardFloatSwitch;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bH\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bñ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010!\u0012\b\u0010\"\u001a\u0004\u0018\u00010#\u0012\b\u0010$\u001a\u0004\u0018\u00010%\u0012\b\u0010&\u001a\u0004\u0018\u00010'\u0012\b\u0010(\u001a\u0004\u0018\u00010)\u0012\b\u0010*\u001a\u0004\u0018\u00010+\u0012\b\u0010,\u001a\u0004\u0018\u00010-¢\u0006\u0004\b.\u0010/J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010`\u001a\u00020\u000bHÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0011\u0010g\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010!HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010#HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010'HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010)HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010+HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010-HÆ\u0003J£\u0002\u0010s\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-HÆ\u0001J\u0014\u0010t\u001a\u00020\u000b2\b\u0010u\u001a\u0004\u0018\u00010vHÖ\u0083\u0004J\n\u0010w\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010x\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00101R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00101R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00101R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00101R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0018\u0010 \u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0018\u0010\"\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0018\u0010$\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0018\u0010&\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0018\u0010(\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0018\u0010,\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010Z¨\u0006y"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/TaskRulesItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "condition", "", "name", "", "ruleExplain", "frequency", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "hasRedPoint", "", "totalBonus", "totalNode", "pendant", "Lcom/newleaf/app/android/victor/bean/EarnRewardFloatSwitch;", "close_num", "everyDayCheckIn", "Lcom/newleaf/app/android/victor/rewards/bean/CheckInTask;", "followMedia", "Lcom/newleaf/app/android/victor/rewards/bean/FollowMediaTask;", "bannerList", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBannerInfo;", "watchVideo", "Lcom/newleaf/app/android/victor/bean/WatchTaskConfig;", "videoAd", "Lcom/newleaf/app/android/victor/rewards/bean/WatchAdTaskRule;", "whatsApp", "Lcom/newleaf/app/android/victor/rewards/bean/WhatsAppTask;", "emailBind", "Lcom/newleaf/app/android/victor/rewards/bean/EmailBindTask;", "login", "Lcom/newleaf/app/android/victor/rewards/bean/LoginTask;", "likeBook", "Lcom/newleaf/app/android/victor/rewards/bean/LikeBookTask;", "tapjoy", "Lcom/newleaf/app/android/victor/rewards/bean/TapjoyTask;", "recharge", "Lcom/newleaf/app/android/victor/rewards/bean/RechargeTask;", "appFlowList", "Lcom/newleaf/app/android/victor/rewards/bean/AppListTask;", "h5Ad", "Lcom/newleaf/app/android/victor/rewards/bean/H5AdsTask;", "permissionOpen", "Lcom/newleaf/app/android/victor/rewards/bean/PermissionOpenTask;", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILcom/newleaf/app/android/victor/bean/Account;ZIILcom/newleaf/app/android/victor/bean/EarnRewardFloatSwitch;ILcom/newleaf/app/android/victor/rewards/bean/CheckInTask;Lcom/newleaf/app/android/victor/rewards/bean/FollowMediaTask;Ljava/util/List;Lcom/newleaf/app/android/victor/bean/WatchTaskConfig;Lcom/newleaf/app/android/victor/rewards/bean/WatchAdTaskRule;Lcom/newleaf/app/android/victor/rewards/bean/WhatsAppTask;Lcom/newleaf/app/android/victor/rewards/bean/EmailBindTask;Lcom/newleaf/app/android/victor/rewards/bean/LoginTask;Lcom/newleaf/app/android/victor/rewards/bean/LikeBookTask;Lcom/newleaf/app/android/victor/rewards/bean/TapjoyTask;Lcom/newleaf/app/android/victor/rewards/bean/RechargeTask;Lcom/newleaf/app/android/victor/rewards/bean/AppListTask;Lcom/newleaf/app/android/victor/rewards/bean/H5AdsTask;Lcom/newleaf/app/android/victor/rewards/bean/PermissionOpenTask;)V", "getCondition", "()I", "getName", "()Ljava/lang/String;", "getRuleExplain", "getFrequency", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getHasRedPoint", "()Z", "getTotalBonus", "getTotalNode", "getPendant", "()Lcom/newleaf/app/android/victor/bean/EarnRewardFloatSwitch;", "getClose_num", "getEveryDayCheckIn", "()Lcom/newleaf/app/android/victor/rewards/bean/CheckInTask;", "getFollowMedia", "()Lcom/newleaf/app/android/victor/rewards/bean/FollowMediaTask;", "getBannerList", "()Ljava/util/List;", "getWatchVideo", "()Lcom/newleaf/app/android/victor/bean/WatchTaskConfig;", "getVideoAd", "()Lcom/newleaf/app/android/victor/rewards/bean/WatchAdTaskRule;", "getWhatsApp", "()Lcom/newleaf/app/android/victor/rewards/bean/WhatsAppTask;", "getEmailBind", "()Lcom/newleaf/app/android/victor/rewards/bean/EmailBindTask;", "getLogin", "()Lcom/newleaf/app/android/victor/rewards/bean/LoginTask;", "getLikeBook", "()Lcom/newleaf/app/android/victor/rewards/bean/LikeBookTask;", "getTapjoy", "()Lcom/newleaf/app/android/victor/rewards/bean/TapjoyTask;", "getRecharge", "()Lcom/newleaf/app/android/victor/rewards/bean/RechargeTask;", "getAppFlowList", "()Lcom/newleaf/app/android/victor/rewards/bean/AppListTask;", "getH5Ad", "()Lcom/newleaf/app/android/victor/rewards/bean/H5AdsTask;", "getPermissionOpen", "()Lcom/newleaf/app/android/victor/rewards/bean/PermissionOpenTask;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TaskRulesItem extends BaseBean {

    @Nullable
    private final Account account;

    @SerializedName("app_list")
    @Nullable
    private final AppListTask appFlowList;

    @SerializedName("banner_list")
    @Nullable
    private final List<HallBannerInfo> bannerList;
    private final int close_num;
    private final int condition;

    @SerializedName("email_bind")
    @Nullable
    private final EmailBindTask emailBind;

    @SerializedName("every_day_checkIn")
    @Nullable
    private final CheckInTask everyDayCheckIn;

    @SerializedName("follow_media")
    @Nullable
    private final FollowMediaTask followMedia;
    private final int frequency;

    @Nullable
    private final H5AdsTask h5Ad;
    private final boolean hasRedPoint;

    @SerializedName("book_collect")
    @Nullable
    private final LikeBookTask likeBook;

    @SerializedName("login_reward")
    @Nullable
    private final LoginTask login;

    @Nullable
    private final String name;

    @Nullable
    private final EarnRewardFloatSwitch pendant;

    @SerializedName("notify_permission")
    @Nullable
    private final PermissionOpenTask permissionOpen;

    @SerializedName("first_pay")
    @Nullable
    private final RechargeTask recharge;

    @SerializedName("rule_explain")
    @Nullable
    private final String ruleExplain;

    @SerializedName("tapjoy")
    @Nullable
    private final TapjoyTask tapjoy;
    private final int totalBonus;
    private final int totalNode;

    @Nullable
    private final WatchAdTaskRule videoAd;

    @SerializedName("watch_video")
    @Nullable
    private final WatchTaskConfig watchVideo;

    @SerializedName("whats_app")
    @Nullable
    private final WhatsAppTask whatsApp;

    public TaskRulesItem(int i2, @Nullable String str, @Nullable String str2, int i3, @Nullable Account account, boolean z, int i4, int i5, @Nullable EarnRewardFloatSwitch earnRewardFloatSwitch, int i6, @Nullable CheckInTask checkInTask, @Nullable FollowMediaTask followMediaTask, @Nullable List<HallBannerInfo> list, @Nullable WatchTaskConfig watchTaskConfig, @Nullable WatchAdTaskRule watchAdTaskRule, @Nullable WhatsAppTask whatsAppTask, @Nullable EmailBindTask emailBindTask, @Nullable LoginTask loginTask, @Nullable LikeBookTask likeBookTask, @Nullable TapjoyTask tapjoyTask, @Nullable RechargeTask rechargeTask, @Nullable AppListTask appListTask, @Nullable H5AdsTask h5AdsTask, @Nullable PermissionOpenTask permissionOpenTask) {
        this.condition = i2;
        this.name = str;
        this.ruleExplain = str2;
        this.frequency = i3;
        this.account = account;
        this.hasRedPoint = z;
        this.totalBonus = i4;
        this.totalNode = i5;
        this.pendant = earnRewardFloatSwitch;
        this.close_num = i6;
        this.everyDayCheckIn = checkInTask;
        this.followMedia = followMediaTask;
        this.bannerList = list;
        this.watchVideo = watchTaskConfig;
        this.videoAd = watchAdTaskRule;
        this.whatsApp = whatsAppTask;
        this.emailBind = emailBindTask;
        this.login = loginTask;
        this.likeBook = likeBookTask;
        this.tapjoy = tapjoyTask;
        this.recharge = rechargeTask;
        this.appFlowList = appListTask;
        this.h5Ad = h5AdsTask;
        this.permissionOpen = permissionOpenTask;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TaskRulesItem copy$default(TaskRulesItem taskRulesItem, int i2, String str, String str2, int i3, Account account, boolean z, int i4, int i5, EarnRewardFloatSwitch earnRewardFloatSwitch, int i6, CheckInTask checkInTask, FollowMediaTask followMediaTask, List list, WatchTaskConfig watchTaskConfig, WatchAdTaskRule watchAdTaskRule, WhatsAppTask whatsAppTask, EmailBindTask emailBindTask, LoginTask loginTask, LikeBookTask likeBookTask, TapjoyTask tapjoyTask, RechargeTask rechargeTask, AppListTask appListTask, H5AdsTask h5AdsTask, PermissionOpenTask permissionOpenTask, int i7, Object obj) {
        PermissionOpenTask permissionOpenTask2;
        H5AdsTask h5AdsTask2;
        int i8 = (i7 & 1) != 0 ? taskRulesItem.condition : i2;
        String str3 = (i7 & 2) != 0 ? taskRulesItem.name : str;
        String str4 = (i7 & 4) != 0 ? taskRulesItem.ruleExplain : str2;
        int i9 = (i7 & 8) != 0 ? taskRulesItem.frequency : i3;
        Account account2 = (i7 & 16) != 0 ? taskRulesItem.account : account;
        boolean z2 = (i7 & 32) != 0 ? taskRulesItem.hasRedPoint : z;
        int i10 = (i7 & 64) != 0 ? taskRulesItem.totalBonus : i4;
        int i11 = (i7 & 128) != 0 ? taskRulesItem.totalNode : i5;
        EarnRewardFloatSwitch earnRewardFloatSwitch2 = (i7 & 256) != 0 ? taskRulesItem.pendant : earnRewardFloatSwitch;
        int i12 = (i7 & 512) != 0 ? taskRulesItem.close_num : i6;
        CheckInTask checkInTask2 = (i7 & 1024) != 0 ? taskRulesItem.everyDayCheckIn : checkInTask;
        FollowMediaTask followMediaTask2 = (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? taskRulesItem.followMedia : followMediaTask;
        List list2 = (i7 & 4096) != 0 ? taskRulesItem.bannerList : list;
        WatchTaskConfig watchTaskConfig2 = (i7 & 8192) != 0 ? taskRulesItem.watchVideo : watchTaskConfig;
        int i13 = i8;
        WatchAdTaskRule watchAdTaskRule2 = (i7 & 16384) != 0 ? taskRulesItem.videoAd : watchAdTaskRule;
        WhatsAppTask whatsAppTask2 = (i7 & 32768) != 0 ? taskRulesItem.whatsApp : whatsAppTask;
        EmailBindTask emailBindTask2 = (i7 & 65536) != 0 ? taskRulesItem.emailBind : emailBindTask;
        LoginTask loginTask2 = (i7 & 131072) != 0 ? taskRulesItem.login : loginTask;
        LikeBookTask likeBookTask2 = (i7 & 262144) != 0 ? taskRulesItem.likeBook : likeBookTask;
        TapjoyTask tapjoyTask2 = (i7 & 524288) != 0 ? taskRulesItem.tapjoy : tapjoyTask;
        RechargeTask rechargeTask2 = (i7 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? taskRulesItem.recharge : rechargeTask;
        AppListTask appListTask2 = (i7 & 2097152) != 0 ? taskRulesItem.appFlowList : appListTask;
        H5AdsTask h5AdsTask3 = (i7 & 4194304) != 0 ? taskRulesItem.h5Ad : h5AdsTask;
        if ((i7 & 8388608) != 0) {
            h5AdsTask2 = h5AdsTask3;
            permissionOpenTask2 = taskRulesItem.permissionOpen;
        } else {
            permissionOpenTask2 = permissionOpenTask;
            h5AdsTask2 = h5AdsTask3;
        }
        return taskRulesItem.copy(i13, str3, str4, i9, account2, z2, i10, i11, earnRewardFloatSwitch2, i12, checkInTask2, followMediaTask2, list2, watchTaskConfig2, watchAdTaskRule2, whatsAppTask2, emailBindTask2, loginTask2, likeBookTask2, tapjoyTask2, rechargeTask2, appListTask2, h5AdsTask2, permissionOpenTask2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCondition() {
        return this.condition;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getClose_num() {
        return this.close_num;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CheckInTask getEveryDayCheckIn() {
        return this.everyDayCheckIn;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final FollowMediaTask getFollowMedia() {
        return this.followMedia;
    }

    @Nullable
    public final List<HallBannerInfo> component13() {
        return this.bannerList;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final WatchTaskConfig getWatchVideo() {
        return this.watchVideo;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final WatchAdTaskRule getVideoAd() {
        return this.videoAd;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final WhatsAppTask getWhatsApp() {
        return this.whatsApp;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final EmailBindTask getEmailBind() {
        return this.emailBind;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final LoginTask getLogin() {
        return this.login;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final LikeBookTask getLikeBook() {
        return this.likeBook;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final TapjoyTask getTapjoy() {
        return this.tapjoy;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final RechargeTask getRecharge() {
        return this.recharge;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final AppListTask getAppFlowList() {
        return this.appFlowList;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final H5AdsTask getH5Ad() {
        return this.h5Ad;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final PermissionOpenTask getPermissionOpen() {
        return this.permissionOpen;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRuleExplain() {
        return this.ruleExplain;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTotalBonus() {
        return this.totalBonus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getTotalNode() {
        return this.totalNode;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final EarnRewardFloatSwitch getPendant() {
        return this.pendant;
    }

    @NotNull
    public final TaskRulesItem copy(int condition, @Nullable String name, @Nullable String ruleExplain, int frequency, @Nullable Account account, boolean hasRedPoint, int totalBonus, int totalNode, @Nullable EarnRewardFloatSwitch pendant, int close_num, @Nullable CheckInTask everyDayCheckIn, @Nullable FollowMediaTask followMedia, @Nullable List<HallBannerInfo> bannerList, @Nullable WatchTaskConfig watchVideo, @Nullable WatchAdTaskRule videoAd, @Nullable WhatsAppTask whatsApp, @Nullable EmailBindTask emailBind, @Nullable LoginTask login, @Nullable LikeBookTask likeBook, @Nullable TapjoyTask tapjoy, @Nullable RechargeTask recharge, @Nullable AppListTask appFlowList, @Nullable H5AdsTask h5Ad, @Nullable PermissionOpenTask permissionOpen) {
        return new TaskRulesItem(condition, name, ruleExplain, frequency, account, hasRedPoint, totalBonus, totalNode, pendant, close_num, everyDayCheckIn, followMedia, bannerList, watchVideo, videoAd, whatsApp, emailBind, login, likeBook, tapjoy, recharge, appFlowList, h5Ad, permissionOpen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskRulesItem)) {
            return false;
        }
        TaskRulesItem taskRulesItem = (TaskRulesItem) other;
        return this.condition == taskRulesItem.condition && Intrinsics.b(this.name, taskRulesItem.name) && Intrinsics.b(this.ruleExplain, taskRulesItem.ruleExplain) && this.frequency == taskRulesItem.frequency && Intrinsics.b(this.account, taskRulesItem.account) && this.hasRedPoint == taskRulesItem.hasRedPoint && this.totalBonus == taskRulesItem.totalBonus && this.totalNode == taskRulesItem.totalNode && Intrinsics.b(this.pendant, taskRulesItem.pendant) && this.close_num == taskRulesItem.close_num && Intrinsics.b(this.everyDayCheckIn, taskRulesItem.everyDayCheckIn) && Intrinsics.b(this.followMedia, taskRulesItem.followMedia) && Intrinsics.b(this.bannerList, taskRulesItem.bannerList) && Intrinsics.b(this.watchVideo, taskRulesItem.watchVideo) && Intrinsics.b(this.videoAd, taskRulesItem.videoAd) && Intrinsics.b(this.whatsApp, taskRulesItem.whatsApp) && Intrinsics.b(this.emailBind, taskRulesItem.emailBind) && Intrinsics.b(this.login, taskRulesItem.login) && Intrinsics.b(this.likeBook, taskRulesItem.likeBook) && Intrinsics.b(this.tapjoy, taskRulesItem.tapjoy) && Intrinsics.b(this.recharge, taskRulesItem.recharge) && Intrinsics.b(this.appFlowList, taskRulesItem.appFlowList) && Intrinsics.b(this.h5Ad, taskRulesItem.h5Ad) && Intrinsics.b(this.permissionOpen, taskRulesItem.permissionOpen);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final AppListTask getAppFlowList() {
        return this.appFlowList;
    }

    @Nullable
    public final List<HallBannerInfo> getBannerList() {
        return this.bannerList;
    }

    public final int getClose_num() {
        return this.close_num;
    }

    public final int getCondition() {
        return this.condition;
    }

    @Nullable
    public final EmailBindTask getEmailBind() {
        return this.emailBind;
    }

    @Nullable
    public final CheckInTask getEveryDayCheckIn() {
        return this.everyDayCheckIn;
    }

    @Nullable
    public final FollowMediaTask getFollowMedia() {
        return this.followMedia;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    @Nullable
    public final H5AdsTask getH5Ad() {
        return this.h5Ad;
    }

    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @Nullable
    public final LikeBookTask getLikeBook() {
        return this.likeBook;
    }

    @Nullable
    public final LoginTask getLogin() {
        return this.login;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final EarnRewardFloatSwitch getPendant() {
        return this.pendant;
    }

    @Nullable
    public final PermissionOpenTask getPermissionOpen() {
        return this.permissionOpen;
    }

    @Nullable
    public final RechargeTask getRecharge() {
        return this.recharge;
    }

    @Nullable
    public final String getRuleExplain() {
        return this.ruleExplain;
    }

    @Nullable
    public final TapjoyTask getTapjoy() {
        return this.tapjoy;
    }

    public final int getTotalBonus() {
        return this.totalBonus;
    }

    public final int getTotalNode() {
        return this.totalNode;
    }

    @Nullable
    public final WatchAdTaskRule getVideoAd() {
        return this.videoAd;
    }

    @Nullable
    public final WatchTaskConfig getWatchVideo() {
        return this.watchVideo;
    }

    @Nullable
    public final WhatsAppTask getWhatsApp() {
        return this.whatsApp;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.condition) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ruleExplain;
        int iD = ij6.d(this.frequency, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        Account account = this.account;
        int iD2 = ij6.d(this.totalNode, ij6.d(this.totalBonus, qub.a((iD + (account == null ? 0 : account.hashCode())) * 31, 31, this.hasRedPoint), 31), 31);
        EarnRewardFloatSwitch earnRewardFloatSwitch = this.pendant;
        int iD3 = ij6.d(this.close_num, (iD2 + (earnRewardFloatSwitch == null ? 0 : earnRewardFloatSwitch.hashCode())) * 31, 31);
        CheckInTask checkInTask = this.everyDayCheckIn;
        int iHashCode3 = (iD3 + (checkInTask == null ? 0 : checkInTask.hashCode())) * 31;
        FollowMediaTask followMediaTask = this.followMedia;
        int iHashCode4 = (iHashCode3 + (followMediaTask == null ? 0 : followMediaTask.hashCode())) * 31;
        List<HallBannerInfo> list = this.bannerList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        WatchTaskConfig watchTaskConfig = this.watchVideo;
        int iHashCode6 = (iHashCode5 + (watchTaskConfig == null ? 0 : watchTaskConfig.hashCode())) * 31;
        WatchAdTaskRule watchAdTaskRule = this.videoAd;
        int iHashCode7 = (iHashCode6 + (watchAdTaskRule == null ? 0 : watchAdTaskRule.hashCode())) * 31;
        WhatsAppTask whatsAppTask = this.whatsApp;
        int iHashCode8 = (iHashCode7 + (whatsAppTask == null ? 0 : whatsAppTask.hashCode())) * 31;
        EmailBindTask emailBindTask = this.emailBind;
        int iHashCode9 = (iHashCode8 + (emailBindTask == null ? 0 : emailBindTask.hashCode())) * 31;
        LoginTask loginTask = this.login;
        int iHashCode10 = (iHashCode9 + (loginTask == null ? 0 : loginTask.hashCode())) * 31;
        LikeBookTask likeBookTask = this.likeBook;
        int iHashCode11 = (iHashCode10 + (likeBookTask == null ? 0 : likeBookTask.hashCode())) * 31;
        TapjoyTask tapjoyTask = this.tapjoy;
        int iHashCode12 = (iHashCode11 + (tapjoyTask == null ? 0 : tapjoyTask.hashCode())) * 31;
        RechargeTask rechargeTask = this.recharge;
        int iHashCode13 = (iHashCode12 + (rechargeTask == null ? 0 : rechargeTask.hashCode())) * 31;
        AppListTask appListTask = this.appFlowList;
        int iHashCode14 = (iHashCode13 + (appListTask == null ? 0 : appListTask.hashCode())) * 31;
        H5AdsTask h5AdsTask = this.h5Ad;
        int iHashCode15 = (iHashCode14 + (h5AdsTask == null ? 0 : h5AdsTask.hashCode())) * 31;
        PermissionOpenTask permissionOpenTask = this.permissionOpen;
        return iHashCode15 + (permissionOpenTask != null ? permissionOpenTask.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.condition;
        String str = this.name;
        String str2 = this.ruleExplain;
        int i3 = this.frequency;
        Account account = this.account;
        boolean z = this.hasRedPoint;
        int i4 = this.totalBonus;
        int i5 = this.totalNode;
        EarnRewardFloatSwitch earnRewardFloatSwitch = this.pendant;
        int i6 = this.close_num;
        CheckInTask checkInTask = this.everyDayCheckIn;
        FollowMediaTask followMediaTask = this.followMedia;
        List<HallBannerInfo> list = this.bannerList;
        WatchTaskConfig watchTaskConfig = this.watchVideo;
        WatchAdTaskRule watchAdTaskRule = this.videoAd;
        WhatsAppTask whatsAppTask = this.whatsApp;
        EmailBindTask emailBindTask = this.emailBind;
        LoginTask loginTask = this.login;
        LikeBookTask likeBookTask = this.likeBook;
        TapjoyTask tapjoyTask = this.tapjoy;
        RechargeTask rechargeTask = this.recharge;
        AppListTask appListTask = this.appFlowList;
        H5AdsTask h5AdsTask = this.h5Ad;
        PermissionOpenTask permissionOpenTask = this.permissionOpen;
        StringBuilder sbN = dv9.n(i2, "TaskRulesItem(condition=", ", name=", str, ", ruleExplain=");
        yz0.l(i3, str2, ", frequency=", ", account=", sbN);
        sbN.append(account);
        sbN.append(", hasRedPoint=");
        sbN.append(z);
        sbN.append(", totalBonus=");
        dv9.r(i4, i5, ", totalNode=", ", pendant=", sbN);
        sbN.append(earnRewardFloatSwitch);
        sbN.append(", close_num=");
        sbN.append(i6);
        sbN.append(", everyDayCheckIn=");
        sbN.append(checkInTask);
        sbN.append(", followMedia=");
        sbN.append(followMediaTask);
        sbN.append(", bannerList=");
        sbN.append(list);
        sbN.append(", watchVideo=");
        sbN.append(watchTaskConfig);
        sbN.append(", videoAd=");
        sbN.append(watchAdTaskRule);
        sbN.append(", whatsApp=");
        sbN.append(whatsAppTask);
        sbN.append(", emailBind=");
        sbN.append(emailBindTask);
        sbN.append(", login=");
        sbN.append(loginTask);
        sbN.append(", likeBook=");
        sbN.append(likeBookTask);
        sbN.append(", tapjoy=");
        sbN.append(tapjoyTask);
        sbN.append(", recharge=");
        sbN.append(rechargeTask);
        sbN.append(", appFlowList=");
        sbN.append(appListTask);
        sbN.append(", h5Ad=");
        sbN.append(h5AdsTask);
        sbN.append(", permissionOpen=");
        sbN.append(permissionOpenTask);
        sbN.append(")");
        return sbN.toString();
    }
}
