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
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.api.splash.SplashAdCallback;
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
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J4\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001dH\u0096@¢\u0006\u0002\u0010-J\u0018\u0010.\u001a\u00020'2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020\bH\u0002J\u0010\u0010/\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u00100\u001a\u00020\bH\u0016J\b\u00101\u001a\u00020'H\u0016J\b\u00102\u001a\u00020\bH\u0016J\u0010\u00103\u001a\u00020'2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\n\u00104\u001a\u0004\u0018\u000105H\u0016J\u000e\u00106\u001a\u000207H\u0096@¢\u0006\u0002\u00108J\u0016\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0096@¢\u0006\u0002\u0010;J\b\u0010<\u001a\u00020\bH\u0016J\b\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020\bH\u0016J\n\u0010@\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010A\u001a\u00020\u0004H\u0016J\n\u0010B\u001a\u0004\u0018\u000105H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010!\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006C"}, d2 = {"Lcom/cms/ad/sdk/inner/InnerSplash;", "Lcom/cms/ad/sdk/inner/InnerBaseAd;", "Lcom/cms/ad/sdk/api/splash/SplashAd;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "<init>", "(Lcom/cms/ad/sdk/request/AdLinkInfo;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "_splashAd", "splashAd", "getSplashAd", "()Lcom/cms/ad/sdk/api/splash/SplashAd;", "ensureSplashAd", "bookId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "splashAdCallback", "Lcom/cms/ad/sdk/api/splash/SplashAdCallback;", "_splashAdCallback", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "_onPaidEventListener", "adValue", "Lcom/cms/ad/sdk/api/AdValue;", "mapForPoint", "", "_adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "value", "adUnitState", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "setAdUnitState", "(Lcom/cms/ad/sdk/request/AdUnitState;)V", "showFail", "", "adError", "Lcom/cms/ad/sdk/api/AdError;", "show", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "realShow", "setSplashAdCallback", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReadyInner", "isInnerCall", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedId", "getEcpm", "", "getAdChannel", "getStrategy", "getCmsAdLinkInfo", "getInnerResponseInfo", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InnerSplash extends InnerBaseAd implements SplashAd {

    @NotNull
    private String TAG;

    @Nullable
    private AdUnitState _adUnitState;

    @Nullable
    private OnPaidEventListener _onPaidEventListener;

    @Nullable
    private SplashAd _splashAd;

    @Nullable
    private SplashAdCallback _splashAdCallback;

    @NotNull
    private AdLinkInfo adLinkInfo;

    @Nullable
    private AdValue adValue;

    @NotNull
    private Map<String, String> mapForPoint;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    @Nullable
    private SplashAdCallback splashAdCallback;

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerSplash$ensureSplashAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerSplash", f = "InnerSplash.kt", i = {0}, l = {38}, m = "ensureSplashAd", n = {"bookId"}, nl = {39}, s = {"L$0"}, v = 2)
    public static final class C05761 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05761(Continuation<? super C05761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerSplash.this.ensureSplashAd(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerSplash$isReadyInner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerSplash", f = "InnerSplash.kt", i = {0, 1}, l = {244, 244}, m = "isReadyInner", n = {"isInnerCall", "isInnerCall"}, nl = {244, 245}, s = {"Z$0", "Z$0"}, v = 2)
    public static final class C05771 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05771(Continuation<? super C05771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerSplash.this.isReadyInner(false, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerSplash$isReadyInner$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerSplash$isReadyInner$2", f = "InnerSplash.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class C05782 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05782(Continuation<? super C05782> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerSplash.this.new C05782(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05782) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerSplash innerSplash = InnerSplash.this;
                this.label = 1;
                if (innerSplash.checkCache(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerSplash$realShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerSplash$realShow$1", f = "InnerSplash.kt", i = {1, 2}, l = {157, 167, 190}, m = "invokeSuspend", n = {"responseInfo", "responseInfo"}, nl = {158, 168, 192}, s = {"L$0", "L$0"}, v = 2)
    public static final class C05791 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $bookId;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerSplash$realShow$1$8, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerSplash$realShow$1$8", f = "InnerSplash.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, nl = {185}, s = {}, v = 2)
        public static final class AnonymousClass8 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ InnerSplash this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(InnerSplash innerSplash, Continuation<? super AnonymousClass8> continuation) {
                super(2, continuation);
                this.this$0 = innerSplash;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass8(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass8) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String adUnitId;
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    b.b(obj);
                    InnerSplash innerSplash = this.this$0;
                    String subSlotId = innerSplash.adLinkInfo.getSubSlotId();
                    AdUnitState adUnitState = this.this$0.get_adUnitState();
                    if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                        adUnitId = "";
                    }
                    this.label = 1;
                    if (innerSplash.onAdUnitCallShow(subSlotId, adUnitId, this) == coroutine_suspended) {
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
        public C05791(String str, Activity activity, Continuation<? super C05791> continuation) {
            super(2, continuation);
            this.$bookId = str;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerSplash.this.new C05791(this.$bookId, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05791) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x028b  */
        /* JADX WARN: Code duplicated, block: B:103:0x02bb  */
        /* JADX WARN: Code duplicated, block: B:105:0x02cb  */
        /* JADX WARN: Code duplicated, block: B:107:0x02f0  */
        /* JADX WARN: Code duplicated, block: B:108:0x02f9  */
        /* JADX WARN: Code duplicated, block: B:111:0x0306  */
        /* JADX WARN: Code duplicated, block: B:114:0x030d  */
        /* JADX WARN: Code duplicated, block: B:41:0x0105  */
        /* JADX WARN: Code duplicated, block: B:43:0x010d  */
        /* JADX WARN: Code duplicated, block: B:45:0x0117  */
        /* JADX WARN: Code duplicated, block: B:47:0x0127  */
        /* JADX WARN: Code duplicated, block: B:49:0x014c  */
        /* JADX WARN: Code duplicated, block: B:52:0x0153  */
        /* JADX WARN: Code duplicated, block: B:56:0x0175  */
        /* JADX WARN: Code duplicated, block: B:68:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:70:0x01ad  */
        /* JADX WARN: Code duplicated, block: B:71:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:73:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:76:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:83:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:85:0x0223  */
        /* JADX WARN: Code duplicated, block: B:86:0x0228  */
        /* JADX WARN: Code duplicated, block: B:89:0x022c  */
        /* JADX WARN: Code duplicated, block: B:92:0x023b  */
        /* JADX WARN: Code duplicated, block: B:96:0x025c  */
        /* JADX WARN: Code duplicated, block: B:99:0x0273  */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x0270, code lost:
        
            if (com.cms.ad.sdk.api.splash.SplashAd.show$default(r0, r1, r2, null, r24, 4, null) == r7) goto L98;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 802
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.inner.InnerSplash.C05791.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerSplash$showFail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerSplash$showFail$1", f = "InnerSplash.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.TPAT_ERROR_VALUE}, s = {}, v = 2)
    public static final class C05801 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05801(Continuation<? super C05801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerSplash.this.new C05801(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05801) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String adUnitId;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerSplash innerSplash = InnerSplash.this;
                String subSlotId = innerSplash.adLinkInfo.getSubSlotId();
                AdUnitState adUnitState = InnerSplash.this.get_adUnitState();
                if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                    adUnitId = "";
                }
                this.label = 1;
                if (innerSplash.onAdUnitShowFail(subSlotId, adUnitId, this) == coroutine_suspended) {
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

    public InnerSplash(@NotNull AdLinkInfo adLinkInfo) {
        adLinkInfo.getClass();
        this.adLinkInfo = adLinkInfo;
        this.TAG = "InnerSplash";
        this.mapForPoint = kotlin.collections.b.d();
        this.splashAdCallback = new SplashAdCallback() { // from class: com.cms.ad.sdk.inner.InnerSplash.1
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClick() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                SplashAdCallback splashAdCallback = InnerSplash.this._splashAdCallback;
                if (splashAdCallback != null) {
                    splashAdCallback.onClick();
                }
                AdUnitState adUnitState = InnerSplash.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerSplash innerSplash = InnerSplash.this;
                    SubSlotState subSlotState = innerSplash.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    subDisplayPointLifecycle.click(adUnitState, innerSplash.getInnerResponseInfo(), innerSplash.mapForPoint);
                }
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClose() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerSplash$1$onClose$1(InnerSplash.this, null), 3);
                SplashAdCallback splashAdCallback = InnerSplash.this._splashAdCallback;
                if (splashAdCallback != null) {
                    splashAdCallback.onClose();
                }
                AdUnitState adUnitState = InnerSplash.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerSplash innerSplash = InnerSplash.this;
                    SubSlotState subSlotState = innerSplash.adLinkInfo.getSubSlotState();
                    if (subSlotState != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                        subDisplayPointLifecycle.close(adUnitState, innerSplash.getInnerResponseInfo(), innerSplash.mapForPoint);
                    }
                }
                InnerSplash.this._splashAd = null;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0033  */
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowFail(AdError adError) {
                AdError adError2;
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                adError.getClass();
                AdUnitState adUnitState = InnerSplash.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerSplash innerSplash = InnerSplash.this;
                    SubSlotState subSlotState = innerSplash.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        adError2 = adError;
                    } else {
                        adError2 = adError;
                        SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, false, adError2, null, innerSplash.getInnerResponseInfo(), innerSplash.mapForPoint, 16, null);
                    }
                } else {
                    adError2 = adError;
                }
                InnerSplash.this.showFail(adError2);
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowSuccess() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerSplash$1$onShowSuccess$1(InnerSplash.this, null), 3);
                SplashAdCallback splashAdCallback = InnerSplash.this._splashAdCallback;
                if (splashAdCallback != null) {
                    splashAdCallback.onShowSuccess();
                }
                AdUnitState adUnitState = InnerSplash.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerSplash innerSplash = InnerSplash.this;
                    SubSlotState subSlotState = innerSplash.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, true, null, null, innerSplash.getInnerResponseInfo(), innerSplash.mapForPoint, 24, null);
                }
            }
        };
        this.onPaidEventListener = new OnPaidEventListener() { // from class: com.cms.ad.sdk.inner.InnerSplash.2
            @Override // com.cms.ad.sdk.api.OnPaidEventListener
            public void onPaidEvent(AdValue value) {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                value.getClass();
                InnerSplash.this.adValue = value;
                OnPaidEventListener onPaidEventListener = InnerSplash.this._onPaidEventListener;
                if (onPaidEventListener != null) {
                    onPaidEventListener.onPaidEvent(value);
                }
                AdUnitState adUnitState = InnerSplash.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerSplash innerSplash = InnerSplash.this;
                    SubSlotState subSlotState = innerSplash.adLinkInfo.getSubSlotState();
                    if (subSlotState != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                        subDisplayPointLifecycle.earnMoney(adUnitState, innerSplash.getInnerResponseInfo(), innerSplash.mapForPoint);
                    }
                }
                AppsFlyer appsFlyer = AppsFlyer.INSTANCE;
                appsFlyer.logAdRevenue(InnerSplash.this.adValue, InnerSplash.this.getInnerResponseInfo(), InnerSplash.this.getEcpm(), InnerSplash.this.get_adUnitState(), InnerSplash.this.adLinkInfo);
                appsFlyer.logEventWatchVideo(InnerSplash.this.adValue, InnerSplash.this.getInnerResponseInfo(), InnerSplash.this.getEcpm(), InnerSplash.this.get_adUnitState(), InnerSplash.this.adLinkInfo, InnerSplash.this.mapForPoint);
                FireBase.INSTANCE.logAdRevenue(InnerSplash.this.adValue, InnerSplash.this.getInnerResponseInfo(), InnerSplash.this.getEcpm(), InnerSplash.this.get_adUnitState(), InnerSplash.this.adLinkInfo, InnerSplash.this.mapForPoint);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ensureSplashAd(String str, Continuation<? super SplashAd> continuation) {
        C05761 c05761;
        if (continuation instanceof C05761) {
            c05761 = (C05761) continuation;
            int i2 = c05761.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05761.label = i2 - Integer.MIN_VALUE;
            } else {
                c05761 = new C05761(continuation);
            }
        } else {
            c05761 = new C05761(continuation);
        }
        Object adUnit = c05761.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05761.label;
        if (i3 == 0) {
            b.b(adUnit);
            if (this._splashAd == null) {
                AdUnitCacheManager adUnitCacheManager = AdUnitCacheManager.INSTANCE;
                AdLinkInfo adLinkInfo = this.adLinkInfo;
                c05761.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c05761.label = 1;
                adUnit = adUnitCacheManager.getAdUnit(adLinkInfo, str, c05761);
                if (adUnit == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return this._splashAd;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(adUnit);
        CmsAd cmsAd = (CmsAd) adUnit;
        if (cmsAd instanceof SplashAd) {
            this._splashAd = (SplashAd) cmsAd;
        }
        AdLinkInfo adLinkInfo2 = this.adLinkInfo;
        CmsAd cmsAd2 = this._splashAd;
        this._adUnitState = resolveDisplayAdUnitState(adLinkInfo2, cmsAd2 instanceof StrategyBaseAd ? (StrategyBaseAd) cmsAd2 : null);
        return this._splashAd;
    }

    public static /* synthetic */ Object ensureSplashAd$default(InnerSplash innerSplash, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return innerSplash.ensureSplashAd(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAdUnitState, reason: from getter */
    public final AdUnitState get_adUnitState() {
        return this._adUnitState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getSplashAd, reason: from getter */
    public final SplashAd get_splashAd() {
        return this._splashAd;
    }

    private final void realShow(Activity activity, String bookId) {
        ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new C05791(bookId, activity, null), 3);
    }

    private final void setAdUnitState(AdUnitState adUnitState) {
        this._adUnitState = adUnitState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$0(InnerSplash innerSplash, Activity activity, String str, CoroutineResult coroutineResult) {
        coroutineResult.getClass();
        if (coroutineResult.isSuccess()) {
            innerSplash.realShow(activity, str);
        } else if (coroutineResult instanceof CoroutineResult.Failure) {
            innerSplash.showFail(((CoroutineResult.Failure) coroutineResult).getAdError());
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFail(AdError adError) {
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05801(null), 3);
        SplashAdCallback splashAdCallback = this._splashAdCallback;
        if (splashAdCallback != null) {
            splashAdCallback.onShowFail(adError);
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        SplashAd splashAd = this._splashAd;
        if (splashAd != null) {
            splashAd.destroy();
        }
        this._splashAd = null;
        this._splashAdCallback = null;
        this._onPaidEventListener = null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdChannel() {
        String adChannel;
        SplashAd splashAd = get_splashAd();
        return (splashAd == null || (adChannel = splashAd.getAdChannel()) == null) ? "" : adChannel;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdUnitId() {
        String adUnitId;
        SplashAd splashAd = get_splashAd();
        return (splashAd == null || (adUnitId = splashAd.getAdUnitId()) == null) ? "" : adUnitId;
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
        SplashAd splashAd = get_splashAd();
        return adRevenuePriceResolver.resolveBasePrice(splashAd != null ? splashAd.getEcpm() : 0.0d, get_adUnitState());
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @Nullable
    public ResponseInfo getInnerResponseInfo() {
        AdValue adValue;
        UnitConfig unitConfig;
        SplashAd splashAd = get_splashAd();
        ResponseInfo responseInfoResolveDisplayResponseInfo = resolveDisplayResponseInfo(splashAd != null ? splashAd.getResponseInfo() : null, get_adUnitState());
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
        SplashAd splashAd = get_splashAd();
        return (splashAd == null || (placeId = splashAd.getPlaceId()) == null) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : placeId;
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
        C05771 c05771;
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
        if (continuation instanceof C05771) {
            c05771 = (C05771) continuation;
            int i2 = c05771.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05771.label = i2 - Integer.MIN_VALUE;
            } else {
                c05771 = new C05771(continuation);
            }
        } else {
            c05771 = new C05771(continuation);
        }
        Object objEnsureSplashAd$default = c05771.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05771.label;
        if (i3 == 0) {
            b.b(objEnsureSplashAd$default);
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05782(null), 3);
            AdUnitState adUnitState3 = get_adUnitState();
            if (adUnitState3 != null && (subSlotState = this.adLinkInfo.getSubSlotState()) != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                subDisplayPointLifecycle.canShowStart(System.currentTimeMillis(), adUnitState3, getInnerResponseInfo(), z, this.mapForPoint);
            }
            z2 = z;
            c05771.Z$0 = z2;
            c05771.label = 1;
            objEnsureSplashAd$default = ensureSplashAd$default(this, null, c05771, 1, null);
            if (objEnsureSplashAd$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            boolean z5 = c05771.Z$0;
            b.b(objEnsureSplashAd$default);
            z2 = z5;
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z4 = c05771.Z$0;
            b.b(objEnsureSplashAd$default);
        }
        zBooleanValue = ((Boolean) objEnsureSplashAd$default).booleanValue();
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
        SplashAd splashAd = (SplashAd) objEnsureSplashAd$default;
        if (splashAd != null) {
            c05771.Z$0 = z2;
            c05771.label = 2;
            objEnsureSplashAd$default = splashAd.isReady(c05771);
            if (objEnsureSplashAd$default != coroutine_suspended) {
                z4 = z2;
                zBooleanValue = ((Boolean) objEnsureSplashAd$default).booleanValue();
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

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this._onPaidEventListener = onPaidEventListener;
    }

    @Override // com.cms.ad.sdk.api.splash.SplashAd
    public void setSplashAdCallback(@NotNull SplashAdCallback splashAdCallback) {
        splashAdCallback.getClass();
        this._splashAdCallback = splashAdCallback;
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    public void setTAG(@NotNull String str) {
        str.getClass();
        this.TAG = str;
    }

    @Override // com.cms.ad.sdk.api.splash.SplashAd
    @Nullable
    public Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        this.mapForPoint = kotlin.collections.b.p(map);
        if (str == null) {
            str = "";
        }
        this._splashAd = null;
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
            UmpManager.checkUmp$default(companion.getInstance(applicationContext), activity, false, false, new wd0(this, 13, activity, str), 6, null);
        }
        return Unit.a;
    }
}
