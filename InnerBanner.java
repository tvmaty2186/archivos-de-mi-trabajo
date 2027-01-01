package com.cms.ad.sdk.inner;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.banner.BannerAd;
import com.cms.ad.sdk.api.banner.BannerAdCallback;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.cms.ad.sdk.cache.AdUnitCacheManager;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.core.SubDisplayPointLifecycle;
import com.cms.ad.sdk.report.AdRevenuePriceResolver;
import com.cms.ad.sdk.report.AppsFlyer;
import com.cms.ad.sdk.report.FireBase;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.request.SubSlotState;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.cms.ad.sdk.strategy.StrategyBaseAd;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zz0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u0013J\b\u0010&\u001a\u00020\bH\u0016J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\bH\u0016J\u0010\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\n\u0010.\u001a\u0004\u0018\u00010/H\u0016J6\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002032\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0%H\u0096@¢\u0006\u0002\u00104J \u00105\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002032\u0006\u0010\u0012\u001a\u00020\bH\u0082@¢\u0006\u0002\u00106J\u0010\u00107\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u000e\u00108\u001a\u000209H\u0096@¢\u0006\u0002\u0010:J\u0016\u0010;\u001a\u0002092\u0006\u0010<\u001a\u000209H\u0096@¢\u0006\u0002\u0010=J\b\u0010>\u001a\u00020\bH\u0016J\b\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020\bH\u0016J\n\u0010B\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010C\u001a\u00020\u0004H\u0016J\n\u0010D\u001a\u0004\u0018\u00010/H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/cms/ad/sdk/inner/InnerBanner;", "Lcom/cms/ad/sdk/inner/InnerBaseAd;", "Lcom/cms/ad/sdk/api/banner/BannerAd;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "<init>", "(Lcom/cms/ad/sdk/request/AdLinkInfo;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "_bannerAd", "bannerAd", "getBannerAd", "()Lcom/cms/ad/sdk/api/banner/BannerAd;", "ensureBannerAd", "bookId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "_adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "value", "adUnitState", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "setAdUnitState", "(Lcom/cms/ad/sdk/request/AdUnitState;)V", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "_onPaidEventListener", "bannerAdCallback", "Lcom/cms/ad/sdk/api/banner/BannerAdCallback;", "_bannerAdCallback", "adValue", "Lcom/cms/ad/sdk/api/AdValue;", "mapForPoint", "", "getAdUnitId", "destroy", "", "getPlaceId", "showFail", "adError", "Lcom/cms/ad/sdk/api/AdError;", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "getAdView", "Landroid/view/View;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "realShow", "(Landroid/app/Activity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBannerAdCallback", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReadyInner", "isInnerCall", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedId", "getEcpm", "", "getAdChannel", "getStrategy", "getCmsAdLinkInfo", "getInnerResponseInfo", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InnerBanner extends InnerBaseAd implements BannerAd {

    @NotNull
    private String TAG;

    @Nullable
    private AdUnitState _adUnitState;

    @Nullable
    private BannerAd _bannerAd;

    @Nullable
    private BannerAdCallback _bannerAdCallback;

    @Nullable
    private OnPaidEventListener _onPaidEventListener;

    @NotNull
    private AdLinkInfo adLinkInfo;

    @Nullable
    private AdValue adValue;

    @Nullable
    private BannerAdCallback bannerAdCallback;

    @NotNull
    private Map<String, String> mapForPoint;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBanner$ensureBannerAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBanner", f = "InnerBanner.kt", i = {0}, l = {39}, m = "ensureBannerAd", n = {"bookId"}, nl = {40}, s = {"L$0"}, v = 2)
    public static final class C05501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05501(Continuation<? super C05501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerBanner.this.ensureBannerAd(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBanner$getAdView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBanner", f = "InnerBanner.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {166, 278, 174}, m = "getAdView", n = {"activity", "bookId", "mapForPoint", "showMap", "resolvedBookId", "activity", "bookId", "mapForPoint", "showMap", "resolvedBookId", "$i$f$suspendCancellableCoroutine", "activity", "bookId", "mapForPoint", "showMap", "resolvedBookId", "umpPassed"}, nl = {168, 288, 182}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    public static final class C05511 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C05511(Continuation<? super C05511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerBanner.this.getAdView(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBanner$isReadyInner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBanner", f = "InnerBanner.kt", i = {0, 1}, l = {224, 224}, m = "isReadyInner", n = {"isInnerCall", "isInnerCall"}, nl = {224, 225}, s = {"Z$0", "Z$0"}, v = 2)
    public static final class C05521 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05521(Continuation<? super C05521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerBanner.this.isReadyInner(false, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBanner$isReadyInner$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBanner$isReadyInner$2", f = "InnerBanner.kt", i = {}, l = {Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class C05532 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05532(Continuation<? super C05532> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerBanner.this.new C05532(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05532) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerBanner innerBanner = InnerBanner.this;
                this.label = 1;
                if (innerBanner.checkCache(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBanner$realShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBanner", f = "InnerBanner.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {185, 190, 201}, m = "realShow", n = {"activity", "bookId", "activity", "bookId", "responseInfo", "activity", "bookId", "responseInfo"}, nl = {186, 191, 203}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    public static final class C05541 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05541(Continuation<? super C05541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerBanner.this.realShow(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBanner$realShow$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBanner$realShow$6", f = "InnerBanner.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, nl = {200}, s = {}, v = 2)
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerBanner.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String adUnitId;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerBanner innerBanner = InnerBanner.this;
                String subSlotId = innerBanner.adLinkInfo.getSubSlotId();
                AdUnitState adUnitState = InnerBanner.this.get_adUnitState();
                if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                    adUnitId = "";
                }
                this.label = 1;
                if (innerBanner.onAdUnitCallShow(subSlotId, adUnitId, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerBanner$showFail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerBanner$showFail$1", f = "InnerBanner.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, nl = {83}, s = {}, v = 2)
    public static final class C05551 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05551(Continuation<? super C05551> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerBanner.this.new C05551(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05551) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String adUnitId;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerBanner innerBanner = InnerBanner.this;
                String subSlotId = innerBanner.adLinkInfo.getSubSlotId();
                AdUnitState adUnitState = InnerBanner.this.get_adUnitState();
                if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                    adUnitId = "";
                }
                this.label = 1;
                if (innerBanner.onAdUnitShowFail(subSlotId, adUnitId, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    public InnerBanner(@NotNull AdLinkInfo adLinkInfo) {
        adLinkInfo.getClass();
        this.adLinkInfo = adLinkInfo;
        this.TAG = "InnerBanner";
        this.mapForPoint = kotlin.collections.b.d();
        this.onPaidEventListener = new OnPaidEventListener() { // from class: com.cms.ad.sdk.inner.InnerBanner.1
            @Override // com.cms.ad.sdk.api.OnPaidEventListener
            public void onPaidEvent(AdValue value) {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                value.getClass();
                InnerBanner.this.adValue = value;
                OnPaidEventListener onPaidEventListener = InnerBanner.this._onPaidEventListener;
                if (onPaidEventListener != null) {
                    onPaidEventListener.onPaidEvent(value);
                }
                AdUnitState adUnitState = InnerBanner.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerBanner innerBanner = InnerBanner.this;
                    SubSlotState subSlotState = innerBanner.adLinkInfo.getSubSlotState();
                    if (subSlotState != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                        SubDisplayPointLifecycle.earnMoney$default(subDisplayPointLifecycle, adUnitState, innerBanner.getInnerResponseInfo(), null, 4, null);
                    }
                }
                AppsFlyer appsFlyer = AppsFlyer.INSTANCE;
                appsFlyer.logAdRevenue(InnerBanner.this.adValue, InnerBanner.this.getInnerResponseInfo(), InnerBanner.this.getEcpm(), InnerBanner.this.get_adUnitState(), InnerBanner.this.adLinkInfo);
                appsFlyer.logEventWatchVideo(InnerBanner.this.adValue, InnerBanner.this.getInnerResponseInfo(), InnerBanner.this.getEcpm(), InnerBanner.this.get_adUnitState(), InnerBanner.this.adLinkInfo, InnerBanner.this.mapForPoint);
                FireBase.INSTANCE.logAdRevenue(InnerBanner.this.adValue, InnerBanner.this.getInnerResponseInfo(), InnerBanner.this.getEcpm(), InnerBanner.this.get_adUnitState(), InnerBanner.this.adLinkInfo, InnerBanner.this.mapForPoint);
            }
        };
        this.bannerAdCallback = new BannerAdCallback() { // from class: com.cms.ad.sdk.inner.InnerBanner.2
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClick() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                BannerAdCallback bannerAdCallback = InnerBanner.this._bannerAdCallback;
                if (bannerAdCallback != null) {
                    bannerAdCallback.onClick();
                }
                AdUnitState adUnitState = InnerBanner.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerBanner innerBanner = InnerBanner.this;
                    SubSlotState subSlotState = innerBanner.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    subDisplayPointLifecycle.click(adUnitState, innerBanner.getInnerResponseInfo(), innerBanner.mapForPoint);
                }
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClose() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerBanner$2$onClose$1(InnerBanner.this, null), 3);
                BannerAdCallback bannerAdCallback = InnerBanner.this._bannerAdCallback;
                if (bannerAdCallback != null) {
                    bannerAdCallback.onClose();
                }
                AdUnitState adUnitState = InnerBanner.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerBanner innerBanner = InnerBanner.this;
                    SubSlotState subSlotState = innerBanner.adLinkInfo.getSubSlotState();
                    if (subSlotState != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                        subDisplayPointLifecycle.close(adUnitState, innerBanner.getInnerResponseInfo(), innerBanner.mapForPoint);
                    }
                }
                InnerBanner.this._bannerAd = null;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0033  */
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowFail(AdError adError) {
                AdError adError2;
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                adError.getClass();
                AdUnitState adUnitState = InnerBanner.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerBanner innerBanner = InnerBanner.this;
                    SubSlotState subSlotState = innerBanner.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        adError2 = adError;
                    } else {
                        adError2 = adError;
                        SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, false, adError2, null, innerBanner.getInnerResponseInfo(), innerBanner.mapForPoint, 16, null);
                    }
                } else {
                    adError2 = adError;
                }
                InnerBanner.this.showFail(adError2);
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowSuccess() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerBanner$2$onShowSuccess$1(InnerBanner.this, null), 3);
                BannerAdCallback bannerAdCallback = InnerBanner.this._bannerAdCallback;
                if (bannerAdCallback != null) {
                    bannerAdCallback.onShowSuccess();
                }
                AdUnitState adUnitState = InnerBanner.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerBanner innerBanner = InnerBanner.this;
                    SubSlotState subSlotState = innerBanner.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, true, null, null, innerBanner.getInnerResponseInfo(), innerBanner.mapForPoint, 24, null);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ensureBannerAd(String str, Continuation<? super BannerAd> continuation) {
        C05501 c05501;
        if (continuation instanceof C05501) {
            c05501 = (C05501) continuation;
            int i2 = c05501.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05501.label = i2 - Integer.MIN_VALUE;
            } else {
                c05501 = new C05501(continuation);
            }
        } else {
            c05501 = new C05501(continuation);
        }
        Object adUnit = c05501.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05501.label;
        if (i3 == 0) {
            b.b(adUnit);
            if (this._bannerAd == null) {
                AdUnitCacheManager adUnitCacheManager = AdUnitCacheManager.INSTANCE;
                AdLinkInfo adLinkInfo = this.adLinkInfo;
                c05501.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c05501.label = 1;
                adUnit = adUnitCacheManager.getAdUnit(adLinkInfo, str, c05501);
                if (adUnit == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return this._bannerAd;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(adUnit);
        CmsAd cmsAd = (CmsAd) adUnit;
        if (cmsAd instanceof BannerAd) {
            this._bannerAd = (BannerAd) cmsAd;
        }
        AdLinkInfo adLinkInfo2 = this.adLinkInfo;
        CmsAd cmsAd2 = this._bannerAd;
        this._adUnitState = resolveDisplayAdUnitState(adLinkInfo2, cmsAd2 instanceof StrategyBaseAd ? (StrategyBaseAd) cmsAd2 : null);
        return this._bannerAd;
    }

    public static /* synthetic */ Object ensureBannerAd$default(InnerBanner innerBanner, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return innerBanner.ensureBannerAd(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAdUnitState, reason: from getter */
    public final AdUnitState get_adUnitState() {
        return this._adUnitState;
    }

    /* JADX INFO: renamed from: getBannerAd, reason: from getter */
    private final BannerAd get_bannerAd() {
        return this._bannerAd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x0108  */
    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0124, code lost:
    
        if (r2 == r3) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object realShow(android.app.Activity r17, java.lang.String r18, kotlin.coroutines.Continuation<? super android.view.View> r19) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.inner.InnerBanner.realShow(android.app.Activity, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void setAdUnitState(AdUnitState adUnitState) {
        this._adUnitState = adUnitState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFail(AdError adError) {
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05551(null), 3);
        BannerAdCallback bannerAdCallback = this._bannerAdCallback;
        if (bannerAdCallback != null) {
            bannerAdCallback.onShowFail(adError);
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        BannerAd bannerAd = this._bannerAd;
        if (bannerAd != null) {
            bannerAd.destroy();
        }
        this._bannerAd = null;
        this._bannerAdCallback = null;
        this._onPaidEventListener = null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdChannel() {
        String adChannel;
        BannerAd bannerAd = get_bannerAd();
        return (bannerAd == null || (adChannel = bannerAd.getAdChannel()) == null) ? "" : adChannel;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdUnitId() {
        String adUnitId;
        BannerAd bannerAd = get_bannerAd();
        return (bannerAd == null || (adUnitId = bannerAd.getAdUnitId()) == null) ? "" : adUnitId;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.cms.ad.sdk.api.banner.BannerAd
    @Nullable
    public Object getAdView(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super View> continuation) {
        C05511 c05511;
        Activity activity2;
        String str2;
        Map<String, String> map2;
        Map<String, String> map3;
        String str3;
        if (continuation instanceof C05511) {
            c05511 = (C05511) continuation;
            int i2 = c05511.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05511.label = i2 - Integer.MIN_VALUE;
            } else {
                c05511 = new C05511(continuation);
            }
        } else {
            c05511 = new C05511(continuation);
        }
        C05511 c05512 = c05511;
        Object objS = c05512.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05512.label;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    str3 = (String) c05512.L$4;
                    map3 = (Map) c05512.L$3;
                    map2 = (Map) c05512.L$2;
                    str2 = (String) c05512.L$1;
                    activity2 = (Activity) c05512.L$0;
                    b.b(objS);
                } else {
                    if (i3 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
            }
            b.b(objS);
            return objS;
        }
        b.b(objS);
        Map<String, String> mapP = kotlin.collections.b.p(map);
        this.mapForPoint = mapP;
        String str4 = str == null ? "" : str;
        this._bannerAd = null;
        this._adUnitState = null;
        if (!isActivityValid(activity)) {
            showFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            return null;
        }
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        if (cmsSdkConfig != null ? cmsSdkConfig.getUseUmpForInit() : true) {
            c05512.L$0 = SpillingKt.nullOutSpilledVariable(activity);
            c05512.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c05512.L$2 = SpillingKt.nullOutSpilledVariable(map);
            c05512.L$3 = SpillingKt.nullOutSpilledVariable(mapP);
            c05512.L$4 = SpillingKt.nullOutSpilledVariable(str4);
            c05512.label = 1;
            Object objRealShow = realShow(activity, str4, c05512);
            if (objRealShow != coroutine_suspended) {
                return objRealShow;
            }
        } else {
            c05512.L$0 = activity;
            c05512.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c05512.L$2 = SpillingKt.nullOutSpilledVariable(map);
            c05512.L$3 = SpillingKt.nullOutSpilledVariable(mapP);
            c05512.L$4 = str4;
            c05512.I$0 = 0;
            c05512.label = 2;
            final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(c05512));
            zz0Var.v();
            UmpManager.Companion companion = UmpManager.INSTANCE;
            Context applicationContext = activity.getApplicationContext();
            applicationContext.getClass();
            UmpManager.checkUmp$default(companion.getInstance(applicationContext), activity, false, false, new Function1<CoroutineResult<?>, Unit>() { // from class: com.cms.ad.sdk.inner.InnerBanner$getAdView$umpPassed$1$1
                public final void invoke(CoroutineResult<?> coroutineResult) {
                    coroutineResult.getClass();
                    zz0Var.resumeWith(Result.m806constructorimpl(coroutineResult));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CoroutineResult<?>) obj);
                    return Unit.a;
                }
            }, 6, null);
            objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(c05512);
            }
            if (objS != coroutine_suspended) {
                activity2 = activity;
                str2 = str;
                map2 = map;
                map3 = mapP;
                str3 = str4;
            }
        }
        CoroutineResult coroutineResult = (CoroutineResult) objS;
        if (!coroutineResult.isSuccess()) {
            if (coroutineResult instanceof CoroutineResult.Failure) {
                showFail(((CoroutineResult.Failure) coroutineResult).getAdError());
            }
            return null;
        }
        c05512.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
        c05512.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        c05512.L$2 = SpillingKt.nullOutSpilledVariable(map2);
        c05512.L$3 = SpillingKt.nullOutSpilledVariable(map3);
        c05512.L$4 = SpillingKt.nullOutSpilledVariable(str3);
        c05512.L$5 = SpillingKt.nullOutSpilledVariable(coroutineResult);
        c05512.label = 3;
        Object objRealShow2 = realShow(activity2, str3, c05512);
        return objRealShow2 == coroutine_suspended ? coroutine_suspended : objRealShow2;
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @NotNull
    /* JADX INFO: renamed from: getCmsAdLinkInfo, reason: from getter */
    public AdLinkInfo getAdLinkInfo() {
        return this.adLinkInfo;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public /* bridge */ double getComparablePrice() {
        return super.getComparablePrice();
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public double getEcpm() {
        AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
        BannerAd bannerAd = get_bannerAd();
        return adRevenuePriceResolver.resolveBasePrice(bannerAd != null ? bannerAd.getEcpm() : 0.0d, get_adUnitState());
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @Nullable
    public ResponseInfo getInnerResponseInfo() {
        AdValue adValue;
        UnitConfig unitConfig;
        BannerAd bannerAd = get_bannerAd();
        ResponseInfo responseInfoResolveDisplayResponseInfo = resolveDisplayResponseInfo(bannerAd != null ? bannerAd.getResponseInfo() : null, get_adUnitState());
        if (responseInfoResolveDisplayResponseInfo != null && (adValue = this.adValue) != null) {
            AdUnitState adUnitState = get_adUnitState();
            if (adUnitState != null && (unitConfig = adUnitState.getUnitConfig()) != null && unitConfig.isGamDirect()) {
                responseInfoResolveDisplayResponseInfo.setAdValueType(Const.AdValueType.SHOW_PRE);
                AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
                responseInfoResolveDisplayResponseInfo.setAdValuePrecisionType(adRevenuePriceResolver.resolvePrecisionType(adValue.getPrecisionType(), get_adUnitState()));
                responseInfoResolveDisplayResponseInfo.setAdValueCurrencyCode(adRevenuePriceResolver.resolveCurrencyCode(adValue.getCurrencyCode(), get_adUnitState()));
                return responseInfoResolveDisplayResponseInfo;
            }
            responseInfoResolveDisplayResponseInfo.setAdValueType(Const.AdValueType.SHOW_AFTER);
            responseInfoResolveDisplayResponseInfo.setAdValuePrecisionType(adValue.getPrecisionType());
            responseInfoResolveDisplayResponseInfo.setAdValueCurrencyCode(adValue.getCurrencyCode());
            responseInfoResolveDisplayResponseInfo.setEcpmShow(adValue.getValueMicros());
        }
        return responseInfoResolveDisplayResponseInfo;
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @NotNull
    public String getLinkedId() {
        return this.adLinkInfo.getLinkId();
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        String placeId;
        BannerAd bannerAd = get_bannerAd();
        return (bannerAd == null || (placeId = bannerAd.getPlaceId()) == null) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : placeId;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public ResponseInfo getResponseInfo() {
        return getInnerResponseInfo();
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public String getStrategy() {
        return getBaseStrategy(getAdUnitId(), this.adLinkInfo);
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @NotNull
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        return isReadyInner(false, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @Nullable
    public Object isReadyInner(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        C05521 c05521;
        boolean z2;
        SubSlotState subSlotState;
        SubDisplayPointLifecycle subDisplayPointLifecycle;
        boolean zBooleanValue;
        boolean z3;
        boolean z4;
        AdUnitState adUnitState;
        SubSlotState subSlotState2;
        SubDisplayPointLifecycle subDisplayPointLifecycle2;
        AdUnitState adUnitState2;
        SubSlotState subSlotState3;
        SubDisplayPointLifecycle subDisplayPointLifecycle3;
        if (continuation instanceof C05521) {
            c05521 = (C05521) continuation;
            int i2 = c05521.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05521.label = i2 - Integer.MIN_VALUE;
            } else {
                c05521 = new C05521(continuation);
            }
        } else {
            c05521 = new C05521(continuation);
        }
        Object objEnsureBannerAd$default = c05521.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05521.label;
        if (i3 == 0) {
            b.b(objEnsureBannerAd$default);
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05532(null), 3);
            AdUnitState adUnitState3 = get_adUnitState();
            if (adUnitState3 != null && (subSlotState = this.adLinkInfo.getSubSlotState()) != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                subDisplayPointLifecycle.canShowStart(System.currentTimeMillis(), adUnitState3, getInnerResponseInfo(), z, this.mapForPoint);
            }
            z2 = z;
            c05521.Z$0 = z2;
            c05521.label = 1;
            objEnsureBannerAd$default = ensureBannerAd$default(this, null, c05521, 1, null);
            if (objEnsureBannerAd$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            boolean z5 = c05521.Z$0;
            b.b(objEnsureBannerAd$default);
            z2 = z5;
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z4 = c05521.Z$0;
            b.b(objEnsureBannerAd$default);
        }
        zBooleanValue = ((Boolean) objEnsureBannerAd$default).booleanValue();
        z3 = z4;
        if (zBooleanValue) {
            adUnitState2 = get_adUnitState();
            if (adUnitState2 != null && (subSlotState3 = this.adLinkInfo.getSubSlotState()) != null && (subDisplayPointLifecycle3 = subSlotState3.getSubDisplayPointLifecycle()) != null) {
                SubDisplayPointLifecycle.canShowEnd$default(subDisplayPointLifecycle3, System.currentTimeMillis(), true, null, adUnitState2, getInnerResponseInfo(), z3, this.mapForPoint, 4, null);
            }
        } else {
            adUnitState = get_adUnitState();
            if (adUnitState != null && (subSlotState2 = this.adLinkInfo.getSubSlotState()) != null && (subDisplayPointLifecycle2 = subSlotState2.getSubDisplayPointLifecycle()) != null) {
                subDisplayPointLifecycle2.canShowEnd(System.currentTimeMillis(), false, AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW), adUnitState, getInnerResponseInfo(), z3, this.mapForPoint);
            }
            removeAdFromSubDpId(this.adLinkInfo.getSubSlotId());
        }
        return Boxing.boxBoolean(zBooleanValue);
        BannerAd bannerAd = (BannerAd) objEnsureBannerAd$default;
        if (bannerAd != null) {
            c05521.Z$0 = z2;
            c05521.label = 2;
            objEnsureBannerAd$default = bannerAd.isReady(c05521);
            if (objEnsureBannerAd$default != coroutine_suspended) {
                z4 = z2;
                zBooleanValue = ((Boolean) objEnsureBannerAd$default).booleanValue();
                z3 = z4;
            }
            return coroutine_suspended;
        }
        zBooleanValue = false;
        z3 = z2;
        if (zBooleanValue) {
            adUnitState2 = get_adUnitState();
            if (adUnitState2 != null) {
                SubDisplayPointLifecycle.canShowEnd$default(subDisplayPointLifecycle3, System.currentTimeMillis(), true, null, adUnitState2, getInnerResponseInfo(), z3, this.mapForPoint, 4, null);
            }
        } else {
            adUnitState = get_adUnitState();
            if (adUnitState != null) {
                subDisplayPointLifecycle2.canShowEnd(System.currentTimeMillis(), false, AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW), adUnitState, getInnerResponseInfo(), z3, this.mapForPoint);
            }
            removeAdFromSubDpId(this.adLinkInfo.getSubSlotId());
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Override // com.cms.ad.sdk.api.banner.BannerAd
    public void setBannerAdCallback(@NotNull BannerAdCallback bannerAdCallback) {
        bannerAdCallback.getClass();
        this._bannerAdCallback = bannerAdCallback;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this._onPaidEventListener = onPaidEventListener;
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    public void setTAG(@NotNull String str) {
        str.getClass();
        this.TAG = str;
    }
}
