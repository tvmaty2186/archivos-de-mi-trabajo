package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s26 extends FutureTask {
    public final /* synthetic */ int a = 0;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s26(v00 v00Var, wv2 wv2Var) {
        super(wv2Var);
        this.b = v00Var;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        switch (this.a) {
            case 0:
                try {
                    if (!isCancelled()) {
                        try {
                            ((t26) this.b).d((r26) get());
                        } catch (InterruptedException | ExecutionException e) {
                            ((t26) this.b).d(new r26(e));
                        }
                        break;
                    }
                    return;
                } finally {
                    this.b = null;
                }
            default:
                v00 v00Var = (v00) this.b;
                AtomicBoolean atomicBoolean = v00Var.d;
                try {
                    Object obj = get();
                    if (atomicBoolean.get()) {
                        return;
                    }
                    v00Var.c(obj);
                    return;
                } catch (InterruptedException unused) {
                    return;
                } catch (CancellationException unused2) {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    v00Var.c(null);
                    return;
                } catch (ExecutionException e2) {
                    x7c.o("An error occurred while executing doInBackground()", e2.getCause());
                    return;
                } catch (Throwable th) {
                    x7c.o("An error occurred while executing doInBackground()", th);
                    return;
                }
        }
    }

    public /* synthetic */ s26(Callable callable) {
        super(callable);
    }
}
