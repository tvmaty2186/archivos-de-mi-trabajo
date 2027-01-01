package defpackage;

import com.android.billingclient.api.a;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class z68 implements ThreadFactory {
    public final /* synthetic */ int a;
    public final AtomicInteger b;
    public final Object c;

    public z68(a aVar) {
        this.a = 1;
        this.c = Executors.defaultThreadFactory();
        this.b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i2 = this.a;
        Object obj = this.c;
        AtomicInteger atomicInteger = this.b;
        switch (i2) {
            case 0:
                runnable.getClass();
                return new Thread(new y68(this, runnable), do3.e(atomicInteger.getAndIncrement(), (String) obj, "-"));
            default:
                Thread threadNewThread = ((ThreadFactory) obj).newThread(runnable);
                threadNewThread.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
                return threadNewThread;
        }
    }

    public z68(String str) {
        this.a = 0;
        this.c = str;
        this.b = new AtomicInteger(1);
    }
}
