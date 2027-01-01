package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class aj1 extends d implements zi1 {
    public aj1() {
        super(true);
        a0(null);
    }

    @Override // defpackage.mc2
    public final Object m(Continuation continuation) {
        Object objA = A(continuation);
        m55.getCOROUTINE_SUSPENDED();
        return objA;
    }

    public final boolean x0(Throwable th) {
        return e0(new sj1(th));
    }
}
