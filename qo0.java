package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class qo0 implements Executor {
    public static qo0 c;
    public final /* synthetic */ int a;
    public Object b;

    public qo0(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                int iAvailableProcessors = Runtime.getRuntime().availableProcessors() * 2;
                this.b = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 0L, TimeUnit.MICROSECONDS, new LinkedBlockingQueue());
                break;
        }
    }

    public static qo0 b() {
        if (c == null) {
            c = new qo0(1);
        }
        return c;
    }

    public void a() {
        ThreadLocal threadLocal = (ThreadLocal) this.b;
        Integer num = (Integer) threadLocal.get();
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() - 1;
        if (iIntValue == 0) {
            threadLocal.remove();
        } else {
            threadLocal.set(Integer.valueOf(iIntValue));
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                ThreadLocal threadLocal = (ThreadLocal) this.b;
                Integer num = (Integer) threadLocal.get();
                if (num == null) {
                    num = 0;
                }
                int iIntValue = num.intValue() + 1;
                threadLocal.set(Integer.valueOf(iIntValue));
                try {
                    if (iIntValue <= 15) {
                        runnable.run();
                    } else {
                        ro0.d.a.execute(runnable);
                    }
                    a();
                    return;
                } catch (Throwable th) {
                    a();
                    throw th;
                }
            case 1:
                ((ThreadPoolExecutor) this.b).execute(runnable);
                return;
            default:
                ((bfc) this.b).zzl().R(runnable);
                return;
        }
    }

    public qo0(bfc bfcVar) {
        this.a = 2;
        this.b = bfcVar;
    }
}
