package defpackage;

import java.io.Serializable;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ce3 implements ThreadFactory {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ ce3(int i2, Serializable serializable) {
        this.a = i2;
        this.b = serializable;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i2 = this.a;
        Serializable serializable = this.b;
        switch (i2) {
            case 0:
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(new be3(runnable, 0));
                threadNewThread.setName("awaitEvenIfOnMainThread task continuation executor" + ((AtomicLong) serializable).getAndIncrement());
                return threadNewThread;
            default:
                Thread thread = new Thread(runnable, (String) serializable);
                thread.setDaemon(false);
                return thread;
        }
    }
}
