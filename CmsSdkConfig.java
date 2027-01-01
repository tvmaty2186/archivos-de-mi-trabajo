package com.cms.ad.sdk.api;

import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.oz;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 i2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001e\u00107\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010>\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0007\"\u0004\b@\u0010\tR\u001e\u0010A\u001a\u0004\u0018\u00010BX\u0086\u000e¢\u0006\u0010\n\u0002\u0010G\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010H\u001a\u0004\u0018\u00010IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010N\u001a\u0004\u0018\u00010OX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001c\u0010T\u001a\u0004\u0018\u00010UX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001a\u0010Z\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R \u0010_\u001a\b\u0012\u0004\u0012\u00020a0`X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001a\u0010f\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010\\\"\u0004\bh\u0010^¨\u0006j"}, d2 = {"Lcom/cms/ad/sdk/api/CmsSdkConfig;", "", "<init>", "()V", "appId", "", "getAppId", "()Ljava/lang/String;", "setAppId", "(Ljava/lang/String;)V", "appChannelId", "getAppChannelId", "setAppChannelId", "installId", "getInstallId", "setInstallId", "activateId", "getActivateId", "setActivateId", "testDeviceIds", "", "getTestDeviceIds", "()Ljava/util/List;", "setTestDeviceIds", "(Ljava/util/List;)V", "userInfo", "Lcom/cms/ad/sdk/api/UserInfo;", "getUserInfo", "()Lcom/cms/ad/sdk/api/UserInfo;", "setUserInfo", "(Lcom/cms/ad/sdk/api/UserInfo;)V", "appDeviceId", "getAppDeviceId", "setAppDeviceId", "appVersion", "getAppVersion", "setAppVersion", "apiVersion", "getApiVersion", "setApiVersion", "processId", "getProcessId", "setProcessId", "adId", "getAdId", "setAdId", "androidId", "getAndroidId", "setAndroidId", Keys.WebAuth.QUERY_LANGUAGE, "getLang", "setLang", "mainActivitySimpleName", "getMainActivitySimpleName", "setMainActivitySimpleName", "debugLog", "", "getDebugLog", "()Ljava/lang/Boolean;", "setDebugLog", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "maxSdkKey", "getMaxSdkKey", "setMaxSdkKey", "admobChannelInitTimeOut", "", "getAdmobChannelInitTimeOut", "()Ljava/lang/Integer;", "setAdmobChannelInitTimeOut", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "admobRewardAdFastUnit", "Lcom/cms/ad/sdk/api/AdmobRewardAdFastUnit;", "getAdmobRewardAdFastUnit", "()Lcom/cms/ad/sdk/api/AdmobRewardAdFastUnit;", "setAdmobRewardAdFastUnit", "(Lcom/cms/ad/sdk/api/AdmobRewardAdFastUnit;)V", "requestHostType", "Lcom/cms/ad/sdk/api/Const$RequestHostType;", "getRequestHostType", "()Lcom/cms/ad/sdk/api/Const$RequestHostType;", "setRequestHostType", "(Lcom/cms/ad/sdk/api/Const$RequestHostType;)V", "appsflyerConfig", "Lcom/cms/ad/sdk/api/AppsflyerConfig;", "getAppsflyerConfig", "()Lcom/cms/ad/sdk/api/AppsflyerConfig;", "setAppsflyerConfig", "(Lcom/cms/ad/sdk/api/AppsflyerConfig;)V", "useUmpForInit", "getUseUmpForInit", "()Z", "setUseUmpForInit", "(Z)V", "autoLoadAdTypes", "", "Lcom/cms/ad/sdk/api/Const$AdType;", "getAutoLoadAdTypes", "()Ljava/util/Set;", "setAutoLoadAdTypes", "(Ljava/util/Set;)V", "metaS2sTestMode", "getMetaS2sTestMode", "setMetaS2sTestMode", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CmsSdkConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String activateId;

    @Nullable
    private String adId;

    @Nullable
    private Integer admobChannelInitTimeOut;

    @Nullable
    private AdmobRewardAdFastUnit admobRewardAdFastUnit;

    @Nullable
    private String androidId;

    @Nullable
    private String apiVersion;

    @Nullable
    private String appChannelId;

    @Nullable
    private String appDeviceId;

    @Nullable
    private String appId;

    @Nullable
    private String appVersion;

    @Nullable
    private AppsflyerConfig appsflyerConfig;

    @Nullable
    private Boolean debugLog;

    @Nullable
    private String installId;

    @Nullable
    private volatile String lang;

    @Nullable
    private String mainActivitySimpleName;

    @Nullable
    private String maxSdkKey;
    private boolean metaS2sTestMode;

    @Nullable
    private String processId;

    @Nullable
    private Const.RequestHostType requestHostType;

    @Nullable
    private UserInfo userInfo;

    @NotNull
    private List<String> testDeviceIds = EmptyList.INSTANCE;
    private boolean useUmpForInit = true;

    @NotNull
    private Set<? extends Const.AdType> autoLoadAdTypes = oz.Q(new Const.AdType[]{Const.AdType.REWARD, Const.AdType.SPLASH, Const.AdType.SPLASH_FULL_SCREEN});

    @NotNull
    public static final CmsSdkConfig build(@NotNull Function1<? super CmsSdkConfig, Unit> function1) {
        return INSTANCE.build(function1);
    }

    @Nullable
    public final String getActivateId() {
        return this.activateId;
    }

    @Nullable
    public final String getAdId() {
        return this.adId;
    }

    @Nullable
    public final Integer getAdmobChannelInitTimeOut() {
        return this.admobChannelInitTimeOut;
    }

    @Nullable
    public final AdmobRewardAdFastUnit getAdmobRewardAdFastUnit() {
        return this.admobRewardAdFastUnit;
    }

    @Nullable
    public final String getAndroidId() {
        return this.androidId;
    }

    @Nullable
    public final String getApiVersion() {
        return this.apiVersion;
    }

    @Nullable
    public final String getAppChannelId() {
        return this.appChannelId;
    }

    @Nullable
    public final String getAppDeviceId() {
        return this.appDeviceId;
    }

    @Nullable
    public final String getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getAppVersion() {
        return this.appVersion;
    }

    @Nullable
    public final AppsflyerConfig getAppsflyerConfig() {
        return this.appsflyerConfig;
    }

    @NotNull
    public final Set<Const.AdType> getAutoLoadAdTypes() {
        return this.autoLoadAdTypes;
    }

    @Nullable
    public final Boolean getDebugLog() {
        return this.debugLog;
    }

    @Nullable
    public final String getInstallId() {
        return this.installId;
    }

    @Nullable
    public final String getLang() {
        return this.lang;
    }

    @Nullable
    public final String getMainActivitySimpleName() {
        return this.mainActivitySimpleName;
    }

    @Nullable
    public final String getMaxSdkKey() {
        return this.maxSdkKey;
    }

    public final boolean getMetaS2sTestMode() {
        return this.metaS2sTestMode;
    }

    @Nullable
    public final String getProcessId() {
        return this.processId;
    }

    @Nullable
    public final Const.RequestHostType getRequestHostType() {
        return this.requestHostType;
    }

    @NotNull
    public final List<String> getTestDeviceIds() {
        return this.testDeviceIds;
    }

    public final boolean getUseUmpForInit() {
        return this.useUmpForInit;
    }

    @Nullable
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final void setActivateId(@Nullable String str) {
        this.activateId = str;
    }

    public final void setAdId(@Nullable String str) {
        this.adId = str;
    }

    public final void setAdmobChannelInitTimeOut(@Nullable Integer num) {
        this.admobChannelInitTimeOut = num;
    }

    public final void setAdmobRewardAdFastUnit(@Nullable AdmobRewardAdFastUnit admobRewardAdFastUnit) {
        this.admobRewardAdFastUnit = admobRewardAdFastUnit;
    }

    public final void setAndroidId(@Nullable String str) {
        this.androidId = str;
    }

    public final void setApiVersion(@Nullable String str) {
        this.apiVersion = str;
    }

    public final void setAppChannelId(@Nullable String str) {
        this.appChannelId = str;
    }

    public final void setAppDeviceId(@Nullable String str) {
        this.appDeviceId = str;
    }

    public final void setAppId(@Nullable String str) {
        this.appId = str;
    }

    public final void setAppVersion(@Nullable String str) {
        this.appVersion = str;
    }

    public final void setAppsflyerConfig(@Nullable AppsflyerConfig appsflyerConfig) {
        this.appsflyerConfig = appsflyerConfig;
    }

    public final void setAutoLoadAdTypes(@NotNull Set<? extends Const.AdType> set) {
        set.getClass();
        this.autoLoadAdTypes = set;
    }

    public final void setDebugLog(@Nullable Boolean bool) {
        this.debugLog = bool;
    }

    public final void setInstallId(@Nullable String str) {
        this.installId = str;
    }

    public final void setLang(@Nullable String str) {
        this.lang = str;
    }

    public final void setMainActivitySimpleName(@Nullable String str) {
        this.mainActivitySimpleName = str;
    }

    public final void setMaxSdkKey(@Nullable String str) {
        this.maxSdkKey = str;
    }

    public final void setMetaS2sTestMode(boolean z) {
        this.metaS2sTestMode = z;
    }

    public final void setProcessId(@Nullable String str) {
        this.processId = str;
    }

    public final void setRequestHostType(@Nullable Const.RequestHostType requestHostType) {
        this.requestHostType = requestHostType;
    }

    public final void setTestDeviceIds(@NotNull List<String> list) {
        list.getClass();
        this.testDeviceIds = list;
    }

    public final void setUseUmpForInit(boolean z) {
        this.useUmpForInit = z;
    }

    public final void setUserInfo(@Nullable UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/api/CmsSdkConfig$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "", "block", "build", "(Lkotlin/jvm/functions/Function1;)Lcom/cms/ad/sdk/api/CmsSdkConfig;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CmsSdkConfig build(@NotNull Function1<? super CmsSdkConfig, Unit> block) {
            block.getClass();
            CmsSdkConfig cmsSdkConfig = new CmsSdkConfig();
            block.invoke(cmsSdkConfig);
            return cmsSdkConfig;
        }

        private Companion() {
        }
    }
}
