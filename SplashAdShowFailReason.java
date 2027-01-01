package com.newleaf.app.android.victor.ad.splash;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/ad/splash/SplashAdShowFailReason;", "", "reason", "", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getDescription", "IS_SHOWING_OTHER_AD", "IS_PAY_USER", "IS_SHOWING_CURRENT_AD", "GLOBAL_SWITCH_OFF", "MAX_SHOW_COUNT_REACHED", "IN_COOLDOWN_PERIOD", "ACTIVITY_NULL_OR_DESTROYED", "OPEN_AD_NOT_AVAILABLE", "IS_FULLSCREEN_INTENT", "IS_CURRENT_PAYING", "UAC_FREE_PRIVILEGE", "CMS_SPLASH_NOT_READY", "SPLASH_NOT_READY", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SplashAdShowFailReason {
    IS_SHOWING_OTHER_AD("1", "当前在播放其它广告"),
    IS_PAY_USER(ExtrasKt.KISS_TYPE_COMIC_STR, "当前是付费用户"),
    IS_SHOWING_CURRENT_AD("2", "当前正在播放开屏广告"),
    GLOBAL_SWITCH_OFF("5", "全局开关配置关"),
    MAX_SHOW_COUNT_REACHED("6", "达到曝光最大次数"),
    IN_COOLDOWN_PERIOD("7", "不满足最小曝光时间间隔"),
    ACTIVITY_NULL_OR_DESTROYED("8", "activity为空或者已经销毁"),
    OPEN_AD_NOT_AVAILABLE("10", "当前开屏广告ID无可用缓存"),
    IS_FULLSCREEN_INTENT("11", "全屏Intent或者首页未打开"),
    IS_CURRENT_PAYING("12", "当前正在支付"),
    UAC_FREE_PRIVILEGE("13", "UAC免费特权期内禁止广告"),
    CMS_SPLASH_NOT_READY("14", "CMS 开屏广告无可用缓存"),
    SPLASH_NOT_READY("15", "开屏管理器、业务页面或广告展示条件未就绪");

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    private final String description;

    @NotNull
    private final String reason;

    SplashAdShowFailReason(String str, String str2) {
        this.reason = str;
        this.description = str2;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }
}
