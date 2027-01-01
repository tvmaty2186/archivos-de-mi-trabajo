package defpackage;

import kotlin.Unit;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class sj9 implements dx2 {
    public final b0 a;
    public final long b;
    public final Object c;
    public final zz0 d;

    public sj9(b0 b0Var, long j, Object obj, zz0 zz0Var) {
        this.a = b0Var;
        this.b = j;
        this.c = obj;
        this.d = zz0Var;
    }

    @Override // defpackage.dx2
    public final void dispose() {
        b0 b0Var = this.a;
        synchronized (b0Var) {
            if (this.b < b0Var.o()) {
                return;
            }
            Object[] objArr = b0Var.f3514h;
            objArr.getClass();
            long j = this.b;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            e94.h(objArr, j, e94.g);
            b0Var.j();
            Unit unit = Unit.a;
        }
    }
}
