package io.ktor.util.pipeline;

import defpackage.cd1;
import defpackage.u44;
import defpackage.xla;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/util/pipeline/Pipeline;", "", "TSubject", "TContext", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class Pipeline<TSubject, TContext> {
    public final ArrayList b;
    public int c;
    public boolean d;
    public PipelinePhase e;
    public final Attributes a = AttributesJvmKt.a();

    @NotNull
    private volatile /* synthetic */ Object interceptors$delegate = null;

    public Pipeline(PipelinePhase... pipelinePhaseArr) {
        this.b = cd1.k(Arrays.copyOf(pipelinePhaseArr, pipelinePhaseArr.length));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[LOOP:2: B:33:0x007d->B:34:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b A[LOOP:1: B:26:0x005b->B:36:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x008e A[EDGE_INSN: B:48:0x008e->B:37:0x008e BREAK  A[LOOP:1: B:26:0x005b->B:36:0x008b], SYNTHETIC] */
    public final Object a(Object obj, Object obj2, ContinuationImpl continuationImpl) {
        ArrayList arrayList;
        int iH;
        int i2;
        Object obj3;
        PhaseContent phaseContent;
        List list;
        int size;
        int i3;
        int iH2;
        CoroutineContext context = continuationImpl.getContext();
        if (((List) this.interceptors$delegate) == null) {
            int i4 = this.c;
            if (i4 == 0) {
                this.interceptors$delegate = EmptyList.INSTANCE;
                this.d = false;
                this.e = null;
            } else {
                ArrayList arrayList2 = this.b;
                if (i4 != 1 || (iH2 = cd1.h(arrayList2)) < 0) {
                    arrayList = new ArrayList();
                    iH = cd1.h(arrayList2);
                    if (iH >= 0) {
                        i2 = 0;
                        while (true) {
                            obj3 = arrayList2.get(i2);
                            if (obj3 instanceof PhaseContent) {
                                phaseContent = (PhaseContent) obj3;
                            } else {
                                phaseContent = null;
                            }
                            if (phaseContent != null) {
                                list = phaseContent.c;
                                arrayList.ensureCapacity(list.size() + arrayList.size());
                                size = list.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    arrayList.add(list.get(i3));
                                }
                            }
                            if (i2 != iH) {
                                break;
                            }
                            i2++;
                        }
                    }
                    this.interceptors$delegate = arrayList;
                    this.d = false;
                    this.e = null;
                } else {
                    int i5 = 0;
                    while (true) {
                        Object obj4 = arrayList2.get(i5);
                        PhaseContent phaseContent2 = obj4 instanceof PhaseContent ? (PhaseContent) obj4 : null;
                        if (phaseContent2 != null && !phaseContent2.c.isEmpty()) {
                            List list2 = phaseContent2.c;
                            phaseContent2.d = true;
                            this.interceptors$delegate = list2;
                            this.d = false;
                            this.e = phaseContent2.a;
                        } else if (i5 != iH2) {
                            i5++;
                        } else {
                            arrayList = new ArrayList();
                            iH = cd1.h(arrayList2);
                            if (iH >= 0) {
                                i2 = 0;
                                while (true) {
                                    obj3 = arrayList2.get(i2);
                                    if (obj3 instanceof PhaseContent) {
                                        phaseContent = (PhaseContent) obj3;
                                    } else {
                                        phaseContent = null;
                                    }
                                    if (phaseContent != null) {
                                        list = phaseContent.c;
                                        arrayList.ensureCapacity(list.size() + arrayList.size());
                                        size = list.size();
                                        while (i3 < size) {
                                            arrayList.add(list.get(i3));
                                        }
                                    }
                                    if (i2 != iH) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            this.interceptors$delegate = arrayList;
                            this.d = false;
                            this.e = null;
                        }
                    }
                }
            }
        }
        this.d = true;
        List list3 = (List) this.interceptors$delegate;
        list3.getClass();
        boolean zD = d();
        obj.getClass();
        obj2.getClass();
        context.getClass();
        return ((PipelineContext_jvmKt.a || zD) ? new DebugPipelineContext(obj, list3, obj2, context) : new SuspendFunctionGun(obj2, obj, list3)).a(obj2, continuationImpl);
    }

    public final PhaseContent b(PipelinePhase pipelinePhase) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == pipelinePhase) {
                PhaseContent phaseContent = new PhaseContent(pipelinePhase, PipelinePhaseRelation.Last.a);
                arrayList.set(i2, phaseContent);
                return phaseContent;
            }
            if (obj instanceof PhaseContent) {
                PhaseContent phaseContent2 = (PhaseContent) obj;
                if (phaseContent2.a == pipelinePhase) {
                    return phaseContent2;
                }
            }
        }
        return null;
    }

    public final int c(PipelinePhase pipelinePhase) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == pipelinePhase || ((obj instanceof PhaseContent) && ((PhaseContent) obj).a == pipelinePhase)) {
                return i2;
            }
        }
        return -1;
    }

    public boolean d() {
        return false;
    }

    public final boolean e(PipelinePhase pipelinePhase) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == pipelinePhase) {
                return true;
            }
            if ((obj instanceof PhaseContent) && ((PhaseContent) obj).a == pipelinePhase) {
                return true;
            }
        }
        return false;
    }

    public final void f(PipelinePhase pipelinePhase, PipelinePhase pipelinePhase2) throws InvalidPhaseException {
        PipelinePhaseRelation pipelinePhaseRelation;
        PipelinePhase pipelinePhase3;
        pipelinePhase.getClass();
        if (e(pipelinePhase2)) {
            return;
        }
        int iC = c(pipelinePhase);
        if (iC == -1) {
            throw new InvalidPhaseException("Phase " + pipelinePhase + " was not registered for this pipeline");
        }
        int i2 = iC + 1;
        ArrayList arrayList = this.b;
        int iH = cd1.h(arrayList);
        if (i2 <= iH) {
            while (true) {
                Object obj = arrayList.get(i2);
                PhaseContent phaseContent = obj instanceof PhaseContent ? (PhaseContent) obj : null;
                if (phaseContent != null && (pipelinePhaseRelation = phaseContent.b) != null) {
                    PipelinePhaseRelation.After after = pipelinePhaseRelation instanceof PipelinePhaseRelation.After ? (PipelinePhaseRelation.After) pipelinePhaseRelation : null;
                    if (after != null && (pipelinePhase3 = after.a) != null && pipelinePhase3 == pipelinePhase) {
                        iC = i2;
                    }
                    if (i2 == iH) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    break;
                }
            }
        }
        arrayList.add(iC + 1, new PhaseContent(pipelinePhase2, new PipelinePhaseRelation.After(pipelinePhase)));
    }

    public final void g(PipelinePhase pipelinePhase, u44 u44Var) {
        pipelinePhase.getClass();
        PhaseContent phaseContentB = b(pipelinePhase);
        if (phaseContentB == null) {
            throw new InvalidPhaseException("Phase " + pipelinePhase + " was not registered for this pipeline");
        }
        List list = (List) this.interceptors$delegate;
        if (!this.b.isEmpty() && list != null && !this.d && xla.g(list)) {
            if (Intrinsics.b(this.e, pipelinePhase)) {
                list.add(u44Var);
            } else if (pipelinePhase == CollectionsKt.V(this.b) || c(pipelinePhase) == cd1.h(this.b)) {
                PhaseContent phaseContentB2 = b(pipelinePhase);
                phaseContentB2.getClass();
                if (phaseContentB2.d) {
                    phaseContentB2.c = CollectionsKt.r0(phaseContentB2.c);
                    phaseContentB2.d = false;
                }
                phaseContentB2.c.add(u44Var);
                list.add(u44Var);
            }
            this.c++;
            return;
        }
        if (phaseContentB.d) {
            phaseContentB.c = CollectionsKt.r0(phaseContentB.c);
            phaseContentB.d = false;
        }
        phaseContentB.c.add(u44Var);
        this.c++;
        this.interceptors$delegate = null;
        this.d = false;
        this.e = null;
    }
}
