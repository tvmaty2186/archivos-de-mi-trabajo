package com.cms.ad.sdk.strategy.metas2s;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.cms.ad.sdk.api.banner.BannerAd;
import com.cms.ad.sdk.api.banner.BannerAdCallback;
import com.cms.ad.sdk.request.AdUnitState;
import com.facebook.ads.AdView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ6\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fH\u0016J\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\u0017J\u000e\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u0017H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sBanner;", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sBaseAd;", "Lcom/cms/ad/sdk/api/banner/BannerAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "creative", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "metaAd", "Lcom/facebook/ads/AdView;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;Lcom/facebook/ads/AdView;)V", "callback", "Lcom/cms/ad/sdk/api/banner/BannerAdCallback;", "getAdView", "Landroid/view/View;", "activity", "Landroid/app/Activity;", "bookId", "", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBannerAdCallback", "", "bannerAdCallback", "onDisplayed", "onClicked", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destroy", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetaS2sBanner extends MetaS2sBaseAd implements BannerAd {

    @Nullable
    private BannerAdCallback callback;

    @Nullable
    private AdView metaAd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaS2sBanner(@NotNull AdUnitState adUnitState, @NotNull MetaS2sCreative metaS2sCreative, @Nullable AdView adView) {
        super(adUnitState, metaS2sCreative);
        adUnitState.getClass();
        metaS2sCreative.getClass();
        this.metaAd = adView;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        AdView adView = this.metaAd;
        if (adView != null) {
            adView.destroy();
        }
        this.metaAd = null;
        this.callback = null;
    }

    @Override // com.cms.ad.sdk.api.banner.BannerAd
    @Nullable
    public Object getAdView(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super View> continuation) {
        ViewParent parent;
        initPointInfo(getAdUnitState());
        AdView adView = this.metaAd;
        if (adView != null && (parent = adView.getParent()) != null) {
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.metaAd);
            }
        }
        return this.metaAd;
    }

    @Override // com.cms.ad.sdk.strategy.metas2s.MetaS2sBaseAd, com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        AdView adView = this.metaAd;
        return (adView == null || adView.isAdInvalidated()) ? Boxing.boxBoolean(false) : super.isReady(continuation);
    }

    public final void onClicked() {
        BannerAdCallback bannerAdCallback = this.callback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onClick();
        }
    }

    public final void onDisplayed() {
        notifyPaidOnce();
        BannerAdCallback bannerAdCallback = this.callback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onShowSuccess();
        }
    }

    @Override // com.cms.ad.sdk.api.banner.BannerAd
    public void setBannerAdCallback(@NotNull BannerAdCallback bannerAdCallback) {
        bannerAdCallback.getClass();
        this.callback = bannerAdCallback;
    }
}
