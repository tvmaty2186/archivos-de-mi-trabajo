package com.unity3d.ads.core.domain.adload;

import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.adplayer.webviewpool.PoolEntry;
import com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory;
import com.unity3d.ads.adplayer.webviewpool.WebViewPool;
import com.unity3d.ads.core.data.model.AdObject;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import gatewayprotocol.v1.AdResponseOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJT\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\"\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0012H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/unity3d/ads/core/domain/adload/PoolPreloadOnLoadStrategy;", "Lcom/unity3d/ads/core/domain/adload/PoolAcquireAtShowStrategy;", "Lcom/unity3d/ads/adplayer/webviewpool/WebViewPool;", "pool", "", "poolSize", "Lcom/unity3d/ads/adplayer/webviewpool/PooledWebViewContainerFactory;", "containerFactory", "<init>", "(Lcom/unity3d/ads/adplayer/webviewpool/WebViewPool;ILcom/unity3d/ads/adplayer/webviewpool/PooledWebViewContainerFactory;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "", "url", "Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;", "response", "Lws1;", "adScope", "Lkotlin/Function2;", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "Lkotlin/coroutines/Continuation;", "Lcom/unity3d/ads/core/domain/adload/PreloadedWebView;", "", "loadWebView", "", "onLoadSuccess", "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Lws1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adPlayerScope", "Lcom/unity3d/ads/core/domain/adload/WebViewContainerResult;", "acquireForShow", "(Lws1;Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PoolPreloadOnLoadStrategy extends PoolAcquireAtShowStrategy {

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$acquireForShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy", f = "PoolPreloadOnLoadStrategy.kt", i = {0, 0, 1, 1}, l = {45, 46}, m = "acquireForShow", n = {"adPlayerScope", "adObject", "adPlayerScope", "adObject"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return PoolPreloadOnLoadStrategy.this.acquireForShow(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$onLoadSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy", f = "PoolPreloadOnLoadStrategy.kt", i = {0, 0, 0, 1, 1, 1}, l = {29, 31}, m = "onLoadSuccess", n = {"adObject", "adScope", "loadWebView", "adObject", "adScope", "loadWebView"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class C29451 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C29451(Continuation<? super C29451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoolPreloadOnLoadStrategy.this.onLoadSuccess(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$onLoadSuccess$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy$onLoadSuccess$2", f = "PoolPreloadOnLoadStrategy.kt", i = {}, l = {35, 39, 40}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ AndroidWebViewContainer $container;
        final /* synthetic */ PoolEntry $freshEntry;
        final /* synthetic */ Function2<WebViewContainer, Continuation<? super PreloadedWebView>, Object> $loadWebView;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(PoolEntry poolEntry, Function2<? super WebViewContainer, ? super Continuation<? super PreloadedWebView>, ? extends Object> function2, AndroidWebViewContainer androidWebViewContainer, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$freshEntry = poolEntry;
            this.$loadWebView = function2;
            this.$container = androidWebViewContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PoolPreloadOnLoadStrategy.this.new AnonymousClass2(this.$freshEntry, this.$loadWebView, this.$container, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0064  */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
        
            if (r8.enqueueRecycled(r1, r7) == r0) goto L35;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L26
                if (r1 == r5) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L16
                kotlin.b.b(r8)
                goto L75
            L16:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r7)
                return r2
            L1c:
                kotlin.b.b(r8)
                goto L64
            L20:
                kotlin.b.b(r8)     // Catch: java.lang.Throwable -> L24
                goto L3c
            L24:
                r8 = move-exception
                goto L43
            L26:
                kotlin.b.b(r8)
                java.lang.Object r8 = r7.L$0
                ws1 r8 = (defpackage.ws1) r8
                kotlin.jvm.functions.Function2<com.unity3d.ads.adplayer.WebViewContainer, kotlin.coroutines.Continuation<? super com.unity3d.ads.core.domain.adload.PreloadedWebView>, java.lang.Object> r8 = r7.$loadWebView
                com.unity3d.ads.adplayer.AndroidWebViewContainer r1 = r7.$container
                px8 r6 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L24
                r7.label = r5     // Catch: java.lang.Throwable -> L24
                java.lang.Object r8 = r8.invoke(r1, r7)     // Catch: java.lang.Throwable -> L24
                if (r8 != r0) goto L3c
                goto L74
            L3c:
                com.unity3d.ads.core.domain.adload.PreloadedWebView r8 = (com.unity3d.ads.core.domain.adload.PreloadedWebView) r8     // Catch: java.lang.Throwable -> L24
                java.lang.Object r8 = kotlin.Result.m806constructorimpl(r8)     // Catch: java.lang.Throwable -> L24
                goto L49
            L43:
                px8 r1 = kotlin.Result.Companion
                java.lang.Object r8 = defpackage.y02.h(r8)
            L49:
                boolean r1 = kotlin.Result.m812isFailureimpl(r8)
                if (r1 == 0) goto L50
                goto L51
            L50:
                r2 = r8
            L51:
                com.unity3d.ads.core.domain.adload.PreloadedWebView r2 = (com.unity3d.ads.core.domain.adload.PreloadedWebView) r2
                if (r2 == 0) goto L64
                com.unity3d.ads.adplayer.AdPlayer r8 = r2.getAdPlayer()
                if (r8 == 0) goto L64
                r7.label = r4
                java.lang.Object r8 = r8.destroy(r7)
                if (r8 != r0) goto L64
                goto L74
            L64:
                com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy r8 = com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy.this
                com.unity3d.ads.adplayer.webviewpool.WebViewPool r8 = r8.getPool()
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r1 = r7.$freshEntry
                r7.label = r3
                java.lang.Object r7 = r8.enqueueRecycled(r1, r7)
                if (r7 != r0) goto L75
            L74:
                return r0
            L75:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoolPreloadOnLoadStrategy(@NotNull WebViewPool webViewPool, int i2, @NotNull PooledWebViewContainerFactory pooledWebViewContainerFactory) {
        super(webViewPool, i2, pooledWebViewContainerFactory);
        webViewPool.getClass();
        pooledWebViewContainerFactory.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy, com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @Nullable
    public Object acquireForShow(@NotNull ws1 ws1Var, @NotNull AdObject adObject, @NotNull Continuation<? super WebViewContainerResult> continuation) {
        AnonymousClass1 anonymousClass1;
        ws1 ws1Var2;
        AdObject adObject2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAcquireForShow = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            b.b(objAcquireForShow);
            WebViewPool pool = getPool();
            anonymousClass1.L$0 = ws1Var;
            anonymousClass1.L$1 = adObject;
            anonymousClass1.label = 1;
            objAcquireForShow = pool.acquireForShow(anonymousClass1);
            if (objAcquireForShow != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            adObject = (AdObject) anonymousClass1.L$1;
            ws1Var = (ws1) anonymousClass1.L$0;
            b.b(objAcquireForShow);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            adObject2 = (AdObject) anonymousClass1.L$1;
            ws1Var2 = (ws1) anonymousClass1.L$0;
            b.b(objAcquireForShow);
        }
        PoolEntry poolEntry = (PoolEntry) objAcquireForShow;
        getClaimedEntries().put(adObject2.getOpportunityId(), poolEntry);
        return new WebViewContainerResult.FromPool(getContainerFactory().create(poolEntry, ws1Var2, adObject2));
        WebViewPool pool2 = getPool();
        anonymousClass1.L$0 = ws1Var;
        anonymousClass1.L$1 = adObject;
        anonymousClass1.label = 2;
        objAcquireForShow = pool2.resetEntry((PoolEntry) objAcquireForShow, anonymousClass1);
        if (objAcquireForShow != coroutine_suspended) {
            AdObject adObject3 = adObject;
            ws1Var2 = ws1Var;
            adObject2 = adObject3;
            PoolEntry poolEntry2 = (PoolEntry) objAcquireForShow;
            getClaimedEntries().put(adObject2.getOpportunityId(), poolEntry2);
            return new WebViewContainerResult.FromPool(getContainerFactory().create(poolEntry2, ws1Var2, adObject2));
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy, com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @Nullable
    public Object onLoadSuccess(@NotNull AdObject adObject, @NotNull String str, @NotNull AdResponseOuterClass.AdResponse adResponse, @NotNull ws1 ws1Var, @NotNull Function2<? super WebViewContainer, ? super Continuation<? super PreloadedWebView>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        C29451 c29451;
        AdObject adObject2;
        Function2<? super WebViewContainer, ? super Continuation<? super PreloadedWebView>, ? extends Object> function3;
        PoolEntry poolEntry;
        if (continuation instanceof C29451) {
            c29451 = (C29451) continuation;
            int i2 = c29451.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29451.label = i2 - Integer.MIN_VALUE;
            } else {
                c29451 = new C29451(continuation);
            }
        } else {
            c29451 = new C29451(continuation);
        }
        Object objAcquireFreshEntry = c29451.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c29451.label;
        if (i3 == 0) {
            b.b(objAcquireFreshEntry);
            WebViewPool pool = getPool();
            int poolSize = getPoolSize();
            c29451.L$0 = adObject;
            c29451.L$1 = ws1Var;
            c29451.L$2 = function2;
            c29451.label = 1;
            if (pool.initialize(poolSize, c29451) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            function2 = (Function2) c29451.L$2;
            ws1Var = (ws1) c29451.L$1;
            adObject = (AdObject) c29451.L$0;
            b.b(objAcquireFreshEntry);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Function2<? super WebViewContainer, ? super Continuation<? super PreloadedWebView>, ? extends Object> function4 = (Function2) c29451.L$2;
            ws1Var = (ws1) c29451.L$1;
            adObject2 = (AdObject) c29451.L$0;
            b.b(objAcquireFreshEntry);
            function3 = function4;
        }
        poolEntry = (PoolEntry) objAcquireFreshEntry;
        if (poolEntry == null) {
            return Unit.a;
        }
        ki1.C(ws1Var, null, null, new AnonymousClass2(poolEntry, function3, getContainerFactory().create(poolEntry, ws1Var, adObject2), null), 3);
        return Unit.a;
        WebViewPool pool2 = getPool();
        c29451.L$0 = adObject;
        c29451.L$1 = ws1Var;
        c29451.L$2 = function2;
        c29451.label = 2;
        objAcquireFreshEntry = pool2.acquireFreshEntry(c29451);
        if (objAcquireFreshEntry != coroutine_suspended) {
            adObject2 = adObject;
            function3 = function2;
            poolEntry = (PoolEntry) objAcquireFreshEntry;
            if (poolEntry == null) {
                return Unit.a;
            }
            ki1.C(ws1Var, null, null, new AnonymousClass2(poolEntry, function3, getContainerFactory().create(poolEntry, ws1Var, adObject2), null), 3);
            return Unit.a;
        }
        return coroutine_suspended;
    }
}
