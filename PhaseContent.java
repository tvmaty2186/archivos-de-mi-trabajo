package io.ktor.util.pipeline;

import defpackage.j2b;
import defpackage.xla;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/util/pipeline/PhaseContent;", "", "TSubject", "Call", "Companion", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhaseContent<TSubject, Call> {
    public static final ArrayList e;
    public final PipelinePhase a;
    public final PipelinePhaseRelation b;
    public List c;
    public boolean d;

    static {
        new Companion(0);
        e = new ArrayList();
    }

    public PhaseContent(PipelinePhase pipelinePhase, PipelinePhaseRelation pipelinePhaseRelation) {
        pipelinePhase.getClass();
        pipelinePhaseRelation.getClass();
        ArrayList arrayList = e;
        arrayList.getClass();
        List listB = xla.b(arrayList);
        listB.getClass();
        this.a = pipelinePhase;
        this.b = pipelinePhaseRelation;
        this.c = listB;
        this.d = true;
        if (arrayList.isEmpty()) {
            return;
        }
        j2b.h("The shared empty array list has been modified");
        throw null;
    }

    public final String toString() {
        return "Phase `" + this.a.a + "`, " + this.c.size() + " handlers";
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/pipeline/PhaseContent$Companion;", "", "<init>", "()V", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}
