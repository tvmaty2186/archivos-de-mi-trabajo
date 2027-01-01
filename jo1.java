package defpackage;

import androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3;
import androidx.work.impl.workers.a;
import defpackage.uo1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.internal.g;
import kotlinx.coroutines.flow.u;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jo1 implements gr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jo1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) throws Throwable {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Object objCollect = ((bs3) obj).collect(new a(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            case 1:
                Object objEmit = ir3Var.emit(obj, continuation);
                return objEmit == m55.getCOROUTINE_SUSPENDED() ? objEmit : Unit.a;
            case 2:
                Object objCollect2 = ((es3) obj).collect(new u(ir3Var), continuation);
                return objCollect2 == m55.getCOROUTINE_SUSPENDED() ? objCollect2 : Unit.a;
            default:
                final gr3[] gr3VarArr = (gr3[]) obj;
                Object objA = g.a(gr3VarArr, new Function0<uo1[]>() { // from class: androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @Nullable
                    public final uo1[] invoke() {
                        return new uo1[gr3VarArr.length];
                    }
                }, new WorkConstraintsTracker$track$$inlined$combine$1$3(null), ir3Var, continuation);
                return objA == m55.getCOROUTINE_SUSPENDED() ? objA : Unit.a;
        }
    }
}
