package com.cms.ad.sdk.strategy.metas2s;

import android.app.Activity;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.reward.EarnedRewardCallback;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.reward.RewardAdCallback;
import com.cms.ad.sdk.api.reward.RewardItem;
import com.cms.ad.sdk.request.AdUnitState;
import com.facebook.ads.RewardedVideoAd;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0006\u0010\u001a\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u0010J\u0006\u0010\u001d\u001a\u00020\u0010J\u000e\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\u0010H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sReward;", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sBaseAd;", "Lcom/cms/ad/sdk/api/reward/RewardAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "creative", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "metaAd", "Lcom/facebook/ads/RewardedVideoAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;Lcom/facebook/ads/RewardedVideoAd;)V", "rewardAdCallback", "Lcom/cms/ad/sdk/api/reward/RewardAdCallback;", "earnedRewardCallback", "Lcom/cms/ad/sdk/api/reward/EarnedRewardCallback;", "show", "", "activity", "Landroid/app/Activity;", "bookId", "", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setRewardAdCallback", "setEarnedRewardCallback", "onDisplayed", "onClosed", "onClicked", "onRewardedVideoCompleted", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destroy", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetaS2sReward extends MetaS2sBaseAd implements RewardAd {

    @Nullable
    private EarnedRewardCallback earnedRewardCallback;

    @Nullable
    private RewardedVideoAd metaAd;

    @Nullable
    private RewardAdCallback rewardAdCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaS2sReward(@NotNull AdUnitState adUnitState, @NotNull MetaS2sCreative metaS2sCreative, @Nullable RewardedVideoAd rewardedVideoAd) {
        super(adUnitState, metaS2sCreative);
        adUnitState.getClass();
        metaS2sCreative.getClass();
        this.metaAd = rewardedVideoAd;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        RewardedVideoAd rewardedVideoAd = this.metaAd;
        if (rewardedVideoAd != null) {
            rewardedVideoAd.destroy();
        }
        this.metaAd = null;
        this.rewardAdCallback = null;
        this.earnedRewardCallback = null;
    }

    @Override // com.cms.ad.sdk.strategy.metas2s.MetaS2sBaseAd, com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        RewardedVideoAd rewardedVideoAd;
        RewardedVideoAd rewardedVideoAd2 = this.metaAd;
        return (rewardedVideoAd2 == null || !rewardedVideoAd2.isAdLoaded() || (rewardedVideoAd = this.metaAd) == null || rewardedVideoAd.isAdInvalidated()) ? Boxing.boxBoolean(false) : super.isReady(continuation);
    }

    public final void onClicked() {
        RewardAdCallback rewardAdCallback = this.rewardAdCallback;
        if (rewardAdCallback != null) {
            rewardAdCallback.onClick();
        }
    }

    public final void onClosed() {
        RewardAdCallback rewardAdCallback = this.rewardAdCallback;
        if (rewardAdCallback != null) {
            rewardAdCallback.onClose();
        }
        this.metaAd = null;
    }

    public final void onDisplayed() {
        notifyPaidOnce();
        RewardAdCallback rewardAdCallback = this.rewardAdCallback;
        if (rewardAdCallback != null) {
            rewardAdCallback.onShowSuccess();
        }
    }

    public final void onRewardedVideoCompleted() {
        EarnedRewardCallback earnedRewardCallback = this.earnedRewardCallback;
        if (earnedRewardCallback != null) {
            earnedRewardCallback.onEarnedReward(new RewardItem() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sReward.onRewardedVideoCompleted.1
                @Override // com.cms.ad.sdk.api.reward.RewardItem
                public int getAmount() {
                    return 1;
                }

                @Override // com.cms.ad.sdk.api.reward.RewardItem
                public String getType() {
                    return Const.META_S2S;
                }
            });
        }
    }

    @Override // com.cms.ad.sdk.api.reward.RewardAd
    public void setEarnedRewardCallback(@NotNull EarnedRewardCallback earnedRewardCallback) {
        earnedRewardCallback.getClass();
        this.earnedRewardCallback = earnedRewardCallback;
    }

    @Override // com.cms.ad.sdk.api.reward.RewardAd
    public void setRewardAdCallback(@NotNull RewardAdCallback rewardAdCallback) {
        rewardAdCallback.getClass();
        this.rewardAdCallback = rewardAdCallback;
    }

    @Override // com.cms.ad.sdk.api.reward.RewardAd
    @Nullable
    public Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        RewardedVideoAd rewardedVideoAd;
        RewardedVideoAd rewardedVideoAd2;
        initPointInfo(getAdUnitState());
        if (activity.isFinishing() || activity.isDestroyed() || (rewardedVideoAd = this.metaAd) == null || !rewardedVideoAd.isAdLoaded() || ((rewardedVideoAd2 = this.metaAd) != null && rewardedVideoAd2.isAdInvalidated())) {
            RewardAdCallback rewardAdCallback = this.rewardAdCallback;
            if (rewardAdCallback != null) {
                rewardAdCallback.onShowFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            }
            return Unit.a;
        }
        RewardedVideoAd rewardedVideoAd3 = this.metaAd;
        if (rewardedVideoAd3 == null || !rewardedVideoAd3.show()) {
            RewardAdCallback rewardAdCallback2 = this.rewardAdCallback;
            if (rewardAdCallback2 != null) {
                rewardAdCallback2.onShowFail(AdError.INSTANCE.create(Const.ErrorType.META_S2S_SHOW_FAIL));
            }
        } else {
            onDisplayed();
        }
        return Unit.a;
    }
}
