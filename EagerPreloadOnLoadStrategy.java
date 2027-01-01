package com.unity3d.ads.core.domain.adload;

import com.crazymaple.im.config.CmImConfig;
import com.google.protobuf.ByteString;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.do3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zi1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.TimeMark;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JT\u0010!\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001bH\u0096@¢\u0006\u0004\b!\u0010\"J \u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b'\u0010(J\u0018\u0010)\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b)\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R(\u00101\u001a\u0016\u0012\u0004\u0012\u00020.\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001000/0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/unity3d/ads/core/domain/adload/EagerPreloadOnLoadStrategy;", "Lcom/unity3d/ads/core/domain/adload/PreShowWebViewStrategy;", "Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;", "getWebViewContainer", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/log/Logger;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lkotlin/time/TimeMark;", "startMark", "", "reason", CmImConfig.ENV_DEBUG, "", "cause", "", "reportPreloadFailure", "(Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/time/TimeMark;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "url", "Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;", "response", "Lws1;", "adScope", "Lkotlin/Function2;", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "Lkotlin/coroutines/Continuation;", "Lcom/unity3d/ads/core/domain/adload/PreloadedWebView;", "", "loadWebView", "onLoadSuccess", "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Lws1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adPlayerScope", "Lcom/unity3d/ads/core/domain/adload/WebViewContainerResult;", "acquireForShow", "(Lws1;Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onShowComplete", "(Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAdExpired", "Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/log/Logger;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/google/protobuf/ByteString;", "Lzi1;", "Lcom/unity3d/ads/core/domain/adload/WebViewContainerResult$FullyPreloaded;", "deferreds", "Ljava/util/concurrent/ConcurrentHashMap;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EagerPreloadOnLoadStrategy implements PreShowWebViewStrategy {

    @NotNull
    private final ConcurrentHashMap<ByteString, zi1> deferreds;

    @NotNull
    private final AndroidGetWebViewContainerUseCase getWebViewContainer;

    @NotNull
    private final Logger logger;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$acquireForShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy", f = "EagerPreloadOnLoadStrategy.kt", i = {1, 1, 1}, l = {107, 109, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "acquireForShow", n = {"adPlayerScope", "adObject", "deferred"}, s = {"L$0", "L$1", "L$2"})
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
            return EagerPreloadOnLoadStrategy.this.acquireForShow(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy", f = "EagerPreloadOnLoadStrategy.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {59, 73, 79, TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m = "onLoadSuccess", n = {"adObject", "loadWebView", "deferred", "startMark", "adObject", "deferred", "container", "startMark", "adObject", "t", "startMark"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0"})
    public static final class C29431 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C29431(Continuation<? super C29431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EagerPreloadOnLoadStrategy.this.onLoadSuccess(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$4", f = "EagerPreloadOnLoadStrategy.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ AndroidWebViewContainer $container;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(AndroidWebViewContainer androidWebViewContainer, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$container = androidWebViewContainer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$container, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                AndroidWebViewContainer androidWebViewContainer = this.$container;
                this.label = 1;
                if (androidWebViewContainer.destroy(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onShowComplete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy", f = "EagerPreloadOnLoadStrategy.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, m = "onShowComplete", n = {}, s = {})
    public static final class C29441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29441(Continuation<? super C29441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EagerPreloadOnLoadStrategy.this.onShowComplete(null, this);
        }
    }

    public EagerPreloadOnLoadStrategy(@NotNull AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull Logger logger) {
        androidGetWebViewContainerUseCase.getClass();
        sendDiagnosticEvent.getClass();
        logger.getClass();
        this.getWebViewContainer = androidGetWebViewContainerUseCase;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.deferreds = new ConcurrentHashMap<>();
    }

    private final void reportPreloadFailure(AdObject adObject, TimeMark startMark, String reason, String debug, Throwable cause) {
        this.logger.error(do3.j("Eager WebView preload failed (", reason, "): ", debug), cause);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_eager_preshow_preload_failure_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(startMark)), kotlin.collections.b.h(new Pair("reason", reason), new Pair("reason_debug", debug)), (Map) null, adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
    }

    public static /* synthetic */ void reportPreloadFailure$default(EagerPreloadOnLoadStrategy eagerPreloadOnLoadStrategy, AdObject adObject, TimeMark timeMark, String str, String str2, Throwable th, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            th = null;
        }
        eagerPreloadOnLoadStrategy.reportPreloadFailure(adObject, timeMark, str, str2, th);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a0, code lost:
    
        if (r11 == r1) goto L39;
     */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object acquireForShow(@org.jetbrains.annotations.NotNull defpackage.ws1 r9, @org.jetbrains.annotations.NotNull com.unity3d.ads.core.data.model.AdObject r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.unity3d.ads.core.domain.adload.WebViewContainerResult> r11) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$acquireForShow$1 r0 = (com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$acquireForShow$1 r0 = new com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$acquireForShow$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L37
            if (r2 != r3) goto L31
            kotlin.b.b(r11)
            goto La3
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r6
        L37:
            java.lang.Object r9 = r0.L$2
            zi1 r9 = (defpackage.zi1) r9
            java.lang.Object r10 = r0.L$1
            com.unity3d.ads.core.data.model.AdObject r10 = (com.unity3d.ads.core.data.model.AdObject) r10
            java.lang.Object r2 = r0.L$0
            ws1 r2 = (defpackage.ws1) r2
            kotlin.b.b(r11)     // Catch: java.lang.Throwable -> L47
            goto L88
        L47:
            r8 = move-exception
            goto Laf
        L4a:
            kotlin.b.b(r11)
            goto L6a
        L4e:
            kotlin.b.b(r11)
            java.util.concurrent.ConcurrentHashMap<com.google.protobuf.ByteString, zi1> r11 = r8.deferreds
            com.google.protobuf.ByteString r2 = r10.getOpportunityId()
            java.lang.Object r11 = r11.remove(r2)
            zi1 r11 = (defpackage.zi1) r11
            if (r11 != 0) goto L72
            com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase r8 = r8.getWebViewContainer
            r0.label = r5
            java.lang.Object r11 = r8.invoke(r9, r10, r0)
            if (r11 != r1) goto L6a
            goto La2
        L6a:
            com.unity3d.ads.adplayer.AndroidWebViewContainer r11 = (com.unity3d.ads.adplayer.AndroidWebViewContainer) r11
            com.unity3d.ads.core.domain.adload.WebViewContainerResult$OnDemand r8 = new com.unity3d.ads.core.domain.adload.WebViewContainerResult$OnDemand
            r8.<init>(r11)
            return r8
        L72:
            r0.L$0 = r9     // Catch: java.lang.Throwable -> Lad
            r0.L$1 = r10     // Catch: java.lang.Throwable -> Lad
            r0.L$2 = r11     // Catch: java.lang.Throwable -> Lad
            r0.label = r4     // Catch: java.lang.Throwable -> Lad
            r2 = r11
            aj1 r2 = (defpackage.aj1) r2     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r2 = r2.m(r0)     // Catch: java.lang.Throwable -> Lad
            if (r2 != r1) goto L84
            goto La2
        L84:
            r7 = r2
            r2 = r9
            r9 = r11
            r11 = r7
        L88:
            com.unity3d.ads.core.domain.adload.WebViewContainerResult$FullyPreloaded r11 = (com.unity3d.ads.core.domain.adload.WebViewContainerResult.FullyPreloaded) r11     // Catch: java.lang.Throwable -> L47
            aj1 r9 = (defpackage.aj1) r9
            r9.e0(r6)
            if (r11 == 0) goto L92
            return r11
        L92:
            com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase r8 = r8.getWebViewContainer
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r11 = r8.invoke(r2, r10, r0)
            if (r11 != r1) goto La3
        La2:
            return r1
        La3:
            com.unity3d.ads.adplayer.AndroidWebViewContainer r11 = (com.unity3d.ads.adplayer.AndroidWebViewContainer) r11
            com.unity3d.ads.core.domain.adload.WebViewContainerResult$OnDemand r8 = new com.unity3d.ads.core.domain.adload.WebViewContainerResult$OnDemand
            r8.<init>(r11)
            return r8
        Lab:
            r9 = r11
            goto Laf
        Lad:
            r8 = move-exception
            goto Lab
        Laf:
            aj1 r9 = (defpackage.aj1) r9
            r9.e0(r6)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.acquireForShow(ws1, com.unity3d.ads.core.data.model.AdObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @Nullable
    public Object onAdExpired(@NotNull AdObject adObject, @NotNull Continuation<? super Unit> continuation) {
        Object objOnShowComplete = onShowComplete(adObject, continuation);
        return objOnShowComplete == m55.getCOROUTINE_SUSPENDED() ? objOnShowComplete : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:71:0x015e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x0170  */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x018a  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x0206  */
    /* JADX WARN: Code duplicated, block: B:96:0x0229  */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bb, code lost:
    
        if (defpackage.ki1.S(r0, r1, r3) == r4) goto L85;
     */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object onLoadSuccess(@org.jetbrains.annotations.NotNull com.unity3d.ads.core.data.model.AdObject r25, @org.jetbrains.annotations.NotNull java.lang.String r26, @org.jetbrains.annotations.NotNull gatewayprotocol.v1.AdResponseOuterClass.AdResponse r27, @org.jetbrains.annotations.NotNull defpackage.ws1 r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super com.unity3d.ads.adplayer.WebViewContainer, ? super kotlin.coroutines.Continuation<? super com.unity3d.ads.core.domain.adload.PreloadedWebView>, ? extends java.lang.Object> r29, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.onLoadSuccess(com.unity3d.ads.core.data.model.AdObject, java.lang.String, gatewayprotocol.v1.AdResponseOuterClass$AdResponse, ws1, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (r6.destroy(r0) == r1) goto L31;
     */
    @Override // com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object onShowComplete(@org.jetbrains.annotations.NotNull com.unity3d.ads.core.data.model.AdObject r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.C29441
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onShowComplete$1 r0 = (com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.C29441) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onShowComplete$1 r0 = new com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onShowComplete$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.b.b(r8)
            goto L6f
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r3
        L33:
            kotlin.b.b(r8)
            goto L5c
        L37:
            kotlin.b.b(r8)
            java.util.concurrent.ConcurrentHashMap<com.google.protobuf.ByteString, zi1> r6 = r6.deferreds
            com.google.protobuf.ByteString r7 = r7.getOpportunityId()
            java.lang.Object r6 = r6.remove(r7)
            zi1 r6 = (defpackage.zi1) r6
            if (r6 != 0) goto L4b
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L4b:
            aj1 r6 = (defpackage.aj1) r6
            boolean r7 = r6.e0(r3)
            if (r7 != 0) goto L72
            r0.label = r5
            java.lang.Object r8 = r6.m(r0)
            if (r8 != r1) goto L5c
            goto L6e
        L5c:
            com.unity3d.ads.core.domain.adload.WebViewContainerResult$FullyPreloaded r8 = (com.unity3d.ads.core.domain.adload.WebViewContainerResult.FullyPreloaded) r8
            if (r8 == 0) goto L72
            com.unity3d.ads.adplayer.AndroidWebViewContainer r6 = r8.getContainer()
            if (r6 == 0) goto L72
            r0.label = r4
            java.lang.Object r6 = r6.destroy(r0)
            if (r6 != r1) goto L6f
        L6e:
            return r1
        L6f:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L72:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy.onShowComplete(com.unity3d.ads.core.data.model.AdObject, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
