package com.cms.ad.sdk.api;

import com.applovin.sdk.AppLovinMediationProvider;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0014\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0018"}, d2 = {"Lcom/cms/ad/sdk/api/Const;", "", "<init>", "()V", "RequestHostType", "PageName", "SplashPlacementType", "UserType", "StartSdkType", "CanShowStartType", "BiddingType", "ChannelType", "RequestType", "LoadType", "AdType", "InitType", "CacheType", "AdValueType", "AggType", "ErrorType", "Companion", "Admob", "Max", "Appsflyer", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Const {

    @NotNull
    public static final String ADMOB_GAM = "admob_gam";
    public static final int AD_CHANNEL_INIT_TIME_OUT = 3;
    public static final long CHANNEL_LOAD_AD_TIME_OUT = 30000;
    public static final long CHECK_CACHE_TIME = 120000;
    public static final long EXPIRED_OTHER_TIME = 3600000;
    public static final long EXPIRED_SPLASH_TIME = 14400000;
    public static final int FAIL_RETRY = 3;

    @NotNull
    public static final String META_S2S = "meta_s2s";

    @NotNull
    public static final String OS_TYPE = "Android";
    public static final long POLL_CONFIG_HEART_BEAT = 3600000;
    public static final int REPORT_SIZE = 15;
    public static final long REPORT_TIME_INTERVAL = 20000;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/cms/ad/sdk/api/Const$AdType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "IDLE", "REWARD", "INTERSTITIAL", "NATIVE", "SPLASH", "BANNER", "SPLASH_FULL_SCREEN", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AdType {
        IDLE(-1),
        REWARD(1),
        INTERSTITIAL(2),
        NATIVE(3),
        SPLASH(4),
        BANNER(5),
        SPLASH_FULL_SCREEN(7);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        AdType(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/api/Const$AdValueType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "SHOW_PRE", "SHOW_AFTER", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AdValueType {
        SHOW_PRE(0),
        SHOW_AFTER(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        AdValueType(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cms/ad/sdk/api/Const$Admob;", "", "<init>", "()V", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Admob {

        @NotNull
        public static final String REWARD_FAST_AD_UNIT_ID = "ca-app-pub-9059283607604095/6670312489";

        @NotNull
        public static final String REWARD_FAST_KEY = "reward_ad_request_order";

        @NotNull
        public static final String REWARD_FAST_VALUE = "app_start_first";
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/cms/ad/sdk/api/Const$AggType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ADMOB", "MAX", "META_S2S", "ADMOB_GAM", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AggType {
        ADMOB(1),
        MAX(2),
        META_S2S(3),
        ADMOB_GAM(4);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        AggType(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cms/ad/sdk/api/Const$Appsflyer;", "", "<init>", "()V", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Appsflyer {

        @NotNull
        public static final String DEV_KEY = "YMqy4FA8K8AHjhXuzyRoQg";
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/api/Const$BiddingType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "WATERFALL", "BIDING", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum BiddingType {
        WATERFALL("2"),
        BIDING("1");

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        @NotNull
        private final String value;

        BiddingType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/api/Const$CacheType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NORMAL", "PRELOAD", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CacheType {
        NORMAL(1),
        PRELOAD(2);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        CacheType(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/api/Const$CanShowStartType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SDK", "APP", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CanShowStartType {
        SDK("1"),
        APP("2");

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        @NotNull
        private final String value;

        CanShowStartType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/cms/ad/sdk/api/Const$ChannelType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MAX", "ADMOB", "ADMOB_GAM", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ChannelType {
        MAX(AppLovinMediationProvider.MAX),
        ADMOB(AppLovinMediationProvider.ADMOB),
        ADMOB_GAM(Const.ADMOB_GAM);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        @NotNull
        private final String value;

        ChannelType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b0\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4¨\u00065"}, d2 = {"Lcom/cms/ad/sdk/api/Const$ErrorType;", "", "code", "", "content", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getContent", "()Ljava/lang/String;", "APP_ID", "USER_ID", "USER_TYPE", "STRATEGY", "ADMOB_INIT", "MAX_INIT", "SUB_SLOT_ID", "AD_TYPE", "CONFIG_EMPTY", "LOAD_TOTAL_FAIL", "GET_AD_IS_NULL", "CHANNEL_MUST_SAME", "NO_UNIT_CAN_REQUEST", "CAN_NOT_SHOW", "AD_IS_NULL", "CONFIG_RETRY_FAIL", "CONFIG_FAIL", "CONFIG_DATA_EMPTY", "CONFIG_RESPONSE_DATA_EMPTY", "RESPONSE_THROW_ERROR", "POINT_RESPONSE_ERROR", "POINT_DATA_EMPTY", "POINT_THROW_ERROR", "INIT_ACTIVITY_NULL", "INIT_PRIVACY", "LOAD_PRIVACY", "CONFIG_PARSE_DATA_EMPTY", "CONFIG_TIME_OUT", "CAN_NOT_INIT_SDK", "TIME_OUT", "MAX_SDK_KEY_EMPTY", "SHOW_PRIVACY", "CALL_FROM_OUT_PRIVACY", "META_S2S_NO_FILL", "META_S2S_REQUEST_FAIL", "META_S2S_RESPONSE_EMPTY", "META_S2S_PARSE_FAIL", "META_S2S_CREATIVE_INVALID", "META_S2S_SHOW_FAIL", "META_S2S_INIT_FAIL", "GAM_INIT", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ErrorType {
        APP_ID(10005, "appId is null"),
        USER_ID(10006, "userId is null"),
        USER_TYPE(10007, "userType is null"),
        STRATEGY(10008, "没有获取到配置下发的可用渠道"),
        ADMOB_INIT(10009, "admob init throw error"),
        MAX_INIT(10010, "max init throw error"),
        SUB_SLOT_ID(10011, "子展示位id不能为空"),
        AD_TYPE(10012, "广告类型非法"),
        CONFIG_EMPTY(10013, "广告配置不存在"),
        LOAD_TOTAL_FAIL(10014, "广告全部加载失败"),
        GET_AD_IS_NULL(10015, "广告对象为null"),
        CHANNEL_MUST_SAME(10016, "加载广告单元channel不一致"),
        NO_UNIT_CAN_REQUEST(10017, "当前广告子展示位没有可以请求的广告单元"),
        CAN_NOT_SHOW(10018, "isReady为false"),
        AD_IS_NULL(10019, "广告对象为null"),
        CONFIG_RETRY_FAIL(10020, "重试失败"),
        CONFIG_FAIL(10021, "请求失败"),
        CONFIG_DATA_EMPTY(10022, "data数据为null"),
        CONFIG_RESPONSE_DATA_EMPTY(10023, "返回数据为null"),
        RESPONSE_THROW_ERROR(10024, "config throw error"),
        POINT_RESPONSE_ERROR(10025, "point response error"),
        POINT_DATA_EMPTY(10026, "data数据为null"),
        POINT_THROW_ERROR(10027, "point throw error"),
        INIT_ACTIVITY_NULL(10028, "current activity is null"),
        INIT_PRIVACY(10029, "init can not request ads by privacy"),
        LOAD_PRIVACY(10030, "load can not request ads by privacy"),
        CONFIG_PARSE_DATA_EMPTY(10031, "解析data数据为null"),
        CONFIG_TIME_OUT(10032, "请求超时"),
        CAN_NOT_INIT_SDK(10033, "不能初始化SDK，请使用其他三方sdk"),
        TIME_OUT(10034, "第三方广告加载超时"),
        MAX_SDK_KEY_EMPTY(10035, "没有设置max渠道的sdk key"),
        SHOW_PRIVACY(10036, "show ad can not by privacy"),
        CALL_FROM_OUT_PRIVACY(10037, "call from out can not by privacy"),
        META_S2S_NO_FILL(10100, "meta s2s no fill"),
        META_S2S_REQUEST_FAIL(10101, "meta s2s request fail"),
        META_S2S_RESPONSE_EMPTY(10102, "meta s2s response empty"),
        META_S2S_PARSE_FAIL(10103, "meta s2s parse fail"),
        META_S2S_CREATIVE_INVALID(10104, "meta s2s creative invalid"),
        META_S2S_SHOW_FAIL(10105, "meta s2s show fail"),
        META_S2S_INIT_FAIL(10106, "meta s2s init fail"),
        GAM_INIT(10107, "gam direct init fail");

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int code;

        @NotNull
        private final String content;

        ErrorType(int i2, String str) {
            this.code = i2;
            this.content = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        @NotNull
        public final String getContent() {
            return this.content;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/cms/ad/sdk/api/Const$InitType;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "ING", "SUCCESS", "FAIL", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum InitType {
        IDLE,
        ING,
        SUCCESS,
        FAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/cms/ad/sdk/api/Const$LoadType;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "LOADING", "SUCCESS", "FAIL", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum LoadType {
        IDLE,
        LOADING,
        SUCCESS,
        FAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cms/ad/sdk/api/Const$Max;", "", "<init>", "()V", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Max {

        @NotNull
        public static final String DEMO_SDK_KEY = "PtRIc9Ub9EXxS4mxmItdqsZkTo9pQU_kU9kAH7B5pavhE2VJVlTnc3GbG6vDUeQGztaqCG7vqwITra9oM2loyJ";
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/cms/ad/sdk/api/Const$PageName;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "PLAY_REWARD_UNLOCK", "CHACK_IN_REWARD_COIN", "WELFARE_REWARD_COIN", "ENTER_PLAY_PAGE", "CHACK_IN_REWARD_COIN_CHECKED", "WELFARE_REWARD_COIN_CHECKED", "PLAY_REWARD_UNLOCK_LIMIT", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PageName {
        PLAY_REWARD_UNLOCK(1),
        CHACK_IN_REWARD_COIN(2),
        WELFARE_REWARD_COIN(3),
        ENTER_PLAY_PAGE(4),
        CHACK_IN_REWARD_COIN_CHECKED(5),
        WELFARE_REWARD_COIN_CHECKED(6),
        PLAY_REWARD_UNLOCK_LIMIT(7);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        PageName(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/cms/ad/sdk/api/Const$RequestHostType;", "", "<init>", "(Ljava/lang/String;I)V", "RELEASE", "DEBUG", "GRAY", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RequestHostType {
        RELEASE,
        DEBUG,
        GRAY;

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/api/Const$RequestType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ALL", "SUPPLEMENT", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RequestType {
        ALL("1"),
        SUPPLEMENT("2");

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        @NotNull
        private final String value;

        RequestType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/cms/ad/sdk/api/Const$SplashPlacementType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "HOT", "COLD", "HOT_COLD", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SplashPlacementType {
        HOT(1),
        COLD(2),
        HOT_COLD(3);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        SplashPlacementType(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/api/Const$StartSdkType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "COLD", "HOT", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum StartSdkType {
        COLD("1"),
        HOT("2");

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        @NotNull
        private final String value;

        StartSdkType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/cms/ad/sdk/api/Const$UserType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NORMAL", "AD_MEMBER", "SUBSCRIBE_MEMBER", "IN_APP_USER", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum UserType {
        NORMAL(1),
        AD_MEMBER(2),
        SUBSCRIBE_MEMBER(3),
        IN_APP_USER(4);

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
        private final int value;

        UserType(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }
}
