package com.cms.ad.sdk.strategy.admob;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.ad.TriggerAction;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.nativeAd.NativeAdBinder;
import com.cms.ad.sdk.api.nativeAd.NativeAdCallback;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.request.AdUnitState;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAdView;
import defpackage.g9b;
import defpackage.jl5;
import defpackage.yz0;
import defpackage.zc;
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
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJD\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00102\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100#H\u0096@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010&\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010'\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010)\u001a\u0004\u0018\u00010*H\u0016J\n\u0010+\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010,\u001a\u00020-H\u0016J\n\u0010.\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010/\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u00100\u001a\u00020\u0010H\u0016J\b\u00101\u001a\u00020\u001aH\u0016J\b\u00102\u001a\u00020\u0010H\u0016J\u0010\u00103\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\n\u00104\u001a\u0004\u0018\u000105H\u0016J\u000e\u00106\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u00107J\u0006\u00108\u001a\u00020\u001aJ\u000e\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u00020\u001aJ\u0006\u0010=\u001a\u00020\u001aJ\b\u0010>\u001a\u00020-H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/AdMobNative;", "Lcom/cms/ad/sdk/strategy/admob/AdMobBase;", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "nativeAd", "Lcom/google/android/gms/ads/nativead/NativeAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/google/android/gms/ads/nativead/NativeAd;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getNativeAd", "()Lcom/google/android/gms/ads/nativead/NativeAd;", "setNativeAd", "(Lcom/google/android/gms/ads/nativead/NativeAd;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "nativeAdCallback", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdCallback;", "isShow", "", "registerView", "", "activity", "Landroid/app/Activity;", "container", "Landroid/view/ViewGroup;", "nativeAdBinder", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;", "bookId", "mapForPoint", "", "(Landroid/app/Activity;Landroid/view/ViewGroup;Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setNativeAdCallback", "getTitle", "getBody", "callToAction", "getIcon", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd$Image;", "getStore", "getStarRating", "", "getAdvertiser", "getPrice", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "isReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onShowListener", "onShowFail", "adError", "Lcom/cms/ad/sdk/api/AdError;", "onClick", "onClose", "getEcpm", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdMobNative extends AdMobBase implements NativeAd {

    @NotNull
    private final String TAG;

    @NotNull
    private final AdUnitState adUnitState;
    private boolean isShow;

    @Nullable
    private com.google.android.gms.ads.nativead.NativeAd nativeAd;

    @Nullable
    private NativeAdCallback nativeAdCallback;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMobNative(@NotNull AdUnitState adUnitState, @Nullable com.google.android.gms.ads.nativead.NativeAd nativeAd) {
        super(adUnitState);
        adUnitState.getClass();
        this.adUnitState = adUnitState;
        this.nativeAd = nativeAd;
        this.TAG = "AdMobNative";
        initPointInfo(getAdUnitState());
        com.google.android.gms.ads.nativead.NativeAd nativeAd2 = this.nativeAd;
        if (nativeAd2 != null) {
            nativeAd2.setOnPaidEventListener(new zc(this, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(AdMobNative adMobNative, AdValue adValue) {
        adValue.getClass();
        TriggerAction triggerAction = adMobNative.getTriggerAction();
        if (triggerAction != null) {
            triggerAction.action(ReportManager.KEY_ACTION_ON_PAID_EVENT, adValue, adMobNative.getAdUnitState());
        }
        OnPaidEventListener onPaidEventListener = adMobNative.onPaidEventListener;
        if (onPaidEventListener != null) {
            onPaidEventListener.onPaidEvent(adMobNative.getAdValue(adValue));
        }
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String callToAction() {
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            return nativeAd.getCallToAction();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            nativeAd.destroy();
        }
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

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getAdvertiser() {
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            return nativeAd.getAdvertiser();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getBody() {
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            return nativeAd.getBody();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public double getEcpm() {
        TriggerAction triggerAction = getTriggerAction();
        if (triggerAction != null) {
            com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
            triggerAction.action(ReportManager.KEY_ACTION_GET_ECPM, nativeAd != null ? nativeAd.getResponseInfo() : null, getAdUnitState());
        }
        com.google.android.gms.ads.nativead.NativeAd nativeAd2 = this.nativeAd;
        return getAdmobEcpm(nativeAd2 != null ? nativeAd2.getResponseInfo() : null);
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public NativeAd.Image getIcon() {
        final com.google.android.gms.ads.nativead.NativeAd.Image icon;
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        if (nativeAd == null || (icon = nativeAd.getIcon()) == null) {
            return null;
        }
        return new NativeAd.Image() { // from class: com.cms.ad.sdk.strategy.admob.AdMobNative.getIcon.1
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

    @Nullable
    public final com.google.android.gms.ads.nativead.NativeAd getNativeAd() {
        return this.nativeAd;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        return "";
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getPrice() {
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            return nativeAd.getPrice();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public ResponseInfo getResponseInfo() {
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        return getAdmobResponseInfo(nativeAd != null ? nativeAd.getResponseInfo() : null);
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    public double getStarRating() {
        Double starRating;
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        if (nativeAd == null || (starRating = nativeAd.getStarRating()) == null) {
            return 0.0d;
        }
        return starRating.doubleValue();
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getStore() {
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            return nativeAd.getStore();
        }
        return null;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getTitle() {
        com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            return nativeAd.getHeadline();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        boolean z;
        com.google.android.gms.ads.nativead.NativeAd nativeAd;
        String body;
        String headline;
        String callToAction;
        com.google.android.gms.ads.nativead.NativeAd nativeAd2 = this.nativeAd;
        if ((nativeAd2 != null ? nativeAd2.getImages() : null) != null) {
            z = true;
        } else {
            com.google.android.gms.ads.nativead.NativeAd nativeAd3 = this.nativeAd;
            if ((nativeAd3 != null ? nativeAd3.getIcon() : null) != null) {
                z = true;
            } else {
                z = false;
            }
        }
        com.google.android.gms.ads.nativead.NativeAd nativeAd4 = this.nativeAd;
        boolean z2 = (nativeAd4 == null || (callToAction = nativeAd4.getCallToAction()) == null || callToAction.length() <= 0) ? false : true;
        com.google.android.gms.ads.nativead.NativeAd nativeAd5 = this.nativeAd;
        boolean z3 = ((nativeAd5 == null || (headline = nativeAd5.getHeadline()) == null || headline.length() <= 0) && ((nativeAd = this.nativeAd) == null || (body = nativeAd.getBody()) == null || body.length() <= 0)) ? false : true;
        Logger.Companion companion = Logger.INSTANCE;
        String str = this.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "isReady 当前信息流广告对象为 nativeAd=", sb);
            sbK.append(this.nativeAd);
            sbK.append("  nativeAd?.images=");
            com.google.android.gms.ads.nativead.NativeAd nativeAd6 = this.nativeAd;
            sbK.append(nativeAd6 != null ? nativeAd6.getImages() : null);
            sbK.append("  nativeAd?.icon=");
            com.google.android.gms.ads.nativead.NativeAd nativeAd7 = this.nativeAd;
            sbK.append(nativeAd7 != null ? nativeAd7.getIcon() : null);
            sbK.append(" nativeAd?.callToAction=");
            com.google.android.gms.ads.nativead.NativeAd nativeAd8 = this.nativeAd;
            sbK.append(nativeAd8 != null ? nativeAd8.getCallToAction() : null);
            sbK.append("  nativeAd?.headline=");
            com.google.android.gms.ads.nativead.NativeAd nativeAd9 = this.nativeAd;
            sbK.append(nativeAd9 != null ? nativeAd9.getHeadline() : null);
            sbK.append("  nativeAd?.body=");
            com.google.android.gms.ads.nativead.NativeAd nativeAd10 = this.nativeAd;
            sbK.append(nativeAd10 != null ? nativeAd10.getBody() : null);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        if (!z) {
            return Boxing.boxBoolean(false);
        }
        if (!z3 && !z2) {
            return Boxing.boxBoolean(false);
        }
        if (this.isShow) {
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean((this.nativeAd == null || isExpired()) ? false : true);
    }

    public final void onClick() {
        NativeAdCallback nativeAdCallback = this.nativeAdCallback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onClick();
        }
    }

    public final void onClose() {
        NativeAdCallback nativeAdCallback = this.nativeAdCallback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onClose();
        }
    }

    public final void onShowFail(@NotNull AdError adError) {
        adError.getClass();
        NativeAdCallback nativeAdCallback = this.nativeAdCallback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onShowFail(adError);
        }
    }

    public final void onShowListener() {
        this.isShow = true;
        NativeAdCallback nativeAdCallback = this.nativeAdCallback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onShowSuccess();
        }
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public Object registerView(@NotNull Activity activity, @NotNull ViewGroup viewGroup, @NotNull NativeAdBinder nativeAdBinder, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        MediaContent mediaContent;
        initPointInfo(getAdUnitState());
        Logger.Companion companion = Logger.INSTANCE;
        String str2 = this.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str2);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "registerView 当前信息流广告对象为 nativeAd=", sb);
            sbK.append(this.nativeAd);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        NativeAdView nativeAdView = new NativeAdView(activity);
        List listN = a.n(new g9b(viewGroup));
        if (!listN.isEmpty()) {
            View view = (View) listN.get(0);
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                parent.getClass();
                ((ViewGroup) parent).removeAllViews();
            }
            nativeAdView.addView(view);
            Integer mediaContainerViewGroupId = nativeAdBinder.getMediaContainerViewGroupId();
            if (mediaContainerViewGroupId != null) {
                ViewGroup viewGroup2 = (ViewGroup) nativeAdView.findViewById(mediaContainerViewGroupId.intValue());
                MediaView mediaView = new MediaView(activity);
                com.google.android.gms.ads.nativead.NativeAd nativeAd = this.nativeAd;
                if (nativeAd != null && (mediaContent = nativeAd.getMediaContent()) != null) {
                    mediaView.setMediaContent(mediaContent);
                }
                nativeAdView.setMediaView(mediaView);
                viewGroup2.removeAllViews();
                viewGroup2.addView(mediaView);
            }
            Integer callToActionButtonId = nativeAdBinder.getCallToActionButtonId();
            if (callToActionButtonId != null) {
                nativeAdView.setCallToActionView(nativeAdView.findViewById(callToActionButtonId.intValue()));
            }
            if (nativeAdView.getParent() != null) {
                ViewParent parent2 = nativeAdView.getParent();
                parent2.getClass();
                ((ViewGroup) parent2).removeAllViews();
            }
            com.google.android.gms.ads.nativead.NativeAd nativeAd2 = this.nativeAd;
            if (nativeAd2 != null) {
                nativeAdView.setNativeAd(nativeAd2);
            }
            viewGroup.removeAllViews();
            viewGroup.addView(nativeAdView);
        }
        return Unit.a;
    }

    public final void setNativeAd(@Nullable com.google.android.gms.ads.nativead.NativeAd nativeAd) {
        this.nativeAd = nativeAd;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    public void setNativeAdCallback(@NotNull NativeAdCallback nativeAdCallback) {
        nativeAdCallback.getClass();
        this.nativeAdCallback = nativeAdCallback;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this.onPaidEventListener = onPaidEventListener;
    }
}
