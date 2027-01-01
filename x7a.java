package defpackage;

import bolts.ExecutorException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class x7a implements br1 {
    public final /* synthetic */ iy4 a;
    public final /* synthetic */ br1 b;
    public final /* synthetic */ Executor c;

    public x7a(iy4 iy4Var, br1 br1Var, Executor executor) {
        this.a = iy4Var;
        this.b = br1Var;
        this.c = executor;
    }

    @Override // defpackage.br1
    public final void a(d8a d8aVar) {
        iy4 iy4Var = this.a;
        br1 br1Var = this.b;
        try {
            this.c.execute(new ky0(iy4Var, 13, br1Var, d8aVar));
        } catch (Exception e) {
            iy4Var.h0(new ExecutorException(e));
        }
    }
}
