package com.cms.ad.sdk.inner;

import android.app.Activity;
import android.content.Context;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.interstitial.InterstitialAdCallback;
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
import defpackage.wd0;
import defpackage.ws1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002J\u001a\u0010%\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010&\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010'J4\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020*2\b\u0010&\u001a\u0004\u0018\u00010\b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0 H\u0096@¢\u0006\u0002\u0010+J\u0018\u0010,\u001a\u00020\"2\u0006\u0010)\u001a\u00020*2\u0006\u0010&\u001a\u00020\bH\u0002J\u0010\u0010-\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010.\u001a\u00020\bH\u0016J\b\u0010/\u001a\u00020\"H\u0016J\b\u00100\u001a\u00020\bH\u0016J\u0010\u00101\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\n\u00102\u001a\u0004\u0018\u000103H\u0016J\u000e\u00104\u001a\u000205H\u0096@¢\u0006\u0002\u00106J\u0016\u00107\u001a\u0002052\u0006\u00108\u001a\u000205H\u0096@¢\u0006\u0002\u00109J\b\u0010:\u001a\u00020\bH\u0016J\b\u0010;\u001a\u00020<H\u0016J\b\u0010=\u001a\u00020\bH\u0016J\n\u0010>\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010?\u001a\u00020\u0004H\u0016J\n\u0010@\u001a\u0004\u0018\u000103H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/cms/ad/sdk/inner/InnerInterstitial;", "Lcom/cms/ad/sdk/inner/InnerBaseAd;", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "<init>", "(Lcom/cms/ad/sdk/request/AdLinkInfo;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "_interstitial", "interstitial", "interstitialAdCallback", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAdCallback;", "_interstitialAdCallback", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "_onPaidEventListener", "_adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "value", "adUnitState", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "setAdUnitState", "(Lcom/cms/ad/sdk/request/AdUnitState;)V", "adValue", "Lcom/cms/ad/sdk/api/AdValue;", "mapForPoint", "", "showFail", "", "adError", "Lcom/cms/ad/sdk/api/AdError;", "getAd", "bookId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "realShow", "setInterstitialAdCallback", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReadyInner", "isInnerCall", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedId", "getEcpm", "", "getAdChannel", "getStrategy", "getCmsAdLinkInfo", "getInnerResponseInfo", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InnerInterstitial extends InnerBaseAd implements InterstitialAd {

    @NotNull
    private String TAG;

    @Nullable
    private AdUnitState _adUnitState;

    @Nullable
    private InterstitialAd _interstitial;

    @Nullable
    private InterstitialAdCallback _interstitialAdCallback;

    @Nullable
    private OnPaidEventListener _onPaidEventListener;

    @NotNull
    private AdLinkInfo adLinkInfo;

    @Nullable
    private AdValue adValue;

    @Nullable
    private InterstitialAd interstitial;

    @Nullable
    private InterstitialAdCallback interstitialAdCallback;

    @NotNull
    private Map<String, String> mapForPoint;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerInterstitial$getAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerInterstitial", f = "InnerInterstitial.kt", i = {0}, l = {112}, m = "getAd", n = {"bookId"}, nl = {113}, s = {"L$0"}, v = 2)
    public static final class C05591 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05591(Continuation<? super C05591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerInterstitial.this.getAd(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerInterstitial$isReady$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerInterstitial", f = "InnerInterstitial.kt", i = {}, l = {217, 218}, m = "isReady", n = {}, nl = {218, -1}, s = {}, v = 2)
    public static final class C05601 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05601(Continuation<? super C05601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerInterstitial.this.isReady(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerInterstitial$isReadyInner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerInterstitial", f = "InnerInterstitial.kt", i = {0}, l = {233}, m = "isReadyInner", n = {"isInnerCall"}, nl = {234}, s = {"Z$0"}, v = 2)
    public static final class C05611 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05611(Continuation<? super C05611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerInterstitial.this.isReadyInner(false, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerInterstitial$isReadyInner$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerInterstitial$isReadyInner$2", f = "InnerInterstitial.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class C05622 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05622(Continuation<? super C05622> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerInterstitial.this.new C05622(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05622) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerInterstitial innerInterstitial = InnerInterstitial.this;
                this.label = 1;
                if (innerInterstitial.checkCache(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerInterstitial$realShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerInterstitial$realShow$1", f = "InnerInterstitial.kt", i = {1, 2}, l = {154, 159, 179}, m = "invokeSuspend", n = {"responseInfo", "responseInfo"}, nl = {155, 160, 181}, s = {"L$0", "L$0"}, v = 2)
    public static final class C05631 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $bookId;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerInterstitial$realShow$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerInterstitial$realShow$1$6", f = "InnerInterstitial.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, nl = {178}, s = {}, v = 2)
        public static final class AnonymousClass6 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ InnerInterstitial this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(InnerInterstitial innerInterstitial, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.this$0 = innerInterstitial;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass6(this.this$0, continuation);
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
                    InnerInterstitial innerInterstitial = this.this$0;
                    String subSlotId = innerInterstitial.adLinkInfo.getSubSlotId();
                    AdUnitState adUnitState = this.this$0.get_adUnitState();
                    if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                        adUnitId = "";
                    }
                    this.label = 1;
                    if (innerInterstitial.onAdUnitCallShow(subSlotId, adUnitId, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05631(String str, Activity activity, Continuation<? super C05631> continuation) {
            super(2, continuation);
            this.$bookId = str;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerInterstitial.this.new C05631(this.$bookId, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05631) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x008a  */
        /* JADX WARN: Code duplicated, block: B:30:0x0092  */
        /* JADX WARN: Code duplicated, block: B:32:0x009e  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:61:0x012a  */
        /* JADX WARN: Code duplicated, block: B:64:0x0143  */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0140, code lost:
        
            if (com.cms.ad.sdk.api.interstitial.InterstitialAd.show$default(r0, r2, r2, null, r14, 4, null) == r7) goto L63;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 339
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.inner.InnerInterstitial.C05631.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerInterstitial$showFail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerInterstitial$showFail$1", f = "InnerInterstitial.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, nl = {50}, s = {}, v = 2)
    public static final class C05641 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05641(Continuation<? super C05641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerInterstitial.this.new C05641(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05641) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String adUnitId;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerInterstitial innerInterstitial = InnerInterstitial.this;
                String subSlotId = innerInterstitial.adLinkInfo.getSubSlotId();
                AdUnitState adUnitState = InnerInterstitial.this.get_adUnitState();
                if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                    adUnitId = "";
                }
                this.label = 1;
                if (innerInterstitial.onAdUnitShowFail(subSlotId, adUnitId, this) == coroutine_suspended) {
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

    public InnerInterstitial(@NotNull AdLinkInfo adLinkInfo) {
        adLinkInfo.getClass();
        this.adLinkInfo = adLinkInfo;
        this.TAG = "InnerInterstitial";
        this.mapForPoint = kotlin.collections.b.d();
        this.interstitialAdCallback = new InterstitialAdCallback() { // from class: com.cms.ad.sdk.inner.InnerInterstitial.1
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClick() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                InterstitialAdCallback interstitialAdCallback = InnerInterstitial.this._interstitialAdCallback;
                if (interstitialAdCallback != null) {
                    interstitialAdCallback.onClick();
                }
                AdUnitState adUnitState = InnerInterstitial.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerInterstitial innerInterstitial = InnerInterstitial.this;
                    SubSlotState subSlotState = innerInterstitial.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    subDisplayPointLifecycle.click(adUnitState, innerInterstitial.getInnerResponseInfo(), innerInterstitial.mapForPoint);
                }
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClose() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerInterstitial$1$onClose$1(InnerInterstitial.this, null), 3);
                InterstitialAdCallback interstitialAdCallback = InnerInterstitial.this._interstitialAdCallback;
                if (interstitialAdCallback != null) {
                    interstitialAdCallback.onClose();
                }
                AdUnitState adUnitState = InnerInterstitial.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerInterstitial innerInterstitial = InnerInterstitial.this;
                    SubSlotState subSlotState = innerInterstitial.adLinkInfo.getSubSlotState();
                    if (subSlotState != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                        subDisplayPointLifecycle.close(adUnitState, innerInterstitial.getInnerResponseInfo(), innerInterstitial.mapForPoint);
                    }
                }
                InnerInterstitial.this._interstitial = null;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0033  */
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowFail(AdError adError) {
                AdError adError2;
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                adError.getClass();
                AdUnitState adUnitState = InnerInterstitial.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerInterstitial innerInterstitial = InnerInterstitial.this;
                    SubSlotState subSlotState = innerInterstitial.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        adError2 = adError;
                    } else {
                        adError2 = adError;
                        SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, false, adError2, null, innerInterstitial.getInnerResponseInfo(), innerInterstitial.mapForPoint, 16, null);
                    }
                } else {
                    adError2 = adError;
                }
                InnerInterstitial.this.showFail(adError2);
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowSuccess() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerInterstitial$1$onShowSuccess$1(InnerInterstitial.this, null), 3);
                InterstitialAdCallback interstitialAdCallback = InnerInterstitial.this._interstitialAdCallback;
                if (interstitialAdCallback != null) {
                    interstitialAdCallback.onShowSuccess();
                }
                AdUnitState adUnitState = InnerInterstitial.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerInterstitial innerInterstitial = InnerInterstitial.this;
                    SubSlotState subSlotState = innerInterstitial.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, true, null, null, innerInterstitial.getInnerResponseInfo(), innerInterstitial.mapForPoint, 24, null);
                }
            }
        };
        this.onPaidEventListener = new OnPaidEventListener() { // from class: com.cms.ad.sdk.inner.InnerInterstitial.2
            @Override // com.cms.ad.sdk.api.OnPaidEventListener
            public void onPaidEvent(AdValue value) {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                value.getClass();
                InnerInterstitial.this.adValue = value;
                OnPaidEventListener onPaidEventListener = InnerInterstitial.this._onPaidEventListener;
                if (onPaidEventListener != null) {
                    onPaidEventListener.onPaidEvent(value);
                }
                AdUnitState adUnitState = InnerInterstitial.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerInterstitial innerInterstitial = InnerInterstitial.this;
                    SubSlotState subSlotState = innerInterstitial.adLinkInfo.getSubSlotState();
                    if (subSlotState != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                        subDisplayPointLifecycle.earnMoney(adUnitState, innerInterstitial.getInnerResponseInfo(), innerInterstitial.mapForPoint);
                    }
                }
                AppsFlyer appsFlyer = AppsFlyer.INSTANCE;
                appsFlyer.logAdRevenue(InnerInterstitial.this.adValue, InnerInterstitial.this.getInnerResponseInfo(), InnerInterstitial.this.getEcpm(), InnerInterstitial.this.get_adUnitState(), InnerInterstitial.this.adLinkInfo);
                appsFlyer.logEventWatchVideo(InnerInterstitial.this.adValue, InnerInterstitial.this.getInnerResponseInfo(), InnerInterstitial.this.getEcpm(), InnerInterstitial.this.get_adUnitState(), InnerInterstitial.this.adLinkInfo, InnerInterstitial.this.mapForPoint);
                FireBase.INSTANCE.logAdRevenue(InnerInterstitial.this.adValue, InnerInterstitial.this.getInnerResponseInfo(), InnerInterstitial.this.getEcpm(), InnerInterstitial.this.get_adUnitState(), InnerInterstitial.this.adLinkInfo, InnerInterstitial.this.mapForPoint);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAd(String str, Continuation<? super InterstitialAd> continuation) {
        C05591 c05591;
        if (continuation instanceof C05591) {
            c05591 = (C05591) continuation;
            int i2 = c05591.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05591.label = i2 - Integer.MIN_VALUE;
            } else {
                c05591 = new C05591(continuation);
            }
        } else {
            c05591 = new C05591(continuation);
        }
        Object adUnit = c05591.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05591.label;
        if (i3 == 0) {
            b.b(adUnit);
            if (this._interstitial == null) {
                AdUnitCacheManager adUnitCacheManager = AdUnitCacheManager.INSTANCE;
                AdLinkInfo adLinkInfo = this.adLinkInfo;
                c05591.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c05591.label = 1;
                adUnit = adUnitCacheManager.getAdUnit(adLinkInfo, str, c05591);
                if (adUnit == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return this._interstitial;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(adUnit);
        CmsAd cmsAd = (CmsAd) adUnit;
        if (cmsAd instanceof InterstitialAd) {
            this._interstitial = (InterstitialAd) cmsAd;
        }
        AdLinkInfo adLinkInfo2 = this.adLinkInfo;
        CmsAd cmsAd2 = this._interstitial;
        this._adUnitState = resolveDisplayAdUnitState(adLinkInfo2, cmsAd2 instanceof StrategyBaseAd ? (StrategyBaseAd) cmsAd2 : null);
        return this._interstitial;
    }

    public static /* synthetic */ Object getAd$default(InnerInterstitial innerInterstitial, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return innerInterstitial.getAd(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAdUnitState, reason: from getter */
    public final AdUnitState get_adUnitState() {
        return this._adUnitState;
    }

    private final void realShow(Activity activity, String bookId) {
        ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new C05631(bookId, activity, null), 3);
    }

    private final void setAdUnitState(AdUnitState adUnitState) {
        this._adUnitState = adUnitState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$0(InnerInterstitial innerInterstitial, Activity activity, String str, CoroutineResult coroutineResult) {
        coroutineResult.getClass();
        if (coroutineResult.isSuccess()) {
            innerInterstitial.realShow(activity, str);
        } else if (coroutineResult instanceof CoroutineResult.Failure) {
            innerInterstitial.showFail(((CoroutineResult.Failure) coroutineResult).getAdError());
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFail(AdError adError) {
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05641(null), 3);
        InterstitialAdCallback interstitialAdCallback = this._interstitialAdCallback;
        if (interstitialAdCallback != null) {
            interstitialAdCallback.onShowFail(adError);
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        InterstitialAd interstitialAd = this._interstitial;
        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
        this._interstitial = null;
        this._interstitialAdCallback = null;
        this._onPaidEventListener = null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdChannel() {
        String adChannel;
        InterstitialAd interstitialAd = this.interstitial;
        return (interstitialAd == null || (adChannel = interstitialAd.getAdChannel()) == null) ? "" : adChannel;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdUnitId() {
        String adUnitId;
        InterstitialAd interstitialAd = this.interstitial;
        return (interstitialAd == null || (adUnitId = interstitialAd.getAdUnitId()) == null) ? "" : adUnitId;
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
        InterstitialAd interstitialAd = this.interstitial;
        return adRevenuePriceResolver.resolveBasePrice(interstitialAd != null ? interstitialAd.getEcpm() : 0.0d, get_adUnitState());
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @Nullable
    public ResponseInfo getInnerResponseInfo() {
        AdValue adValue;
        UnitConfig unitConfig;
        InterstitialAd interstitialAd = this.interstitial;
        ResponseInfo responseInfoResolveDisplayResponseInfo = resolveDisplayResponseInfo(interstitialAd != null ? interstitialAd.getResponseInfo() : null, get_adUnitState());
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
        InterstitialAd interstitialAd = this.interstitial;
        return (interstitialAd == null || (placeId = interstitialAd.getPlaceId()) == null) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : placeId;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        C05601 c05601;
        InnerInterstitial innerInterstitial;
        if (continuation instanceof C05601) {
            c05601 = (C05601) continuation;
            int i2 = c05601.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05601.label = i2 - Integer.MIN_VALUE;
            } else {
                c05601 = new C05601(continuation);
            }
        } else {
            c05601 = new C05601(continuation);
        }
        Object ad$default = c05601.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05601.label;
        if (i3 == 0) {
            b.b(ad$default);
            c05601.L$0 = this;
            c05601.label = 1;
            ad$default = getAd$default(this, null, c05601, 1, null);
            if (ad$default != coroutine_suspended) {
                innerInterstitial = this;
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                b.b(ad$default);
                return ad$default;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        innerInterstitial = (InnerInterstitial) c05601.L$0;
        b.b(ad$default);
        innerInterstitial.interstitial = (InterstitialAd) ad$default;
        c05601.L$0 = null;
        c05601.label = 2;
        Object objIsReadyInner = isReadyInner(false, c05601);
        return objIsReadyInner == coroutine_suspended ? coroutine_suspended : objIsReadyInner;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @Nullable
    public Object isReadyInner(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        C05611 c05611;
        boolean z2;
        boolean zBooleanValue;
        boolean z3;
        boolean z4;
        SubSlotState subSlotState;
        SubDisplayPointLifecycle subDisplayPointLifecycle;
        AdUnitState adUnitState;
        SubSlotState subSlotState2;
        SubDisplayPointLifecycle subDisplayPointLifecycle2;
        AdUnitState adUnitState2;
        SubSlotState subSlotState3;
        SubDisplayPointLifecycle subDisplayPointLifecycle3;
        if (continuation instanceof C05611) {
            c05611 = (C05611) continuation;
            int i2 = c05611.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05611.label = i2 - Integer.MIN_VALUE;
            } else {
                c05611 = new C05611(continuation);
            }
        } else {
            c05611 = new C05611(continuation);
        }
        Object objIsReady = c05611.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05611.label;
        if (i3 == 0) {
            b.b(objIsReady);
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05622(null), 3);
            AdUnitState adUnitState3 = get_adUnitState();
            if (adUnitState3 == null || (subSlotState = this.adLinkInfo.getSubSlotState()) == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                z2 = z;
            } else {
                z2 = z;
                subDisplayPointLifecycle.canShowStart(System.currentTimeMillis(), adUnitState3, getInnerResponseInfo(), z2, this.mapForPoint);
            }
            InterstitialAd interstitialAd = this.interstitial;
            if (interstitialAd != null) {
                c05611.Z$0 = z2;
                c05611.label = 1;
                objIsReady = interstitialAd.isReady(c05611);
                if (objIsReady == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z4 = z2;
            } else {
                zBooleanValue = false;
                z3 = z2;
            }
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
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z4 = c05611.Z$0;
        b.b(objIsReady);
        zBooleanValue = ((Boolean) objIsReady).booleanValue();
        z3 = z4;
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

    @Override // com.cms.ad.sdk.api.interstitial.InterstitialAd
    public void setInterstitialAdCallback(@NotNull InterstitialAdCallback interstitialAdCallback) {
        interstitialAdCallback.getClass();
        this._interstitialAdCallback = interstitialAdCallback;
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

    @Override // com.cms.ad.sdk.api.interstitial.InterstitialAd
    @Nullable
    public Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        this.mapForPoint = kotlin.collections.b.p(map);
        if (str == null) {
            str = "";
        }
        this._interstitial = null;
        this.interstitial = null;
        this._adUnitState = null;
        if (!isActivityValid(activity)) {
            showFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            return Unit.a;
        }
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        if (cmsSdkConfig != null ? cmsSdkConfig.getUseUmpForInit() : true) {
            realShow(activity, str);
        } else {
            UmpManager.Companion companion = UmpManager.INSTANCE;
            Context applicationContext = activity.getApplicationContext();
            applicationContext.getClass();
            UmpManager.checkUmp$default(companion.getInstance(applicationContext), activity, false, false, new wd0(this, 11, activity, str), 6, null);
        }
        return Unit.a;
    }
}
