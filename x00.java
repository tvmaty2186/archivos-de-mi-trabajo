package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class x00 extends Thread {
    public final /* synthetic */ int a = 0;

    public /* synthetic */ x00(String str) {
        super(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                break;
            default:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                a10.Companion.getClass();
                ReentrantLock reentrantLock = a10.lock;
                reentrantLock.lock();
                try {
                    a10 a10VarA = w00.a();
                    if (a10VarA == a10.head) {
                        a10.head = null;
                        return;
                    }
                    Unit unit = Unit.a;
                    reentrantLock.unlock();
                    if (a10VarA != null) {
                        a10VarA.timedOut();
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ x00(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
