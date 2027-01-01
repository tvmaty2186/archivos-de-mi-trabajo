package com.cms.ad.sdk.strategy.admob;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.banner.BannerAd;
import com.cms.ad.sdk.api.banner.BannerAdCallback;
import com.cms.ad.sdk.request.AdUnitState;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.BaseAdView;
import defpackage.zc;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\u000b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010 \u001a\u00020\u0010H\u0016J\b\u0010!\u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020\u0010H\u0016J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u000e\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020*H\u0016J\u0006\u0010+\u001a\u00020\u001fJ\u000e\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020.J\u0006\u0010/\u001a\u00020\u001fJ\u0006\u00100\u001a\u00020\u001fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/AdMobBanner;", "Lcom/cms/ad/sdk/strategy/admob/AdMobBase;", "Lcom/cms/ad/sdk/api/banner/BannerAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "adView", "Lcom/google/android/gms/ads/BaseAdView;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/google/android/gms/ads/BaseAdView;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getAdView", "()Lcom/google/android/gms/ads/BaseAdView;", "setAdView", "(Lcom/google/android/gms/ads/BaseAdView;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "bannerAdCallback", "Lcom/cms/ad/sdk/api/banner/BannerAdCallback;", "Landroid/view/View;", "activity", "Landroid/app/Activity;", "bookId", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBannerAdCallback", "", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEcpm", "", "onShowListener", "onShowFail", "adError", "Lcom/cms/ad/sdk/api/AdError;", "onClick", "onClose", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdMobBanner extends AdMobBase implements BannerAd {

    @NotNull
    private final String TAG;

    @NotNull
    private final AdUnitState adUnitState;

    @Nullable
    private BaseAdView adView;

    @Nullable
    private BannerAdCallback bannerAdCallback;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMobBanner(@NotNull AdUnitState adUnitState, @Nullable BaseAdView baseAdView) {
        super(adUnitState);
        adUnitState.getClass();
        this.adUnitState = adUnitState;
        this.adView = baseAdView;
        this.TAG = "AdMobBanner";
        initPointInfo(getAdUnitState());
        BaseAdView baseAdView2 = this.adView;
        if (baseAdView2 != null) {
            baseAdView2.setOnPaidEventListener(new zc(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(AdMobBanner adMobBanner, AdValue adValue) {
        adValue.getClass();
        OnPaidEventListener onPaidEventListener = adMobBanner.onPaidEventListener;
        if (onPaidEventListener != null) {
            onPaidEventListener.onPaidEvent(adMobBanner.getAdValue(adValue));
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        this.adView = null;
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

    @Override // com.cms.ad.sdk.api.banner.BannerAd
    @Nullable
    public Object getAdView(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super View> continuation) {
        ViewParent parent;
        initPointInfo(getAdUnitState());
        BaseAdView baseAdView = this.adView;
        if (baseAdView != null && (parent = baseAdView.getParent()) != null) {
            ((ViewGroup) parent).removeAllViews();
        }
        return this.adView;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public double getEcpm() {
        BaseAdView baseAdView = this.adView;
        return getAdmobEcpm(baseAdView != null ? baseAdView.getResponseInfo() : null);
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        return "";
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public ResponseInfo getResponseInfo() {
        BaseAdView baseAdView = this.adView;
        return getAdmobResponseInfo(baseAdView != null ? baseAdView.getResponseInfo() : null);
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean((this.adView == null || isExpired()) ? false : true);
    }

    public final void onClick() {
        BannerAdCallback bannerAdCallback = this.bannerAdCallback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onClick();
        }
    }

    public final void onClose() {
        BannerAdCallback bannerAdCallback = this.bannerAdCallback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onClose();
        }
    }

    public final void onShowFail(@NotNull AdError adError) {
        adError.getClass();
        BannerAdCallback bannerAdCallback = this.bannerAdCallback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onShowFail(adError);
        }
    }

    public final void onShowListener() {
        BannerAdCallback bannerAdCallback = this.bannerAdCallback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onShowSuccess();
        }
    }

    public final void setAdView(@Nullable BaseAdView baseAdView) {
        this.adView = baseAdView;
    }

    @Override // com.cms.ad.sdk.api.banner.BannerAd
    public void setBannerAdCallback(@NotNull BannerAdCallback bannerAdCallback) {
        bannerAdCallback.getClass();
        this.bannerAdCallback = bannerAdCallback;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this.onPaidEventListener = onPaidEventListener;
    }

    @Nullable
    public final BaseAdView getAdView() {
        return this.adView;
    }
}
