package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class h3a implements Runnable, qz0 {
    public final AtomicBoolean a = new AtomicBoolean(false);

    @Override // defpackage.qz0
    public final void a(boolean z) {
        this.a.set(z);
    }

    public abstract Object c(CoroutineContext coroutineContext, ContinuationImpl continuationImpl);

    @Override // java.lang.Runnable
    public final void run() {
    }
}
