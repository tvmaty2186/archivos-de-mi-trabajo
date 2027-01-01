package com.cms.ad.sdk.strategy.max;

import android.app.Activity;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.api.splash.SplashAdCallback;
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
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ4\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00142\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140!H\u0096@¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0018H\u0016J\b\u0010%\u001a\u00020\u0014H\u0016J\b\u0010&\u001a\u00020\u001cH\u0016J\b\u0010'\u001a\u00020\u0014H\u0016J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010)\u001a\u00020*H\u0096@¢\u0006\u0002\u0010+J\u0006\u0010,\u001a\u00020\u001cJ\u0006\u0010-\u001a\u00020\u001cJ\u0006\u0010.\u001a\u00020\u001cJ\u000e\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u000201J\b\u00102\u001a\u000203H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/cms/ad/sdk/strategy/max/MaxSplash;", "Lcom/cms/ad/sdk/strategy/max/MaxBase;", "Lcom/cms/ad/sdk/api/splash/SplashAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "ad", "Lcom/applovin/mediation/ads/MaxAppOpenAd;", "adMax", "Lcom/applovin/mediation/MaxAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/applovin/mediation/ads/MaxAppOpenAd;Lcom/applovin/mediation/MaxAd;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getAd", "()Lcom/applovin/mediation/ads/MaxAppOpenAd;", "setAd", "(Lcom/applovin/mediation/ads/MaxAppOpenAd;)V", "getAdMax", "()Lcom/applovin/mediation/MaxAd;", "TAG", "", "getTAG", "()Ljava/lang/String;", "mSplashAdCallback", "Lcom/cms/ad/sdk/api/splash/SplashAdCallback;", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "show", "", "activity", "Landroid/app/Activity;", "bookId", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSplashAdCallback", "splashAdCallback", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAdDisplayed", "onClose", "onClick", "onShowFail", "error", "Lcom/cms/ad/sdk/api/AdError;", "getEcpm", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaxSplash extends MaxBase implements SplashAd {

    @NotNull
    private final String TAG;

    @Nullable
    private MaxAppOpenAd ad;

    @NotNull
    private final MaxAd adMax;

    @NotNull
    private final AdUnitState adUnitState;

    @Nullable
    private SplashAdCallback mSplashAdCallback;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxSplash(@NotNull AdUnitState adUnitState, @Nullable MaxAppOpenAd maxAppOpenAd, @NotNull MaxAd maxAd) {
        super(adUnitState, maxAd);
        adUnitState.getClass();
        maxAd.getClass();
        this.adUnitState = adUnitState;
        this.ad = maxAppOpenAd;
        this.adMax = maxAd;
        this.TAG = "MaxSplash";
        initPointInfo(getAdUnitState());
        MaxAppOpenAd maxAppOpenAd2 = this.ad;
        if (maxAppOpenAd2 != null) {
            maxAppOpenAd2.setRevenueListener(new kw3(this, 14));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(MaxSplash maxSplash, MaxAd maxAd) {
        maxAd.getClass();
        OnPaidEventListener onPaidEventListener = maxSplash.onPaidEventListener;
        if (onPaidEventListener != null) {
            onPaidEventListener.onPaidEvent(maxSplash.getAdValue());
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        MaxAppOpenAd maxAppOpenAd = this.ad;
        if (maxAppOpenAd != null) {
            maxAppOpenAd.setRevenueListener(null);
        }
        MaxAppOpenAd maxAppOpenAd2 = this.ad;
        if (maxAppOpenAd2 != null) {
            maxAppOpenAd2.destroy();
        }
        this.ad = null;
        this.mSplashAdCallback = null;
        this.onPaidEventListener = null;
    }

    @Nullable
    public final MaxAppOpenAd getAd() {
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
        MaxAppOpenAd maxAppOpenAd = this.ad;
        boolean z = false;
        if (maxAppOpenAd != null) {
            if ((maxAppOpenAd != null ? maxAppOpenAd.isReady() : false) && !isExpired()) {
                z = true;
            }
        }
        return Boxing.boxBoolean(z);
    }

    public final void onAdDisplayed() {
        SplashAdCallback splashAdCallback = this.mSplashAdCallback;
        if (splashAdCallback != null) {
            splashAdCallback.onShowSuccess();
        }
    }

    public final void onClick() {
        SplashAdCallback splashAdCallback = this.mSplashAdCallback;
        if (splashAdCallback != null) {
            splashAdCallback.onClick();
        }
    }

    public final void onClose() {
        SplashAdCallback splashAdCallback = this.mSplashAdCallback;
        if (splashAdCallback != null) {
            splashAdCallback.onClose();
        }
        this.ad = null;
    }

    public final void onShowFail(@NotNull AdError error) {
        error.getClass();
        SplashAdCallback splashAdCallback = this.mSplashAdCallback;
        if (splashAdCallback != null) {
            splashAdCallback.onShowFail(error);
        }
    }

    public final void setAd(@Nullable MaxAppOpenAd maxAppOpenAd) {
        this.ad = maxAppOpenAd;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this.onPaidEventListener = onPaidEventListener;
    }

    @Override // com.cms.ad.sdk.api.splash.SplashAd
    public void setSplashAdCallback(@NotNull SplashAdCallback splashAdCallback) {
        splashAdCallback.getClass();
        this.mSplashAdCallback = splashAdCallback;
    }

    @Override // com.cms.ad.sdk.api.splash.SplashAd
    @Nullable
    public Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        initPointInfo(getAdUnitState());
        if (activity.isFinishing() || activity.isDestroyed()) {
            onShowFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            return Unit.a;
        }
        try {
            MaxAppOpenAd maxAppOpenAd = this.ad;
            if (maxAppOpenAd != null) {
                maxAppOpenAd.showAd();
            }
        } catch (IllegalStateException unused) {
            onShowFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
        }
        return Unit.a;
    }
}
