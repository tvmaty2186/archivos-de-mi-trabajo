package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ya1 implements AutoCloseable, ws1 {
    public final CoroutineContext a;

    public ya1(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.a = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        c.c(this.a);
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getB() {
        return this.a;
    }
}
