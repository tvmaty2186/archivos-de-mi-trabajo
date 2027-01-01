package defpackage;

import io.bidmachine.util.taskmanager.coroutine.a;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class x07 extends a {
    /* JADX WARN: Illegal instructions before constructor call */
    public x07() {
        CoroutineContext coroutineContextPlus = new ss1("NetworkTaskManager").plus(rv.b());
        pa2 pa2Var = ow2.a;
        super(coroutineContextPlus.plus(u82.b));
    }
}
