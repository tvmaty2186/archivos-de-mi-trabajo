package androidx.work.impl.workers;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.to1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements ir3 {
    public final /* synthetic */ ir3 a;

    public a(ir3 ir3Var) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1 constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1;
        if (continuation instanceof ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1) {
            constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1 = (ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1) continuation;
            int i2 = constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1 = new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1(this, continuation);
            }
        } else {
            constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1 = new ConstraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1(this, continuation);
        }
        Object obj2 = constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            if (obj instanceof to1) {
                constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1.label = 1;
                if (this.a.emit(obj, constraintTrackingWorkerKt$awaitConstraintsNotMet$$inlined$filterIsInstance$1$2$1) == coroutine_suspended) {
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
