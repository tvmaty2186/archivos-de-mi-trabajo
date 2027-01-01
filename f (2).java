package coil.compose;

import defpackage.d12;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.jm9;
import defpackage.m55;
import defpackage.po1;
import defpackage.tn2;
import defpackage.un2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements ir3 {
    public final /* synthetic */ ir3 a;

    public f(ir3 ir3Var) {
        this.a = ir3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1 constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1;
        if (continuation instanceof ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1) {
            constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1 = (ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1) continuation;
            int i2 = constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.label = i2 - Integer.MIN_VALUE;
            } else {
                constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1 = new ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1(this, continuation);
            }
        } else {
            constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1 = new ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1(this, continuation);
        }
        Object obj2 = constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.label;
        jm9 jm9Var = null;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            long j = ((po1) obj).a;
            d12 tn2Var = un2.q;
            if (po1.e(j) != 0 && po1.d(j) != 0) {
                d12 tn2Var2 = po1.c(j) ? new tn2(po1.e(j)) : tn2Var;
                if (po1.b(j)) {
                    tn2Var = new tn2(po1.d(j));
                }
                jm9Var = new jm9(tn2Var2, tn2Var);
            }
            if (jm9Var != null) {
                constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1.label = 1;
                if (this.a.emit(jm9Var, constraintsSizeResolver$size$$inlined$mapNotNull$1$2$1) == coroutine_suspended) {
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
