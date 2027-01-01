package com.newleaf.app.android.victor.cmsrn.engine;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SpillingKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements ir3 {
    public final /* synthetic */ ir3 a;

    public b(ir3 ir3Var) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        EnginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1 enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1;
        if (continuation instanceof EnginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1) {
            enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1 = (EnginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1) continuation;
            int i2 = enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1 = new EnginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1(this, continuation);
            }
        } else {
            enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1 = new EnginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1(this, continuation);
        }
        Object obj2 = enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            if (((Boolean) obj).booleanValue()) {
                enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.L$1 = SpillingKt.nullOutSpilledVariable(enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1);
                enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                ir3 ir3Var = this.a;
                enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.L$3 = SpillingKt.nullOutSpilledVariable(ir3Var);
                enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.I$0 = 0;
                enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1.label = 1;
                if (ir3Var.emit(obj, enginePageMetricsTracker$2$invokeSuspend$$inlined$filter$1$2$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}
