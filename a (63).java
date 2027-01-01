package io.ktor.client.plugins.sse;

import defpackage.cz5;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.statement.HttpResponsePipeline;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
        cz5 cz5Var = SSEKt.a;
        clientPluginBuilder.getClass();
        clientPluginBuilder.a(AfterRender.a, new SSEKt$SSE$2$1(clientPluginBuilder, ((SSEConfig) clientPluginBuilder.b).a, false, false, 0, null));
        HttpResponsePipeline httpResponsePipeline = clientPluginBuilder.a.f;
        HttpResponsePipeline.g.getClass();
        httpResponsePipeline.g(HttpResponsePipeline.j, new SSEKt$SSE$2$2(null));
        return Unit.a;
    }
}
