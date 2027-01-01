package io.ktor.client.plugins.websocket;

import defpackage.cz5;
import defpackage.dd1;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.UtilsKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.URLProtocol;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.websocket.WebSocketExtension;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.websocket.WebSockets$Plugin$install$1", f = "WebSockets.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
final class WebSockets$Plugin$install$1 extends SuspendLambda implements u44 {
    final /* synthetic */ boolean $extensionsSupported;
    final /* synthetic */ WebSockets $plugin;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSockets$Plugin$install$1(boolean z, WebSockets webSockets, Continuation<? super WebSockets$Plugin$install$1> continuation) {
        super(3, continuation);
        this.$extensionsSupported = z;
        this.$plugin = webSockets;
    }

    @Override // defpackage.u44
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        WebSockets$Plugin$install$1 webSockets$Plugin$install$1 = new WebSockets$Plugin$install$1(this.$extensionsSupported, this.$plugin, continuation);
        webSockets$Plugin$install$1.L$0 = pipelineContext;
        return webSockets$Plugin$install$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            Object obj2 = pipelineContext.a;
            URLProtocol uRLProtocolC = ((HttpRequestBuilder) obj2).a.c();
            uRLProtocolC.getClass();
            if (!Intrinsics.b(uRLProtocolC.getName(), "ws") && !Intrinsics.b(uRLProtocolC.getName(), "wss")) {
                cz5 cz5Var = WebSocketsKt.b;
                if (LoggerJvmKt.a(cz5Var)) {
                    cz5Var.trace("Skipping WebSocket plugin for non-websocket request: " + ((HttpRequestBuilder) obj2).a);
                }
                return Unit.a;
            }
            cz5 cz5Var2 = WebSocketsKt.b;
            if (LoggerJvmKt.a(cz5Var2)) {
                cz5Var2.trace("Sending WebSocket request " + ((HttpRequestBuilder) obj2).a);
            }
            HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) obj2;
            httpRequestBuilder.c(WebSocketCapability.a, Unit.a);
            if (this.$extensionsSupported) {
                ArrayList arrayList = this.$plugin.b.a;
                ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj3 = arrayList.get(i4);
                    i4++;
                    arrayList2.add((WebSocketExtension) ((Function0) obj3).invoke());
                }
                httpRequestBuilder.f.a(WebSocketsKt.a, arrayList2);
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                while (i3 < size2) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    ((WebSocketExtension) obj4).getClass();
                    hd1.s(null, arrayList3);
                }
                if (!arrayList3.isEmpty()) {
                    String strU = CollectionsKt.U(arrayList3, ",", null, null, null, 62);
                    HttpHeaders.a.getClass();
                    UtilsKt.a(httpRequestBuilder, HttpHeaders.y, strU);
                }
            }
            WebSocketContent webSocketContent = new WebSocketContent();
            this.label = 1;
            if (pipelineContext.g(webSocketContent, this) == coroutine_suspended) {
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
