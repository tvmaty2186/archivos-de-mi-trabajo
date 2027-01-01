package io.ktor.util.pipeline;

import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import io.ktor.utils.io.KtorDsl;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/util/pipeline/DebugPipelineContext;", "", "TSubject", "TContext", "Lio/ktor/util/pipeline/PipelineContext;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugPipelineContext<TSubject, TContext> extends PipelineContext<TSubject, TContext> {
    public final List b;
    public final CoroutineContext c;
    public Object d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugPipelineContext(Object obj, List list, Object obj2, CoroutineContext coroutineContext) {
        super(obj);
        obj.getClass();
        list.getClass();
        obj2.getClass();
        this.b = list;
        this.c = coroutineContext;
        this.d = obj2;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object a(Object obj, ContinuationImpl continuationImpl) {
        this.e = 0;
        obj.getClass();
        this.d = obj;
        return f(continuationImpl);
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final void b() {
        this.e = -1;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Object getD() {
        return this.d;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object f(Continuation continuation) {
        int i2 = this.e;
        if (i2 < 0) {
            return this.d;
        }
        if (i2 < this.b.size()) {
            return h(continuation);
        }
        this.e = -1;
        return this.d;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public final Object g(Object obj, Continuation continuation) {
        obj.getClass();
        this.d = obj;
        return f(continuation);
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getC() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Continuation continuation) {
        DebugPipelineContext$proceedLoop$1 debugPipelineContext$proceedLoop$1;
        u44 u44Var;
        Object obj;
        if (continuation instanceof DebugPipelineContext$proceedLoop$1) {
            debugPipelineContext$proceedLoop$1 = (DebugPipelineContext$proceedLoop$1) continuation;
            int i2 = debugPipelineContext$proceedLoop$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                debugPipelineContext$proceedLoop$1.label = i2 - Integer.MIN_VALUE;
            } else {
                debugPipelineContext$proceedLoop$1 = new DebugPipelineContext$proceedLoop$1(this, continuation);
            }
        } else {
            debugPipelineContext$proceedLoop$1 = new DebugPipelineContext$proceedLoop$1(this, continuation);
        }
        Object obj2 = debugPipelineContext$proceedLoop$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = debugPipelineContext$proceedLoop$1.label;
        if (i3 != 0 && i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj2);
        do {
            int i4 = this.e;
            if (i4 != -1) {
                List list = this.b;
                if (i4 >= list.size()) {
                    this.e = -1;
                } else {
                    u44Var = (u44) list.get(i4);
                    this.e = i4 + 1;
                    obj = this.d;
                    debugPipelineContext$proceedLoop$1.label = 1;
                }
            }
            return this.d;
        } while (u44Var.invoke(this, obj, debugPipelineContext$proceedLoop$1) != coroutine_suspended);
        return coroutine_suspended;
    }
}
