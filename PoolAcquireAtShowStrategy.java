package com.unity3d.ads.core.domain.adload;

import com.google.protobuf.ByteString;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.adplayer.webviewpool.PoolEntry;
import com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory;
import com.unity3d.ads.adplayer.webviewpool.WebViewPool;
import com.unity3d.ads.core.data.model.AdObject;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import gatewayprotocol.v1.AdResponseOuterClass;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJT\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\"\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0012H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b!\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*R&\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/unity3d/ads/core/domain/adload/PoolAcquireAtShowStrategy;", "Lcom/unity3d/ads/core/domain/adload/PreShowWebViewStrategy;", "Lcom/unity3d/ads/adplayer/webviewpool/WebViewPool;", "pool", "", "poolSize", "Lcom/unity3d/ads/adplayer/webviewpool/PooledWebViewContainerFactory;", "containerFactory", "<init>", "(Lcom/unity3d/ads/adplayer/webviewpool/WebViewPool;ILcom/unity3d/ads/adplayer/webviewpool/PooledWebViewContainerFactory;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "", "url", "Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;", "response", "Lws1;", "adScope", "Lkotlin/Function2;", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "Lkotlin/coroutines/Continuation;", "Lcom/unity3d/ads/core/domain/adload/PreloadedWebView;", "", "loadWebView", "", "onLoadSuccess", "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Lws1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adPlayerScope", "Lcom/unity3d/ads/core/domain/adload/WebViewContainerResult;", "acquireForShow", "(Lws1;Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onShowComplete", "(Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAdExpired", "Lcom/unity3d/ads/adplayer/webviewpool/WebViewPool;", "getPool", "()Lcom/unity3d/ads/adplayer/webviewpool/WebViewPool;", "I", "getPoolSize", "()I", "Lcom/unity3d/ads/adplayer/webviewpool/PooledWebViewContainerFactory;", "getContainerFactory", "()Lcom/unity3d/ads/adplayer/webviewpool/PooledWebViewContainerFactory;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/google/protobuf/ByteString;", "Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;", "claimedEntries", "Ljava/util/concurrent/ConcurrentHashMap;", "getClaimedEntries", "()Ljava/util/concurrent/ConcurrentHashMap;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PoolAcquireAtShowStrategy implements PreShowWebViewStrategy {

    @NotNull
    private final ConcurrentHashMap<ByteString, PoolEntry> claimedEntries;

    @NotNull
    private final PooledWebViewContainerFactory containerFactory;

    @NotNull
    private final WebViewPool pool;
    private final int poolSize;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy$acquireForShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy", f = "PoolAcquireAtShowStrategy.kt", i = {0, 0, 0}, l = {29}, m = "acquireForShow$suspendImpl", n = {"$this", "adPlayerScope", "adObject"}, s = {"L$0", "L$1", "L$2"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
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
            return PoolAcquireAtShowStrategy.acquireForShow$suspendImpl(PoolAcquireAtShowStrategy.this, null, null, this);
        }
    }

    public PoolAcquireAtShowStrategy(@NotNull WebViewPool webViewPool, int i2, @NotNull PooledWebViewContainerFactory pooledWebViewContainerFactory) {
        webViewPool.getClass();
        pooledWebViewContainerFactory.getClass();
        this.pool = webViewPool;
        this.poolSize = i2;
        this.containerFactory = pooledWebViewContainerFactory;
        this.claimedEntries = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object acquireForShow$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, ws1 ws1Var, AdObject adObject, Continuation<? super WebViewContainerResult> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = poolAcquireAtShowStrategy.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = poolAcquireAtShowStrategy.new AnonymousClass1(continuation);
        }
        Object objAcquireForShow = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            b.b(objAcquireForShow);
            WebViewPool webViewPool = poolAcquireAtShowStrategy.pool;
            anonymousClass1.L$0 = poolAcquireAtShowStrategy;
            anonymousClass1.L$1 = ws1Var;
            anonymousClass1.L$2 = adObject;
            anonymousClass1.label = 1;
            objAcquireForShow = webViewPool.acquireForShow(anonymousClass1);
            if (objAcquireForShow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            adObject = (AdObject) anonymousClass1.L$2;
            ws1Var = (ws1) anonymousClass1.L$1;
            poolAcquireAtShowStrategy = (PoolAcquireAtShowStrategy) anonymousClass1.L$0;
            b.b(objAcquireForShow);
        }
        PoolEntry poolEntry = (PoolEntry) objAcquireForShow;
        poolAcquireAtShowStrategy.claimedEntries.put(adObject.getOpportunityId(), poolEntry);
        return new WebViewContainerResult.FromPool(poolAcquireAtShowStrategy.containerFactory.create(poolEntry, ws1Var, adObject));
    }

    public static /* synthetic */ Object onAdExpired$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, AdObject adObject, Continuation<? super Unit> continuation) {
        Object objOnShowComplete = poolAcquireAtShowStrategy.onShowComplete(adObject, continuation);
        return objOnShowComplete == m55.getCOROUTINE_SUSPENDED() ? objOnShowComplete : Unit.a;
    }

    public static /* synthetic */ Object onLoadSuccess$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, AdObject adObject, String str, AdResponseOuterClass.AdResponse adResponse, ws1 ws1Var, Function2<? super WebViewContainer, ? super Continuation<? super PreloadedWebView>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objInitialize = poolAcquireAtShowStrategy.pool.initialize(poolAcquireAtShowStrategy.poolSize, continuation);
        return objInitialize == m55.getCOROUTINE_SUSPENDED() ? objInitialize : Unit.a;
    }

    public static /* synthetic */ Object onShowComplete$suspendImpl(PoolAcquireAtShowStrategy poolAcquireAtShowStrategy, AdObject adObject, Continuation<? super Unit> continuation) {
        Object objRelease;
        PoolEntry poolEntryRemove = poolAcquireAtShowStrategy.claimedEntries.remove(adObject.getOpportunityId());
        return (poolEntryRemove == null || (objRelease = poolAcquireAtShowStrategy.pool.release(poolEntryRemove, continuation)) != m55.getCOROUTINE_SUSPENDED()) ? Unit.a : objRelease;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @Nullable
    public Object acquireForShow(@NotNull ws1 ws1Var, @NotNull AdObject adObject, @NotNull Continuation<? super WebViewContainerResult> continuation) {
        return acquireForShow$suspendImpl(this, ws1Var, adObject, continuation);
    }

    @NotNull
    public final ConcurrentHashMap<ByteString, PoolEntry> getClaimedEntries() {
        return this.claimedEntries;
    }

    @NotNull
    public final PooledWebViewContainerFactory getContainerFactory() {
        return this.containerFactory;
    }

    @NotNull
    public final WebViewPool getPool() {
        return this.pool;
    }

    public final int getPoolSize() {
        return this.poolSize;
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @Nullable
    public Object onAdExpired(@NotNull AdObject adObject, @NotNull Continuation<? super Unit> continuation) {
        return onAdExpired$suspendImpl(this, adObject, continuation);
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @Nullable
    public Object onLoadSuccess(@NotNull AdObject adObject, @NotNull String str, @NotNull AdResponseOuterClass.AdResponse adResponse, @NotNull ws1 ws1Var, @NotNull Function2<? super WebViewContainer, ? super Continuation<? super PreloadedWebView>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        return onLoadSuccess$suspendImpl(this, adObject, str, adResponse, ws1Var, function2, continuation);
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @Nullable
    public Object onShowComplete(@NotNull AdObject adObject, @NotNull Continuation<? super Unit> continuation) {
        return onShowComplete$suspendImpl(this, adObject, continuation);
    }
}
