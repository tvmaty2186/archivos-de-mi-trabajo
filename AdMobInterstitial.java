package com.cms.ad.sdk.strategy.admob;

import android.app.Activity;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.ad.TriggerAction;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.interstitial.InterstitialAdCallback;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.request.AdUnitState;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.FullScreenContentCallback;
import defpackage.dv9;
import defpackage.jl5;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ4\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u0014H\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\b\u0010\"\u001a\u00020\u0018H\u0016J\b\u0010#\u001a\u00020\u0010H\u0016J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u000e\u0010'\u001a\u00020(H\u0096@¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020+H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/AdMobInterstitial;", "Lcom/cms/ad/sdk/strategy/admob/AdMobBase;", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "interstitialAd", "Lcom/google/android/gms/ads/interstitial/InterstitialAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/google/android/gms/ads/interstitial/InterstitialAd;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getInterstitialAd", "()Lcom/google/android/gms/ads/interstitial/InterstitialAd;", "setInterstitialAd", "(Lcom/google/android/gms/ads/interstitial/InterstitialAd;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "mInterstitialAdCallback", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAdCallback;", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "show", "", "activity", "Landroid/app/Activity;", "bookId", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInterstitialAdCallback", "interstitialAdCallback", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEcpm", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdMobInterstitial extends AdMobBase implements InterstitialAd {

    @NotNull
    private final String TAG;

    @NotNull
    private final AdUnitState adUnitState;

    @Nullable
    private com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd;

    @Nullable
    private InterstitialAdCallback mInterstitialAdCallback;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMobInterstitial(@NotNull AdUnitState adUnitState, @Nullable com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd) {
        super(adUnitState);
        adUnitState.getClass();
        this.adUnitState = adUnitState;
        this.interstitialAd = interstitialAd;
        this.TAG = "AdmobInterstitial";
        initPointInfo(getAdUnitState());
        com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd2 = this.interstitialAd;
        if (interstitialAd2 != null) {
            interstitialAd2.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.cms.ad.sdk.strategy.admob.AdMobInterstitial.1
                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdClicked() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobInterstitial.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdClicked", jl5.h("CmsAdSdk_", tag));
                    }
                    InterstitialAdCallback interstitialAdCallback = AdMobInterstitial.this.mInterstitialAdCallback;
                    if (interstitialAdCallback != null) {
                        interstitialAdCallback.onClick();
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdDismissedFullScreenContent() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobInterstitial.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdDismissedFullScreenContent", jl5.h("CmsAdSdk_", tag));
                    }
                    InterstitialAdCallback interstitialAdCallback = AdMobInterstitial.this.mInterstitialAdCallback;
                    if (interstitialAdCallback != null) {
                        interstitialAdCallback.onClose();
                    }
                    AdMobInterstitial.this.setInterstitialAd(null);
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdFailedToShowFullScreenContent(AdError error) {
                    error.getClass();
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobInterstitial.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdFailedToShowFullScreenContent", jl5.h("CmsAdSdk_", tag));
                    }
                    InterstitialAdCallback interstitialAdCallback = AdMobInterstitial.this.mInterstitialAdCallback;
                    if (interstitialAdCallback != null) {
                        int code = error.getCode();
                        String message = error.getMessage();
                        message.getClass();
                        interstitialAdCallback.onShowFail(new com.cms.ad.sdk.api.AdError(code, message));
                    }
                    AdMobInterstitial.this.setInterstitialAd(null);
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdImpression() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobInterstitial.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdImpression", jl5.h("CmsAdSdk_", tag));
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdShowedFullScreenContent() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobInterstitial.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdShowedFullScreenContent", jl5.h("CmsAdSdk_", tag));
                    }
                    InterstitialAdCallback interstitialAdCallback = AdMobInterstitial.this.mInterstitialAdCallback;
                    if (interstitialAdCallback != null) {
                        interstitialAdCallback.onShowSuccess();
                    }
                }
            });
        }
        com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd3 = this.interstitialAd;
        if (interstitialAd3 != null) {
            interstitialAd3.setOnPaidEventListener(new com.google.android.gms.ads.OnPaidEventListener() { // from class: com.cms.ad.sdk.strategy.admob.AdMobInterstitial.2
                @Override // com.google.android.gms.ads.OnPaidEventListener
                public void onPaidEvent(AdValue adValue) {
                    adValue.getClass();
                    TriggerAction triggerAction = AdMobInterstitial.this.getTriggerAction();
                    if (triggerAction != null) {
                        triggerAction.action(ReportManager.KEY_ACTION_ON_PAID_EVENT, adValue, AdMobInterstitial.this.getAdUnitState());
                    }
                    OnPaidEventListener onPaidEventListener = AdMobInterstitial.this.onPaidEventListener;
                    if (onPaidEventListener != null) {
                        onPaidEventListener.onPaidEvent(AdMobInterstitial.this.getAdValue(adValue));
                    }
                }
            });
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        this.interstitialAd = null;
        this.mInterstitialAdCallback = null;
        this.onPaidEventListener = null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdUnitId() {
        return getAdUnitState().getAdUnitId();
    }

    @Override // com.cms.ad.sdk.strategy.admob.AdMobBase, com.cms.ad.sdk.strategy.StrategyBaseAd
    @NotNull
    public AdUnitState getAdUnitState() {
        return this.adUnitState;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public double getEcpm() {
        TriggerAction triggerAction = getTriggerAction();
        if (triggerAction != null) {
            com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd = this.interstitialAd;
            triggerAction.action(ReportManager.KEY_ACTION_GET_ECPM, interstitialAd != null ? interstitialAd.getResponseInfo() : null, getAdUnitState());
        }
        com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd2 = this.interstitialAd;
        return getAdmobEcpm(interstitialAd2 != null ? interstitialAd2.getResponseInfo() : null);
    }

    @Nullable
    public final com.google.android.gms.ads.interstitial.InterstitialAd getInterstitialAd() {
        return this.interstitialAd;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        return "20006";
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public ResponseInfo getResponseInfo() {
        com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd = this.interstitialAd;
        return getAdmobResponseInfo(interstitialAd != null ? interstitialAd.getResponseInfo() : null);
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean((this.interstitialAd == null || isExpired()) ? false : true);
    }

    public final void setInterstitialAd(@Nullable com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd) {
        this.interstitialAd = interstitialAd;
    }

    @Override // com.cms.ad.sdk.api.interstitial.InterstitialAd
    public void setInterstitialAdCallback(@NotNull InterstitialAdCallback interstitialAdCallback) {
        interstitialAdCallback.getClass();
        this.mInterstitialAdCallback = interstitialAdCallback;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this.onPaidEventListener = onPaidEventListener;
    }

    @Override // com.cms.ad.sdk.api.interstitial.InterstitialAd
    @Nullable
    public Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        initPointInfo(getAdUnitState());
        if (activity.isFinishing() || activity.isDestroyed()) {
            return Unit.a;
        }
        com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.show(activity);
        }
        return Unit.a;
    }
}
