package io.ktor.client.plugins.api;

import defpackage.u44;
import defpackage.y44;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.api.TransformResponseBodyHook$install$1", f = "KtorCallContexts.kt", i = {0, 0}, l = {113, 120}, m = "invokeSuspend", n = {"$this$intercept", "typeInfo"}, s = {"L$0", "L$1"})
final class TransformResponseBodyHook$install$1 extends SuspendLambda implements u44 {
    final /* synthetic */ y44 $handler;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformResponseBodyHook$install$1(y44 y44Var, Continuation<? super TransformResponseBodyHook$install$1> continuation) {
        super(3, continuation);
        this.$handler = y44Var;
    }

    @Override // defpackage.u44
    public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
        TransformResponseBodyHook$install$1 transformResponseBodyHook$install$1 = new TransformResponseBodyHook$install$1(this.$handler, continuation);
        transformResponseBodyHook$install$1.L$0 = pipelineContext;
        return transformResponseBodyHook$install$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0088, code lost:
    
        if (r4.g(r11, r10) == r0) goto L30;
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L27
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L14
            kotlin.b.b(r12)
            goto L8b
        L14:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            return r2
        L1a:
            java.lang.Object r1 = r11.L$1
            io.ktor.util.reflect.TypeInfo r1 = (io.ktor.util.reflect.TypeInfo) r1
            java.lang.Object r4 = r11.L$0
            io.ktor.util.pipeline.PipelineContext r4 = (io.ktor.util.pipeline.PipelineContext) r4
            kotlin.b.b(r12)
            r10 = r11
            goto L5f
        L27:
            kotlin.b.b(r12)
            java.lang.Object r12 = r11.L$0
            io.ktor.util.pipeline.PipelineContext r12 = (io.ktor.util.pipeline.PipelineContext) r12
            java.lang.Object r1 = r12.getD()
            io.ktor.client.statement.HttpResponseContainer r1 = (io.ktor.client.statement.HttpResponseContainer) r1
            io.ktor.util.reflect.TypeInfo r9 = r1.a
            java.lang.Object r8 = r1.b
            boolean r1 = r8 instanceof io.ktor.utils.io.ByteReadChannel
            if (r1 != 0) goto L3f
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        L3f:
            y44 r5 = r11.$handler
            io.ktor.client.plugins.api.TransformResponseBodyContext r6 = new io.ktor.client.plugins.api.TransformResponseBodyContext
            r6.<init>()
            java.lang.Object r1 = r12.a
            io.ktor.client.call.HttpClientCall r1 = (io.ktor.client.call.HttpClientCall) r1
            io.ktor.client.statement.HttpResponse r7 = r1.f()
            r11.L$0 = r12
            r11.L$1 = r9
            r11.label = r4
            r10 = r11
            java.lang.Object r11 = r5.invoke(r6, r7, r8, r9, r10)
            if (r11 != r0) goto L5c
            goto L8a
        L5c:
            r4 = r12
            r1 = r9
            r12 = r11
        L5f:
            if (r12 != 0) goto L64
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        L64:
            boolean r11 = r12 instanceof io.ktor.http.content.NullBody
            if (r11 != 0) goto L79
            c81 r11 = r1.a
            boolean r11 = r11.isInstance(r12)
            if (r11 == 0) goto L71
            goto L79
        L71:
            java.lang.String r11 = "transformResponseBody returned "
            java.lang.String r0 = " but expected value of type "
            defpackage.x7c.n(r11, r12, r0, r1)
            return r2
        L79:
            io.ktor.client.statement.HttpResponseContainer r11 = new io.ktor.client.statement.HttpResponseContainer
            r11.<init>(r1, r12)
            r10.L$0 = r2
            r10.L$1 = r2
            r10.label = r3
            java.lang.Object r11 = r4.g(r11, r10)
            if (r11 != r0) goto L8b
        L8a:
            return r0
        L8b:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.api.TransformResponseBodyHook$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
