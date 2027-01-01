package com.cms.ad.sdk.strategy;

import android.content.Context;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.banner.BannerAd;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ2\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ2\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ2\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ2\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ.\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH¦@¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/strategy/AdStrategy;", "", "loadInterstitialAd", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "context", "Landroid/content/Context;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRewardAd", "Lcom/cms/ad/sdk/api/reward/RewardAd;", "loadBannerAd", "Lcom/cms/ad/sdk/api/banner/BannerAd;", "loadSplashAd", "Lcom/cms/ad/sdk/api/splash/SplashAd;", "loadNativeAd", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "init", "Lorg/json/JSONObject;", "config", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "adServiceConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "(Landroid/content/Context;Lcom/cms/ad/sdk/api/CmsSdkConfig;Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSdkType", "Lcom/cms/ad/sdk/api/Const$ChannelType;", "showDebug", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AdStrategy {
    @NotNull
    Const.ChannelType getSdkType();

    @Nullable
    Object init(@NotNull Context context, @NotNull CmsSdkConfig cmsSdkConfig, @Nullable AdServiceConfig adServiceConfig, @NotNull Continuation<? super CoroutineResult<? extends JSONObject>> continuation);

    @Nullable
    Object loadBannerAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends BannerAd>>> continuation);

    @Nullable
    Object loadInterstitialAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends InterstitialAd>>> continuation);

    @Nullable
    Object loadNativeAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends NativeAd>>> continuation);

    @Nullable
    Object loadRewardAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends RewardAd>>> continuation);

    @Nullable
    Object loadSplashAd(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState, @NotNull Continuation<? super CoroutineResult<? extends List<? extends SplashAd>>> continuation);

    void showDebug(@NotNull Context context);
}
