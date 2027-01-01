package com.cms.ad.sdk.strategy.metas2s;

import android.app.Activity;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.interstitial.InterstitialAdCallback;
import com.cms.ad.sdk.request.AdUnitState;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ4\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\fH\u0016J\u0006\u0010\u0018\u001a\u00020\u000eJ\u0006\u0010\u0019\u001a\u00020\u000eJ\u0006\u0010\u001a\u001a\u00020\u000eJ\u000e\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u000eH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sInterstitial;", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sBaseAd;", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "creative", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "metaAd", "Lcom/facebook/ads/InterstitialAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;Lcom/facebook/ads/InterstitialAd;)V", "callback", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAdCallback;", "show", "", "activity", "Landroid/app/Activity;", "bookId", "", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInterstitialAdCallback", "interstitialAdCallback", "onDisplayed", "onDismissed", "onClicked", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destroy", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetaS2sInterstitial extends MetaS2sBaseAd implements InterstitialAd {

    @Nullable
    private InterstitialAdCallback callback;

    @Nullable
    private com.facebook.ads.InterstitialAd metaAd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaS2sInterstitial(@NotNull AdUnitState adUnitState, @NotNull MetaS2sCreative metaS2sCreative, @Nullable com.facebook.ads.InterstitialAd interstitialAd) {
        super(adUnitState, metaS2sCreative);
        adUnitState.getClass();
        metaS2sCreative.getClass();
        this.metaAd = interstitialAd;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        com.facebook.ads.InterstitialAd interstitialAd = this.metaAd;
        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
        this.metaAd = null;
        this.callback = null;
    }

    @Override // com.cms.ad.sdk.strategy.metas2s.MetaS2sBaseAd, com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        com.facebook.ads.InterstitialAd interstitialAd;
        com.facebook.ads.InterstitialAd interstitialAd2 = this.metaAd;
        return (interstitialAd2 == null || !interstitialAd2.isAdLoaded() || (interstitialAd = this.metaAd) == null || interstitialAd.isAdInvalidated()) ? Boxing.boxBoolean(false) : super.isReady(continuation);
    }

    public final void onClicked() {
        InterstitialAdCallback interstitialAdCallback = this.callback;
        if (interstitialAdCallback != null) {
            interstitialAdCallback.onClick();
        }
    }

    public final void onDismissed() {
        InterstitialAdCallback interstitialAdCallback = this.callback;
        if (interstitialAdCallback != null) {
            interstitialAdCallback.onClose();
        }
        this.metaAd = null;
    }

    public final void onDisplayed() {
        notifyPaidOnce();
        InterstitialAdCallback interstitialAdCallback = this.callback;
        if (interstitialAdCallback != null) {
            interstitialAdCallback.onShowSuccess();
        }
    }

    @Override // com.cms.ad.sdk.api.interstitial.InterstitialAd
    public void setInterstitialAdCallback(@NotNull InterstitialAdCallback interstitialAdCallback) {
        interstitialAdCallback.getClass();
        this.callback = interstitialAdCallback;
    }

    @Override // com.cms.ad.sdk.api.interstitial.InterstitialAd
    @Nullable
    public Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        com.facebook.ads.InterstitialAd interstitialAd;
        com.facebook.ads.InterstitialAd interstitialAd2;
        InterstitialAdCallback interstitialAdCallback;
        initPointInfo(getAdUnitState());
        if (activity.isFinishing() || activity.isDestroyed() || (interstitialAd = this.metaAd) == null || !interstitialAd.isAdLoaded() || ((interstitialAd2 = this.metaAd) != null && interstitialAd2.isAdInvalidated())) {
            InterstitialAdCallback interstitialAdCallback2 = this.callback;
            if (interstitialAdCallback2 != null) {
                interstitialAdCallback2.onShowFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            }
            return Unit.a;
        }
        com.facebook.ads.InterstitialAd interstitialAd3 = this.metaAd;
        if ((interstitialAd3 == null || !interstitialAd3.show()) && (interstitialAdCallback = this.callback) != null) {
            interstitialAdCallback.onShowFail(AdError.INSTANCE.create(Const.ErrorType.META_S2S_SHOW_FAIL));
        }
        return Unit.a;
    }
}
