package defpackage;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class fca implements a88 {
    public final cw8 a;
    public int b;
    public final ConcurrentLinkedQueue c;
    public final Executor d;

    public fca(ExecutorService executorService, cw8 cw8Var) {
        executorService.getClass();
        this.d = executorService;
        this.a = cw8Var;
        this.c = new ConcurrentLinkedQueue();
        this.b = 0;
    }

    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        boolean z;
        og0Var.c.a(og0Var, "ThrottlingProducer");
        synchronized (this) {
            try {
                int i2 = this.b;
                z = true;
                if (i2 >= 5) {
                    this.c.add(Pair.create(jd0Var, og0Var));
                } else {
                    this.b = i2 + 1;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        og0Var.c.c(og0Var, "ThrottlingProducer", null);
        this.a.b(new eca(this, jd0Var), og0Var);
    }
}
