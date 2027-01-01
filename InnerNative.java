package com.cms.ad.sdk.inner;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.nativeAd.NativeAdBinder;
import com.cms.ad.sdk.api.nativeAd.NativeAdCallback;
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
import com.explorestack.protobuf.openrtb.LossReason;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.es2;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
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
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020'H\u0016J\b\u0010,\u001a\u00020\bH\u0016J\u0010\u0010-\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\n\u0010.\u001a\u0004\u0018\u00010/H\u0016JD\u00100\u001a\u00020'2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0%H\u0096@¢\u0006\u0002\u00107J(\u00108\u001a\u00020'2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010\u0012\u001a\u00020\bH\u0002J\u0010\u00109\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010:\u001a\u00020\bH\u0016J\b\u0010;\u001a\u00020\bH\u0016J\b\u0010<\u001a\u00020\bH\u0016J\n\u0010=\u001a\u0004\u0018\u00010>H\u0016J\b\u0010?\u001a\u00020\bH\u0016J\b\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u00020\bH\u0016J\n\u0010C\u001a\u0004\u0018\u00010\bH\u0016J\u000e\u0010D\u001a\u00020EH\u0096@¢\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u00020E2\u0006\u0010H\u001a\u00020EH\u0096@¢\u0006\u0002\u0010IJ\b\u0010J\u001a\u00020\bH\u0016J\b\u0010K\u001a\u00020AH\u0016J\b\u0010L\u001a\u00020\bH\u0016J\n\u0010M\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010N\u001a\u00020\u0004H\u0016J\n\u0010O\u001a\u0004\u0018\u00010/H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/cms/ad/sdk/inner/InnerNative;", "Lcom/cms/ad/sdk/inner/InnerBaseAd;", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "<init>", "(Lcom/cms/ad/sdk/request/AdLinkInfo;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "_nativeAd", "nativeAd", "getNativeAd", "()Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "ensureNativeAd", "bookId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "_adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "value", "adUnitState", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "setAdUnitState", "(Lcom/cms/ad/sdk/request/AdUnitState;)V", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "_onPaidEventListener", "nativeAdCallback", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdCallback;", "_nativeAdCallback", "adValue", "Lcom/cms/ad/sdk/api/AdValue;", "mapForPoint", "", "showFail", "", "adError", "Lcom/cms/ad/sdk/api/AdError;", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "registerView", "activity", "Landroid/app/Activity;", "container", "Landroid/view/ViewGroup;", "nativeAdBinder", "Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;", "(Landroid/app/Activity;Landroid/view/ViewGroup;Lcom/cms/ad/sdk/api/nativeAd/NativeAdBinder;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "realShow", "setNativeAdCallback", "getTitle", "getBody", "callToAction", "getIcon", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd$Image;", "getStore", "getStarRating", "", "getAdvertiser", "getPrice", "isReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReadyInner", "isInnerCall", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedId", "getEcpm", "getAdChannel", "getStrategy", "getCmsAdLinkInfo", "getInnerResponseInfo", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InnerNative extends InnerBaseAd implements NativeAd {

    @NotNull
    private String TAG;

    @Nullable
    private AdUnitState _adUnitState;

    @Nullable
    private NativeAd _nativeAd;

    @Nullable
    private NativeAdCallback _nativeAdCallback;

    @Nullable
    private OnPaidEventListener _onPaidEventListener;

    @NotNull
    private AdLinkInfo adLinkInfo;

    @Nullable
    private AdValue adValue;

    @NotNull
    private Map<String, String> mapForPoint;

    @Nullable
    private NativeAdCallback nativeAdCallback;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerNative$ensureNativeAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerNative", f = "InnerNative.kt", i = {0}, l = {40}, m = "ensureNativeAd", n = {"bookId"}, nl = {41}, s = {"L$0"}, v = 2)
    public static final class C05651 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05651(Continuation<? super C05651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerNative.this.ensureNativeAd(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerNative$isReadyInner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerNative", f = "InnerNative.kt", i = {0, 1}, l = {266, 266}, m = "isReadyInner", n = {"isInnerCall", "isInnerCall"}, nl = {266, 267}, s = {"Z$0", "Z$0"}, v = 2)
    public static final class C05661 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05661(Continuation<? super C05661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerNative.this.isReadyInner(false, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerNative$isReadyInner$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerNative$isReadyInner$2", f = "InnerNative.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class C05672 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05672(Continuation<? super C05672> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerNative.this.new C05672(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05672) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerNative innerNative = InnerNative.this;
                this.label = 1;
                if (innerNative.checkCache(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerNative$realShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerNative$realShow$1", f = "InnerNative.kt", i = {1, 2}, l = {190, 195, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE}, m = "invokeSuspend", n = {"responseInfo", "responseInfo"}, nl = {191, 196, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, s = {"L$0", "L$0"}, v = 2)
    public static final class C05681 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $bookId;
        final /* synthetic */ ViewGroup $container;
        final /* synthetic */ NativeAdBinder $nativeAdBinder;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerNative$realShow$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerNative$realShow$1$6", f = "InnerNative.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, nl = {209}, s = {}, v = 2)
        public static final class AnonymousClass6 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ InnerNative this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(InnerNative innerNative, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.this$0 = innerNative;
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
                    InnerNative innerNative = this.this$0;
                    String subSlotId = innerNative.adLinkInfo.getSubSlotId();
                    AdUnitState adUnitState = this.this$0.get_adUnitState();
                    if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                        adUnitId = "";
                    }
                    this.label = 1;
                    if (innerNative.onAdUnitCallShow(subSlotId, adUnitId, this) == coroutine_suspended) {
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
        public C05681(String str, Activity activity, ViewGroup viewGroup, NativeAdBinder nativeAdBinder, Continuation<? super C05681> continuation) {
            super(2, continuation);
            this.$bookId = str;
            this.$activity = activity;
            this.$container = viewGroup;
            this.$nativeAdBinder = nativeAdBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerNative.this.new C05681(this.$bookId, this.$activity, this.$container, this.$nativeAdBinder, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05681) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0081  */
        /* JADX WARN: Code duplicated, block: B:30:0x0089  */
        /* JADX WARN: Code duplicated, block: B:32:0x0095  */
        /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:51:0x00df  */
        /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:61:0x0129  */
        /* JADX WARN: Code duplicated, block: B:64:0x015b  */
        /* JADX WARN: Code duplicated, block: B:67:0x017a  */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0177, code lost:
        
            if (com.cms.ad.sdk.api.nativeAd.NativeAd.registerView$default(r0, r2, r2, r3, r4, null, r16, 16, null) == r9) goto L66;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 394
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.inner.InnerNative.C05681.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerNative$showFail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerNative$showFail$1", f = "InnerNative.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, nl = {68}, s = {}, v = 2)
    public static final class C05691 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05691(Continuation<? super C05691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerNative.this.new C05691(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05691) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String adUnitId;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerNative innerNative = InnerNative.this;
                String subSlotId = innerNative.adLinkInfo.getSubSlotId();
                AdUnitState adUnitState = InnerNative.this.get_adUnitState();
                if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                    adUnitId = "";
                }
                this.label = 1;
                if (innerNative.onAdUnitShowFail(subSlotId, adUnitId, this) == coroutine_suspended) {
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

    public InnerNative(@NotNull AdLinkInfo adLinkInfo) {
        adLinkInfo.getClass();
        this.adLinkInfo = adLinkInfo;
        this.TAG = "InnerNative";
        this.mapForPoint = kotlin.collections.b.d();
        this.onPaidEventListener = new OnPaidEventListener() { // from class: com.cms.ad.sdk.inner.InnerNative.1
            @Override // com.cms.ad.sdk.api.OnPaidEventListener
            public void onPaidEvent(AdValue value) {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                value.getClass();
                InnerNative.this.adValue = value;
                OnPaidEventListener onPaidEventListener = InnerNative.this._onPaidEventListener;
                if (onPaidEventListener != null) {
                    onPaidEventListener.onPaidEvent(value);
                }
                AdUnitState adUnitState = InnerNative.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerNative innerNative = InnerNative.this;
                    SubSlotState subSlotState = innerNative.adLinkInfo.getSubSlotState();
                    if (subSlotState != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                        subDisplayPointLifecycle.earnMoney(adUnitState, innerNative.getInnerResponseInfo(), innerNative.mapForPoint);
                    }
                }
                AppsFlyer appsFlyer = AppsFlyer.INSTANCE;
                appsFlyer.logAdRevenue(InnerNative.this.adValue, InnerNative.this.getInnerResponseInfo(), InnerNative.this.getEcpm(), InnerNative.this.get_adUnitState(), InnerNative.this.adLinkInfo);
                appsFlyer.logEventWatchVideo(InnerNative.this.adValue, InnerNative.this.getInnerResponseInfo(), InnerNative.this.getEcpm(), InnerNative.this.get_adUnitState(), InnerNative.this.adLinkInfo, InnerNative.this.mapForPoint);
                FireBase.INSTANCE.logAdRevenue(InnerNative.this.adValue, InnerNative.this.getInnerResponseInfo(), InnerNative.this.getEcpm(), InnerNative.this.get_adUnitState(), InnerNative.this.adLinkInfo, InnerNative.this.mapForPoint);
            }
        };
        this.nativeAdCallback = new NativeAdCallback() { // from class: com.cms.ad.sdk.inner.InnerNative.2
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClick() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                NativeAdCallback nativeAdCallback = InnerNative.this._nativeAdCallback;
                if (nativeAdCallback != null) {
                    nativeAdCallback.onClick();
                }
                AdUnitState adUnitState = InnerNative.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerNative innerNative = InnerNative.this;
                    SubSlotState subSlotState = innerNative.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    subDisplayPointLifecycle.click(adUnitState, innerNative.getInnerResponseInfo(), innerNative.mapForPoint);
                }
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClose() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerNative$2$onClose$1(InnerNative.this, null), 3);
                NativeAdCallback nativeAdCallback = InnerNative.this._nativeAdCallback;
                if (nativeAdCallback != null) {
                    nativeAdCallback.onClose();
                }
                AdUnitState adUnitState = InnerNative.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerNative innerNative = InnerNative.this;
                    SubSlotState subSlotState = innerNative.adLinkInfo.getSubSlotState();
                    if (subSlotState != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                        subDisplayPointLifecycle.close(adUnitState, innerNative.getInnerResponseInfo(), innerNative.mapForPoint);
                    }
                }
                InnerNative.this._nativeAd = null;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0033  */
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowFail(AdError adError) {
                AdError adError2;
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                adError.getClass();
                AdUnitState adUnitState = InnerNative.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerNative innerNative = InnerNative.this;
                    SubSlotState subSlotState = innerNative.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        adError2 = adError;
                    } else {
                        adError2 = adError;
                        SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, false, adError2, null, innerNative.getInnerResponseInfo(), innerNative.mapForPoint, 16, null);
                    }
                } else {
                    adError2 = adError;
                }
                InnerNative.this.showFail(adError2);
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowSuccess() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerNative$2$onShowSuccess$1(InnerNative.this, null), 3);
                NativeAdCallback nativeAdCallback = InnerNative.this._nativeAdCallback;
                if (nativeAdCallback != null) {
                    nativeAdCallback.onShowSuccess();
                }
                AdUnitState adUnitState = InnerNative.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerNative innerNative = InnerNative.this;
                    SubSlotState subSlotState = innerNative.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, true, null, null, innerNative.getInnerResponseInfo(), innerNative.mapForPoint, 24, null);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ensureNativeAd(String str, Continuation<? super NativeAd> continuation) {
        C05651 c05651;
        if (continuation instanceof C05651) {
            c05651 = (C05651) continuation;
            int i2 = c05651.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05651.label = i2 - Integer.MIN_VALUE;
            } else {
                c05651 = new C05651(continuation);
            }
        } else {
            c05651 = new C05651(continuation);
        }
        Object adUnit = c05651.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05651.label;
        if (i3 == 0) {
            b.b(adUnit);
            if (this._nativeAd == null) {
                AdUnitCacheManager adUnitCacheManager = AdUnitCacheManager.INSTANCE;
                AdLinkInfo adLinkInfo = this.adLinkInfo;
                c05651.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c05651.label = 1;
                adUnit = adUnitCacheManager.getAdUnit(adLinkInfo, str, c05651);
                if (adUnit == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return this._nativeAd;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(adUnit);
        CmsAd cmsAd = (CmsAd) adUnit;
        if (cmsAd instanceof NativeAd) {
            this._nativeAd = (NativeAd) cmsAd;
        }
        AdLinkInfo adLinkInfo2 = this.adLinkInfo;
        CmsAd cmsAd2 = this._nativeAd;
        this._adUnitState = resolveDisplayAdUnitState(adLinkInfo2, cmsAd2 instanceof StrategyBaseAd ? (StrategyBaseAd) cmsAd2 : null);
        return this._nativeAd;
    }

    public static /* synthetic */ Object ensureNativeAd$default(InnerNative innerNative, String str, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        return innerNative.ensureNativeAd(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAdUnitState, reason: from getter */
    public final AdUnitState get_adUnitState() {
        return this._adUnitState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getNativeAd, reason: from getter */
    public final NativeAd get_nativeAd() {
        return this._nativeAd;
    }

    private final void realShow(Activity activity, ViewGroup container, NativeAdBinder nativeAdBinder, String bookId) {
        ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new C05681(bookId, activity, container, nativeAdBinder, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerView$lambda$0(InnerNative innerNative, Activity activity, ViewGroup viewGroup, NativeAdBinder nativeAdBinder, String str, CoroutineResult coroutineResult) {
        coroutineResult.getClass();
        if (coroutineResult.isSuccess()) {
            innerNative.realShow(activity, viewGroup, nativeAdBinder, str);
        } else if (coroutineResult instanceof CoroutineResult.Failure) {
            innerNative.showFail(((CoroutineResult.Failure) coroutineResult).getAdError());
        }
        return Unit.a;
    }

    private final void setAdUnitState(AdUnitState adUnitState) {
        this._adUnitState = adUnitState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFail(AdError adError) {
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05691(null), 3);
        NativeAdCallback nativeAdCallback = this._nativeAdCallback;
        if (nativeAdCallback != null) {
            nativeAdCallback.onShowFail(adError);
        }
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @NotNull
    public String callToAction() {
        String strCallToAction;
        NativeAd nativeAd = get_nativeAd();
        return (nativeAd == null || (strCallToAction = nativeAd.callToAction()) == null) ? "" : strCallToAction;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        NativeAd nativeAd = this._nativeAd;
        if (nativeAd != null) {
            nativeAd.destroy();
        }
        this._nativeAd = null;
        this._nativeAdCallback = null;
        this._onPaidEventListener = null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdChannel() {
        String adChannel;
        NativeAd nativeAd = get_nativeAd();
        return (nativeAd == null || (adChannel = nativeAd.getAdChannel()) == null) ? "" : adChannel;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdUnitId() {
        String adUnitId;
        NativeAd nativeAd = get_nativeAd();
        return (nativeAd == null || (adUnitId = nativeAd.getAdUnitId()) == null) ? "" : adUnitId;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @NotNull
    public String getAdvertiser() {
        String advertiser;
        NativeAd nativeAd = get_nativeAd();
        return (nativeAd == null || (advertiser = nativeAd.getAdvertiser()) == null) ? "" : advertiser;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @NotNull
    public String getBody() {
        String body;
        NativeAd nativeAd = get_nativeAd();
        return (nativeAd == null || (body = nativeAd.getBody()) == null) ? "" : body;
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
        NativeAd nativeAd = get_nativeAd();
        return adRevenuePriceResolver.resolveBasePrice(nativeAd != null ? nativeAd.getEcpm() : 0.0d, get_adUnitState());
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public NativeAd.Image getIcon() {
        NativeAd nativeAd = get_nativeAd();
        if (nativeAd != null) {
            return nativeAd.getIcon();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @Nullable
    public ResponseInfo getInnerResponseInfo() {
        AdValue adValue;
        UnitConfig unitConfig;
        NativeAd nativeAd = get_nativeAd();
        ResponseInfo responseInfoResolveDisplayResponseInfo = resolveDisplayResponseInfo(nativeAd != null ? nativeAd.getResponseInfo() : null, get_adUnitState());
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
        NativeAd nativeAd = get_nativeAd();
        return (nativeAd == null || (placeId = nativeAd.getPlaceId()) == null) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : placeId;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public String getPrice() {
        NativeAd nativeAd = get_nativeAd();
        if (nativeAd != null) {
            return nativeAd.getPrice();
        }
        return null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public ResponseInfo getResponseInfo() {
        return getInnerResponseInfo();
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    public double getStarRating() {
        NativeAd nativeAd = get_nativeAd();
        if (nativeAd != null) {
            return nativeAd.getStarRating();
        }
        return 0.0d;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @NotNull
    public String getStore() {
        String store;
        NativeAd nativeAd = get_nativeAd();
        return (nativeAd == null || (store = nativeAd.getStore()) == null) ? "" : store;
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

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @NotNull
    public String getTitle() {
        String title;
        NativeAd nativeAd = get_nativeAd();
        return (nativeAd == null || (title = nativeAd.getTitle()) == null) ? "" : title;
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
        C05661 c05661;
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
        if (continuation instanceof C05661) {
            c05661 = (C05661) continuation;
            int i2 = c05661.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05661.label = i2 - Integer.MIN_VALUE;
            } else {
                c05661 = new C05661(continuation);
            }
        } else {
            c05661 = new C05661(continuation);
        }
        Object objEnsureNativeAd$default = c05661.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05661.label;
        if (i3 == 0) {
            b.b(objEnsureNativeAd$default);
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05672(null), 3);
            AdUnitState adUnitState3 = get_adUnitState();
            if (adUnitState3 != null && (subSlotState = this.adLinkInfo.getSubSlotState()) != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                subDisplayPointLifecycle.canShowStart(System.currentTimeMillis(), adUnitState3, getInnerResponseInfo(), z, this.mapForPoint);
            }
            z2 = z;
            c05661.Z$0 = z2;
            c05661.label = 1;
            objEnsureNativeAd$default = ensureNativeAd$default(this, null, c05661, 1, null);
            if (objEnsureNativeAd$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            boolean z5 = c05661.Z$0;
            b.b(objEnsureNativeAd$default);
            z2 = z5;
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z4 = c05661.Z$0;
            b.b(objEnsureNativeAd$default);
        }
        zBooleanValue = ((Boolean) objEnsureNativeAd$default).booleanValue();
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
        NativeAd nativeAd = (NativeAd) objEnsureNativeAd$default;
        if (nativeAd != null) {
            c05661.Z$0 = z2;
            c05661.label = 2;
            objEnsureNativeAd$default = nativeAd.isReady(c05661);
            if (objEnsureNativeAd$default != coroutine_suspended) {
                z4 = z2;
                zBooleanValue = ((Boolean) objEnsureNativeAd$default).booleanValue();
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

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    @Nullable
    public Object registerView(@NotNull Activity activity, @NotNull ViewGroup viewGroup, @NotNull NativeAdBinder nativeAdBinder, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        this.mapForPoint = kotlin.collections.b.p(map);
        String str2 = str == null ? "" : str;
        this._nativeAd = null;
        this._adUnitState = null;
        if (!isActivityValid(activity)) {
            showFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            return Unit.a;
        }
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        if (cmsSdkConfig != null ? cmsSdkConfig.getUseUmpForInit() : true) {
            realShow(activity, viewGroup, nativeAdBinder, str2);
        } else {
            UmpManager.Companion companion = UmpManager.INSTANCE;
            Context applicationContext = activity.getApplicationContext();
            applicationContext.getClass();
            UmpManager.checkUmp$default(companion.getInstance(applicationContext), activity, false, false, new es2(this, activity, viewGroup, nativeAdBinder, str2), 6, null);
        }
        return Unit.a;
    }

    @Override // com.cms.ad.sdk.api.nativeAd.NativeAd
    public void setNativeAdCallback(@NotNull NativeAdCallback nativeAdCallback) {
        nativeAdCallback.getClass();
        this._nativeAdCallback = nativeAdCallback;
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
