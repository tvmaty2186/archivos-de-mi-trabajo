package io.ktor.client.plugins;

import defpackage.u44;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "content"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.AfterRenderHook$install$1", f = "BodyProgress.kt", i = {0}, l = {65, 66}, m = "invokeSuspend", n = {"$this$intercept"}, s = {"L$0"})
final class AfterRenderHook$install$1 extends SuspendLambda implements u44 {
    final /* synthetic */ u44 $handler;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AfterRenderHook$install$1(u44 u44Var, Continuation<? super AfterRenderHook$install$1> continuation) {
        super(3, continuation);
        this.$handler = u44Var;
    }

    @Override // defpackage.u44
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        AfterRenderHook$install$1 afterRenderHook$install$1 = new AfterRenderHook$install$1(this.$handler, continuation);
        afterRenderHook$install$1.L$0 = pipelineContext;
        afterRenderHook$install$1.L$1 = obj;
        return afterRenderHook$install$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r1.g(r8, r7) == r0) goto L23;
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
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r8)
            goto L53
        L13:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L19:
            java.lang.Object r1 = r7.L$0
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            kotlin.b.b(r8)
            goto L41
        L21:
            kotlin.b.b(r8)
            java.lang.Object r8 = r7.L$0
            r1 = r8
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            java.lang.Object r8 = r7.L$1
            boolean r5 = r8 instanceof io.ktor.http.content.OutgoingContent
            if (r5 != 0) goto L32
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L32:
            u44 r5 = r7.$handler
            java.lang.Object r6 = r1.a
            r7.L$0 = r1
            r7.label = r4
            java.lang.Object r8 = r5.invoke(r6, r8, r7)
            if (r8 != r0) goto L41
            goto L52
        L41:
            io.ktor.http.content.OutgoingContent r8 = (io.ktor.http.content.OutgoingContent) r8
            if (r8 != 0) goto L48
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L48:
            r7.L$0 = r2
            r7.label = r3
            java.lang.Object r7 = r1.g(r8, r7)
            if (r7 != r0) goto L53
        L52:
            return r0
        L53:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.AfterRenderHook$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
