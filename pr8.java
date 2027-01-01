package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pr8 implements Executor {
    public final /* synthetic */ Executor a;
    public final /* synthetic */ kd4 b;

    public pr8(ExecutorService executorService, kd4 kd4Var) {
        this.a = executorService;
        this.b = kd4Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
