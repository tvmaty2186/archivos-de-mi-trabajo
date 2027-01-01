package io.ktor.client.plugins;

import defpackage.cz5;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.m81;
import defpackage.ss1;
import defpackage.u44;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.plugins.sse.SSEClientContent;
import io.ktor.client.request.ClientUpgradeContent;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.URLProtocol;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/plugins/api/Send$Sender;", "request", "Lio/ktor/client/request/HttpRequestBuilder;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.HttpTimeoutKt$HttpTimeout$3$1", f = "HttpTimeout.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
public final class HttpTimeoutKt$HttpTimeout$3$1 extends SuspendLambda implements u44 {
    final /* synthetic */ Long $connectTimeoutMillis;
    final /* synthetic */ Long $requestTimeoutMillis;
    final /* synthetic */ Long $socketTimeoutMillis;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpTimeoutKt$HttpTimeout$3$1(Long l, Long l2, Long l3, Continuation<? super HttpTimeoutKt$HttpTimeout$3$1> continuation) {
        super(3, continuation);
        this.$requestTimeoutMillis = l;
        this.$connectTimeoutMillis = l2;
        this.$socketTimeoutMillis = l3;
    }

    @Override // defpackage.u44
    public final Object invoke(Send.Sender sender, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
        HttpTimeoutKt$HttpTimeout$3$1 httpTimeoutKt$HttpTimeout$3$1 = new HttpTimeoutKt$HttpTimeout$3$1(this.$requestTimeoutMillis, this.$connectTimeoutMillis, this.$socketTimeoutMillis, continuation);
        httpTimeoutKt$HttpTimeout$3$1.L$0 = sender;
        httpTimeoutKt$HttpTimeout$3$1.L$1 = httpRequestBuilder;
        return httpTimeoutKt$HttpTimeout$3$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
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
        Send.Sender sender = (Send.Sender) this.L$0;
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) this.L$1;
        cz5 cz5Var = HttpTimeoutKt.a;
        URLProtocol uRLProtocolC = httpRequestBuilder.a.c();
        uRLProtocolC.getClass();
        if (Intrinsics.b(uRLProtocolC.getName(), "ws") || Intrinsics.b(uRLProtocolC.getName(), "wss")) {
            z = false;
        } else {
            Object obj2 = httpRequestBuilder.d;
            if ((obj2 instanceof ClientUpgradeContent) || (obj2 instanceof SSEClientContent)) {
                z = false;
            } else {
                z = true;
            }
        }
        HttpTimeoutCapability httpTimeoutCapability = HttpTimeoutCapability.a;
        httpTimeoutCapability.getClass();
        Map map = (Map) httpRequestBuilder.f.e(HttpClientEngineCapabilityKt.a);
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) (map != null ? map.get(httpTimeoutCapability) : null);
        if (httpTimeoutConfig == null) {
            Long l = this.$requestTimeoutMillis;
            Long l2 = this.$connectTimeoutMillis;
            Long l3 = this.$socketTimeoutMillis;
            if ((z && l != null) || l2 != null || l3 != null) {
                httpTimeoutConfig = new HttpTimeoutConfig();
                httpRequestBuilder.c(httpTimeoutCapability, httpTimeoutConfig);
            }
        }
        if (httpTimeoutConfig != null) {
            Long l4 = this.$connectTimeoutMillis;
            Long l5 = this.$socketTimeoutMillis;
            Long l6 = this.$requestTimeoutMillis;
            Long l7 = httpTimeoutConfig.b;
            if (l7 != null) {
                l4 = l7;
            }
            HttpTimeoutConfig.a(l4);
            httpTimeoutConfig.b = l4;
            Long l8 = httpTimeoutConfig.c;
            if (l8 != null) {
                l5 = l8;
            }
            HttpTimeoutConfig.a(l5);
            httpTimeoutConfig.c = l5;
            if (z) {
                Long l9 = httpTimeoutConfig.a;
                if (l9 != null) {
                    l6 = l9;
                }
                httpTimeoutConfig.b(l6);
                Long l10 = httpTimeoutConfig.a;
                if (l10 != null && l10.longValue() != Long.MAX_VALUE) {
                    httpRequestBuilder.e.r(new m81(ki1.C(sender, new ss1("request-timeout"), null, new HttpTimeoutKt$applyRequestTimeout$killer$1(l10, httpRequestBuilder, httpRequestBuilder.e, null), 2), 1));
                }
            }
        }
        this.L$0 = null;
        this.label = 1;
        Object objA = sender.a.a(httpRequestBuilder, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
