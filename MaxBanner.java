package com.cms.ad.sdk.strategy.max;

import android.app.Activity;
import android.view.View;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.ads.MaxAdView;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.banner.BannerAd;
import com.cms.ad.sdk.api.banner.BannerAdCallback;
import com.cms.ad.sdk.request.AdUnitState;
import defpackage.kw3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001b\u001a\u00020\u0014H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0016J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020$H\u0016J\u0006\u0010%\u001a\u00020\u001dJ\u0006\u0010&\u001a\u00020\u001dJ\u0006\u0010'\u001a\u00020\u001dJ\u000e\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020*J6\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u00142\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001401H\u0096@¢\u0006\u0002\u00102J\u0010\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u0018H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/cms/ad/sdk/strategy/max/MaxBanner;", "Lcom/cms/ad/sdk/strategy/max/MaxBase;", "Lcom/cms/ad/sdk/api/banner/BannerAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "ad", "Lcom/applovin/mediation/ads/MaxAdView;", "adMax", "Lcom/applovin/mediation/MaxAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/applovin/mediation/ads/MaxAdView;Lcom/applovin/mediation/MaxAd;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getAd", "()Lcom/applovin/mediation/ads/MaxAdView;", "setAd", "(Lcom/applovin/mediation/ads/MaxAdView;)V", "getAdMax", "()Lcom/applovin/mediation/MaxAd;", "TAG", "", "getTAG", "()Ljava/lang/String;", "mBannerAdCallback", "Lcom/cms/ad/sdk/api/banner/BannerAdCallback;", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "getAdUnitId", "destroy", "", "getPlaceId", "setOnPaidEventListener", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEcpm", "", "onAdDisplayed", "onClose", "onClick", "onShowFail", "error", "Lcom/cms/ad/sdk/api/AdError;", "getAdView", "Landroid/view/View;", "activity", "Landroid/app/Activity;", "bookId", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBannerAdCallback", "bannerAdCallback", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaxBanner extends MaxBase implements BannerAd {

    @NotNull
    private final String TAG;

    @Nullable
    private MaxAdView ad;

    @NotNull
    private final MaxAd adMax;

    @NotNull
    private final AdUnitState adUnitState;

    @Nullable
    private BannerAdCallback mBannerAdCallback;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxBanner(@NotNull AdUnitState adUnitState, @Nullable MaxAdView maxAdView, @NotNull MaxAd maxAd) {
        super(adUnitState, maxAd);
        adUnitState.getClass();
        maxAd.getClass();
        this.adUnitState = adUnitState;
        this.ad = maxAdView;
        this.adMax = maxAd;
        this.TAG = "MaxBanner";
        initPointInfo(getAdUnitState());
        MaxAdView maxAdView2 = this.ad;
        if (maxAdView2 != null) {
            maxAdView2.setRevenueListener(new kw3(this, 11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(MaxBanner maxBanner, MaxAd maxAd) {
        maxAd.getClass();
        OnPaidEventListener onPaidEventListener = maxBanner.onPaidEventListener;
        if (onPaidEventListener != null) {
            onPaidEventListener.onPaidEvent(maxBanner.getAdValue());
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        MaxAdView maxAdView = this.ad;
        if (maxAdView != null) {
            maxAdView.setRevenueListener(null);
        }
        MaxAdView maxAdView2 = this.ad;
        if (maxAdView2 != null) {
            maxAdView2.destroy();
        }
        this.ad = null;
        this.mBannerAdCallback = null;
        this.onPaidEventListener = null;
    }

    @Nullable
    public final MaxAdView getAd() {
        return this.ad;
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

    @Override // com.cms.ad.sdk.api.banner.BannerAd
    @Nullable
    public Object getAdView(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super View> continuation) {
        initPointInfo(getAdUnitState());
        return this.ad;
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

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean((this.ad == null || isExpired()) ? false : true);
    }

    public final void onAdDisplayed() {
        BannerAdCallback bannerAdCallback = this.mBannerAdCallback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onShowSuccess();
        }
    }

    public final void onClick() {
        BannerAdCallback bannerAdCallback = this.mBannerAdCallback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onClick();
        }
    }

    public final void onClose() {
        BannerAdCallback bannerAdCallback = this.mBannerAdCallback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onClose();
        }
        this.ad = null;
    }

    public final void onShowFail(@NotNull AdError error) {
        error.getClass();
        BannerAdCallback bannerAdCallback = this.mBannerAdCallback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onShowFail(error);
        }
    }

    public final void setAd(@Nullable MaxAdView maxAdView) {
        this.ad = maxAdView;
    }

    @Override // com.cms.ad.sdk.api.banner.BannerAd
    public void setBannerAdCallback(@NotNull BannerAdCallback bannerAdCallback) {
        bannerAdCallback.getClass();
        this.mBannerAdCallback = bannerAdCallback;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this.onPaidEventListener = onPaidEventListener;
    }
}
