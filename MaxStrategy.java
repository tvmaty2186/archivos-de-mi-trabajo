package com.cms.ad.sdk.strategy.max;

import android.content.Context;
import android.util.Log;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.banner.BannerAd;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.strategy.AdStrategy;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.c35;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.xz0;
import defpackage.yz0;
import defpackage.zz0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J2\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ2\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ2\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ2\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ2\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00150\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ.\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0096@¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/cms/ad/sdk/strategy/max/MaxStrategy;", "Lcom/cms/ad/sdk/strategy/AdStrategy;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "umpManager", "Lcom/cms/ad/sdk/api/ump/UmpManager;", "logLoadSuccess", "", "adType", "ad", "Lcom/applovin/mediation/MaxAd;", "logLoadFailure", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "error", "Lcom/applovin/mediation/MaxError;", "loadInterstitialAd", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "context", "Landroid/content/Context;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRewardAd", "Lcom/cms/ad/sdk/api/reward/RewardAd;", "loadBannerAd", "Lcom/cms/ad/sdk/api/banner/BannerAd;", "loadSplashAd", "Lcom/cms/ad/sdk/api/splash/SplashAd;", "loadNativeAd", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "init", "Lorg/json/JSONObject;", "config", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "adServiceConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSdkType", "Lcom/cms/ad/sdk/api/Const$ChannelType;", "showDebug", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaxStrategy implements AdStrategy {

    @NotNull
    private final String TAG = "MaxStrategy";

    @Nullable
    private UmpManager umpManager;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$initUseUmp(MaxStrategy maxStrategy, final Context context, final String str, final CmsSdkConfig cmsSdkConfig, final AtomicBoolean atomicBoolean, final xz0 xz0Var) {
        UmpManager companion = UmpManager.INSTANCE.getInstance(context);
        maxStrategy.umpManager = companion;
        if (companion != null) {
            UmpManager.checkUmp$default(companion, null, true, false, new Function1<CoroutineResult<?>, Unit>() { // from class: com.cms.ad.sdk.strategy.max.MaxStrategy$init$2$initUseUmp$1
                public final void invoke(CoroutineResult<?> coroutineResult) {
                    coroutineResult.getClass();
                    if (coroutineResult.isSuccess()) {
                        MaxStrategy.init$lambda$0$realInit(str, cmsSdkConfig, context, atomicBoolean, xz0Var);
                    } else if (coroutineResult instanceof CoroutineResult.Failure) {
                        MaxStrategy.init$lambda$0$resumeOnce(atomicBoolean, xz0Var, coroutineResult);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CoroutineResult<?>) obj);
                    return Unit.a;
                }
            }, 5, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$realInit(String str, CmsSdkConfig cmsSdkConfig, Context context, AtomicBoolean atomicBoolean, xz0 xz0Var) {
        AppLovinSdkInitializationConfiguration.Builder builder = AppLovinSdkInitializationConfiguration.builder(str);
        builder.setMediationProvider(AppLovinMediationProvider.MAX);
        List<String> testDeviceIds = cmsSdkConfig.getTestDeviceIds();
        if (!(testDeviceIds instanceof Collection) || !testDeviceIds.isEmpty()) {
            Iterator<T> it = testDeviceIds.iterator();
            while (it.hasNext()) {
                if (!StringsKt.V((String) it.next())) {
                    ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new MaxStrategy$init$2$realInit$1(context, builder, str, atomicBoolean, xz0Var, null), 3);
                    return;
                }
            }
        }
        init$lambda$0$realInit$doInit(context, builder, str, atomicBoolean, xz0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$realInit$doInit(Context context, AppLovinSdkInitializationConfiguration.Builder builder, final String str, final AtomicBoolean atomicBoolean, final xz0 xz0Var) {
        AppLovinSdk.getInstance(context).initialize(builder.build(), new AppLovinSdk.SdkInitializationListener() { // from class: com.cms.ad.sdk.strategy.max.MaxStrategy$init$2$realInit$doInit$1
            @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
            public final void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AppLovinUtils.ServerParameterKeys.SDK_KEY, str);
                jSONObject.put("version", AppLovinSdk.VERSION);
                jSONObject.put("cannel", Const.ChannelType.MAX.getValue());
                MaxStrategy.init$lambda$0$resumeOnce(atomicBoolean, xz0Var, new CoroutineResult.Success(jSONObject, false, 0, 6, null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, CoroutineResult<? extends JSONObject> coroutineResult) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
        }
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
    public final void logLoadFailure(String adType, String adUnitId, MaxError error) {
        MaxAdWaterfallInfo waterfall = error.getWaterfall();
        List<MaxNetworkResponseInfo> networkResponses = waterfall != null ? waterfall.getNetworkResponses() : null;
        if (networkResponses == null) {
            networkResponses = EmptyList.INSTANCE;
        }
        CollectionsKt.U(networkResponses, " | ", null, null, new c35(16), 30);
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Thread.currentThread().getName();
            error.getCode();
            error.getMessage();
            error.getMediatedNetworkErrorCode();
            error.getMediatedNetworkErrorMessage();
            error.getAdLoadFailureInfo();
            error.getRequestLatencyMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence logLoadFailure$lambda$0(MaxNetworkResponseInfo maxNetworkResponseInfo) {
        MaxMediatedNetworkInfo mediatedNetwork = maxNetworkResponseInfo.getMediatedNetwork();
        StringBuilder sb = new StringBuilder("sdkName=");
        sb.append(mediatedNetwork.getName());
        sb.append(", network=");
        sb.append(mediatedNetwork.getName());
        sb.append(", adapterClass=");
        sb.append(mediatedNetwork.getAdapterClassName());
        sb.append(", adapterVersion=");
        sb.append(mediatedNetwork.getAdapterVersion());
        sb.append(", sdkVersion=");
        sb.append(mediatedNetwork.getSdkVersion());
        sb.append(", state=");
        sb.append(maxNetworkResponseInfo.getAdLoadState());
        sb.append(", latencyMillis=");
        sb.append(maxNetworkResponseInfo.getLatencyMillis());
        sb.append(", errorCode=");
        MaxError error = maxNetworkResponseInfo.getError();
        sb.append(error != null ? Integer.valueOf(error.getCode()) : null);
        sb.append(", errorMessage=");
        MaxError error2 = maxNetworkResponseInfo.getError();
        String message = error2 != null ? error2.getMessage() : null;
        if (message == null) {
            message = "";
        }
        sb.append(message);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    public final void logLoadSuccess(String adType, MaxAd ad) {
        MaxMediatedNetworkInfo mediatedNetwork;
        List<MaxNetworkResponseInfo> networkResponses;
        Object next;
        MaxAdWaterfallInfo waterfall = ad.getWaterfall();
        if (waterfall == null || (networkResponses = waterfall.getNetworkResponses()) == null) {
            mediatedNetwork = null;
        } else {
            Iterator<T> it = networkResponses.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((MaxNetworkResponseInfo) next).getMediatedNetwork().getName(), ad.getNetworkName()));
            MaxNetworkResponseInfo maxNetworkResponseInfo = (MaxNetworkResponseInfo) next;
            if (maxNetworkResponseInfo != null) {
                mediatedNetwork = maxNetworkResponseInfo.getMediatedNetwork();
            } else {
                mediatedNetwork = null;
            }
        }
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Thread.currentThread().getName();
            StringBuilder sb = new StringBuilder("[AdLoadTrace] MAX广告加载成功 adType=");
            sb.append(adType);
            sb.append(" adUnitId=");
            sb.append(ad.getAdUnitId());
            sb.append(" sdkName=");
            sb.append(ad.getNetworkName());
            sb.append(" networkName=");
            sb.append(ad.getNetworkName());
            sb.append(" networkPlacement=");
            sb.append(ad.getNetworkPlacement());
            sb.append(" adapterClass=");
            String adapterClassName = mediatedNetwork != null ? mediatedNetwork.getAdapterClassName() : null;
            if (adapterClassName == null) {
                adapterClassName = "";
            }
            sb.append(adapterClassName);
            sb.append(" adapterVersion=");
            String adapterVersion = mediatedNetwork != null ? mediatedNetwork.getAdapterVersion() : null;
            if (adapterVersion == null) {
                adapterVersion = "";
            }
            sb.append(adapterVersion);
            sb.append(" sdkVersion=");
            String sdkVersion = mediatedNetwork != null ? mediatedNetwork.getSdkVersion() : null;
            if (sdkVersion == null) {
                sdkVersion = "";
            }
            sb.append(sdkVersion);
            sb.append(" creativeId=");
            String creativeId = ad.getCreativeId();
            sb.append(creativeId != null ? creativeId : "");
            sb.append(" format=");
            sb.append(ad.getFormat().getLabel());
            sb.append(" latencyMillis=");
            sb.append(ad.getRequestLatencyMillis());
        }
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @NotNull
    public Const.ChannelType getSdkType() {
        return Const.ChannelType.MAX;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object init(@NotNull Context context, @NotNull CmsSdkConfig cmsSdkConfig, @Nullable AdServiceConfig adServiceConfig, @NotNull Continuation<? super CoroutineResult<? extends JSONObject>> continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        CmsSdkConfig cmsSdkConfig2 = AdSdkCore.INSTANCE.getCmsSdkConfig();
        String maxSdkKey = cmsSdkConfig2 != null ? cmsSdkConfig2.getMaxSdkKey() : null;
        try {
            if (cmsSdkConfig.getUseUmpForInit()) {
                init$lambda$0$initUseUmp(this, context, maxSdkKey, cmsSdkConfig, atomicBoolean, zz0Var);
            } else {
                init$lambda$0$realInit(maxSdkKey, cmsSdkConfig, context, atomicBoolean, zz0Var);
            }
        } catch (Exception e) {
            init$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.MAX_INIT, e), false, 2, null));
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object loadBannerAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends BannerAd>>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        if (umpManager != null ? umpManager.canLoadAd() : true) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            final MaxAdView maxAdView = new MaxAdView(adUnitState.getAdUnitId());
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            maxAdView.setListener(new MaxAdViewAdListener() { // from class: com.cms.ad.sdk.strategy.max.MaxStrategy$loadBannerAd$2$1
                @Override // com.applovin.mediation.MaxAdListener
                public void onAdClicked(MaxAd ad) {
                    ad.getClass();
                    MaxBanner maxBanner = ref$ObjectRef.element;
                    if (maxBanner != null) {
                        maxBanner.onClick();
                    }
                }

                @Override // com.applovin.mediation.MaxAdViewAdListener
                public void onAdCollapsed(MaxAd ad) {
                    ad.getClass();
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayFailed(MaxAd ad, MaxError error) {
                    ad.getClass();
                    error.getClass();
                    MaxBanner maxBanner = ref$ObjectRef.element;
                    if (maxBanner != null) {
                        int code = error.getCode();
                        String message = error.getMessage();
                        message.getClass();
                        maxBanner.onShowFail(new AdError(code, message));
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayed(MaxAd ad) {
                    ad.getClass();
                    MaxBanner maxBanner = ref$ObjectRef.element;
                    if (maxBanner != null) {
                        maxBanner.onAdDisplayed();
                    }
                }

                @Override // com.applovin.mediation.MaxAdViewAdListener
                public void onAdExpanded(MaxAd ad) {
                    ad.getClass();
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdHidden(MaxAd ad) {
                    ad.getClass();
                    MaxBanner maxBanner = ref$ObjectRef.element;
                    if (maxBanner != null) {
                        maxBanner.onClose();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoadFailed(String adUnitId, MaxError error) {
                    adUnitId.getClass();
                    error.getClass();
                    this.this$0.logLoadFailure("banner", adUnitId, error);
                    Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                    if (ref$BooleanRef2.element) {
                        return;
                    }
                    ref$BooleanRef2.element = true;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    AdError.Companion companion = AdError.INSTANCE;
                    int code = error.getCode();
                    String message = error.getMessage();
                    message.getClass();
                    MaxStrategy.loadBannerAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion.create(code, message), false, 2, null));
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [T, com.cms.ad.sdk.strategy.max.MaxBanner] */
                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoaded(MaxAd ad) {
                    ad.getClass();
                    this.this$0.logLoadSuccess("banner", ad);
                    Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                    if (ref$BooleanRef2.element) {
                        return;
                    }
                    ref$BooleanRef2.element = true;
                    ref$ObjectRef.element = new MaxBanner(adUnitState, maxAdView, ad);
                    MaxStrategy.loadBannerAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(a.b(ref$ObjectRef.element), false, 0, 6, null));
                }
            });
            maxAdView.loadAd();
        } else {
            loadBannerAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), false, 2, null));
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object loadInterstitialAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends InterstitialAd>>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        if (umpManager != null ? umpManager.canLoadAd() : true) {
            if (!adUnitState.isPreloadAd()) {
                AppLovinSdk.getInstance(context).getSettings().setExtraParameter("disable_b2b_ad_unit_ids", adUnitState.getAdUnitId());
            }
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            final MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(adUnitState.getAdUnitId());
            maxInterstitialAd.setListener(new MaxRewardedAdListener() { // from class: com.cms.ad.sdk.strategy.max.MaxStrategy$loadInterstitialAd$2$1
                @Override // com.applovin.mediation.MaxAdListener
                public void onAdClicked(MaxAd ad) {
                    ad.getClass();
                    MaxInterstitial maxInterstitial = ref$ObjectRef.element;
                    if (maxInterstitial != null) {
                        maxInterstitial.onClick();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayFailed(MaxAd ad, MaxError error) {
                    ad.getClass();
                    error.getClass();
                    MaxInterstitial maxInterstitial = ref$ObjectRef.element;
                    if (maxInterstitial != null) {
                        int code = error.getCode();
                        String message = error.getMessage();
                        message.getClass();
                        maxInterstitial.onShowFail(new AdError(code, message));
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayed(MaxAd ad) {
                    ad.getClass();
                    MaxInterstitial maxInterstitial = ref$ObjectRef.element;
                    if (maxInterstitial != null) {
                        maxInterstitial.onAdDisplayed();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdHidden(MaxAd ad) {
                    ad.getClass();
                    MaxInterstitial maxInterstitial = ref$ObjectRef.element;
                    if (maxInterstitial != null) {
                        maxInterstitial.onClose();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoadFailed(String adUnitId, MaxError error) {
                    adUnitId.getClass();
                    error.getClass();
                    this.this$0.logLoadFailure("interstitial", adUnitId, error);
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    AdError.Companion companion = AdError.INSTANCE;
                    int code = error.getCode();
                    String message = error.getMessage();
                    message.getClass();
                    MaxStrategy.loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion.create(code, message), false, 2, null));
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [T, com.cms.ad.sdk.strategy.max.MaxInterstitial] */
                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoaded(MaxAd ad) {
                    ad.getClass();
                    this.this$0.logLoadSuccess("interstitial", ad);
                    ref$ObjectRef.element = new MaxInterstitial(adUnitState, maxInterstitialAd, ad);
                    MaxStrategy.loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(a.b(ref$ObjectRef.element), false, 0, 6, null));
                }

                @Override // com.applovin.mediation.MaxRewardedAdListener
                public void onUserRewarded(MaxAd ad, com.applovin.mediation.MaxReward adnReward) {
                    ad.getClass();
                    adnReward.getClass();
                }
            });
            maxInterstitialAd.loadAd();
        } else {
            loadInterstitialAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), false, 2, null));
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
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        if (umpManager != null ? umpManager.canLoadAd() : true) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            final MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(adUnitState.getAdUnitId());
            maxNativeAdLoader.setRevenueListener(new MaxAdRevenueListener() { // from class: com.cms.ad.sdk.strategy.max.MaxStrategy$loadNativeAd$2$1
                @Override // com.applovin.mediation.MaxAdRevenueListener
                public final void onAdRevenuePaid(MaxAd maxAd) {
                    maxAd.getClass();
                    MaxNative maxNative = ref$ObjectRef.element;
                    if (maxNative != null) {
                        maxNative.onAdDisplayed();
                    }
                    MaxNative maxNative2 = ref$ObjectRef.element;
                    if (maxNative2 != null) {
                        maxNative2.onRevenue(maxAd);
                    }
                }
            });
            maxNativeAdLoader.setNativeAdListener(new MaxNativeAdListener() { // from class: com.cms.ad.sdk.strategy.max.MaxStrategy$loadNativeAd$2$2
                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdClicked(MaxAd ad) {
                    ad.getClass();
                    MaxNative maxNative = ref$ObjectRef.element;
                    if (maxNative != null) {
                        maxNative.onClick();
                    }
                }

                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdExpired(MaxAd ad) {
                    ad.getClass();
                }

                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdLoadFailed(String adUnitId, MaxError error) {
                    adUnitId.getClass();
                    error.getClass();
                    this.this$0.logLoadFailure("native", adUnitId, error);
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    AdError.Companion companion = AdError.INSTANCE;
                    int code = error.getCode();
                    String message = error.getMessage();
                    message.getClass();
                    MaxStrategy.loadNativeAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion.create(code, message), false, 2, null));
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [T, com.cms.ad.sdk.strategy.max.MaxNative] */
                @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
                public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd ad) {
                    ad.getClass();
                    this.this$0.logLoadSuccess("native", ad);
                    ref$ObjectRef.element = new MaxNative(adUnitState, maxNativeAdLoader, ad);
                    MaxStrategy.loadNativeAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(a.b(ref$ObjectRef.element), false, 0, 6, null));
                }
            });
            maxNativeAdLoader.loadAd();
        } else {
            loadNativeAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), false, 2, null));
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object loadRewardAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends RewardAd>>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        if (umpManager != null ? umpManager.canLoadAd() : true) {
            Logger.Companion companion = Logger.INSTANCE;
            String tag = getTAG();
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", tag);
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "request loadRewardAd adUnitState.getAdUnitId()=", sb);
                sbK.append(adUnitState.getAdUnitId());
                sbK.append(" subslotId = ");
                sbK.append(adLinkInfo.getSubSlotId());
                sb.append(sbK.toString());
                Log.i(strH, sb.toString());
            }
            if (!adUnitState.isPreloadAd()) {
                AppLovinSdk.getInstance(context).getSettings().setExtraParameter("disable_b2b_ad_unit_ids", adUnitState.getAdUnitId());
            }
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            final MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(adUnitState.getAdUnitId());
            maxRewardedAd.setListener(new MaxRewardedAdListener() { // from class: com.cms.ad.sdk.strategy.max.MaxStrategy$loadRewardAd$2$2
                @Override // com.applovin.mediation.MaxAdListener
                public void onAdClicked(MaxAd ad) {
                    ad.getClass();
                    MaxReward maxReward = ref$ObjectRef.element;
                    if (maxReward != null) {
                        maxReward.onClick();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayFailed(MaxAd ad, MaxError error) {
                    ad.getClass();
                    error.getClass();
                    MaxReward maxReward = ref$ObjectRef.element;
                    if (maxReward != null) {
                        int code = error.getCode();
                        String message = error.getMessage();
                        message.getClass();
                        maxReward.onShowFail(new AdError(code, message));
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayed(MaxAd ad) {
                    ad.getClass();
                    MaxReward maxReward = ref$ObjectRef.element;
                    if (maxReward != null) {
                        maxReward.onAdDisplayed();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdHidden(MaxAd ad) {
                    ad.getClass();
                    MaxReward maxReward = ref$ObjectRef.element;
                    if (maxReward != null) {
                        maxReward.onClose();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoadFailed(String adUnitId, MaxError error) {
                    adUnitId.getClass();
                    error.getClass();
                    this.logLoadFailure("reward", adUnitId, error);
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    AdError.Companion companion2 = AdError.INSTANCE;
                    int code = error.getCode();
                    String message = error.getMessage();
                    message.getClass();
                    MaxStrategy.loadRewardAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion2.create(code, message), false, 2, null));
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [T, com.cms.ad.sdk.strategy.max.MaxReward] */
                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoaded(MaxAd ad) {
                    ad.getClass();
                    this.logLoadSuccess("reward", ad);
                    ref$ObjectRef.element = new MaxReward(adUnitState, maxRewardedAd, ad);
                    MaxStrategy.loadRewardAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(a.b(ref$ObjectRef.element), false, 0, 6, null));
                }

                @Override // com.applovin.mediation.MaxRewardedAdListener
                public void onUserRewarded(MaxAd ad, com.applovin.mediation.MaxReward adnReward) {
                    ad.getClass();
                    adnReward.getClass();
                    MaxReward maxReward = ref$ObjectRef.element;
                    if (maxReward != null) {
                        maxReward.onReward(adnReward);
                    }
                }
            });
            maxRewardedAd.loadAd();
        } else {
            loadRewardAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), false, 2, null));
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    @Override // com.cms.ad.sdk.strategy.AdStrategy
    @Nullable
    public Object loadSplashAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull final AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends SplashAd>>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        UmpManager umpManager = this.umpManager;
        if (umpManager != null ? umpManager.canLoadAd() : true) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            final MaxAppOpenAd maxAppOpenAd = new MaxAppOpenAd(adUnitState.getAdUnitId());
            maxAppOpenAd.setListener(new MaxRewardedAdListener() { // from class: com.cms.ad.sdk.strategy.max.MaxStrategy$loadSplashAd$2$1
                @Override // com.applovin.mediation.MaxAdListener
                public void onAdClicked(MaxAd ad) {
                    ad.getClass();
                    MaxSplash maxSplash = ref$ObjectRef.element;
                    if (maxSplash != null) {
                        maxSplash.onClick();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayFailed(MaxAd ad, MaxError error) {
                    ad.getClass();
                    error.getClass();
                    MaxSplash maxSplash = ref$ObjectRef.element;
                    if (maxSplash != null) {
                        int code = error.getCode();
                        String message = error.getMessage();
                        message.getClass();
                        maxSplash.onShowFail(new AdError(code, message));
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdDisplayed(MaxAd ad) {
                    ad.getClass();
                    MaxSplash maxSplash = ref$ObjectRef.element;
                    if (maxSplash != null) {
                        maxSplash.onAdDisplayed();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdHidden(MaxAd ad) {
                    ad.getClass();
                    MaxSplash maxSplash = ref$ObjectRef.element;
                    if (maxSplash != null) {
                        maxSplash.onClose();
                    }
                }

                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoadFailed(String adUnitId, MaxError error) {
                    adUnitId.getClass();
                    error.getClass();
                    this.this$0.logLoadFailure("splash", adUnitId, error);
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    AdError.Companion companion = AdError.INSTANCE;
                    int code = error.getCode();
                    String message = error.getMessage();
                    message.getClass();
                    MaxStrategy.loadSplashAd$lambda$0$resumeOnce(atomicBoolean2, xz0Var, new CoroutineResult.Failure(companion.create(code, message), false, 2, null));
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [T, com.cms.ad.sdk.strategy.max.MaxSplash] */
                @Override // com.applovin.mediation.MaxAdListener
                public void onAdLoaded(MaxAd ad) {
                    ad.getClass();
                    this.this$0.logLoadSuccess("splash", ad);
                    ref$ObjectRef.element = new MaxSplash(adUnitState, maxAppOpenAd, ad);
                    MaxStrategy.loadSplashAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Success(a.b(ref$ObjectRef.element), false, 0, 6, null));
                }

                @Override // com.applovin.mediation.MaxRewardedAdListener
                public void onUserRewarded(MaxAd ad, com.applovin.mediation.MaxReward adnReward) {
                    ad.getClass();
                    adnReward.getClass();
                }
            });
            maxAppOpenAd.loadAd();
        } else {
            loadSplashAd$lambda$0$resumeOnce(atomicBoolean, zz0Var, new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.LOAD_PRIVACY), false, 2, null));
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
        AppLovinSdk.getInstance(context).showMediationDebugger();
    }
}
