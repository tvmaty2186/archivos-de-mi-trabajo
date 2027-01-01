package com.newleaf.app.android.victor.ad.cmsAd;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.lb1;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB)\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006!"}, d2 = {"com/newleaf/app/android/victor/ad/cmsAd/CmsAdSdkConst$SubDpId", "", "Lcom/newleaf/app/android/victor/ad/cmsAd/CmsAdSdkConst$SubDpId;", "", "id", "grayId", "testId", CampaignEx.JSON_KEY_DESC, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getDesc", "()Ljava/lang/String;", "Companion", "lb1", "CHECK_IN", "EARN_REWARD", "UNLOCK_INTERSTITIAL", "FREE_PLAYLET_INTERSTITIAL", "AD_VIP_INTERSTITIAL", "FREE_EPISODE_INTERSTITIAL", "TRANSITION_UNLOCK_REWARD", "TRANSITION_UNLOCK_INTERSTITIAL", "TRANSITION_EPISODE_INTERSTITIAL", "TRANSITION_FREE_NATIVE", "UNLOCK_REWARD", "UNLOCK_NOVEL_REWARD", "UNLOCK_INTERACT_REWARD", "FREE_NATIVE", "FREE_PLAYLET_NATIVE", "AD_VIP_NATIVE", "OPEN", "NATIVE_OPEN", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CmsAdSdkConst$SubDpId {
    CHECK_IN("177", "229", "143", "签到场景"),
    EARN_REWARD("175", "204", "146", "福利中心"),
    UNLOCK_INTERSTITIAL("181", "208", "148", "解锁剧-激励广告后插屏"),
    FREE_PLAYLET_INTERSTITIAL("178", "205", "149", "免费剧-剧集间插屏"),
    AD_VIP_INTERSTITIAL("179", "206", "150", "广告会员-剧集间插屏"),
    FREE_EPISODE_INTERSTITIAL("180", "207", "151", "解锁剧（免费章节）-剧集间插屏"),
    TRANSITION_UNLOCK_REWARD("275", "238", "209", "转免剧解锁章节广告专用-剧集激励"),
    TRANSITION_UNLOCK_INTERSTITIAL("273", "247", "210", "转免剧解锁剧-激励广告后插屏"),
    TRANSITION_EPISODE_INTERSTITIAL("274", "248", "214", "转免剧解锁（免费章节）-剧集间插屏"),
    TRANSITION_FREE_NATIVE("276", "237", "211", "转免剧解锁剧（免费章节）-剧集间原生"),
    UNLOCK_REWARD("176", "209", "147", "解锁章节广告专用-剧集激励"),
    UNLOCK_NOVEL_REWARD("200", "210", "187", "小说专用-激励解锁"),
    UNLOCK_INTERACT_REWARD("199", "211", "190", "互动剧专用-激励解锁"),
    FREE_NATIVE("183", "212", "160", "解锁剧（免费章节）-剧集间原生"),
    FREE_PLAYLET_NATIVE("184", "213", "161", "免费剧-剧集间原生"),
    AD_VIP_NATIVE("185", "214", "162", "广告会员-剧集间原生"),
    OPEN("182", "228", "152", "开屏场景"),
    NATIVE_OPEN("279", "282", "1193", "全屏原生开屏");


    @NotNull
    private final String desc;

    @NotNull
    private final String grayId;

    @NotNull
    private final String id;

    @NotNull
    private final String testId;
    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    public static final lb1 Companion = new lb1();

    CmsAdSdkConst$SubDpId(String str, String str2, String str3, String str4) {
        this.id = str;
        this.grayId = str2;
        this.testId = str3;
        this.desc = str4;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }
}
