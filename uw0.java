package defpackage;

import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class uw0 implements ar1 {
    public final /* synthetic */ zz0 a;

    public uw0(zz0 zz0Var) {
        this.a = zz0Var;
    }

    @Override // defpackage.ar1
    public final Object a(b8a b8aVar) throws DispatchException {
        boolean zF = b8aVar.f();
        zz0 zz0Var = this.a;
        if (zF) {
            Exception excC = b8aVar.c();
            if (excC == null) {
                excC = new RuntimeException("RN task faulted");
            }
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(excC)));
        } else if (!b8aVar.e()) {
            px8 px8Var2 = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(b8aVar.d()));
        } else if (zz0Var.t() instanceof g67) {
            zz0Var.a(null);
        }
        return Unit.a;
    }
}
