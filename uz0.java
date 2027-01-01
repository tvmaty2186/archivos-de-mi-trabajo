package defpackage;

import io.bidmachine.ExpirationHandler;
import io.bidmachine.k;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class uz0 implements Runnable {
    public final AtomicBoolean a = new AtomicBoolean(false);

    @Override // java.lang.Runnable
    public final void run() {
        ExpirationHandler.Listener listener;
        if (this.a.get() || (listener = (ExpirationHandler.Listener) ((k) this).b.get()) == null) {
            return;
        }
        listener.onExpired();
    }
}
