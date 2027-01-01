package kotlinx.coroutines;

import defpackage.ki1;
import defpackage.ni5;
import defpackage.pa9;
import defpackage.sj1;
import defpackage.u44;
import defpackage.yw4;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class JobSupport$onAwaitInternal$1 extends FunctionReferenceImpl implements u44 {
    public static final JobSupport$onAwaitInternal$1 INSTANCE = new JobSupport$onAwaitInternal$1();

    public JobSupport$onAwaitInternal$1() {
        super(3, d.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    public final void invoke(d dVar, pa9 pa9Var, Object obj) {
        Object objV;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.a;
        do {
            objV = dVar.V();
            if (!(objV instanceof yw4)) {
                if (!(objV instanceof sj1)) {
                    objV = ki1.R(objV);
                }
                ((kotlinx.coroutines.selects.a) pa9Var).e = objV;
                return;
            }
        } while (dVar.r0(objV) < 0);
        ((kotlinx.coroutines.selects.a) pa9Var).c = c.g(dVar, new ni5(dVar, pa9Var));
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((d) obj, (pa9) obj2, obj3);
        return Unit.a;
    }
}
