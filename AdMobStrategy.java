package com.cms.ad.sdk.strategy.admob;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.banner.BannerAd;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.cms.ad.sdk.cache.AdUnitCacheManager;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.core.AdUnitLifecycle;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.strategy.AdStrategy;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.google.ads.mediation.moloco.MolocoMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.appopen.AppOpenAdPreloader;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.interstitial.InterstitialAdPreloader;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.preload.PreloadCallbackV2;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardedAdPreloader;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.a23;
import defpackage.cb;
import defpackage.dv9;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.q;
import defpackage.xz0;
import defpackage.yz0;
import defpackage.zz0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0007H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J \u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J(\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\"H\u0002J2\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0$2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010-J2\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0%0$2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010-J4\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010%0$2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0080@¢\u0006\u0004\b2\u0010-J2\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010%0$2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010-J2\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050%0$2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010-J2\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070%0$2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010-J.\u00108\u001a\b\u0012\u0004\u0012\u0002090$2\u0006\u0010'\u001a\u00020(2\u0006\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=H\u0096@¢\u0006\u0002\u0010>J\b\u0010?\u001a\u00020\u0003H\u0016J\u0010\u0010@\u001a\u00020\u00182\u0006\u0010'\u001a\u00020(H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/AdMobStrategy;", "Lcom/cms/ad/sdk/strategy/AdStrategy;", "sdkType", "Lcom/cms/ad/sdk/api/Const$ChannelType;", "<init>", "(Lcom/cms/ad/sdk/api/Const$ChannelType;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "admobPreloadManager", "Lcom/cms/ad/sdk/strategy/admob/AdAdmobPreloadManager;", "getAdmobPreloadManager", "()Lcom/cms/ad/sdk/strategy/admob/AdAdmobPreloadManager;", "admobPreloadManager$delegate", "Lkotlin/Lazy;", "umpManager", "Lcom/cms/ad/sdk/api/ump/UmpManager;", "isGamDirect", "", "channelName", "createAdRequest", "Lcom/google/android/gms/ads/AdRequest;", "logLoadSuccess", "", "adType", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "responseInfo", "Lcom/google/android/gms/ads/ResponseInfo;", "logLoadFailure", "error", "Lcom/google/android/gms/ads/LoadAdError;", "logPreloadFailure", "preloadId", "Lcom/google/android/gms/ads/AdError;", "loadInterstitialAd", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "context", "Landroid/content/Context;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRewardAd", "Lcom/cms/ad/sdk/api/reward/RewardAd;", "loadSplashFullScreenAd", "Lcom/cms/ad/sdk/api/splash/SplashAd;", "loadSplashFullScreenAd$cms_ad_sdk_release", "loadSplashAd", "loadBannerAd", "Lcom/cms/ad/sdk/api/banner/BannerAd;", "loadNativeAd", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "init", "Lorg/json/JSONObject;", "config", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "adServiceConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSdkType", "showDebug", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdMobStrategy implements AdStrategy {

    @NotNull
    private final String TAG;

    /* JADX INFO: renamed from: admobPreloadManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy admobPreloadManager;

    @NotNull
    private final Const.ChannelType sdkType;

    @Nullable
    private UmpManager umpManager;

    public AdMobStrategy(@NotNull Const.ChannelType channelType) {
        channelType.getClass();
        this.sdkType = channelType;
        this.TAG = "AdMobStrategy";
        this.admobPreloadManager = a.b(new q(10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdAdmobPreloadManager admobPreloadManager_delegate$lambda$0() {
        return new AdAdmobPreloadManager();
    }

    private final String channelName() {
        return isGamDirect() ? "GAM" : MolocoMediationAdapter.MEDIATION_PLATFORM_NAME;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdRequest createAdRequest() {
        if (isGamDirect()) {
            AdManagerAdRequest adManagerAdRequestBuild = new AdManagerAdRequest.Builder().build();
            adManagerAdRequestBuild.getClass();
            return adManagerAdRequestBuild;
        }
        AdRequest adRequestBuild = new AdRequest.Builder().build();
        adRequestBuild.getClass();
        return adRequestBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdAdmobPreloadManager getAdmobPreloadManager() {
        return (AdAdmobPreloadManager) this.admobPreloadManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isGamDirect() {
        return this.sdkType == Const.ChannelType.ADMOB_GAM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBannerAd$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, CoroutineResult<? extends List<? extends BannerAd>> coroutineResult) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadInterstitialAd$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, CoroutineResult<? extends List<? extends InterstitialAd>> coroutineResult) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadNativeAd$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, CoroutineResult<? extends List<? extends NativeAd>> coroutineResult) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadRewardAd$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, CoroutineResult<? extends List<? extends RewardAd>> coroutineResult) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadSplashAd$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, CoroutineResult<? extends List<? extends SplashAd>> coroutineResult) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadSplashFullScreenAd$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, CoroutineResult<? extends List<? extends SplashAd>> coroutineResult) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logLoadFailure(String adType, String adUnitId, LoadAdError error) {
        ResponseInfo responseInfo = error.getResponseInfo();
        List<AdapterResponseInfo> adapterResponses = responseInfo != null ? responseInfo.getAdapterResponses() : null;
        if (adapterResponses == null) {
            adapterResponses = EmptyList.INSTANCE;
        }
        CollectionsKt.U(adapterResponses, " | ", null, null, new cb(3), 30);
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Thread.currentThread().getName();
            channelName();
            error.getCode();
            error.getDomain();
            error.getMessage();
            Objects.toString(error.getCause());
            ResponseInfo responseInfo2 = error.getResponseInfo();
            if (responseInfo2 != null) {
                responseInfo2.getResponseId();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public static final CharSequence logLoadFailure$lambda$0(AdapterResponseInfo adapterResponseInfo) {
        StringBuilder sb = new StringBuilder("sdkName=");
        String adSourceName = adapterResponseInfo.getAdSourceName();
        if (adSourceName == null) {
            adSourceName = adapterResponseInfo.getAdapterClassName();
            adSourceName.getClass();
        } else {
            if (adSourceName.length() <= 0) {
                adSourceName = null;
            }
            if (adSourceName == null) {
                adSourceName = adapterResponseInfo.getAdapterClassName();
                adSourceName.getClass();
            }
        }
        sb.append(adSourceName);
        sb.append(", adapterClass=");
        sb.append(adapterResponseInfo.getAdapterClassName());
        sb.append(", adSourceName=");
        sb.append(adapterResponseInfo.getAdSourceName());
        sb.append(", adSourceId=");
        sb.append(adapterResponseInfo.getAdSourceId());
        sb.append(", instanceName=");
        sb.append(adapterResponseInfo.getAdSourceInstanceName());
        sb.append(", instanceId=");
        sb.append(adapterResponseInfo.getAdSourceInstanceId());
        sb.append(", latencyMillis=");
        sb.append(adapterResponseInfo.getLatencyMillis());
        sb.append(", errorCode=");
        AdError adError = adapterResponseInfo.getAdError();
        sb.append(adError != null ? Integer.valueOf(adError.getCode()) : null);
        sb.append(", errorDomain=");
        AdError adError2 = adapterResponseInfo.getAdError();
        String domain = adError2 != null ? adError2.getDomain() : null;
        if (domain == null) {
            domain = "";
        }
        sb.append(domain);
        sb.append(", errorMessage=");
        AdError adError3 = adapterResponseInfo.getAdError();
        String message = adError3 != null ? adError3.getMessage() : null;
        sb.append(message != null ? message : "");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logLoadSuccess(String adType, String adUnitId, ResponseInfo responseInfo) {
        String mediationAdapterClassName;
        AdapterResponseInfo loadedAdapterResponseInfo = responseInfo != null ? responseInfo.getLoadedAdapterResponseInfo() : null;
        Logger.Companion companion = Logger.INSTANCE;
        String str = this.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "[AdLoadTrace] ", sb);
            dv9.x(sbK, channelName(), "广告加载成功 adType=", adType, " adUnitId=");
            sbK.append(adUnitId);
            sbK.append(" responseId=");
            String responseId = responseInfo != null ? responseInfo.getResponseId() : null;
            if (responseId == null) {
                responseId = "";
            }
            sbK.append(responseId);
            sbK.append(" sdkName=");
            if (loadedAdapterResponseInfo == null || (mediationAdapterClassName = loadedAdapterResponseInfo.getAdSourceName()) == null) {
                mediationAdapterClassName = responseInfo != null ? responseInfo.getMediationAdapterClassName() : null;
                if (mediationAdapterClassName == null) {
                    mediationAdapterClassName = "";
                }
            }
            sbK.append(mediationAdapterClassName);
            sbK.append(" adapterClass=");
            String mediationAdapterClassName2 = responseInfo != null ? responseInfo.getMediationAdapterClassName() : null;
            if (mediationAdapterClassName2 == null) {
                mediationAdapterClassName2 = "";
            }
            sbK.append(mediationAdapterClassName2);
            sbK.append(" adSourceName=");
            String adSourceName = loadedAdapterResponseInfo != null ? loadedAdapterResponseInfo.getAdSourceName() : null;
            if (adSourceName == null) {
                adSourceName = "";
            }
            sbK.append(adSourceName);
            sbK.append(" adSourceId=");
            String adSourceId = loadedAdapterResponseInfo != null ? loadedAdapterResponseInfo.getAdSourceId() : null;
            if (adSourceId == null) {
                adSourceId = "";
            }
            sbK.append(adSourceId);
            sbK.append(" adSourceInstanceName=");
            String adSourceInstanceName = loadedAdapterResponseInfo != null ? loadedAdapterResponseInfo.getAdSourceInstanceName() : null;
            if (adSourceInstanceName == null) {
                adSourceInstanceName = "";
            }
            sbK.append(adSourceInstanceName);
            sbK.append(" adSourceInstanceId=");
            String adSourceInstanceId = loadedAdapterResponseInfo != null ? loadedAdapterResponseInfo.getAdSourceInstanceId() : null;
            sbK.append(adSourceInstanceId != null ? adSourceInstanceId : "");
            sbK.append(" latencyMillis=");
            sbK.append(loadedAdapterResponseInfo != null ? loadedAdapterResponseInfo.getLatencyMillis() : 0L);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPreloadFailure(String adType, String adUnitId, String preloadId, AdError error) {
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Thread.currentThread().getName();
            StringBuilder sb = new StringBuilder("[AdLoadTrace] ");
            dv9.x(sb, channelName(), "广告预加载失败 adType=", adType, " adUnitId=");
            dv9.x(sb, adUnitId, " preloadId=", preloadId, " sdkName=GoogleMobileAds code=");
            sb.append(error.getCode());
            sb.append(" domain=");
            sb.append(error.getDomain());
            sb.append(" message=");
            sb.append(error.getMessage());
            sb.append(" cause=");
            sb.append(error.getCause());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDebug$lambda$0(AdInspectorError adInspectorError) {
        Logger.Companion companion = Logger.INSTANCE;
        String tag = CmsAdSdk.INSTANCE.getTAG();
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", tag);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "code=", sb);
            sbK.append(adInspectorError != null ? Integer.valueOf(adInspectorError.getCode()) : null);
            sbK.append(" message=");
            sbK.append(adInspectorError != null ? adInspectorError.getMessage() : null);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @NotNull
    public Const.ChannelType getSdkType() {
        return this.sdkType;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object init(@NotNull Context context, @NotNull CmsSdkConfig cmsSdkConfig, @Nullable AdServiceConfig adServiceConfig, @NotNull Continuation<? super CoroutineResult<? extends JSONObject>> continuation) {
        DomainNameUtils.getInstance().excludeCNDomain();
        UmpManager.Companion companion = UmpManager.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.umpManager = companion.getInstance(applicationContext);
        int adChannelInitTimeOut = adServiceConfig != null ? adServiceConfig.getAdChannelInitTimeOut() : 0;
        Integer admobChannelInitTimeOut = cmsSdkConfig.getAdmobChannelInitTimeOut();
        if (admobChannelInitTimeOut != null) {
            if (admobChannelInitTimeOut.intValue() <= 0) {
                admobChannelInitTimeOut = null;
            }
            if (admobChannelInitTimeOut != null) {
                adChannelInitTimeOut = admobChannelInitTimeOut.intValue();
            }
        }
        GoogleMobileAdsInitializer googleMobileAdsInitializer = GoogleMobileAdsInitializer.INSTANCE;
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        return googleMobileAdsInitializer.initialize(applicationContext2, cmsSdkConfig, adChannelInitTimeOut, this.sdkType, continuation);
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object loadBannerAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends BannerAd>>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        boolean z = false;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        if (umpManager != null ? umpManager.canLoadAd() : true) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final BaseAdView adManagerAdView = isGamDirect() ? new AdManagerAdView(context) : new AdView(context);
            adManagerAdView.setAdUnitId(adUnitState.getAdUnitId());
            AdSize adSize = AdSize.FULL_BANNER;
            adSize.getClass();
            adManagerAdView.setAdSize(adSize);
            adManagerAdView.setAdListener(new AdListener() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadBannerAd$2$1
                private AdMobBanner adMobBanner;

                @Override // com.google.android.gms.ads.AdListener
                public void onAdClicked() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = this.this$0.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " load banner ad onAdClicked", jl5.h("CmsAdSdk_", tag));
                    }
                    AdMobBanner adMobBanner = this.adMobBanner;
                    if (adMobBanner != null) {
                        adMobBanner.onClick();
                    }
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdClosed() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = this.this$0.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " load banner ad onAdClosed", jl5.h("CmsAdSdk_", tag));
                    }
                    AdMobBanner adMobBanner = this.adMobBanner;
                    if (adMobBanner != null) {
                        adMobBanner.onClose();
                    }
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdFailedToLoad(LoadAdError loadAdError) {
                    loadAdError.getClass();
                    this.this$0.logLoadFailure("banner", adUnitState.getAdUnitId(), loadAdError);
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = this.this$0.getTAG();
                    long j = jCurrentTimeMillis;
                    if (AdSdkCoreKt.getDebugLog()) {
                        String strH = jl5.h("CmsAdSdk_", tag);
                        StringBuilder sb = new StringBuilder(" thread: ");
                        sb.append(Thread.currentThread().getName());
                        sb.append(' ');
                        sb.append("load banner ad fail " + loadAdError + " duration=" + (System.currentTimeMillis() - j));
                        Log.i(strH, sb.toString());
                    }
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    com.cms.ad.sdk.api.AdError.Companion companion2 = com.cms.ad.sdk.api.AdError.INSTANCE;
                    int code = loadAdError.getCode();
                    String message = loadAdError.getMessage();
                    message.getClass();
                    AdMobStrategy.loadBannerAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion2.create(code, message), false, 2, null));
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdImpression() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = this.this$0.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " load banner ad onAdImpression", jl5.h("CmsAdSdk_", tag));
                    }
                    AdMobBanner adMobBanner = this.adMobBanner;
                    if (adMobBanner != null) {
                        adMobBanner.onShowListener();
                    }
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdLoaded() {
                    this.this$0.logLoadSuccess("banner", adUnitState.getAdUnitId(), adManagerAdView.getResponseInfo());
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = this.this$0.getTAG();
                    long j = jCurrentTimeMillis;
                    if (AdSdkCoreKt.getDebugLog()) {
                        String strH = jl5.h("CmsAdSdk_", tag);
                        StringBuilder sb = new StringBuilder(" thread: ");
                        StringBuilder sbK = yz0.k(' ', "load banner ad success duration=", sb);
                        sbK.append(System.currentTimeMillis() - j);
                        sb.append(sbK.toString());
                        Log.i(strH, sb.toString());
                    }
                    AdMobBanner adMobBanner = new AdMobBanner(adUnitState, adManagerAdView);
                    this.adMobBanner = adMobBanner;
                    AdMobStrategy.loadBannerAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(adMobBanner), false, 0, 6, null));
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdOpened() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = this.this$0.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " load banner ad onAdOpened", jl5.h("CmsAdSdk_", tag));
                    }
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdSwipeGestureClicked() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = this.this$0.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " load banner ad onAdSwipeGestureClicked", jl5.h("CmsAdSdk_", tag));
                    }
                }
            });
            if (adManagerAdView instanceof AdManagerAdView) {
                ((AdManagerAdView) adManagerAdView).loadAd(new AdManagerAdRequest.Builder().build());
            } else if (adManagerAdView instanceof AdView) {
                adManagerAdView.loadAd(new AdRequest.Builder().build());
            }
        } else {
            loadBannerAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(com.cms.ad.sdk.api.AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), z, 2, null));
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object loadInterstitialAd(@NotNull Context context, @NotNull final AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends InterstitialAd>>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        boolean z = false;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        boolean zCanLoadAd = umpManager != null ? umpManager.canLoadAd() : true;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i2 = 2;
        if (!zCanLoadAd) {
            loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(com.cms.ad.sdk.api.AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), z, i2, defaultConstructorMarker));
        } else if (!adUnitState.isPreloadAd() || isGamDirect()) {
            com.google.android.gms.ads.interstitial.InterstitialAd.load(context, adUnitState.getAdUnitId(), new AdManagerAdRequest.Builder().build(), new InterstitialAdLoadCallback() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadInterstitialAd$2$3
                @Override // com.google.android.gms.ads.AdLoadCallback
                public void onAdFailedToLoad(LoadAdError loadAdError) {
                    loadAdError.getClass();
                    this.this$0.logLoadFailure("interstitial", adUnitState.getAdUnitId(), loadAdError);
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    com.cms.ad.sdk.api.AdError.Companion companion = com.cms.ad.sdk.api.AdError.INSTANCE;
                    int code = loadAdError.getCode();
                    String message = loadAdError.getMessage();
                    message.getClass();
                    AdMobStrategy.loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion.create(code, message), false, 2, null));
                }

                @Override // com.google.android.gms.ads.AdLoadCallback
                public void onAdLoaded(com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd) {
                    interstitialAd.getClass();
                    this.this$0.logLoadSuccess("interstitial", adUnitState.getAdUnitId(), interstitialAd.getResponseInfo());
                    AdMobStrategy.loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(new AdMobInterstitial(adUnitState, interstitialAd)), false, 0, 6, null));
                }
            });
        } else {
            com.google.android.gms.ads.interstitial.InterstitialAd interstitialAdPollAd = InterstitialAdPreloader.pollAd(adUnitState.getAdUnitId());
            Logger.Companion companion = Logger.INSTANCE;
            String tag = getTAG();
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", tag);
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "start preload :", sb);
                sbK.append(adUnitState.getAdUnitId());
                sbK.append(" ad:");
                sbK.append(interstitialAdPollAd);
                sbK.append(' ');
                sb.append(sbK.toString());
                Log.i(strH, sb.toString());
            }
            if (!getAdmobPreloadManager().getUnitIdPreload(adUnitState.getAdUnitId())) {
                getAdmobPreloadManager().setUnitIdPreload(adUnitState.getAdUnitId());
                PreloadConfiguration preloadConfigurationBuild = new PreloadConfiguration.Builder(adUnitState.getAdUnitId()).setAdRequest(createAdRequest()).setBufferSize(adUnitState.getPreloadSize()).build();
                preloadConfigurationBuild.getClass();
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                Boxing.boxBoolean(InterstitialAdPreloader.start(adUnitState.getAdUnitId(), preloadConfigurationBuild, new PreloadCallbackV2() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadInterstitialAd$2$2
                    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
                    public void onAdFailedToPreload(String preloadId, AdError adError) {
                        preloadId.getClass();
                        adError.getClass();
                        this.this$0.logPreloadFailure("interstitial_preload", adUnitState.getAdUnitId(), preloadId, adError);
                        Integer num = linkedHashMap.get(preloadId);
                        int iIntValue = (num != null ? num.intValue() : 0) + 1;
                        linkedHashMap.put(preloadId, Integer.valueOf(iIntValue));
                        Logger.Companion companion2 = Logger.INSTANCE;
                        String tag2 = this.this$0.getTAG();
                        Map<String, Integer> map = linkedHashMap;
                        Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH2 = jl5.h("CmsAdSdk_", tag2);
                            StringBuilder sb2 = new StringBuilder(" thread: ");
                            sb2.append(Thread.currentThread().getName());
                            sb2.append(' ');
                            sb2.append("onAdFailedToPreload:" + preloadId + " . failureCount=" + iIntValue + ", totalFailures=" + CollectionsKt.j0(map.values()) + " notify=" + ref$BooleanRef2.element);
                            Log.i(strH2, sb2.toString());
                        }
                        int iJ0 = CollectionsKt.j0(linkedHashMap.values());
                        if (ref$BooleanRef.element || iJ0 < adUnitState.getPreloadSize()) {
                            return;
                        }
                        ref$BooleanRef.element = true;
                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                        xz0 xz0Var = zz0Var;
                        com.cms.ad.sdk.api.AdError.Companion companion3 = com.cms.ad.sdk.api.AdError.INSTANCE;
                        int code = adError.getCode();
                        String message = adError.getMessage();
                        message.getClass();
                        AdMobStrategy.loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion3.create(code, message), false, 2, null));
                    }

                    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
                    public void onAdPreloaded(String preloadId, ResponseInfo responseInfo) {
                        preloadId.getClass();
                        this.this$0.logLoadSuccess("interstitial_preload", adUnitState.getAdUnitId(), responseInfo);
                        Logger.Companion companion2 = Logger.INSTANCE;
                        String tag2 = this.this$0.getTAG();
                        Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH2 = jl5.h("CmsAdSdk_", tag2);
                            StringBuilder sb2 = new StringBuilder(" thread: ");
                            sb2.append(Thread.currentThread().getName());
                            sb2.append(' ');
                            sb2.append("onAdPreloaded:" + preloadId + " notify=" + ref$BooleanRef2.element);
                            Log.i(strH2, sb2.toString());
                        }
                        Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef;
                        if (ref$BooleanRef3.element) {
                            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AdMobStrategy$loadInterstitialAd$2$2$onAdPreloaded$2(adLinkInfo, null), 3);
                            return;
                        }
                        ref$BooleanRef3.element = true;
                        AdMobStrategy.loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(new AdMobInterstitial(adUnitState, InterstitialAdPreloader.pollAd(adUnitState.getAdUnitId()))), false, 0, 6, null));
                    }

                    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
                    public void onAdsExhausted(String preloadId) {
                        preloadId.getClass();
                        Logger.Companion companion2 = Logger.INSTANCE;
                        String tag2 = this.this$0.getTAG();
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH2 = jl5.h("CmsAdSdk_", tag2);
                            StringBuilder sb2 = new StringBuilder(" thread: ");
                            sb2.append(Thread.currentThread().getName());
                            sb2.append(' ');
                            sb2.append("onAdsExhausted:" + preloadId);
                            Log.i(strH2, sb2.toString());
                        }
                    }
                }));
            } else if (interstitialAdPollAd != null) {
                loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(new AdMobInterstitial(adUnitState, interstitialAdPollAd)), false, 0, 6, null));
            } else {
                loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(com.cms.ad.sdk.api.AdError.INSTANCE.create(Const.ErrorType.GET_AD_IS_NULL), z, i2, defaultConstructorMarker));
            }
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object loadNativeAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends NativeAd>>> continuation) {
        final zz0 zz0Var;
        zz0 zz0Var2 = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var2.v();
        boolean z = false;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        if (umpManager != null ? umpManager.canLoadAd() : true) {
            zz0Var = zz0Var2;
            final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            AdLoader adLoaderBuild = new AdLoader.Builder(context, adUnitState.getAdUnitId()).forNativeAd(new com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadNativeAd$2$adLoader$1
                /* JADX WARN: Type inference failed for: r1v2, types: [T, com.cms.ad.sdk.strategy.admob.AdMobNative] */
                @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
                public final void onNativeAdLoaded(com.google.android.gms.ads.nativead.NativeAd nativeAd) {
                    nativeAd.getClass();
                    this.this$0.logLoadSuccess("native", adUnitState.getAdUnitId(), nativeAd.getResponseInfo());
                    ref$ObjectRef.element = new AdMobNative(adUnitState, nativeAd);
                    copyOnWriteArrayList.add(ref$ObjectRef.element);
                    AdMobStrategy.loadNativeAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(copyOnWriteArrayList, false, 0, 6, null));
                }
            }).withAdListener(new AdListener() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadNativeAd$2$adLoader$2
                @Override // com.google.android.gms.ads.AdListener
                public void onAdClicked() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_CLICKED, null, 2, null);
                    AdMobNative adMobNative = ref$ObjectRef.element;
                    if (adMobNative != null) {
                        adMobNative.onClick();
                    }
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdClosed() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_CLOSED, null, 2, null);
                    AdMobNative adMobNative = ref$ObjectRef.element;
                    if (adMobNative != null) {
                        adMobNative.onClose();
                    }
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdFailedToLoad(LoadAdError loadAdError) throws JSONException {
                    loadAdError.getClass();
                    this.this$0.logLoadFailure("native", adUnitState.getAdUnitId(), loadAdError);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", loadAdError.getCode());
                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, loadAdError.getMessage());
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    com.cms.ad.sdk.api.AdError.Companion companion = com.cms.ad.sdk.api.AdError.INSTANCE;
                    int code = loadAdError.getCode();
                    String message = loadAdError.getMessage();
                    message.getClass();
                    AdMobStrategy.loadNativeAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion.create(code, message), false, 2, null));
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdImpression() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_IMPRESSION, null, 2, null);
                    AdMobNative adMobNative = ref$ObjectRef.element;
                    if (adMobNative != null) {
                        adMobNative.onShowListener();
                    }
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdLoaded() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_LOADED, null, 2, null);
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdOpened() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_OPENED, null, 2, null);
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdSwipeGestureClicked() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_SWIPE_GESTURE_CLICKED, null, 2, null);
                }
            }).withNativeAdOptions(new NativeAdOptions.Builder().build()).build();
            adLoaderBuild.getClass();
            adLoaderBuild.loadAds(createAdRequest(), 1);
        } else {
            loadNativeAd$lambda$0$resumeOnce(atomicBoolean, zz0Var2, new CoroutineResult.Failure(com.cms.ad.sdk.api.AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), z, 2, null));
            zz0Var = zz0Var2;
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object loadRewardAd(@NotNull Context context, @NotNull final AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends RewardAd>>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        boolean z = false;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        boolean zCanLoadAd = umpManager != null ? umpManager.canLoadAd() : true;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i2 = 2;
        if (!zCanLoadAd) {
            loadRewardAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(com.cms.ad.sdk.api.AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), z, i2, defaultConstructorMarker));
        } else if (!adUnitState.isPreloadAd() || isGamDirect()) {
            AdManagerAdRequest.Builder builder = new AdManagerAdRequest.Builder();
            final UnitConfig unitConfig = adUnitState.getUnitConfig();
            Logger.Companion companion = Logger.INSTANCE;
            getTAG();
            if (AdSdkCoreKt.getDebugLog()) {
                Thread.currentThread().getName();
                StringBuilder sb = new StringBuilder("unitConfig.canFastLoad()=");
                sb.append(unitConfig.canFastLoad());
                sb.append(" unitConfig=");
                sb.append(unitConfig);
            }
            if (unitConfig.canFastLoad()) {
                builder.addCustomTargeting(unitConfig.getAdLoadFastKey(), unitConfig.getAdLoadFastValue());
            }
            RewardedAd.load(context, adUnitState.getAdUnitId(), builder.build(), new RewardedAdLoadCallback() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadRewardAd$2$4
                @Override // com.google.android.gms.ads.AdLoadCallback
                public void onAdFailedToLoad(LoadAdError loadAdError) {
                    loadAdError.getClass();
                    this.this$0.logLoadFailure("reward", adUnitState.getAdUnitId(), loadAdError);
                    if (unitConfig.canFastLoad()) {
                        AdUnitCacheManager.INSTANCE.setFastAdUnitLoad(true);
                    }
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    com.cms.ad.sdk.api.AdError.Companion companion2 = com.cms.ad.sdk.api.AdError.INSTANCE;
                    int code = loadAdError.getCode();
                    String message = loadAdError.getMessage();
                    message.getClass();
                    AdMobStrategy.loadRewardAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion2.create(code, message), false, 2, null));
                }

                @Override // com.google.android.gms.ads.AdLoadCallback
                public void onAdLoaded(RewardedAd rewardedAd) {
                    rewardedAd.getClass();
                    this.this$0.logLoadSuccess("reward", adUnitState.getAdUnitId(), rewardedAd.getResponseInfo());
                    if (unitConfig.canFastLoad()) {
                        AdUnitCacheManager.INSTANCE.setFastAdUnitLoad(true);
                    }
                    Logger.Companion companion2 = Logger.INSTANCE;
                    this.this$0.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        Thread.currentThread().getName();
                        ResponseInfo responseInfo = rewardedAd.getResponseInfo();
                        if (responseInfo != null) {
                            responseInfo.toString();
                        }
                    }
                    AdMobStrategy.loadRewardAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(new AdMobReward(adUnitState, rewardedAd)), false, 0, 6, null));
                }
            });
        } else {
            RewardedAd rewardedAdPollAd = RewardedAdPreloader.pollAd(adUnitState.getAdUnitId());
            Logger.Companion companion2 = Logger.INSTANCE;
            String tag = getTAG();
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", tag);
                StringBuilder sb2 = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "start preload :", sb2);
                sbK.append(adUnitState.getAdUnitId());
                sbK.append(" ad:");
                sbK.append(rewardedAdPollAd);
                sbK.append('}');
                sb2.append(sbK.toString());
                Log.i(strH, sb2.toString());
            }
            if (!getAdmobPreloadManager().getUnitIdPreload(adUnitState.getAdUnitId())) {
                getAdmobPreloadManager().setUnitIdPreload(adUnitState.getAdUnitId());
                PreloadConfiguration preloadConfigurationBuild = new PreloadConfiguration.Builder(adUnitState.getAdUnitId()).setAdRequest(createAdRequest()).setBufferSize(adUnitState.getPreloadSize()).build();
                preloadConfigurationBuild.getClass();
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                Boxing.boxBoolean(RewardedAdPreloader.start(adUnitState.getAdUnitId(), preloadConfigurationBuild, new PreloadCallbackV2() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadRewardAd$2$2
                    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
                    public void onAdFailedToPreload(String preloadId, AdError adError) {
                        preloadId.getClass();
                        adError.getClass();
                        this.this$0.logPreloadFailure("reward_preload", adUnitState.getAdUnitId(), preloadId, adError);
                        Integer num = linkedHashMap.get(preloadId);
                        int iIntValue = (num != null ? num.intValue() : 0) + 1;
                        linkedHashMap.put(preloadId, Integer.valueOf(iIntValue));
                        Logger.Companion companion3 = Logger.INSTANCE;
                        String tag2 = this.this$0.getTAG();
                        Map<String, Integer> map = linkedHashMap;
                        Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH2 = jl5.h("CmsAdSdk_", tag2);
                            StringBuilder sb3 = new StringBuilder(" thread: ");
                            sb3.append(Thread.currentThread().getName());
                            sb3.append(' ');
                            sb3.append("onAdFailedToPreload:" + preloadId + " . failureCount=" + iIntValue + ", totalFailures=" + CollectionsKt.j0(map.values()) + " notify=" + ref$BooleanRef2.element);
                            Log.i(strH2, sb3.toString());
                        }
                        int iJ0 = CollectionsKt.j0(linkedHashMap.values());
                        if (ref$BooleanRef.element || iJ0 < adUnitState.getPreloadSize()) {
                            return;
                        }
                        ref$BooleanRef.element = true;
                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                        xz0 xz0Var = zz0Var;
                        com.cms.ad.sdk.api.AdError.Companion companion4 = com.cms.ad.sdk.api.AdError.INSTANCE;
                        int code = adError.getCode();
                        String message = adError.getMessage();
                        message.getClass();
                        AdMobStrategy.loadRewardAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion4.create(code, message), false, 2, null));
                    }

                    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
                    public void onAdPreloaded(String preloadId, ResponseInfo responseInfo) {
                        preloadId.getClass();
                        this.this$0.logLoadSuccess("reward_preload", adUnitState.getAdUnitId(), responseInfo);
                        Logger.Companion companion3 = Logger.INSTANCE;
                        String tag2 = this.this$0.getTAG();
                        Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH2 = jl5.h("CmsAdSdk_", tag2);
                            StringBuilder sb3 = new StringBuilder(" thread: ");
                            sb3.append(Thread.currentThread().getName());
                            sb3.append(' ');
                            sb3.append("onAdPreloaded:" + preloadId + " notify=" + ref$BooleanRef2.element);
                            Log.i(strH2, sb3.toString());
                        }
                        Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef;
                        if (ref$BooleanRef3.element) {
                            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AdMobStrategy$loadRewardAd$2$2$onAdPreloaded$2(adLinkInfo, null), 3);
                            return;
                        }
                        ref$BooleanRef3.element = true;
                        AdMobStrategy.loadRewardAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(new AdMobReward(adUnitState, RewardedAdPreloader.pollAd(adUnitState.getAdUnitId()))), false, 0, 6, null));
                    }

                    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
                    public void onAdsExhausted(String preloadId) {
                        preloadId.getClass();
                        Logger.Companion companion3 = Logger.INSTANCE;
                        String tag2 = this.this$0.getTAG();
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH2 = jl5.h("CmsAdSdk_", tag2);
                            StringBuilder sb3 = new StringBuilder(" thread: ");
                            sb3.append(Thread.currentThread().getName());
                            sb3.append(' ');
                            sb3.append("onAdsExhausted:" + preloadId);
                            Log.i(strH2, sb3.toString());
                        }
                    }
                }));
            } else if (rewardedAdPollAd != null) {
                loadRewardAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(new AdMobReward(adUnitState, rewardedAdPollAd)), false, 0, 6, null));
            } else {
                loadRewardAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(com.cms.ad.sdk.api.AdError.INSTANCE.create(Const.ErrorType.GET_AD_IS_NULL), z, i2, defaultConstructorMarker));
            }
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object loadSplashAd(@NotNull Context context, @NotNull final AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends SplashAd>>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        boolean z = false;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        boolean zCanLoadAd = umpManager != null ? umpManager.canLoadAd() : true;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i2 = 2;
        if (!zCanLoadAd) {
            loadSplashAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(com.cms.ad.sdk.api.AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), z, i2, defaultConstructorMarker));
        } else if (!adUnitState.isPreloadAd() || isGamDirect()) {
            AppOpenAd.load(context, adUnitState.getAdUnitId(), createAdRequest(), new AppOpenAd.AppOpenAdLoadCallback() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadSplashAd$2$3
                @Override // com.google.android.gms.ads.AdLoadCallback
                public void onAdFailedToLoad(LoadAdError loadAdError) {
                    loadAdError.getClass();
                    this.this$0.logLoadFailure("splash", adUnitState.getAdUnitId(), loadAdError);
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    com.cms.ad.sdk.api.AdError.Companion companion = com.cms.ad.sdk.api.AdError.INSTANCE;
                    int code = loadAdError.getCode();
                    String message = loadAdError.getMessage();
                    message.getClass();
                    AdMobStrategy.loadSplashAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion.create(code, message), false, 2, null));
                }

                @Override // com.google.android.gms.ads.AdLoadCallback
                public void onAdLoaded(AppOpenAd ad) {
                    ad.getClass();
                    this.this$0.logLoadSuccess("splash", adUnitState.getAdUnitId(), ad.getResponseInfo());
                    AdMobStrategy.loadSplashAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(new AdMobSplash(adUnitState, ad)), false, 0, 6, null));
                }
            });
        } else {
            AppOpenAd appOpenAdPollAd = AppOpenAdPreloader.pollAd(adUnitState.getAdUnitId());
            Logger.Companion companion = Logger.INSTANCE;
            String tag = getTAG();
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", tag);
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "start preload :", sb);
                sbK.append(adUnitState.getAdUnitId());
                sbK.append(" ad:");
                sbK.append(appOpenAdPollAd);
                sbK.append(" }");
                sb.append(sbK.toString());
                Log.i(strH, sb.toString());
            }
            if (!getAdmobPreloadManager().getUnitIdPreload(adUnitState.getAdUnitId())) {
                getAdmobPreloadManager().setUnitIdPreload(adUnitState.getAdUnitId());
                PreloadConfiguration preloadConfigurationBuild = new PreloadConfiguration.Builder(adUnitState.getAdUnitId()).setAdRequest(createAdRequest()).setBufferSize(adUnitState.getPreloadSize()).build();
                preloadConfigurationBuild.getClass();
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                Boxing.boxBoolean(AppOpenAdPreloader.start(adUnitState.getAdUnitId(), preloadConfigurationBuild, new PreloadCallbackV2() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadSplashAd$2$2
                    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
                    public void onAdFailedToPreload(String preloadId, AdError adError) {
                        preloadId.getClass();
                        adError.getClass();
                        this.this$0.logPreloadFailure("splash_preload", adUnitState.getAdUnitId(), preloadId, adError);
                        Integer num = linkedHashMap.get(preloadId);
                        int iIntValue = (num != null ? num.intValue() : 0) + 1;
                        linkedHashMap.put(preloadId, Integer.valueOf(iIntValue));
                        Logger.Companion companion2 = Logger.INSTANCE;
                        String tag2 = this.this$0.getTAG();
                        Map<String, Integer> map = linkedHashMap;
                        Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH2 = jl5.h("CmsAdSdk_", tag2);
                            StringBuilder sb2 = new StringBuilder(" thread: ");
                            sb2.append(Thread.currentThread().getName());
                            sb2.append(' ');
                            sb2.append("onAdFailedToPreload:" + preloadId + " . failureCount=" + iIntValue + ", totalFailures=" + CollectionsKt.j0(map.values()) + " notify=" + ref$BooleanRef2.element);
                            Log.i(strH2, sb2.toString());
                        }
                        int iJ0 = CollectionsKt.j0(linkedHashMap.values());
                        if (ref$BooleanRef.element || iJ0 < adUnitState.getPreloadSize()) {
                            return;
                        }
                        ref$BooleanRef.element = true;
                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                        xz0 xz0Var = zz0Var;
                        com.cms.ad.sdk.api.AdError.Companion companion3 = com.cms.ad.sdk.api.AdError.INSTANCE;
                        int code = adError.getCode();
                        String message = adError.getMessage();
                        message.getClass();
                        AdMobStrategy.loadSplashAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion3.create(code, message), false, 2, null));
                    }

                    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
                    public void onAdPreloaded(String preloadId, ResponseInfo responseInfo) {
                        preloadId.getClass();
                        this.this$0.logLoadSuccess("splash_preload", adUnitState.getAdUnitId(), responseInfo);
                        Logger.Companion companion2 = Logger.INSTANCE;
                        String tag2 = this.this$0.getTAG();
                        Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH2 = jl5.h("CmsAdSdk_", tag2);
                            StringBuilder sb2 = new StringBuilder(" thread: ");
                            sb2.append(Thread.currentThread().getName());
                            sb2.append(' ');
                            sb2.append("onAdPreloaded:" + preloadId + " notify=" + ref$BooleanRef2.element);
                            Log.i(strH2, sb2.toString());
                        }
                        Ref$BooleanRef ref$BooleanRef3 = ref$BooleanRef;
                        if (ref$BooleanRef3.element) {
                            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AdMobStrategy$loadSplashAd$2$2$onAdPreloaded$2(adLinkInfo, null), 3);
                            return;
                        }
                        ref$BooleanRef3.element = true;
                        AdMobStrategy.loadSplashAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(new AdMobSplash(adUnitState, AppOpenAdPreloader.pollAd(adUnitState.getAdUnitId()))), false, 0, 6, null));
                    }

                    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
                    public void onAdsExhausted(String preloadId) {
                        preloadId.getClass();
                        Logger.Companion companion2 = Logger.INSTANCE;
                        String tag2 = this.this$0.getTAG();
                        if (AdSdkCoreKt.getDebugLog()) {
                            String strH2 = jl5.h("CmsAdSdk_", tag2);
                            StringBuilder sb2 = new StringBuilder(" thread: ");
                            sb2.append(Thread.currentThread().getName());
                            sb2.append(' ');
                            sb2.append("onAdsExhausted:" + preloadId);
                            Log.i(strH2, sb2.toString());
                        }
                    }
                }));
            } else if (appOpenAdPollAd != null) {
                loadSplashAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(new AdMobSplash(adUnitState, appOpenAdPollAd)), false, 0, 6, null));
            } else {
                loadSplashAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(com.cms.ad.sdk.api.AdError.INSTANCE.create(Const.ErrorType.GET_AD_IS_NULL), z, i2, defaultConstructorMarker));
            }
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Nullable
    public final Object loadSplashFullScreenAd$cms_ad_sdk_release(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends SplashAd>>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        boolean z = false;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        if (umpManager != null ? umpManager.canLoadAd() : true) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            AdLoader adLoaderBuild = new AdLoader.Builder(context, adUnitState.getAdUnitId()).forNativeAd(new com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadSplashFullScreenAd$2$adLoader$1
                /* JADX WARN: Type inference failed for: r1v0, types: [T, com.cms.ad.sdk.strategy.admob.AdMobSplashFullScreen] */
                @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
                public final void onNativeAdLoaded(com.google.android.gms.ads.nativead.NativeAd nativeAd) {
                    nativeAd.getClass();
                    ref$ObjectRef.element = new AdMobSplashFullScreen(adUnitState, nativeAd);
                    AdMobStrategy.loadSplashFullScreenAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(kotlin.collections.a.b(ref$ObjectRef.element), false, 0, 6, null));
                }
            }).withAdListener(new AdListener() { // from class: com.cms.ad.sdk.strategy.admob.AdMobStrategy$loadSplashFullScreenAd$2$adLoader$2
                @Override // com.google.android.gms.ads.AdListener
                public void onAdClicked() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_CLICKED, null, 2, null);
                    AdMobSplashFullScreen adMobSplashFullScreen = ref$ObjectRef.element;
                    if (adMobSplashFullScreen != null) {
                        adMobSplashFullScreen.onClick();
                    }
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdFailedToLoad(LoadAdError loadAdError) {
                    loadAdError.getClass();
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    com.cms.ad.sdk.api.AdError.Companion companion = com.cms.ad.sdk.api.AdError.INSTANCE;
                    int code = loadAdError.getCode();
                    String message = loadAdError.getMessage();
                    message.getClass();
                    AdMobStrategy.loadSplashFullScreenAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion.create(code, message), false, 2, null));
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdImpression() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_IMPRESSION, null, 2, null);
                    AdMobSplashFullScreen adMobSplashFullScreen = ref$ObjectRef.element;
                    if (adMobSplashFullScreen != null) {
                        adMobSplashFullScreen.onShowListener();
                    }
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdLoaded() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_LOADED, null, 2, null);
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdOpened() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_OPENED, null, 2, null);
                }

                @Override // com.google.android.gms.ads.AdListener
                public void onAdSwipeGestureClicked() {
                    AdUnitLifecycle.adnUnitAction$default(adUnitState.getAdUnitLifecycle(), ReportManager.EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_SWIPE_GESTURE_CLICKED, null, 2, null);
                }
            }).withNativeAdOptions(new NativeAdOptions.Builder().setMediaAspectRatio(1).setAdChoicesPlacement(3).setVideoOptions(new VideoOptions.Builder().setStartMuted(true).build()).build()).build();
            adLoaderBuild.getClass();
            adLoaderBuild.loadAds(createAdRequest(), 1);
        } else {
            loadSplashFullScreenAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(com.cms.ad.sdk.api.AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), z, 2, null));
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    public void showDebug(@NotNull Context context) {
        context.getClass();
        MobileAds.openAdInspector(context, new a23(24));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdMobStrategy() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ AdMobStrategy(Const.ChannelType channelType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Const.ChannelType.ADMOB : channelType);
    }
}
