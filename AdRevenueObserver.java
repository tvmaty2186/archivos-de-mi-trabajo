package com.unity3d.ads.core.domain.events;

import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.data.repository.AdRevenueRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.gatewayclient.GatewayClient;
import defpackage.abc;
import defpackage.as6;
import defpackage.b0;
import defpackage.bs3;
import defpackage.ws1;
import gatewayprotocol.v1.AdRevenueEventRequestOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;", "", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "getUniversalRequestForPayLoad", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "Lcom/unity3d/ads/core/data/repository/AdRevenueRepository;", "adRevenueRepository", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "gatewayClient", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getRequestPolicy", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;Lws1;Lcom/unity3d/ads/core/data/repository/AdRevenueRepository;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/core/log/Logger;)V", "", "invoke", "()V", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "Lws1;", "Lcom/unity3d/ads/core/data/repository/AdRevenueRepository;", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "Lcom/unity3d/ads/core/log/Logger;", "Las6;", "", "isRunning", "Las6;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdRevenueObserver {

    @NotNull
    private final AdRevenueRepository adRevenueRepository;

    @NotNull
    private final GatewayClient gatewayClient;

    @NotNull
    private final GetRequestPolicy getRequestPolicy;

    @NotNull
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;

    @NotNull
    private final as6 isRunning;

    @NotNull
    private final Logger logger;

    @NotNull
    private final ws1 scope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.AdRevenueObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "currentAdRevenueEventRequest", "Lgatewayprotocol/v1/AdRevenueEventRequestOuterClass$AdRevenueEventRequest;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.events.AdRevenueObserver$invoke$2", f = "AdRevenueObserver.kt", i = {}, l = {36, 37}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<AdRevenueEventRequestOuterClass.AdRevenueEventRequest, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = AdRevenueObserver.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AdRevenueEventRequestOuterClass.AdRevenueEventRequest adRevenueEventRequest, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(adRevenueEventRequest, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
        
            if (com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r3, null, r5, r6, r7, r8, 1, null) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L17
                kotlin.b.b(r12)     // Catch: java.lang.Exception -> L13 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                goto L81
            L13:
                r0 = move-exception
                r12 = r0
                r8 = r11
                goto L76
            L17:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r11)
                r11 = 0
                return r11
            L1e:
                kotlin.b.b(r12)     // Catch: java.lang.Exception -> L13 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                goto L4e
            L22:
                kotlin.b.b(r12)
                java.lang.Object r12 = r11.L$0
                gatewayprotocol.v1.AdRevenueEventRequestOuterClass$AdRevenueEventRequest r12 = (gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequest) r12
                gatewayprotocol.v1.UniversalRequestKt r1 = gatewayprotocol.v1.UniversalRequestKt.INSTANCE     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                gatewayprotocol.v1.UniversalRequestKt$PayloadKt$Dsl$Companion r1 = gatewayprotocol.v1.UniversalRequestKt.PayloadKt.Dsl.INSTANCE     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest$Payload$Builder r4 = gatewayprotocol.v1.UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder()     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                r4.getClass()     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                gatewayprotocol.v1.UniversalRequestKt$PayloadKt$Dsl r1 = r1._create(r4)     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                r1.setAdRevenueEventRequest(r12)     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest$Payload r12 = r1._build()     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                com.unity3d.ads.core.domain.events.AdRevenueObserver r1 = com.unity3d.ads.core.domain.events.AdRevenueObserver.this     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad r1 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getGetUniversalRequestForPayLoad$p(r1)     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                r11.label = r3     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                java.lang.Object r12 = r1.invoke(r12, r11)     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                if (r12 != r0) goto L4e
                goto L6f
            L4e:
                r5 = r12
                gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest r5 = (gatewayprotocol.v1.UniversalRequestOuterClass.UniversalRequest) r5     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                com.unity3d.ads.core.domain.events.AdRevenueObserver r12 = com.unity3d.ads.core.domain.events.AdRevenueObserver.this     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                com.unity3d.ads.gatewayclient.GatewayClient r3 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getGatewayClient$p(r12)     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                com.unity3d.ads.core.domain.events.AdRevenueObserver r12 = com.unity3d.ads.core.domain.events.AdRevenueObserver.this     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                com.unity3d.ads.core.domain.GetRequestPolicy r12 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getGetRequestPolicy$p(r12)     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                com.unity3d.ads.gatewayclient.RequestPolicy r6 = r12.invoke()     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                com.unity3d.ads.core.data.model.OperationType r7 = com.unity3d.ads.core.data.model.OperationType.AD_REVENUE_EVENT     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                r11.label = r2     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                r4 = 0
                r9 = 1
                r10 = 0
                r8 = r11
                java.lang.Object r11 = com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L70 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L81
                if (r11 != r0) goto L81
            L6f:
                return r0
            L70:
                r0 = move-exception
            L71:
                r12 = r0
                goto L76
            L73:
                r0 = move-exception
                r8 = r11
                goto L71
            L76:
                com.unity3d.ads.core.domain.events.AdRevenueObserver r11 = com.unity3d.ads.core.domain.events.AdRevenueObserver.this
                com.unity3d.ads.core.log.Logger r11 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getLogger$p(r11)
                java.lang.String r0 = "Unexpected error processing ad revenue event"
                r11.trace(r0, r12)
            L81:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.AdRevenueObserver.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AdRevenueObserver(@NotNull GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, @NotNull ws1 ws1Var, @NotNull AdRevenueRepository adRevenueRepository, @NotNull GatewayClient gatewayClient, @NotNull GetRequestPolicy getRequestPolicy, @NotNull Logger logger) {
        getUniversalRequestForPayLoad.getClass();
        ws1Var.getClass();
        adRevenueRepository.getClass();
        gatewayClient.getClass();
        getRequestPolicy.getClass();
        logger.getClass();
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.scope = ws1Var;
        this.adRevenueRepository = adRevenueRepository;
        this.gatewayClient = gatewayClient;
        this.getRequestPolicy = getRequestPolicy;
        this.logger = logger;
        this.isRunning = abc.d(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(AdRevenueObserver adRevenueObserver, Throwable th) {
        as6 as6Var = adRevenueObserver.isRunning;
        Boolean bool = Boolean.FALSE;
        f0 f0Var = (f0) as6Var;
        f0Var.getClass();
        f0Var.k(null, bool);
        return Unit.a;
    }

    public final void invoke() {
        f0 f0Var;
        Object value;
        Boolean bool;
        as6 as6Var = this.isRunning;
        do {
            f0Var = (f0) as6Var;
            value = f0Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!f0Var.i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        e.o(new bs3(this.adRevenueRepository.getAdRevenueEvents(), new AnonymousClass2(null), 1), this.scope).r(new b0(this, 6));
    }
}
