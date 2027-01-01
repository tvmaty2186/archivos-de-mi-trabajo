package io.ktor.client.plugins;

import defpackage.cz5;
import defpackage.fz5;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.util.pipeline.PipelinePhase;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DefaultTransformKt {
    public static final cz5 a;

    static {
        cz5 cz5VarB = fz5.b("io.ktor.client.plugins.defaultTransformers");
        cz5VarB.getClass();
        a = cz5VarB;
    }

    public static final void a(HttpClient httpClient) {
        httpClient.getClass();
        HttpRequestPipeline httpRequestPipeline = httpClient.e;
        HttpRequestPipeline.g.getClass();
        httpRequestPipeline.g(HttpRequestPipeline.k, new DefaultTransformKt$defaultTransformers$1(null));
        HttpResponsePipeline httpResponsePipeline = httpClient.f;
        HttpResponsePipeline.Phases phases = HttpResponsePipeline.g;
        phases.getClass();
        PipelinePhase pipelinePhase = HttpResponsePipeline.f3298i;
        httpResponsePipeline.g(pipelinePhase, new DefaultTransformKt$defaultTransformers$2(httpClient, null));
        phases.getClass();
        httpResponsePipeline.g(pipelinePhase, new DefaultTransformersJvmKt$platformResponseDefaultTransformers$1(null));
    }
}
