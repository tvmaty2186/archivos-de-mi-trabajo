package io.ktor.client.plugins.sse;

import defpackage.cz5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import defpackage.wq8;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.http.BadContentTypeFormatException;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<destruct>"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$2", f = "SSE.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
public final class SSEKt$SSE$2$2 extends SuspendLambda implements u44 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public SSEKt$SSE$2$2(Continuation<? super SSEKt$SSE$2$2> continuation) {
        super(3, continuation);
    }

    @Override // defpackage.u44
    public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
        SSEKt$SSE$2$2 sSEKt$SSE$2$2 = new SSEKt$SSE$2$2(continuation);
        sSEKt$SSE$2$2.L$0 = pipelineContext;
        sSEKt$SSE$2$2.L$1 = httpResponseContainer;
        return sSEKt$SSE$2$2.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws BadContentTypeFormatException {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
            TypeInfo typeInfo = httpResponseContainer.a;
            Object obj2 = httpResponseContainer.b;
            HttpResponse httpResponseF = ((HttpClientCall) pipelineContext.a).f();
            if (!Intrinsics.b(httpResponseF.getA().e().getC().e(BuildersKt.a), Boxing.boxBoolean(true))) {
                cz5 cz5Var = SSEKt.a;
                if (LoggerJvmKt.a(cz5Var)) {
                    cz5Var.trace("Skipping non SSE response from " + httpResponseF.getA().e().getB());
                }
                return Unit.a;
            }
            SSEKt.a(httpResponseF);
            if (!(obj2 instanceof SSESession)) {
                throw new SSEClientException(httpResponseF, null, "Expected " + wq8.a(SSESession.class).getSimpleName() + " content but was " + obj2, 2, null);
            }
            cz5 cz5Var2 = SSEKt.a;
            if (LoggerJvmKt.a(cz5Var2)) {
                cz5Var2.trace("Receive SSE session from " + httpResponseF.getA().e().getB() + ": " + obj2);
            }
            Function2 function2 = (Function2) httpResponseF.getA().e().getC().e(BuildersKt.e);
            Object obj3 = pipelineContext.a;
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(typeInfo, function2 != null ? new ClientSSESessionWithDeserialization((HttpClientCall) obj3, new SSEKt$SSE$2$2$clientSSESession$1$1(obj2, function2)) : new ClientSSESession((HttpClientCall) obj3, (SSESession) obj2));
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
