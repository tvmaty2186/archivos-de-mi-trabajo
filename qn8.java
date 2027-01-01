package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.newleaf.app.android.victor.hook.thread.ProxeyThread;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qn8 extends Thread {
    public final ProxeyThread a;
    public Thread b;
    public boolean c;

    public qn8(ProxeyThread proxeyThread) {
        this.a = proxeyThread;
    }

    @Override // java.lang.Thread
    public final void interrupt() {
        Thread thread = this.b;
        if (thread != null) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Thread
    public final boolean isInterrupted() {
        Thread thread = this.b;
        if (thread != null) {
            return thread.isInterrupted();
        }
        return true;
    }

    @Override // java.lang.Thread
    public final void start() {
        if (this.c) {
            return;
        }
        this.c = true;
        db2 db2Var = i2a.a;
        yz7 yz7Var = new yz7(this, 9);
        int priority = this.a.getPriority();
        if (Intrinsics.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            try {
                ((Handler) i2a.b.getValue()).post(new rz9(yz7Var, priority));
            } catch (Exception unused) {
                i2a.a.getClass();
                db2.c.execute(yz7Var);
            }
        }
    }
}
