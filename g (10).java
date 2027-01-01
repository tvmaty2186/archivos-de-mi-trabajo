package kotlinx.coroutines.flow;

import defpackage.gr3;
import defpackage.hca;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.u44;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements gr3 {
    public final /* synthetic */ gr3 a;
    public final /* synthetic */ u44 b;

    public g(gr3 gr3Var, u44 u44Var) {
        this.a = gr3Var;
        this.b = u44Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) throws Throwable {
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1;
        SafeCollector safeCollector;
        SafeCollector safeCollector2;
        if (continuation instanceof FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) {
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) continuation;
            int i2 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = i2 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 = new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1(this, continuation);
            }
        } else {
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 = new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1(this, continuation);
        }
        Object obj = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label;
        try {
            try {
                if (i3 == 0) {
                    kotlin.b.b(obj);
                    gr3 gr3Var = this.a;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 = this;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 = ir3Var;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = 1;
                    if (gr3Var.collect(ir3Var, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        Throwable th = (Throwable) flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0;
                        kotlin.b.b(obj);
                        throw th;
                    }
                    if (i3 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    safeCollector2 = (SafeCollector) flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0;
                    try {
                        kotlin.b.b(obj);
                        safeCollector2.releaseIntercepted();
                        return Unit.a;
                    } catch (Throwable th2) {
                        th = th2;
                        safeCollector2.releaseIntercepted();
                        throw th;
                    }
                }
                ir3Var = (ir3) flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1;
                this = (g) flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0;
                kotlin.b.b(obj);
                u44 u44Var = this.b;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 = safeCollector;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 = null;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = 3;
                if (u44Var.invoke(safeCollector, null, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) != coroutine_suspended) {
                    safeCollector2 = safeCollector;
                    safeCollector2.releaseIntercepted();
                    return Unit.a;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                safeCollector2 = safeCollector;
                safeCollector2.releaseIntercepted();
                throw th;
            }
            safeCollector = new SafeCollector(ir3Var, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.getContext());
        } catch (Throwable th4) {
            g gVar = this;
            hca hcaVar = new hca(th4);
            u44 u44Var2 = gVar.b;
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$0 = th4;
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.L$1 = null;
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1.label = 2;
            if (e.b(hcaVar, u44Var2, th4, flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) != coroutine_suspended) {
                throw th4;
            }
        }
    }
}
