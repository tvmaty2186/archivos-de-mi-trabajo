package com.cms.ad.sdk.strategy.admob;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import android.widget.ImageView;
import com.cms.ad.sdk.R;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ad.TriggerAction;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.api.splash.SplashAdCallback;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.splashfullscreen.CmsSplashFullScreenAdActivity;
import com.cms.ad.sdk.splashfullscreen.SplashFullScreenAdActivityAd;
import com.cms.ad.sdk.splashfullscreen.SplashFullScreenAdActivitySessionStore;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.yz0;
import defpackage.zc;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ4\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00112\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110#H\u0096@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010&\u001a\u00020\u0011H\u0016J\b\u0010'\u001a\u00020\u0018H\u0016J\b\u0010(\u001a\u00020\u0011H\u0016J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\n\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u000e\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J\u0018\u0010/\u001a\u00020-2\u0006\u0010\u001f\u001a\u00020 2\u0006\u00100\u001a\u00020\u0011H\u0016J\u0018\u00101\u001a\u00020\u00182\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0016J\u0006\u00103\u001a\u00020\u0018J\u0010\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u000206H\u0016J\u0006\u00107\u001a\u00020\u0018J\b\u00108\u001a\u00020\u0018H\u0016J\u0010\u00109\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u0011H\u0002J\b\u0010;\u001a\u00020<H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/AdMobSplashFullScreen;", "Lcom/cms/ad/sdk/strategy/admob/AdMobBase;", "Lcom/cms/ad/sdk/api/splash/SplashAd;", "Lcom/cms/ad/sdk/splashfullscreen/SplashFullScreenAdActivityAd;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "nativeAd", "Lcom/google/android/gms/ads/nativead/NativeAd;", "<init>", "(Lcom/cms/ad/sdk/request/AdUnitState;Lcom/google/android/gms/ads/nativead/NativeAd;)V", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "getNativeAd", "()Lcom/google/android/gms/ads/nativead/NativeAd;", "setNativeAd", "(Lcom/google/android/gms/ads/nativead/NativeAd;)V", "tag", "", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "splashAdCallback", "Lcom/cms/ad/sdk/api/splash/SplashAdCallback;", "onVideoCompletedListener", "Lkotlin/Function0;", "", "activeSessionId", "showSuccessReported", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closeReported", "showFailReported", "show", "activity", "Landroid/app/Activity;", "bookId", "mapForPoint", "", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSplashAdCallback", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bind", "sessionId", "setOnVideoCompletedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "onShowListener", "notifyShowFail", "adError", "Lcom/cms/ad/sdk/api/AdError;", "onClick", "notifyClose", "logNativeAdDetails", "stage", "getEcpm", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdMobSplashFullScreen extends AdMobBase implements SplashAd, SplashFullScreenAdActivityAd {

    @Nullable
    private String activeSessionId;

    @NotNull
    private final AdUnitState adUnitState;

    @NotNull
    private final AtomicBoolean closeReported;

    @Nullable
    private NativeAd nativeAd;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    @Nullable
    private Function0<Unit> onVideoCompletedListener;

    @NotNull
    private final AtomicBoolean showFailReported;

    @NotNull
    private final AtomicBoolean showSuccessReported;

    @Nullable
    private SplashAdCallback splashAdCallback;

    @NotNull
    private final String tag;

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.admob.AdMobSplashFullScreen$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.admob.AdMobSplashFullScreen", f = "AdMobSplashFullScreen.kt", i = {0, 0, 0}, l = {68}, m = "show", n = {"activity", "bookId", "mapForPoint"}, nl = {69}, s = {"L$0", "L$1", "L$2"}, v = 2)
    public static final class C06001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C06001(Continuation<? super C06001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdMobSplashFullScreen.this.show(null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMobSplashFullScreen(@NotNull AdUnitState adUnitState, @Nullable NativeAd nativeAd) {
        super(adUnitState);
        adUnitState.getClass();
        this.adUnitState = adUnitState;
        this.nativeAd = nativeAd;
        this.tag = "AdMobSplashFullScreen";
        this.showSuccessReported = new AtomicBoolean(false);
        this.closeReported = new AtomicBoolean(false);
        this.showFailReported = new AtomicBoolean(false);
        initPointInfo(getAdUnitState());
        logNativeAdDetails("init");
        NativeAd nativeAd2 = this.nativeAd;
        if (nativeAd2 != null) {
            nativeAd2.setOnPaidEventListener(new zc(this, 3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(AdMobSplashFullScreen adMobSplashFullScreen, AdValue adValue) {
        adValue.getClass();
        TriggerAction triggerAction = adMobSplashFullScreen.getTriggerAction();
        if (triggerAction != null) {
            triggerAction.action(ReportManager.KEY_ACTION_ON_PAID_EVENT, adValue, adMobSplashFullScreen.getAdUnitState());
        }
        OnPaidEventListener onPaidEventListener = adMobSplashFullScreen.onPaidEventListener;
        if (onPaidEventListener != null) {
            onPaidEventListener.onPaidEvent(adMobSplashFullScreen.getAdValue(adValue));
        }
    }

    private final void logNativeAdDetails(String stage) {
        NativeAd nativeAd = this.nativeAd;
        if (nativeAd == null) {
            Logger.Companion companion = Logger.INSTANCE;
            String str = this.tag;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str);
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("native splash detail[" + stage + "]: nativeAd=null unitId=" + getAdUnitState().getAdUnitId());
                Log.i(strH, sb.toString());
                return;
            }
            return;
        }
        MediaContent mediaContent = nativeAd.getMediaContent();
        ResponseInfo responseInfo = nativeAd.getResponseInfo();
        Logger.Companion companion2 = Logger.INSTANCE;
        String str2 = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH2 = jl5.h("CmsAdSdk_", str2);
            StringBuilder sb2 = new StringBuilder(" thread: ");
            sb2.append(Thread.currentThread().getName());
            sb2.append(' ');
            StringBuilder sb3 = new StringBuilder("native splash detail[");
            sb3.append(stage);
            sb3.append("]: unitId=");
            sb3.append(getAdUnitState().getAdUnitId());
            sb3.append(", headline=");
            String headline = nativeAd.getHeadline();
            if (headline == null) {
                headline = "";
            }
            sb3.append(headline);
            sb3.append(", body=");
            String body = nativeAd.getBody();
            if (body == null) {
                body = "";
            }
            sb3.append(body);
            sb3.append(", callToAction=");
            String callToAction = nativeAd.getCallToAction();
            if (callToAction == null) {
                callToAction = "";
            }
            sb3.append(callToAction);
            sb3.append(", advertiser=");
            String advertiser = nativeAd.getAdvertiser();
            if (advertiser == null) {
                advertiser = "";
            }
            sb3.append(advertiser);
            sb3.append(", store=");
            String store = nativeAd.getStore();
            if (store == null) {
                store = "";
            }
            sb3.append(store);
            sb3.append(", price=");
            String price = nativeAd.getPrice();
            sb3.append(price != null ? price : "");
            sb3.append(", starRating=");
            Object starRating = nativeAd.getStarRating();
            if (starRating == null) {
                starRating = "null";
            }
            sb3.append(starRating);
            sb3.append(", images=");
            List<NativeAd.Image> images = nativeAd.getImages();
            boolean z = false;
            sb3.append(images != null ? images.size() : 0);
            sb3.append(", hasIcon=");
            sb3.append(nativeAd.getIcon() != null);
            sb3.append(", hasMediaContent=");
            sb3.append(mediaContent != null);
            sb3.append(", hasVideoContent=");
            if (mediaContent != null && mediaContent.hasVideoContent()) {
                z = true;
            }
            sb3.append(z);
            sb3.append(", duration =");
            sb3.append(mediaContent != null ? Float.valueOf(mediaContent.getDuration()) : null);
            sb3.append("mediaAspectRatio=");
            sb3.append(mediaContent != null ? mediaContent.getAspectRatio() : 0.0f);
            sb3.append(", muteThisAd=");
            sb3.append(nativeAd.isCustomMuteThisAdEnabled());
            sb3.append(", responseInfo=");
            sb3.append(responseInfo);
            sb2.append(sb3.toString());
            Log.i(strH2, sb2.toString());
        }
    }

    @Override // com.cms.ad.sdk.splashfullscreen.SplashFullScreenAdActivityAd
    public boolean bind(@NotNull Activity activity, @NotNull String sessionId) {
        NativeAd nativeAd;
        VideoController videoController;
        activity.getClass();
        sessionId.getClass();
        if (!Intrinsics.b(this.activeSessionId, sessionId) || (nativeAd = this.nativeAd) == null) {
            return false;
        }
        logNativeAdDetails("bind");
        NativeAdView nativeAdView = (NativeAdView) activity.findViewById(R.id.native_ad_view);
        MediaView mediaView = (MediaView) activity.findViewById(R.id.media_view);
        nativeAdView.setMediaView(mediaView);
        mediaView.setImageScaleType(ImageView.ScaleType.FIT_CENTER);
        mediaView.setMediaContent(nativeAd.getMediaContent());
        MediaContent mediaContent = nativeAd.getMediaContent();
        if (mediaContent != null && (videoController = mediaContent.getVideoController()) != null) {
            videoController.setVideoLifecycleCallbacks(new VideoController.VideoLifecycleCallbacks() { // from class: com.cms.ad.sdk.strategy.admob.AdMobSplashFullScreen.bind.1
                @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
                public void onVideoEnd() {
                    super.onVideoEnd();
                    Logger.Companion companion = Logger.INSTANCE;
                    String str = AdMobSplashFullScreen.this.tag;
                    AdMobSplashFullScreen adMobSplashFullScreen = AdMobSplashFullScreen.this;
                    if (AdSdkCoreKt.getDebugLog()) {
                        String strH = jl5.h("CmsAdSdk_", str);
                        StringBuilder sb = new StringBuilder(" thread: ");
                        StringBuilder sbK = yz0.k(' ', "native splash video completed unitId=", sb);
                        sbK.append(adMobSplashFullScreen.getAdUnitState().getAdUnitId());
                        sb.append(sbK.toString());
                        Log.i(strH, sb.toString());
                    }
                    Function0 function0 = AdMobSplashFullScreen.this.onVideoCompletedListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        try {
            nativeAdView.setNativeAd(nativeAd);
            return true;
        } catch (Exception e) {
            Logger.Companion companion = Logger.INSTANCE;
            String str = this.tag;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str);
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "bind splash full screen native ad fail: ", sb);
                sbK.append(e.getMessage());
                sb.append(sbK.toString());
                Log.e(strH, sb.toString());
            }
            return false;
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        String str = this.activeSessionId;
        if (str != null) {
            SplashFullScreenAdActivitySessionStore.INSTANCE.remove(str);
        }
        this.activeSessionId = null;
        NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            nativeAd.destroy();
        }
        this.nativeAd = null;
        this.splashAdCallback = null;
        this.onPaidEventListener = null;
        this.onVideoCompletedListener = null;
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
            NativeAd nativeAd = this.nativeAd;
            triggerAction.action(ReportManager.KEY_ACTION_GET_ECPM, nativeAd != null ? nativeAd.getResponseInfo() : null, getAdUnitState());
        }
        NativeAd nativeAd2 = this.nativeAd;
        return getAdmobEcpm(nativeAd2 != null ? nativeAd2.getResponseInfo() : null);
    }

    @Nullable
    public final NativeAd getNativeAd() {
        return this.nativeAd;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        return "";
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public com.cms.ad.sdk.api.ResponseInfo getResponseInfo() {
        NativeAd nativeAd = this.nativeAd;
        return getAdmobResponseInfo(nativeAd != null ? nativeAd.getResponseInfo() : null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        boolean z;
        NativeAd nativeAd;
        String body;
        String headline;
        String callToAction;
        List<NativeAd.Image> images;
        logNativeAdDetails("isReady");
        NativeAd nativeAd2 = this.nativeAd;
        if (nativeAd2 == null || (images = nativeAd2.getImages()) == null || !(!images.isEmpty())) {
            NativeAd nativeAd3 = this.nativeAd;
            if ((nativeAd3 != null ? nativeAd3.getIcon() : null) != null) {
                z = true;
            } else {
                NativeAd nativeAd4 = this.nativeAd;
                if ((nativeAd4 != null ? nativeAd4.getMediaContent() : null) != null) {
                    z = true;
                } else {
                    z = false;
                }
            }
        } else {
            z = true;
        }
        NativeAd nativeAd5 = this.nativeAd;
        boolean z2 = (nativeAd5 == null || (callToAction = nativeAd5.getCallToAction()) == null || callToAction.length() <= 0) ? false : true;
        NativeAd nativeAd6 = this.nativeAd;
        boolean z3 = ((nativeAd6 == null || (headline = nativeAd6.getHeadline()) == null || headline.length() <= 0) && ((nativeAd = this.nativeAd) == null || (body = nativeAd.getBody()) == null || body.length() <= 0)) ? false : true;
        if (!z) {
            return Boxing.boxBoolean(false);
        }
        if (!z3 && !z2) {
            return Boxing.boxBoolean(false);
        }
        if (this.showSuccessReported.get() || this.closeReported.get() || this.activeSessionId != null) {
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean((this.nativeAd == null || isExpired()) ? false : true);
    }

    @Override // com.cms.ad.sdk.splashfullscreen.SplashFullScreenAdActivityAd
    public void notifyClose() {
        SplashAdCallback splashAdCallback;
        Logger.Companion companion = Logger.INSTANCE;
        String str = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "show splash full screen notifyClose unitId=", sb);
            sbK.append(getAdUnitState().getAdUnitId());
            sbK.append(" sessionId=");
            sbK.append(this.activeSessionId);
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        if (!this.showFailReported.get() && this.closeReported.compareAndSet(false, true) && (splashAdCallback = this.splashAdCallback) != null) {
            splashAdCallback.onClose();
        }
        String str2 = this.activeSessionId;
        if (str2 != null) {
            SplashFullScreenAdActivitySessionStore.INSTANCE.remove(str2);
        }
        this.activeSessionId = null;
        NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            nativeAd.destroy();
        }
        this.nativeAd = null;
        this.onVideoCompletedListener = null;
    }

    @Override // com.cms.ad.sdk.splashfullscreen.SplashFullScreenAdActivityAd
    public void notifyShowFail(@NotNull AdError adError) {
        SplashAdCallback splashAdCallback;
        adError.getClass();
        Logger.Companion companion = Logger.INSTANCE;
        String str = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "show splash full screen notifyShowFail unitId=", sb);
            sbK.append(getAdUnitState().getAdUnitId());
            sbK.append(" sessionId=");
            sbK.append(this.activeSessionId);
            sbK.append(" error=");
            sbK.append(adError.getCode());
            sbK.append(':');
            sbK.append(adError.getMessage());
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        if (this.showFailReported.compareAndSet(false, true) && (splashAdCallback = this.splashAdCallback) != null) {
            splashAdCallback.onShowFail(adError);
        }
        String str2 = this.activeSessionId;
        if (str2 != null) {
            SplashFullScreenAdActivitySessionStore.INSTANCE.remove(str2);
        }
        this.activeSessionId = null;
    }

    public final void onClick() {
        SplashAdCallback splashAdCallback = this.splashAdCallback;
        if (splashAdCallback != null) {
            splashAdCallback.onClick();
        }
    }

    public final void onShowListener() {
        if (this.showSuccessReported.compareAndSet(false, true)) {
            Logger.Companion companion = Logger.INSTANCE;
            String str = this.tag;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str);
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "show splash full screen onShowSuccess unitId=", sb);
                sbK.append(getAdUnitState().getAdUnitId());
                sbK.append(" sessionId=");
                sbK.append(this.activeSessionId);
                sb.append(sbK.toString());
                Log.i(strH, sb.toString());
            }
            SplashAdCallback splashAdCallback = this.splashAdCallback;
            if (splashAdCallback != null) {
                splashAdCallback.onShowSuccess();
            }
        }
    }

    public final void setNativeAd(@Nullable NativeAd nativeAd) {
        this.nativeAd = nativeAd;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this.onPaidEventListener = onPaidEventListener;
    }

    @Override // com.cms.ad.sdk.splashfullscreen.SplashFullScreenAdActivityAd
    public void setOnVideoCompletedListener(@Nullable Function0<Unit> listener) {
        this.onVideoCompletedListener = listener;
    }

    @Override // com.cms.ad.sdk.api.splash.SplashAd
    public void setSplashAdCallback(@NotNull SplashAdCallback splashAdCallback) {
        splashAdCallback.getClass();
        this.splashAdCallback = splashAdCallback;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.cms.ad.sdk.api.splash.SplashAd
    @Nullable
    public Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        C06001 c06001;
        if (continuation instanceof C06001) {
            c06001 = (C06001) continuation;
            int i2 = c06001.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c06001.label = i2 - Integer.MIN_VALUE;
            } else {
                c06001 = new C06001(continuation);
            }
        } else {
            c06001 = new C06001(continuation);
        }
        Object objIsReady = c06001.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c06001.label;
        if (i3 == 0) {
            b.b(objIsReady);
            initPointInfo(getAdUnitState());
            logNativeAdDetails("show");
            Logger.Companion companion = Logger.INSTANCE;
            String str2 = this.tag;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str2);
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "show splash full screen start unitId=", sb);
                sbK.append(getAdUnitState().getAdUnitId());
                sbK.append(" activity=");
                sbK.append(activity.getClass().getSimpleName());
                sbK.append(" bookId=");
                sbK.append(str == null ? "" : str);
                sbK.append(" activeSessionId=");
                sbK.append(this.activeSessionId);
                sbK.append(" finishing=");
                sbK.append(activity.isFinishing());
                sbK.append(" destroyed=");
                sbK.append(activity.isDestroyed());
                sb.append(sbK.toString());
                Log.i(strH, sb.toString());
            }
            if (activity.isFinishing() || activity.isDestroyed()) {
                String str3 = this.tag;
                if (AdSdkCoreKt.getDebugLog()) {
                    String strH2 = jl5.h("CmsAdSdk_", str3);
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    StringBuilder sbK2 = yz0.k(' ', "show splash full screen fail because activity invalid unitId=", sb2);
                    sbK2.append(getAdUnitState().getAdUnitId());
                    sb2.append(sbK2.toString());
                    Log.i(strH2, sb2.toString());
                }
                notifyShowFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
                return Unit.a;
            }
            c06001.L$0 = activity;
            c06001.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c06001.L$2 = SpillingKt.nullOutSpilledVariable(map);
            c06001.label = 1;
            objIsReady = isReady(c06001);
            if (objIsReady == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            activity = (Activity) c06001.L$0;
            b.b(objIsReady);
        }
        if (!((Boolean) objIsReady).booleanValue()) {
            Logger.Companion companion2 = Logger.INSTANCE;
            String str4 = this.tag;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH3 = jl5.h("CmsAdSdk_", str4);
                StringBuilder sb3 = new StringBuilder(" thread: ");
                StringBuilder sbK3 = yz0.k(' ', "show splash full screen fail because isReady=false unitId=", sb3);
                sbK3.append(getAdUnitState().getAdUnitId());
                sb3.append(sbK3.toString());
                Log.i(strH3, sb3.toString());
            }
            notifyShowFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            return Unit.a;
        }
        if (this.activeSessionId != null) {
            Logger.Companion companion3 = Logger.INSTANCE;
            String str5 = this.tag;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH4 = jl5.h("CmsAdSdk_", str5);
                StringBuilder sb4 = new StringBuilder(" thread: ");
                StringBuilder sbK4 = yz0.k(' ', "show splash full screen fail because activeSessionId exists unitId=", sb4);
                sbK4.append(getAdUnitState().getAdUnitId());
                sbK4.append(" activeSessionId=");
                sbK4.append(this.activeSessionId);
                sb4.append(sbK4.toString());
                Log.i(strH4, sb4.toString());
            }
            notifyShowFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            return Unit.a;
        }
        String strRegister = SplashFullScreenAdActivitySessionStore.INSTANCE.register(this);
        this.activeSessionId = strRegister;
        Logger.Companion companion4 = Logger.INSTANCE;
        String str6 = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH5 = jl5.h("CmsAdSdk_", str6);
            StringBuilder sb5 = new StringBuilder(" thread: ");
            StringBuilder sbK5 = yz0.k(' ', "show splash full screen register session success unitId=", sb5);
            sbK5.append(getAdUnitState().getAdUnitId());
            sbK5.append(" sessionId=");
            sbK5.append(strRegister);
            sb5.append(sbK5.toString());
            Log.i(strH5, sb5.toString());
        }
        Intent intent = new Intent(activity, (Class<?>) CmsSplashFullScreenAdActivity.class);
        intent.putExtra(CmsSplashFullScreenAdActivity.EXTRA_SESSION_ID, strRegister);
        activity.startActivity(intent);
        activity.overridePendingTransition(0, 0);
        String str7 = this.tag;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH6 = jl5.h("CmsAdSdk_", str7);
            StringBuilder sb6 = new StringBuilder(" thread: ");
            StringBuilder sbK6 = yz0.k(' ', "show splash full screen startActivity success unitId=", sb6);
            sbK6.append(getAdUnitState().getAdUnitId());
            sbK6.append(" sessionId=");
            sbK6.append(strRegister);
            sb6.append(sbK6.toString());
            Log.i(strH6, sb6.toString());
        }
        return Unit.a;
    }
}
