package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class uj9 extends b3 {
    public long a;
    public zz0 b;

    @Override // defpackage.b3
    public final boolean a(a3 a3Var) {
        b0 b0Var = (b0) a3Var;
        if (this.a >= 0) {
            return false;
        }
        long j = b0Var.f3515i;
        if (j < b0Var.j) {
            b0Var.j = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.b3
    public final Continuation[] b(a3 a3Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((b0) a3Var).u(j);
    }
}
