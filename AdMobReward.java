package com.cms.ad.sdk.strategy.admob;

import android.app.Activity;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.ad.TriggerAction;
import com.cms.ad.sdk.api.reward.EarnedRewardCallback;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.reward.RewardAdCallback;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.request.AdUnitState;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import defpackage.dv9;
import defpackage.jl5;
import defpackage.zc;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ4\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001fH\u0096@¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u0014H\u0016J\u0010\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u0016H\u0016J\b\u0010%\u001a\u00020\u0010H\u0016J\b\u0010&\u001a\u00020\u001aH\u0016J\b\u0010'\u001a\u00020\u0010H\u0016J\u0010\u0010(\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\n\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u000e\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020/H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/AdMobReward;", "Lcom/cms/ad/sdk/strategy/admob/AdMobBase;", "Lcom/cms/ad/sdk/api/reward/RewardAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "reward", "Lcom/google/android/gms/ads/rewarded/RewardedAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/google/android/gms/ads/rewarded/RewardedAd;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getReward", "()Lcom/google/android/gms/ads/rewarded/RewardedAd;", "setReward", "(Lcom/google/android/gms/ads/rewarded/RewardedAd;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "mRewardAdCallback", "Lcom/cms/ad/sdk/api/reward/RewardAdCallback;", "mEarnedRewardCallback", "Lcom/cms/ad/sdk/api/reward/EarnedRewardCallback;", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "show", "", "activity", "Landroid/app/Activity;", "bookId", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setRewardAdCallback", "rewardAdCallback", "setEarnedRewardCallback", "earnedRewardCallback", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEcpm", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdMobReward extends AdMobBase implements RewardAd {

    @NotNull
    private final String TAG;

    @NotNull
    private final AdUnitState adUnitState;

    @Nullable
    private EarnedRewardCallback mEarnedRewardCallback;

    @Nullable
    private RewardAdCallback mRewardAdCallback;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    @Nullable
    private RewardedAd reward;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMobReward(@NotNull AdUnitState adUnitState, @Nullable RewardedAd rewardedAd) {
        super(adUnitState);
        adUnitState.getClass();
        this.adUnitState = adUnitState;
        this.reward = rewardedAd;
        this.TAG = "AdmobRewardAd";
        initPointInfo(getAdUnitState());
        RewardedAd rewardedAd2 = this.reward;
        if (rewardedAd2 != null) {
            rewardedAd2.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.cms.ad.sdk.strategy.admob.AdMobReward.1
                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdClicked() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobReward.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdClicked", jl5.h("CmsAdSdk_", tag));
                    }
                    RewardAdCallback rewardAdCallback = AdMobReward.this.mRewardAdCallback;
                    if (rewardAdCallback != null) {
                        rewardAdCallback.onClick();
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdDismissedFullScreenContent() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobReward.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdDismissedFullScreenContent", jl5.h("CmsAdSdk_", tag));
                    }
                    RewardAdCallback rewardAdCallback = AdMobReward.this.mRewardAdCallback;
                    if (rewardAdCallback != null) {
                        rewardAdCallback.onClose();
                    }
                    AdMobReward.this.setReward(null);
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdFailedToShowFullScreenContent(AdError error) {
                    error.getClass();
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobReward.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdFailedToShowFullScreenContent", jl5.h("CmsAdSdk_", tag));
                    }
                    RewardAdCallback rewardAdCallback = AdMobReward.this.mRewardAdCallback;
                    if (rewardAdCallback != null) {
                        int code = error.getCode();
                        String message = error.getMessage();
                        message.getClass();
                        rewardAdCallback.onShowFail(new com.cms.ad.sdk.api.AdError(code, message));
                    }
                    AdMobReward.this.setReward(null);
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdImpression() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobReward.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdImpression", jl5.h("CmsAdSdk_", tag));
                    }
                }

                @Override // com.google.android.gms.ads.FullScreenContentCallback
                public void onAdShowedFullScreenContent() {
                    Logger.Companion companion = Logger.INSTANCE;
                    String tag = AdMobReward.this.getTAG();
                    if (AdSdkCoreKt.getDebugLog()) {
                        dv9.w(new StringBuilder(" thread: "), " onAdShowedFullScreenContent", jl5.h("CmsAdSdk_", tag));
                    }
                    RewardAdCallback rewardAdCallback = AdMobReward.this.mRewardAdCallback;
                    if (rewardAdCallback != null) {
                        rewardAdCallback.onShowSuccess();
                    }
                }
            });
        }
        RewardedAd rewardedAd3 = this.reward;
        if (rewardedAd3 != null) {
            rewardedAd3.setOnPaidEventListener(new com.google.android.gms.ads.OnPaidEventListener() { // from class: com.cms.ad.sdk.strategy.admob.AdMobReward.2
                @Override // com.google.android.gms.ads.OnPaidEventListener
                public void onPaidEvent(AdValue adValue) {
                    adValue.getClass();
                    OnPaidEventListener onPaidEventListener = AdMobReward.this.onPaidEventListener;
                    if (onPaidEventListener != null) {
                        onPaidEventListener.onPaidEvent(AdMobReward.this.getAdValue(adValue));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$0(AdMobReward adMobReward, final RewardItem rewardItem) {
        rewardItem.getClass();
        Logger.Companion companion = Logger.INSTANCE;
        String str = adMobReward.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            dv9.w(new StringBuilder(" thread: "), " OnUserEarnedRewardListener", jl5.h("CmsAdSdk_", str));
        }
        TriggerAction triggerAction = adMobReward.getTriggerAction();
        if (triggerAction != null) {
            triggerAction.action(ReportManager.KEY_ACTION_ON_USER_EARNED_REWARD_LISTENER, rewardItem, adMobReward.getAdUnitState());
        }
        EarnedRewardCallback earnedRewardCallback = adMobReward.mEarnedRewardCallback;
        if (earnedRewardCallback != null) {
            earnedRewardCallback.onEarnedReward(new com.cms.ad.sdk.api.reward.RewardItem() { // from class: com.cms.ad.sdk.strategy.admob.AdMobReward$show$2$2
                @Override // com.cms.ad.sdk.api.reward.RewardItem
                public int getAmount() {
                    return rewardItem.getAmount();
                }

                @Override // com.cms.ad.sdk.api.reward.RewardItem
                public String getType() {
                    String strMo484getType = rewardItem.mo484getType();
                    strMo484getType.getClass();
                    return strMo484getType;
                }
            });
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        this.reward = null;
        this.mRewardAdCallback = null;
        this.mEarnedRewardCallback = null;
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
            RewardedAd rewardedAd = this.reward;
            triggerAction.action(ReportManager.KEY_ACTION_GET_ECPM, rewardedAd != null ? rewardedAd.getResponseInfo() : null, getAdUnitState());
        }
        RewardedAd rewardedAd2 = this.reward;
        return getAdmobEcpm(rewardedAd2 != null ? rewardedAd2.getResponseInfo() : null);
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        return "";
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public ResponseInfo getResponseInfo() {
        RewardedAd rewardedAd = this.reward;
        return getAdmobResponseInfo(rewardedAd != null ? rewardedAd.getResponseInfo() : null);
    }

    @Nullable
    public final RewardedAd getReward() {
        return this.reward;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean((this.reward == null || isExpired()) ? false : true);
    }

    @Override // com.cms.ad.sdk.api.reward.RewardAd
    public void setEarnedRewardCallback(@NotNull EarnedRewardCallback earnedRewardCallback) {
        earnedRewardCallback.getClass();
        this.mEarnedRewardCallback = earnedRewardCallback;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this.onPaidEventListener = onPaidEventListener;
    }

    public final void setReward(@Nullable RewardedAd rewardedAd) {
        this.reward = rewardedAd;
    }

    @Override // com.cms.ad.sdk.api.reward.RewardAd
    public void setRewardAdCallback(@NotNull RewardAdCallback rewardAdCallback) {
        rewardAdCallback.getClass();
        this.mRewardAdCallback = rewardAdCallback;
    }

    @Override // com.cms.ad.sdk.api.reward.RewardAd
    @Nullable
    public Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        initPointInfo(getAdUnitState());
        if (activity.isFinishing() || activity.isDestroyed()) {
            return Unit.a;
        }
        RewardedAd rewardedAd = this.reward;
        if (rewardedAd != null) {
            rewardedAd.show(activity, new zc(this, 2));
        }
        return Unit.a;
    }
}
