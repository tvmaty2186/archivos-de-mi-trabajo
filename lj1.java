package defpackage;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class lj1 extends l0 implements BiFunction {
    public final CompletableFuture f;

    public lj1(CoroutineContext coroutineContext, CompletableFuture completableFuture) {
        super(coroutineContext, true);
        this.f = completableFuture;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        h(null);
        return Unit.a;
    }

    @Override // defpackage.l0
    public final void x0(boolean z, Throwable th) {
        this.f.completeExceptionally(th);
    }

    @Override // defpackage.l0
    public final void y0(Object obj) {
        this.f.complete(obj);
    }
}
