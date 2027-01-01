package androidx.lifecycle;

import defpackage.abc;
import defpackage.m55;
import defpackage.qr5;
import defpackage.zg0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final Object a(qr5 qr5Var, Lifecycle$State lifecycle$State, Function2 function2, Continuation continuation) {
        if (lifecycle$State == Lifecycle$State.INITIALIZED) {
            zg0.p("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
            return null;
        }
        if (qr5Var.b() == Lifecycle$State.DESTROYED) {
            return Unit.a;
        }
        Object objV = abc.v(new RepeatOnLifecycleKt$repeatOnLifecycle$3(qr5Var, lifecycle$State, function2, null), continuation);
        return objV == m55.getCOROUTINE_SUSPENDED() ? objV : Unit.a;
    }
}
