package com.cms.ad.sdk.strategy.max;

import android.app.Activity;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.reward.EarnedRewardCallback;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.reward.RewardAdCallback;
import com.cms.ad.sdk.api.reward.RewardItem;
import com.cms.ad.sdk.request.AdUnitState;
import defpackage.kw3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ4\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00142\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140#H\u0096@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0018H\u0016J\u0010\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u001aH\u0016J\b\u0010)\u001a\u00020\u0014H\u0016J\b\u0010*\u001a\u00020\u001eH\u0016J\b\u0010+\u001a\u00020\u0014H\u0016J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u000e\u0010-\u001a\u00020.H\u0096@¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u00020\u001eJ\u0006\u00101\u001a\u00020\u001eJ\u0006\u00102\u001a\u00020\u001eJ\u000e\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u000205J\u000e\u00106\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u000207J\b\u00108\u001a\u000209H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/cms/ad/sdk/strategy/max/MaxReward;", "Lcom/cms/ad/sdk/strategy/max/MaxBase;", "Lcom/cms/ad/sdk/api/reward/RewardAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "reward", "Lcom/applovin/mediation/ads/MaxRewardedAd;", "adMax", "Lcom/applovin/mediation/MaxAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/applovin/mediation/ads/MaxRewardedAd;Lcom/applovin/mediation/MaxAd;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getReward", "()Lcom/applovin/mediation/ads/MaxRewardedAd;", "setReward", "(Lcom/applovin/mediation/ads/MaxRewardedAd;)V", "getAdMax", "()Lcom/applovin/mediation/MaxAd;", "TAG", "", "getTAG", "()Ljava/lang/String;", "mRewardAdCallback", "Lcom/cms/ad/sdk/api/reward/RewardAdCallback;", "mEarnedRewardCallback", "Lcom/cms/ad/sdk/api/reward/EarnedRewardCallback;", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "show", "", "activity", "Landroid/app/Activity;", "bookId", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setRewardAdCallback", "rewardAdCallback", "setEarnedRewardCallback", "earnedRewardCallback", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAdDisplayed", "onClose", "onClick", "onShowFail", "error", "Lcom/cms/ad/sdk/api/AdError;", "onReward", "Lcom/applovin/mediation/MaxReward;", "getEcpm", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaxReward extends MaxBase implements RewardAd {

    @NotNull
    private final String TAG;

    @NotNull
    private final MaxAd adMax;

    @NotNull
    private final AdUnitState adUnitState;

    @Nullable
    private EarnedRewardCallback mEarnedRewardCallback;

    @Nullable
    private RewardAdCallback mRewardAdCallback;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    @Nullable
    private MaxRewardedAd reward;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxReward(@NotNull AdUnitState adUnitState, @Nullable MaxRewardedAd maxRewardedAd, @NotNull MaxAd maxAd) {
        super(adUnitState, maxAd);
        adUnitState.getClass();
        maxAd.getClass();
        this.adUnitState = adUnitState;
        this.reward = maxRewardedAd;
        this.adMax = maxAd;
        this.TAG = "MaxReward";
        initPointInfo(getAdUnitState());
        MaxRewardedAd maxRewardedAd2 = this.reward;
        if (maxRewardedAd2 != null) {
            maxRewardedAd2.setRevenueListener(new kw3(this, 13));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(MaxReward maxReward, MaxAd maxAd) {
        maxAd.getClass();
        OnPaidEventListener onPaidEventListener = maxReward.onPaidEventListener;
        if (onPaidEventListener != null) {
            onPaidEventListener.onPaidEvent(maxReward.getAdValue());
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        MaxRewardedAd maxRewardedAd = this.reward;
        if (maxRewardedAd != null) {
            maxRewardedAd.setRevenueListener(null);
        }
        MaxRewardedAd maxRewardedAd2 = this.reward;
        if (maxRewardedAd2 != null) {
            maxRewardedAd2.destroy();
        }
        this.reward = null;
        this.mRewardAdCallback = null;
        this.mEarnedRewardCallback = null;
        this.onPaidEventListener = null;
    }

    @NotNull
    public final MaxAd getAdMax() {
        return this.adMax;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdUnitId() {
        return getAdUnitState().getAdUnitId();
    }

    @Override // com.cms.ad.sdk.strategy.max.MaxBase, com.cms.ad.sdk.strategy.StrategyBaseAd
    @NotNull
    public AdUnitState getAdUnitState() {
        return this.adUnitState;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public double getEcpm() {
        return this.adMax.getRevenue();
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        return "";
    }

    @Nullable
    public final MaxRewardedAd getReward() {
        return this.reward;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        MaxRewardedAd maxRewardedAd = this.reward;
        boolean z = false;
        if (maxRewardedAd != null) {
            if ((maxRewardedAd != null ? maxRewardedAd.isReady() : false) && !isExpired()) {
                z = true;
            }
        }
        return Boxing.boxBoolean(z);
    }

    public final void onAdDisplayed() {
        RewardAdCallback rewardAdCallback = this.mRewardAdCallback;
        if (rewardAdCallback != null) {
            rewardAdCallback.onShowSuccess();
        }
    }

    public final void onClick() {
        RewardAdCallback rewardAdCallback = this.mRewardAdCallback;
        if (rewardAdCallback != null) {
            rewardAdCallback.onClick();
        }
    }

    public final void onClose() {
        RewardAdCallback rewardAdCallback = this.mRewardAdCallback;
        if (rewardAdCallback != null) {
            rewardAdCallback.onClose();
        }
    }

    public final void onReward(@NotNull final com.applovin.mediation.MaxReward reward) {
        reward.getClass();
        EarnedRewardCallback earnedRewardCallback = this.mEarnedRewardCallback;
        if (earnedRewardCallback != null) {
            earnedRewardCallback.onEarnedReward(new RewardItem() { // from class: com.cms.ad.sdk.strategy.max.MaxReward.onReward.1
                @Override // com.cms.ad.sdk.api.reward.RewardItem
                public int getAmount() {
                    return reward.getAmount();
                }

                @Override // com.cms.ad.sdk.api.reward.RewardItem
                public String getType() {
                    String label = reward.getLabel();
                    label.getClass();
                    return label;
                }
            });
        }
    }

    public final void onShowFail(@NotNull AdError error) {
        error.getClass();
        RewardAdCallback rewardAdCallback = this.mRewardAdCallback;
        if (rewardAdCallback != null) {
            rewardAdCallback.onShowFail(error);
        }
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

    public final void setReward(@Nullable MaxRewardedAd maxRewardedAd) {
        this.reward = maxRewardedAd;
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
        try {
            MaxRewardedAd maxRewardedAd = this.reward;
            if (maxRewardedAd != null) {
                maxRewardedAd.showAd(activity);
            }
        } catch (IllegalStateException unused) {
            RewardAdCallback rewardAdCallback = this.mRewardAdCallback;
            if (rewardAdCallback != null) {
                rewardAdCallback.onShowFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            }
        }
        return Unit.a;
    }
}
