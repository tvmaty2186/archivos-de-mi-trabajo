package io.ktor.client.plugins;

import defpackage.u44;
import io.ktor.client.HttpClient;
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
@DebugMetadata(c = "io.ktor.client.plugins.HttpSend$Plugin$install$1", f = "HttpSend.kt", i = {0}, l = {98, 99}, m = "invokeSuspend", n = {"$this$intercept"}, s = {"L$0"})
final class HttpSend$Plugin$install$1 extends SuspendLambda implements u44 {
    final /* synthetic */ HttpSend $plugin;
    final /* synthetic */ HttpClient $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpSend$Plugin$install$1(HttpSend httpSend, HttpClient httpClient, Continuation<? super HttpSend$Plugin$install$1> continuation) {
        super(3, continuation);
        this.$plugin = httpSend;
        this.$scope = httpClient;
    }

    @Override // defpackage.u44
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        HttpSend$Plugin$install$1 httpSend$Plugin$install$1 = new HttpSend$Plugin$install$1(this.$plugin, this.$scope, continuation);
        httpSend$Plugin$install$1.L$0 = pipelineContext;
        httpSend$Plugin$install$1.L$1 = obj;
        return httpSend$Plugin$install$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
    
        if (r1.g((io.ktor.client.call.HttpClientCall) r9, r8) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            kotlin.b.b(r9)
            goto L82
        L13:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r4
        L19:
            java.lang.Object r1 = r8.L$0
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            kotlin.b.b(r9)
            goto L75
        L21:
            kotlin.b.b(r9)
            java.lang.Object r9 = r8.L$0
            r1 = r9
            io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
            java.lang.Object r9 = r8.L$1
            boolean r5 = r9 instanceof io.ktor.http.content.OutgoingContent
            if (r5 == 0) goto L85
            java.lang.Object r5 = r1.a
            io.ktor.client.request.HttpRequestBuilder r5 = (io.ktor.client.request.HttpRequestBuilder) r5
            r5.getClass()
            r5.d = r9
            r5.b(r4)
            io.ktor.client.plugins.HttpSend$DefaultSender r9 = new io.ktor.client.plugins.HttpSend$DefaultSender
            io.ktor.client.plugins.HttpSend r5 = r8.$plugin
            r5.getClass()
            io.ktor.client.HttpClient r5 = r8.$scope
            r9.<init>(r5)
            io.ktor.client.plugins.HttpSend r5 = r8.$plugin
            java.util.ArrayList r5 = r5.a
            java.util.List r5 = kotlin.collections.CollectionsKt.d0(r5)
            java.util.Iterator r5 = r5.iterator()
        L53:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L66
            java.lang.Object r6 = r5.next()
            u44 r6 = (defpackage.u44) r6
            io.ktor.client.plugins.HttpSend$InterceptedSender r7 = new io.ktor.client.plugins.HttpSend$InterceptedSender
            r7.<init>(r6, r9)
            r9 = r7
            goto L53
        L66:
            java.lang.Object r5 = r1.a
            io.ktor.client.request.HttpRequestBuilder r5 = (io.ktor.client.request.HttpRequestBuilder) r5
            r8.L$0 = r1
            r8.label = r3
            java.lang.Object r9 = r9.a(r5, r8)
            if (r9 != r0) goto L75
            goto L81
        L75:
            io.ktor.client.call.HttpClientCall r9 = (io.ktor.client.call.HttpClientCall) r9
            r8.L$0 = r4
            r8.label = r2
            java.lang.Object r8 = r1.g(r9, r8)
            if (r8 != r0) goto L82
        L81:
            return r0
        L82:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L85:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "\n|Fail to prepare request body for sending. \n|The body type is: "
            r8.<init>(r0)
            java.lang.Class r9 = r9.getClass()
            c81 r9 = defpackage.wq8.a(r9)
            r8.append(r9)
            java.lang.String r9 = ", with Content-Type: "
            r8.append(r9)
            java.lang.Object r9 = r1.a
            io.ktor.http.HttpMessageBuilder r9 = (io.ktor.http.HttpMessageBuilder) r9
            io.ktor.http.ContentType r9 = io.ktor.http.HttpMessagePropertiesKt.c(r9)
            r8.append(r9)
            java.lang.String r9 = ".\n|\n|If you expect serialized body, please check that you have installed the corresponding plugin(like `ContentNegotiation`) and set `Content-Type` header."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = defpackage.zy9.d(r8)
            defpackage.zg0.u(r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpSend$Plugin$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
