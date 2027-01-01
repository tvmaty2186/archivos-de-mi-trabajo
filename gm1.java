package defpackage;

import com.mbridge.msdk.config.component.asy.a;
import java.io.Serializable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gm1 implements ThreadFactory {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ gm1(int i2, Serializable serializable) {
        this.a = i2;
        this.b = serializable;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i2 = this.a;
        Serializable serializable = this.b;
        switch (i2) {
            case 0:
                Thread thread = new Thread(runnable, (String) serializable);
                thread.setPriority(10);
                return thread;
            case 1:
                String str = (String) serializable;
                str.getClass();
                StringBuilder sbM = do3.m(str, '-');
                sbM.append(System.nanoTime());
                Thread thread2 = new Thread(runnable, sbM.toString());
                thread2.setDaemon(true);
                return thread2;
            case 2:
                return new Thread(runnable, (String) serializable);
            case 3:
                return new Thread(runnable, (String) serializable);
            default:
                return a.a((AtomicInteger) serializable, runnable);
        }
    }
}
