package defpackage;

import com.opensource.svgaplayer.c;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v29 implements ThreadFactory {
    public static final v29 b = new v29(0);
    public final /* synthetic */ int a;

    public /* synthetic */ v29(int i2) {
        this.a = i2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                return new Thread(runnable, "SVGAParser-Thread-" + c.c.getAndIncrement());
            case 1:
                return new Thread(new b6(runnable, 0), "glide-active-resources");
            case 2:
                Thread thread = new Thread(runnable);
                thread.setDaemon(true);
                thread.setName("CompletableFutureDelayScheduler");
                return thread;
            case 3:
                return new j94(runnable);
            default:
                return new bv8(runnable);
        }
    }
}
