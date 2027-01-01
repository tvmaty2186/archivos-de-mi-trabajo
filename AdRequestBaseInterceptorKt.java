package com.cms.ad.sdk.interceptor;

import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.banner.BannerAd;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.cache.AdUnitCacheManager;
import com.cms.ad.sdk.cache.AdUnitLoadStatus;
import com.cms.ad.sdk.cache.AdUnitStatus;
import com.cms.ad.sdk.cache.AdUnitStatusManager;
import com.cms.ad.sdk.cache.SubSlotCacheManager;
import com.cms.ad.sdk.core.AdLoadInfo;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.core.AdUnitLifecycle;
import com.cms.ad.sdk.core.LoadInfoCallback;
import com.cms.ad.sdk.core.LoadSuccessInfo;
import com.cms.ad.sdk.inner.InnerBanner;
import com.cms.ad.sdk.inner.InnerInterstitial;
import com.cms.ad.sdk.inner.InnerNative;
import com.cms.ad.sdk.inner.InnerReward;
import com.cms.ad.sdk.inner.InnerSplash;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.request.SubSlotState;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.strategy.AdStrategy;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.cms.ad.sdk.strategy.StrategyBaseAd;
import com.cms.ad.sdk.strategy.gam.GamDirectLoader;
import com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader;
import com.explorestack.protobuf.openrtb.LossReason;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cv9;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l57;
import defpackage.m55;
import defpackage.u44;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yz0;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aK\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042$\u0010\n\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\r\u0010\u000e\u001a.\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000f\u0010\u000e\u001a6\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aF\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042$\u0010\n\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0006H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001a\u0010\u001b\u001a*\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroid/content/Context;", "context", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdUnitState;", "adUnitState", "Lkotlin/Function3;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "", "callback", "startLoadAdUnit", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lu44;)V", "loadMetaS2sAd", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadGamDirectAd", "Lcom/cms/ad/sdk/strategy/AdStrategy;", "strategy", "loadMainStrategyAd", "(Lcom/cms/ad/sdk/strategy/AdStrategy;Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data", "notifyRegisterAdLoadInfo", "(Ljava/lang/Object;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;)V", "", "checkAdUnitShareIsInCache", "(Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lu44;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addSubDisplayPointToCache", "(Lcom/cms/ad/sdk/request/AdLinkInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAdUnitToCache", "(Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AdRequestBaseInterceptorKt {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Const.AdType.values().length];
            try {
                iArr[Const.AdType.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Const.AdType.REWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Const.AdType.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Const.AdType.SPLASH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Const.AdType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Const.AdType.SPLASH_FULL_SCREEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$checkAdUnitShareIsInCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt", f = "AdRequestBaseInterceptor.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {252, 254, 261}, m = "checkAdUnitShareIsInCache", n = {"adLinkInfo", "adUnitState", "callback", "adLinkInfo", "adUnitState", "callback", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-AdRequestBaseInterceptorKt$checkAdUnitShareIsInCache$3", "adLinkInfo", "adUnitState", "callback", "$this$forEach$iv", "element$iv", "it", "ad", "res", "$i$f$forEach", "$i$a$-forEach-AdRequestBaseInterceptorKt$checkAdUnitShareIsInCache$3"}, nl = {253, 255, 262}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRequestBaseInterceptorKt.checkAdUnitShareIsInCache(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadGamDirectAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt", f = "AdRequestBaseInterceptor.kt", i = {0, 0, 0}, l = {TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173}, m = "loadGamDirectAd", n = {"context", "adLinkInfo", "adUnitState"}, nl = {175}, s = {"L$0", "L$1", "L$2"}, v = 2)
    public static final class C05821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05821(Continuation<? super C05821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRequestBaseInterceptorKt.loadGamDirectAd(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadGamDirectAd$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "<anonymous>", "(Lws1;)Lcom/cms/ad/sdk/strategy/CoroutineResult;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadGamDirectAd$2", f = "AdRequestBaseInterceptor.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super CoroutineResult<? extends Object>>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ AdUnitState $adUnitState;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$adLinkInfo = adLinkInfo;
            this.$adUnitState = adUnitState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$adLinkInfo, this.$adUnitState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super CoroutineResult<? extends Object>> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            GamDirectLoader gamDirectLoader = GamDirectLoader.INSTANCE;
            Context context = this.$context;
            AdLinkInfo adLinkInfo = this.$adLinkInfo;
            AdUnitState adUnitState = this.$adUnitState;
            this.label = 1;
            Object objLoad = gamDirectLoader.load(context, adLinkInfo, adUnitState, this);
            return objLoad == coroutine_suspended ? coroutine_suspended : objLoad;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt", f = "AdRequestBaseInterceptor.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, l = {186, 192, 198, 204, 210}, m = "loadMainStrategyAd", n = {"strategy", "context", "adLinkInfo", "adUnitState", "strategy", "context", "adLinkInfo", "adUnitState", "strategy", "context", "adLinkInfo", "adUnitState", "strategy", "context", "adLinkInfo", "adUnitState", "strategy", "context", "adLinkInfo", "adUnitState"}, nl = {188, 194, 200, 206, 212}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    public static final class C05831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C05831(Continuation<? super C05831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRequestBaseInterceptorKt.loadMainStrategyAd(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lws1;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "<anonymous>", "(Lws1;)Lcom/cms/ad/sdk/strategy/CoroutineResult;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$2", f = "AdRequestBaseInterceptor.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class C05842 extends SuspendLambda implements Function2<ws1, Continuation<? super CoroutineResult<? extends List<? extends InterstitialAd>>>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ AdUnitState $adUnitState;
        final /* synthetic */ Context $context;
        final /* synthetic */ AdStrategy $strategy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05842(AdStrategy adStrategy, Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super C05842> continuation) {
            super(2, continuation);
            this.$strategy = adStrategy;
            this.$context = context;
            this.$adLinkInfo = adLinkInfo;
            this.$adUnitState = adUnitState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05842(this.$strategy, this.$context, this.$adLinkInfo, this.$adUnitState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super CoroutineResult<? extends List<? extends InterstitialAd>>> continuation) {
            return ((C05842) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            AdStrategy adStrategy = this.$strategy;
            Context context = this.$context;
            AdLinkInfo adLinkInfo = this.$adLinkInfo;
            AdUnitState adUnitState = this.$adUnitState;
            this.label = 1;
            Object objLoadInterstitialAd = adStrategy.loadInterstitialAd(context, adLinkInfo, adUnitState, this);
            return objLoadInterstitialAd == coroutine_suspended ? coroutine_suspended : objLoadInterstitialAd;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lws1;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "Lcom/cms/ad/sdk/api/reward/RewardAd;", "<anonymous>", "(Lws1;)Lcom/cms/ad/sdk/strategy/CoroutineResult;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$3", f = "AdRequestBaseInterceptor.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super CoroutineResult<? extends List<? extends RewardAd>>>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ AdUnitState $adUnitState;
        final /* synthetic */ Context $context;
        final /* synthetic */ AdStrategy $strategy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AdStrategy adStrategy, Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$strategy = adStrategy;
            this.$context = context;
            this.$adLinkInfo = adLinkInfo;
            this.$adUnitState = adUnitState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$strategy, this.$context, this.$adLinkInfo, this.$adUnitState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super CoroutineResult<? extends List<? extends RewardAd>>> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            AdStrategy adStrategy = this.$strategy;
            Context context = this.$context;
            AdLinkInfo adLinkInfo = this.$adLinkInfo;
            AdUnitState adUnitState = this.$adUnitState;
            this.label = 1;
            Object objLoadRewardAd = adStrategy.loadRewardAd(context, adLinkInfo, adUnitState, this);
            return objLoadRewardAd == coroutine_suspended ? coroutine_suspended : objLoadRewardAd;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lws1;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "Lcom/cms/ad/sdk/api/banner/BannerAd;", "<anonymous>", "(Lws1;)Lcom/cms/ad/sdk/strategy/CoroutineResult;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$4", f = "AdRequestBaseInterceptor.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<ws1, Continuation<? super CoroutineResult<? extends List<? extends BannerAd>>>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ AdUnitState $adUnitState;
        final /* synthetic */ Context $context;
        final /* synthetic */ AdStrategy $strategy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AdStrategy adStrategy, Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$strategy = adStrategy;
            this.$context = context;
            this.$adLinkInfo = adLinkInfo;
            this.$adUnitState = adUnitState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$strategy, this.$context, this.$adLinkInfo, this.$adUnitState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super CoroutineResult<? extends List<? extends BannerAd>>> continuation) {
            return ((AnonymousClass4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            AdStrategy adStrategy = this.$strategy;
            Context context = this.$context;
            AdLinkInfo adLinkInfo = this.$adLinkInfo;
            AdUnitState adUnitState = this.$adUnitState;
            this.label = 1;
            Object objLoadBannerAd = adStrategy.loadBannerAd(context, adLinkInfo, adUnitState, this);
            return objLoadBannerAd == coroutine_suspended ? coroutine_suspended : objLoadBannerAd;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lws1;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "Lcom/cms/ad/sdk/api/splash/SplashAd;", "<anonymous>", "(Lws1;)Lcom/cms/ad/sdk/strategy/CoroutineResult;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$5", f = "AdRequestBaseInterceptor.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<ws1, Continuation<? super CoroutineResult<? extends List<? extends SplashAd>>>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ AdUnitState $adUnitState;
        final /* synthetic */ Context $context;
        final /* synthetic */ AdStrategy $strategy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(AdStrategy adStrategy, Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$strategy = adStrategy;
            this.$context = context;
            this.$adLinkInfo = adLinkInfo;
            this.$adUnitState = adUnitState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$strategy, this.$context, this.$adLinkInfo, this.$adUnitState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super CoroutineResult<? extends List<? extends SplashAd>>> continuation) {
            return ((AnonymousClass5) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            AdStrategy adStrategy = this.$strategy;
            Context context = this.$context;
            AdLinkInfo adLinkInfo = this.$adLinkInfo;
            AdUnitState adUnitState = this.$adUnitState;
            this.label = 1;
            Object objLoadSplashAd = adStrategy.loadSplashAd(context, adLinkInfo, adUnitState, this);
            return objLoadSplashAd == coroutine_suspended ? coroutine_suspended : objLoadSplashAd;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lws1;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "<anonymous>", "(Lws1;)Lcom/cms/ad/sdk/strategy/CoroutineResult;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMainStrategyAd$6", f = "AdRequestBaseInterceptor.kt", i = {}, l = {LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<ws1, Continuation<? super CoroutineResult<? extends List<? extends NativeAd>>>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ AdUnitState $adUnitState;
        final /* synthetic */ Context $context;
        final /* synthetic */ AdStrategy $strategy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(AdStrategy adStrategy, Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$strategy = adStrategy;
            this.$context = context;
            this.$adLinkInfo = adLinkInfo;
            this.$adUnitState = adUnitState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$strategy, this.$context, this.$adLinkInfo, this.$adUnitState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super CoroutineResult<? extends List<? extends NativeAd>>> continuation) {
            return ((AnonymousClass6) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            AdStrategy adStrategy = this.$strategy;
            Context context = this.$context;
            AdLinkInfo adLinkInfo = this.$adLinkInfo;
            AdUnitState adUnitState = this.$adUnitState;
            this.label = 1;
            Object objLoadNativeAd = adStrategy.loadNativeAd(context, adLinkInfo, adUnitState, this);
            return objLoadNativeAd == coroutine_suspended ? coroutine_suspended : objLoadNativeAd;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMetaS2sAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt", f = "AdRequestBaseInterceptor.kt", i = {0, 0, 0}, l = {162}, m = "loadMetaS2sAd", n = {"context", "adLinkInfo", "adUnitState"}, nl = {164}, s = {"L$0", "L$1", "L$2"}, v = 2)
    public static final class C05851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05851(Continuation<? super C05851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRequestBaseInterceptorKt.loadMetaS2sAd(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMetaS2sAd$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "<anonymous>", "(Lws1;)Lcom/cms/ad/sdk/strategy/CoroutineResult;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$loadMetaS2sAd$2", f = "AdRequestBaseInterceptor.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class C05862 extends SuspendLambda implements Function2<ws1, Continuation<? super CoroutineResult<? extends Object>>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ AdUnitState $adUnitState;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05862(Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super C05862> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$adLinkInfo = adLinkInfo;
            this.$adUnitState = adUnitState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05862(this.$context, this.$adLinkInfo, this.$adUnitState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super CoroutineResult<? extends Object>> continuation) {
            return ((C05862) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
            Context context = this.$context;
            AdLinkInfo adLinkInfo = this.$adLinkInfo;
            AdUnitState adUnitState = this.$adUnitState;
            this.label = 1;
            Object objLoad = metaS2sLoader.load(context, adLinkInfo, adUnitState, this);
            return objLoad == coroutine_suspended ? coroutine_suspended : objLoad;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$startLoadAdUnit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$startLoadAdUnit$1", f = "AdRequestBaseInterceptor.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8}, l = {52, 80, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 130, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 134, 136, 139, 144}, m = "invokeSuspend", n = {"source", "strategy", "isMetaS2s", "source", "strategy", "isMetaS2s", "source", "strategy", "isMetaS2s", "source", "strategy", "isMetaS2s", "checkAdUnitIsInCache", "source", "strategy", "isMetaS2s", "checkAdUnitIsInCache", "source", "strategy", "it", "isMetaS2s", "checkAdUnitIsInCache", "$i$a$-let-AdRequestBaseInterceptorKt$startLoadAdUnit$1$result$1", "source", "strategy", "isMetaS2s", "checkAdUnitIsInCache", "source", "strategy", "result", "isMetaS2s", "checkAdUnitIsInCache", "source", "strategy", "result", "isMetaS2s", "checkAdUnitIsInCache"}, nl = {50, 81, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 140, 145}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "Z$1", "L$0", "L$1", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "Z$1", "I$0", "L$0", "L$1", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "Z$1"}, v = 2)
    public static final class C05871 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ AdUnitState $adUnitState;
        final /* synthetic */ u44 $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ Ref$ObjectRef<xh5> $shareRequestJob;
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;

        /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$startLoadAdUnit$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$startLoadAdUnit$1$2", f = "AdRequestBaseInterceptor.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE}, s = {}, v = 2)
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            final /* synthetic */ AdLinkInfo $adLinkInfo;
            final /* synthetic */ AdUnitState $adUnitState;
            final /* synthetic */ u44 $callback;
            final /* synthetic */ Ref$ObjectRef<xh5> $shareRequestJob;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AdUnitState adUnitState, u44 u44Var, AdLinkInfo adLinkInfo, Ref$ObjectRef<xh5> ref$ObjectRef, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$adUnitState = adUnitState;
                this.$callback = u44Var;
                this.$adLinkInfo = adLinkInfo;
                this.$shareRequestJob = ref$ObjectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$adUnitState, this.$callback, this.$adLinkInfo, this.$shareRequestJob, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    b.b(obj);
                    cv9 adUnitStatusFlow = AdUnitStatusManager.INSTANCE.getAdUnitStatusFlow(this.$adUnitState.getAdUnitId());
                    if (adUnitStatusFlow == null) {
                        return Unit.a;
                    }
                    final AdUnitState adUnitState = this.$adUnitState;
                    final u44 u44Var = this.$callback;
                    final AdLinkInfo adLinkInfo = this.$adLinkInfo;
                    final Ref$ObjectRef<xh5> ref$ObjectRef = this.$shareRequestJob;
                    ir3 ir3Var = new ir3() { // from class: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt.startLoadAdUnit.1.2.1
                        public final Object emit(AdUnitStatus adUnitStatus, Continuation<? super Unit> continuation) {
                            Logger.Companion companion = Logger.INSTANCE;
                            if (AdSdkCoreKt.getDebugLog()) {
                                StringBuilder sb = new StringBuilder(" thread: ");
                                sb.append(Thread.currentThread().getName());
                                sb.append(' ');
                                sb.append("collect: " + adUnitStatus);
                                Log.i("CmsAdSdk_AdUnitStatusManager", sb.toString());
                            }
                            AdUnitLoadStatus status = adUnitStatus.getStatus();
                            if (status instanceof AdUnitLoadStatus.Success) {
                                AdUnitLoadStatus status2 = adUnitStatus.getStatus();
                                status2.getClass();
                                Object data = ((AdUnitLoadStatus.Success) status2).getResult().getData();
                                if ((data instanceof List) && !((Collection) data).isEmpty()) {
                                    Object obj2 = ((List) data).get(0);
                                    if (obj2 instanceof StrategyBaseAd) {
                                        ((StrategyBaseAd) obj2).initPointInfo(adUnitState);
                                    }
                                }
                                AdUnitLifecycle.endRequestAdUnit$default(adUnitState.getAdUnitLifecycle(), System.currentTimeMillis(), true, null, null, 12, null);
                                AdUnitLoadStatus status3 = adUnitStatus.getStatus();
                                status3.getClass();
                                CoroutineResult.Success<?> result = ((AdUnitLoadStatus.Success) status3).getResult();
                                result.getClass();
                                u44Var.invoke(result, adLinkInfo, adUnitState);
                                xh5 xh5Var = ref$ObjectRef.element;
                                if (xh5Var != null) {
                                    xh5Var.h(null);
                                }
                            } else if (status instanceof AdUnitLoadStatus.Fail) {
                                AdUnitLoadStatus status4 = adUnitStatus.getStatus();
                                status4.getClass();
                                CoroutineResult.Failure result2 = ((AdUnitLoadStatus.Fail) status4).getResult();
                                AdUnitLifecycle.endRequestAdUnit$default(adUnitState.getAdUnitLifecycle(), System.currentTimeMillis(), false, result2.getAdError(), null, 8, null);
                                adLinkInfo.isShareUnitRequest(true);
                                u44Var.invoke(result2, adLinkInfo, adUnitState);
                                xh5 xh5Var2 = ref$ObjectRef.element;
                                if (xh5Var2 != null) {
                                    xh5Var2.h(null);
                                }
                            }
                            return Unit.a;
                        }

                        @Override // defpackage.ir3
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((AdUnitStatus) obj2, (Continuation<? super Unit>) continuation);
                        }
                    };
                    this.label = 1;
                    if (adUnitStatusFlow.collect(ir3Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b.b(obj);
                }
                l57.j();
                return null;
            }
        }

        /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt$startLoadAdUnit$1$WhenMappings */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AdUnitSource.values().length];
                try {
                    iArr[AdUnitSource.GAM.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AdUnitSource.MAIN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AdUnitSource.META_S2S.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05871(AdUnitState adUnitState, u44 u44Var, AdLinkInfo adLinkInfo, Ref$ObjectRef<xh5> ref$ObjectRef, Context context, Continuation<? super C05871> continuation) {
            super(2, continuation);
            this.$adUnitState = adUnitState;
            this.$callback = u44Var;
            this.$adLinkInfo = adLinkInfo;
            this.$shareRequestJob = ref$ObjectRef;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05871(this.$adUnitState, this.$callback, this.$adLinkInfo, this.$shareRequestJob, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05871) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0118 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:21:0x011a  */
        /* JADX WARN: Code duplicated, block: B:23:0x014a  */
        /* JADX WARN: Code duplicated, block: B:29:0x015e  */
        /* JADX WARN: Code duplicated, block: B:32:0x016c  */
        /* JADX WARN: Code duplicated, block: B:37:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:40:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:42:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:44:0x0217  */
        /* JADX WARN: Code duplicated, block: B:47:0x022e A[PHI: r2 r3 r12 r13
          0x022e: PHI (r2v18 boolean) = (r2v14 boolean), (r2v22 boolean) binds: [B:45:0x022a, B:12:0x0090] A[DONT_GENERATE, DONT_INLINE]
          0x022e: PHI (r3v20 java.lang.Object) = (r3v16 java.lang.Object), (r3v25 java.lang.Object) binds: [B:45:0x022a, B:12:0x0090] A[DONT_GENERATE, DONT_INLINE]
          0x022e: PHI (r12v11 com.cms.ad.sdk.strategy.AdStrategy) = (r12v7 com.cms.ad.sdk.strategy.AdStrategy), (r12v13 com.cms.ad.sdk.strategy.AdStrategy) binds: [B:45:0x022a, B:12:0x0090] A[DONT_GENERATE, DONT_INLINE]
          0x022e: PHI (r13v4 com.cms.ad.sdk.interceptor.AdUnitSource) = (r13v1 com.cms.ad.sdk.interceptor.AdUnitSource), (r13v6 com.cms.ad.sdk.interceptor.AdUnitSource) binds: [B:45:0x022a, B:12:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:49:0x0236  */
        /* JADX WARN: Code duplicated, block: B:51:0x0242  */
        /* JADX WARN: Code duplicated, block: B:52:0x0289  */
        /* JADX WARN: Code duplicated, block: B:54:0x0295  */
        /* JADX WARN: Code duplicated, block: B:58:0x02ec  */
        /* JADX WARN: Code duplicated, block: B:61:0x02fb A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:62:0x02fd  */
        /* JADX WARN: Code duplicated, block: B:64:0x0300  */
        /* JADX WARN: Code duplicated, block: B:68:0x0324  */
        /* JADX WARN: Code duplicated, block: B:70:0x032a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:71:0x032c  */
        /* JADX WARN: Code duplicated, block: B:76:0x0359 A[PHI: r2 r3 r4 r7
          0x0359: PHI (r2v27 boolean) = (r2v23 boolean), (r2v28 boolean) binds: [B:70:0x032a, B:75:0x0357] A[DONT_GENERATE, DONT_INLINE]
          0x0359: PHI (r3v30 boolean) = (r3v26 boolean), (r3v31 boolean) binds: [B:70:0x032a, B:75:0x0357] A[DONT_GENERATE, DONT_INLINE]
          0x0359: PHI (r4v23 com.cms.ad.sdk.strategy.AdStrategy) = (r4v17 com.cms.ad.sdk.strategy.AdStrategy), (r4v24 com.cms.ad.sdk.strategy.AdStrategy) binds: [B:70:0x032a, B:75:0x0357] A[DONT_GENERATE, DONT_INLINE]
          0x0359: PHI (r7v13 com.cms.ad.sdk.interceptor.AdUnitSource) = (r7v8 com.cms.ad.sdk.interceptor.AdUnitSource), (r7v14 com.cms.ad.sdk.interceptor.AdUnitSource) binds: [B:70:0x032a, B:75:0x0357] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:77:0x0368  */
        /* JADX WARN: Code duplicated, block: B:83:0x038f  */
        /* JADX WARN: Code duplicated, block: B:86:0x03b7  */
        /* JADX WARN: Code duplicated, block: B:88:0x03e2  */
        /* JADX WARN: Code duplicated, block: B:90:0x03e6  */
        /* JADX WARN: Code duplicated, block: B:93:0x040e  */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x031d, code lost:
        
            if (r5 == r1) goto L92;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x0351, code lost:
        
            if (r5 == r1) goto L92;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0385, code lost:
        
            if (r5 == r1) goto L92;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:51:0x0242, please report this as an issue */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, yt9] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 1100
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt.C05871.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Nullable
    public static final Object addAdUnitToCache(@NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState, @Nullable Object obj, @NotNull Continuation<? super Unit> continuation) {
        if (obj instanceof List) {
            Object objAddAdToCache = AdUnitCacheManager.INSTANCE.addAdToCache(adLinkInfo.getSubSlotId(), adUnitState.getAdUnitId(), (List) obj, continuation);
            return objAddAdToCache == m55.getCOROUTINE_SUSPENDED() ? objAddAdToCache : Unit.a;
        }
        if (!(obj instanceof CmsAd)) {
            return Unit.a;
        }
        Object objAddAdToCache2 = AdUnitCacheManager.INSTANCE.addAdToCache(adLinkInfo.getSubSlotId(), adUnitState.getAdUnitId(), a.b((CmsAd) obj), continuation);
        return objAddAdToCache2 == m55.getCOROUTINE_SUSPENDED() ? objAddAdToCache2 : Unit.a;
    }

    @Nullable
    public static final Object addSubDisplayPointToCache(@NotNull AdLinkInfo adLinkInfo, @NotNull Continuation<? super Unit> continuation) {
        CmsAd innerInterstitial;
        Object objAddAdToCache;
        SubSlot subSlot;
        SubSlot subSlot2;
        SubSlotState subSlotState = adLinkInfo.getSubSlotState();
        Const.AdType adType = null;
        Const.AdType adType2 = (subSlotState == null || (subSlot2 = subSlotState.getSubSlot()) == null) ? null : subSlot2.getAdType();
        switch (adType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[adType2.ordinal()]) {
            case 1:
                innerInterstitial = new InnerInterstitial(adLinkInfo);
                break;
            case 2:
                innerInterstitial = new InnerReward(adLinkInfo);
                break;
            case 3:
                innerInterstitial = new InnerBanner(adLinkInfo);
                break;
            case 4:
                innerInterstitial = new InnerSplash(adLinkInfo);
                break;
            case 5:
                innerInterstitial = new InnerNative(adLinkInfo);
                break;
            case 6:
                innerInterstitial = new InnerSplash(adLinkInfo);
                break;
            default:
                innerInterstitial = null;
                break;
        }
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "addSubDisplayPointToCache adLinkInfo.getSubSlotId()=", sb);
            sbK.append(adLinkInfo.getSubSlotId());
            sbK.append(" ad=");
            sbK.append(innerInterstitial);
            sbK.append(" adLinkInfo.subSlotState?.subSlot?.adType=");
            SubSlotState subSlotState2 = adLinkInfo.getSubSlotState();
            if (subSlotState2 != null && (subSlot = subSlotState2.getSubSlot()) != null) {
                adType = subSlot.getAdType();
            }
            sbK.append(adType);
            sb.append(sbK.toString());
            Log.i("CmsAdSdk_UnitRequest", sb.toString());
        }
        return (innerInterstitial == null || (objAddAdToCache = SubSlotCacheManager.INSTANCE.addAdToCache(adLinkInfo.getSubSlotId(), innerInterstitial, continuation)) != m55.getCOROUTINE_SUSPENDED()) ? Unit.a : objAddAdToCache;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:34:0x011f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0127  */
    /* JADX WARN: Code duplicated, block: B:39:0x012b  */
    /* JADX WARN: Code duplicated, block: B:43:0x018a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x011f -> B:35:0x0123). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object checkAdUnitShareIsInCache(com.cms.ad.sdk.request.AdLinkInfo r25, com.cms.ad.sdk.request.AdUnitState r26, defpackage.u44 r27, kotlin.coroutines.Continuation<? super java.lang.Boolean> r28) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt.checkAdUnitShareIsInCache(com.cms.ad.sdk.request.AdLinkInfo, com.cms.ad.sdk.request.AdUnitState, u44, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object loadGamDirectAd(Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super CoroutineResult<? extends Object>> continuation) {
        C05821 c05821;
        if (continuation instanceof C05821) {
            c05821 = (C05821) continuation;
            int i2 = c05821.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05821.label = i2 - Integer.MIN_VALUE;
            } else {
                c05821 = new C05821(continuation);
            }
        } else {
            c05821 = new C05821(continuation);
        }
        Object objK = c05821.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05821.label;
        if (i3 == 0) {
            b.b(objK);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(context, adLinkInfo, adUnitState, null);
            c05821.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c05821.L$1 = SpillingKt.nullOutSpilledVariable(adLinkInfo);
            c05821.L$2 = SpillingKt.nullOutSpilledVariable(adUnitState);
            c05821.label = 1;
            objK = c.k(30000L, anonymousClass2, c05821);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objK);
        }
        CoroutineResult coroutineResult = (CoroutineResult) objK;
        return coroutineResult == null ? new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.TIME_OUT), false, 2, null) : coroutineResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00fa, code lost:
    
        if (r0 == r2) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x013f, code lost:
    
        if (r0 == r2) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0184, code lost:
    
        if (r0 == r2) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01c9, code lost:
    
        if (r0 == r2) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x020d, code lost:
    
        if (r0 == r2) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object loadMainStrategyAd(com.cms.ad.sdk.strategy.AdStrategy r25, android.content.Context r26, com.cms.ad.sdk.request.AdLinkInfo r27, com.cms.ad.sdk.request.AdUnitState r28, kotlin.coroutines.Continuation<? super com.cms.ad.sdk.strategy.CoroutineResult<? extends java.lang.Object>> r29) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptorKt.loadMainStrategyAd(com.cms.ad.sdk.strategy.AdStrategy, android.content.Context, com.cms.ad.sdk.request.AdLinkInfo, com.cms.ad.sdk.request.AdUnitState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object loadMetaS2sAd(Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super CoroutineResult<? extends Object>> continuation) {
        C05851 c05851;
        if (continuation instanceof C05851) {
            c05851 = (C05851) continuation;
            int i2 = c05851.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05851.label = i2 - Integer.MIN_VALUE;
            } else {
                c05851 = new C05851(continuation);
            }
        } else {
            c05851 = new C05851(continuation);
        }
        Object objK = c05851.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05851.label;
        if (i3 == 0) {
            b.b(objK);
            C05862 c05862 = new C05862(context, adLinkInfo, adUnitState, null);
            c05851.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c05851.L$1 = SpillingKt.nullOutSpilledVariable(adLinkInfo);
            c05851.L$2 = SpillingKt.nullOutSpilledVariable(adUnitState);
            c05851.label = 1;
            objK = c.k(30000L, c05862, c05851);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objK);
        }
        CoroutineResult coroutineResult = (CoroutineResult) objK;
        return coroutineResult == null ? new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.TIME_OUT), false, 2, null) : coroutineResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyRegisterAdLoadInfo(Object obj, AdLinkInfo adLinkInfo, AdUnitState adUnitState) {
        List listB;
        AdLoadInfo adLoadInfo;
        LoadInfoCallback callback;
        LoadInfoCallback callback2;
        if (obj instanceof List) {
            listB = (List) obj;
        } else {
            listB = obj instanceof CmsAd ? a.b((CmsAd) obj) : EmptyList.INSTANCE;
        }
        if (listB.isEmpty()) {
            return;
        }
        AdSdkCore adSdkCore = AdSdkCore.INSTANCE;
        CmsSdkConfig cmsSdkConfig = adSdkCore.getCmsSdkConfig();
        LoadSuccessInfo loadSuccessInfo = new LoadSuccessInfo(cmsSdkConfig != null ? cmsSdkConfig.getUserInfo() : null, adUnitState.getUnitConfig().getChannelName(), adLinkInfo.getSubSlotAdType(), adUnitState.getAdUnitId(), ((CmsAd) listB.get(0)).getEcpm());
        AdLoadInfo adLoadInfo2 = adSdkCore.getAdLoadInfo();
        if (adLoadInfo2 != null) {
            if (adLoadInfo2.getUnitList().isEmpty()) {
                AdLoadInfo adLoadInfo3 = adSdkCore.getAdLoadInfo();
                if (adLoadInfo3 == null || (callback2 = adLoadInfo3.getCallback()) == null) {
                    return;
                }
                callback2.loadSuccess(loadSuccessInfo);
                return;
            }
            if (!adLoadInfo2.getUnitList().contains(adUnitState.getAdUnitId()) || (adLoadInfo = adSdkCore.getAdLoadInfo()) == null || (callback = adLoadInfo.getCallback()) == null) {
                return;
            }
            callback.loadSuccess(loadSuccessInfo);
        }
    }

    public static final void startLoadAdUnit(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState, @NotNull u44 u44Var) {
        context.getClass();
        adLinkInfo.getClass();
        adUnitState.getClass();
        u44Var.getClass();
        ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new C05871(adUnitState, u44Var, adLinkInfo, new Ref$ObjectRef(), context, null), 3);
    }
}
