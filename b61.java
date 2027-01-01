package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b61 extends fi5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zz0 f319h;

    public b61(zz0 zz0Var) {
        this.f319h = zz0Var;
    }

    @Override // defpackage.fi5
    public final boolean p() {
        return true;
    }

    @Override // defpackage.fi5
    public final void q(Throwable th) throws DispatchException {
        boolean zN;
        d dVarN = n();
        zz0 zz0Var = this.f319h;
        Throwable thO = zz0Var.o(dVarN);
        if (zz0Var.A()) {
            Continuation continuation = zz0Var.d;
            continuation.getClass();
            zN = ((kw2) continuation).n(thO);
        } else {
            zN = false;
        }
        if (zN) {
            return;
        }
        zz0Var.a(thO);
        if (zz0Var.A()) {
            return;
        }
        zz0Var.m();
    }
}
