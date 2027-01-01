package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class cw8 implements a88 {
    public final Executor a;
    public final ah6 b;
    public final a88 c;
    public final boolean d;
    public final gu4 e;

    public cw8(ExecutorService executorService, ah6 ah6Var, a88 a88Var, boolean z, gu4 gu4Var) {
        executorService.getClass();
        this.a = executorService;
        ah6Var.getClass();
        this.b = ah6Var;
        this.c = a88Var;
        gu4Var.getClass();
        this.e = gu4Var;
        this.d = z;
    }

    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        this.c.b(new bw8(this, jd0Var, og0Var, this.d, this.e), og0Var);
    }
}
