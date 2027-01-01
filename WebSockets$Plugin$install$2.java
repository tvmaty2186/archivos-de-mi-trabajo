package io.ktor.client.plugins.websocket;

import defpackage.cz5;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import defpackage.wq8;
import defpackage.zg0;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.DefaultWebSocketSessionImpl;
import io.ktor.websocket.DefaultWebSocketSessionKt;
import io.ktor.websocket.WebSocketExtension;
import io.ktor.websocket.WebSocketExtensionHeader;
import io.ktor.websocket.WebSocketSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<destruct>"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.websocket.WebSockets$Plugin$install$2", f = "WebSockets.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
final class WebSockets$Plugin$install$2 extends SuspendLambda implements u44 {
    final /* synthetic */ boolean $extensionsSupported;
    final /* synthetic */ WebSockets $plugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSockets$Plugin$install$2(WebSockets webSockets, boolean z, Continuation<? super WebSockets$Plugin$install$2> continuation) {
        super(3, continuation);
        this.$plugin = webSockets;
        this.$extensionsSupported = z;
    }

    @Override // defpackage.u44
    public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
        WebSockets$Plugin$install$2 webSockets$Plugin$install$2 = new WebSockets$Plugin$install$2(this.$plugin, this.$extensionsSupported, continuation);
        webSockets$Plugin$install$2.L$0 = pipelineContext;
        webSockets$Plugin$install$2.L$1 = httpResponseContainer;
        return webSockets$Plugin$install$2.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9, types: [io.ktor.websocket.WebSocketExtension] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v8, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object delegatingClientWebSocketSession;
        DefaultWebSocketSession defaultWebSocketSession;
        List arrayList;
        ?? arrayList2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
            TypeInfo typeInfo = httpResponseContainer.a;
            Object obj2 = httpResponseContainer.b;
            Object obj3 = pipelineContext.a;
            HttpResponse httpResponseF = ((HttpClientCall) obj3).f();
            HttpStatusCode c = httpResponseF.getC();
            OutgoingContent d = httpResponseF.getA().e().getD();
            if (!(d instanceof WebSocketContent)) {
                cz5 cz5Var = WebSocketsKt.b;
                if (LoggerJvmKt.a(cz5Var)) {
                    cz5Var.trace("Skipping non-websocket response from " + ((HttpClientCall) obj3).e().getB() + ": " + d);
                }
                return Unit.a;
            }
            HttpStatusCode.c.getClass();
            HttpStatusCode httpStatusCode = HttpStatusCode.d;
            if (!Intrinsics.b(c, httpStatusCode)) {
                throw new WebSocketException("Handshake exception, expected status code " + httpStatusCode.a + " but was " + c.a);
            }
            if (!(obj2 instanceof WebSocketSession)) {
                throw new WebSocketException("Handshake exception, expected `WebSocketSession` content but was " + wq8.a(obj2.getClass()));
            }
            cz5 cz5Var2 = WebSocketsKt.b;
            if (LoggerJvmKt.a(cz5Var2)) {
                cz5Var2.trace("Receive websocket session from " + ((HttpClientCall) obj3).e().getB() + ": " + obj2);
            }
            long j = this.$plugin.a;
            if (j != 2147483647L) {
                ((WebSocketSession) obj2).h0(j);
            }
            if (typeInfo.a.equals(wq8.a(DefaultClientWebSocketSession.class))) {
                WebSockets webSockets = this.$plugin;
                WebSocketSession webSocketSession = (WebSocketSession) obj2;
                webSockets.getClass();
                boolean z = webSocketSession instanceof DefaultWebSocketSession;
                if (z) {
                    defaultWebSocketSession = (DefaultWebSocketSession) webSocketSession;
                } else {
                    cz5 cz5Var3 = DefaultWebSocketSessionKt.a;
                    if (z) {
                        zg0.p("Cannot wrap other DefaultWebSocketSession");
                        return null;
                    }
                    DefaultWebSocketSessionImpl defaultWebSocketSessionImpl = new DefaultWebSocketSessionImpl(webSocketSession, 0L);
                    defaultWebSocketSessionImpl.h0(webSockets.a);
                    defaultWebSocketSession = defaultWebSocketSessionImpl;
                }
                HttpClientCall httpClientCall = (HttpClientCall) obj3;
                DefaultClientWebSocketSession defaultClientWebSocketSession = new DefaultClientWebSocketSession(httpClientCall, defaultWebSocketSession);
                if (this.$extensionsSupported) {
                    this.$plugin.getClass();
                    Headers d2 = httpClientCall.f().getD();
                    HttpHeaders.a.getClass();
                    String str = d2.get(HttpHeaders.y);
                    if (str != null) {
                        int i3 = 0;
                        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
                        arrayList2 = new ArrayList(dd1.o(listSplit$default, 10));
                        Iterator it = listSplit$default.iterator();
                        while (it.hasNext()) {
                            List listSplit$default2 = StringsKt__StringsKt.split$default((String) it.next(), new String[]{";"}, false, i3, 6, null);
                            String string = StringsKt.x0((String) CollectionsKt.P(listSplit$default2)).toString();
                            List listJ = CollectionsKt.J(listSplit$default2, 1);
                            ArrayList arrayList3 = new ArrayList(dd1.o(listJ, 10));
                            Iterator it2 = listJ.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(StringsKt.x0((String) it2.next()).toString());
                            }
                            arrayList2.add(new WebSocketExtensionHeader(string, arrayList3));
                            i3 = 0;
                        }
                    } else {
                        arrayList2 = EmptyList.INSTANCE;
                    }
                    List list = (List) httpClientCall.getAttributes().f(WebSocketsKt.a);
                    arrayList = new ArrayList();
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((WebSocketExtension) it3.next()).c(arrayList2);
                    }
                } else {
                    arrayList = EmptyList.INSTANCE;
                }
                defaultClientWebSocketSession.v0(arrayList);
                delegatingClientWebSocketSession = defaultClientWebSocketSession;
            } else {
                delegatingClientWebSocketSession = new DelegatingClientWebSocketSession((HttpClientCall) obj3, (WebSocketSession) obj2);
            }
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfo, delegatingClientWebSocketSession);
            this.L$0 = null;
            this.label = 1;
            if (pipelineContext.g(httpResponseContainer2, this) == coroutine_suspended) {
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
