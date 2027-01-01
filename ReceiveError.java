package io.ktor.client.plugins;

import defpackage.u44;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.api.ClientHook;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PhaseContent;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.util.pipeline.PipelinePhaseRelation;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002,\u0012(\u0012&\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/client/plugins/ReceiveError;", "Lio/ktor/client/plugins/api/ClientHook;", "Lkotlin/Function3;", "Lio/ktor/client/request/HttpRequest;", "", "Lkotlin/coroutines/Continuation;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReceiveError implements ClientHook<u44> {
    public static final ReceiveError a = new ReceiveError();

    private ReceiveError() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.client.plugins.api.ClientHook
    public final void a(HttpClient httpClient, SuspendLambda suspendLambda) throws InvalidPhaseException {
        u44 u44Var = (u44) suspendLambda;
        httpClient.getClass();
        PipelinePhase pipelinePhase = new PipelinePhase("BeforeReceive");
        HttpResponsePipeline httpResponsePipeline = httpClient.f;
        HttpResponsePipeline.g.getClass();
        PipelinePhase pipelinePhase2 = HttpResponsePipeline.f3297h;
        httpResponsePipeline.getClass();
        pipelinePhase2.getClass();
        if (!httpResponsePipeline.e(pipelinePhase)) {
            int iC = httpResponsePipeline.c(pipelinePhase2);
            if (iC == -1) {
                throw new InvalidPhaseException("Phase " + pipelinePhase2 + " was not registered for this pipeline");
            }
            httpResponsePipeline.b.add(iC, new PhaseContent(pipelinePhase, new PipelinePhaseRelation.Before(0)));
        }
        httpResponsePipeline.g(pipelinePhase, new ReceiveError$install$1(u44Var, null));
    }
}
