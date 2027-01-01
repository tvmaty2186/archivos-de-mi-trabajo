package com.cms.ad.sdk.strategy.max;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.nativeAd.NativeAdBinder;
import com.cms.ad.sdk.api.nativeAd.NativeAdCallback;
import com.cms.ad.sdk.request.AdUnitState;
import defpackage.g9b;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.sequences.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001f\u001a\u00020\u0016H\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0016H\u0016J\u0010\u0010#\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u000e\u0010$\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010%J\u000e\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\bJ\u0006\u0010(\u001a\u00020!J\u0006\u0010)\u001a\u00020!J\u0006\u0010*\u001a\u00020!J\u000e\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020-JD\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u00162\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001607H\u0096@¢\u0006\u0002\u00108J \u00109\u001a\u00020:2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0002J\u0010\u0010;\u001a\u00020!2\u0006\u0010<\u001a\u00020\u001aH\u0016J\n\u0010=\u001a\u0004\u0018\u00010\u0016H\u0016J\n\u0010>\u001a\u0004\u0018\u00010\u0016H\u0016J\n\u0010?\u001a\u0004\u0018\u00010\u0016H\u0016J\n\u0010@\u001a\u0004\u0018\u00010AH\u0016J\n\u0010B\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010C\u001a\u00020DH\u0016J\n\u0010E\u001a\u0004\u0018\u00010\u0016H\u0016J\n\u0010F\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010G\u001a\u00020DH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/cms/ad/sdk/strategy/max/MaxNative;", "Lcom/cms/ad/sdk/strategy/max/MaxBase;", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "adLoader", "Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;", "adMax", "Lcom/applovin/mediation/MaxAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;Lcom/applovin/mediation/MaxAd;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getAdLoader", "()Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;", "setAdLoader", "(Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;)V", "getAdMax", "()Lcom/applovin/mediation/MaxAd;", "setAdMax", "(Lcom/applovin/mediation/MaxAd;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "mNativeAdCallback", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdCallback;", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "isShow", "", "getAdUnitId", "destroy", "", "getPlaceId", "setOnPaidEventListener", "isReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onRevenue", "maxAd", "onAdDisplayed", "onClose", "onClick", "onShowFail", "error", "Lcom/cms/ad/sdk/api/AdError;", "registerView", "activity", "Landroid/app/Activity;", "container", "Landroid/view/ViewGroup;", "nativeAdBinder", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;", "bookId", "mapForPoint", "", "(Landroid/app/Activity;Landroid/view/ViewGroup;Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createNativeAdView", "Lcom/applovin/mediation/nativeAds/MaxNativeAdView;", "setNativeAdCallback", "nativeAdCallback", "getTitle", "getBody", "callToAction", "getIcon", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd$Image;", "getStore", "getStarRating", "", "getAdvertiser", "getPrice", "getEcpm", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaxNative extends MaxBase implements NativeAd {

    @NotNull
    private final String TAG;

    @NotNull
    private MaxNativeAdLoader adLoader;

    @NotNull
    private MaxAd adMax;

    @NotNull
    private final AdUnitState adUnitState;
    private boolean isShow;

    @Nullable
    private NativeAdCallback mNativeAdCallback;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxNative(@NotNull AdUnitState adUnitState, @NotNull MaxNativeAdLoader maxNativeAdLoader, @NotNull MaxAd maxAd) {
        super(adUnitState, maxAd);
        adUnitState.getClass();
        maxNativeAdLoader.getClass();
        maxAd.getClass();
        this.adUnitState = adUnitState;
        this.adLoader = maxNativeAdLoader;
        this.adMax = maxAd;
        this.TAG = "MaxNative";
        initPointInfo(getAdUnitState());
    }

    private final MaxNativeAdView createNativeAdView(Activity activity, ViewGroup container, NativeAdBinder nativeAdBinder) {
        MaxNativeAdViewBinder.Builder builder = new MaxNativeAdViewBinder.Builder(container);
        Integer titleTextViewId = nativeAdBinder.getTitleTextViewId();
        if (titleTextViewId != null) {
            builder.setTitleTextViewId(titleTextViewId.intValue());
        }
        Integer bodyTextViewId = nativeAdBinder.getBodyTextViewId();
        if (bodyTextViewId != null) {
            builder.setBodyTextViewId(bodyTextViewId.intValue());
        }
        Integer advertiserTextViewId = nativeAdBinder.getAdvertiserTextViewId();
        if (advertiserTextViewId != null) {
            builder.setAdvertiserTextViewId(advertiserTextViewId.intValue());
        }
        Integer iconImageViewId = nativeAdBinder.getIconImageViewId();
        if (iconImageViewId != null) {
            builder.setIconImageViewId(iconImageViewId.intValue());
        }
        Integer callToActionButtonId = nativeAdBinder.getCallToActionButtonId();
        if (callToActionButtonId != null) {
            builder.setCallToActionButtonId(callToActionButtonId.intValue());
        }
        Integer mediaContainerViewGroupId = nativeAdBinder.getMediaContainerViewGroupId();
        if (mediaContainerViewGroupId != null) {
            builder.setMediaContentViewGroupId(mediaContainerViewGroupId.intValue());
        }
        return new MaxNativeAdView(builder.build(), activity);
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String callToAction() {
        MaxNativeAd nativeAd = this.adMax.getNativeAd();
        if (nativeAd != null) {
            return nativeAd.getCallToAction();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        this.adLoader.destroy(this.adMax);
        this.mNativeAdCallback = null;
        this.onPaidEventListener = null;
    }

    @NotNull
    public final MaxNativeAdLoader getAdLoader() {
        return this.adLoader;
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

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getAdvertiser() {
        MaxNativeAd nativeAd = this.adMax.getNativeAd();
        if (nativeAd != null) {
            return nativeAd.getAdvertiser();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getBody() {
        MaxNativeAd nativeAd = this.adMax.getNativeAd();
        if (nativeAd != null) {
            return nativeAd.getBody();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public double getEcpm() {
        return this.adMax.getRevenue();
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public NativeAd.Image getIcon() {
        MaxNativeAd nativeAd = this.adMax.getNativeAd();
        final MaxNativeAd.MaxNativeAdImage icon = nativeAd != null ? nativeAd.getIcon() : null;
        if (icon != null) {
            return new NativeAd.Image() { // from class: com.cms.ad.sdk.strategy.max.MaxNative$getIcon$1$1
                @Override // com.cms.ad.sdk.api.nativeAd.NativeAd.Image
                public Drawable getDrawable() {
                    return icon.getDrawable();
                }

                @Override // com.cms.ad.sdk.api.nativeAd.NativeAd.Image
                public String getUrl() {
                    return String.valueOf(icon.getUri());
                }
            };
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        return "";
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getPrice() {
        return null;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    public double getStarRating() {
        Double starRating;
        MaxNativeAd nativeAd = this.adMax.getNativeAd();
        if (nativeAd == null || (starRating = nativeAd.getStarRating()) == null) {
            return 0.0d;
        }
        return starRating.doubleValue();
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getStore() {
        return "";
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getTitle() {
        MaxNativeAd nativeAd = this.adMax.getNativeAd();
        if (nativeAd != null) {
            return nativeAd.getTitle();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        boolean z = false;
        if (this.isShow) {
            return Boxing.boxBoolean(false);
        }
        MaxNativeAd nativeAd = getMaxAd().getNativeAd();
        if (nativeAd != null && !nativeAd.isExpired() && !isExpired()) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public final void onAdDisplayed() {
        this.isShow = true;
        NativeAdCallback nativeAdCallback = this.mNativeAdCallback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onShowSuccess();
        }
    }

    public final void onClick() {
        NativeAdCallback nativeAdCallback = this.mNativeAdCallback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onClick();
        }
    }

    public final void onClose() {
        NativeAdCallback nativeAdCallback = this.mNativeAdCallback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onClose();
        }
    }

    public final void onRevenue(@NotNull MaxAd maxAd) {
        maxAd.getClass();
        OnPaidEventListener onPaidEventListener = this.onPaidEventListener;
        if (onPaidEventListener != null) {
            onPaidEventListener.onPaidEvent(getAdValue());
        }
    }

    public final void onShowFail(@NotNull AdError error) {
        error.getClass();
        NativeAdCallback nativeAdCallback = this.mNativeAdCallback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onShowFail(error);
        }
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public Object registerView(@NotNull Activity activity, @NotNull ViewGroup viewGroup, @NotNull NativeAdBinder nativeAdBinder, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        initPointInfo(getAdUnitState());
        List listN = a.n(new g9b(viewGroup));
        if (!listN.isEmpty()) {
            View view = (View) listN.get(0);
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                parent.getClass();
                ((ViewGroup) parent).removeAllViews();
            }
            MaxNativeAdView maxNativeAdViewCreateNativeAdView = createNativeAdView(activity, (ViewGroup) view, nativeAdBinder);
            this.adLoader.render(maxNativeAdViewCreateNativeAdView, this.adMax);
            viewGroup.removeAllViews();
            viewGroup.addView(maxNativeAdViewCreateNativeAdView);
        }
        return Unit.a;
    }

    public final void setAdLoader(@NotNull MaxNativeAdLoader maxNativeAdLoader) {
        maxNativeAdLoader.getClass();
        this.adLoader = maxNativeAdLoader;
    }

    public final void setAdMax(@NotNull MaxAd maxAd) {
        maxAd.getClass();
        this.adMax = maxAd;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    public void setNativeAdCallback(@NotNull NativeAdCallback nativeAdCallback) {
        nativeAdCallback.getClass();
        this.mNativeAdCallback = nativeAdCallback;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this.onPaidEventListener = onPaidEventListener;
    }
}
