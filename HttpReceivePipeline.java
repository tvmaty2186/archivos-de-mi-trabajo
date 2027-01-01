package io.ktor.client.statement;

import io.ktor.util.pipeline.Pipeline;
import io.ktor.util.pipeline.PipelinePhase;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/client/statement/HttpReceivePipeline;", "Lio/ktor/util/pipeline/Pipeline;", "Lio/ktor/client/statement/HttpResponse;", "", "Phases", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpReceivePipeline extends Pipeline<HttpResponse, Unit> {
    public static final Phases g = new Phases(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PipelinePhase f3295h = new PipelinePhase("Before");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PipelinePhase f3296i = new PipelinePhase("State");
    public static final PipelinePhase j = new PipelinePhase("After");
    public final boolean f;

    public HttpReceivePipeline(int i2) {
        super(f3295h, f3296i, j);
        this.f = true;
    }

    @Override // io.ktor.util.pipeline.Pipeline
    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/statement/HttpReceivePipeline$Phases;", "", "<init>", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Phases {
        public /* synthetic */ Phases(int i2) {
            this();
        }

        private Phases() {
        }
    }

    public HttpReceivePipeline() {
        this(0);
    }
}
