package java8.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
abstract class CompletableFuture$UniCompletion<T, V> extends CompletableFuture$Completion {
    a dep;
    Executor executor;
    a src;

    public CompletableFuture$UniCompletion(Executor executor, a aVar, a aVar2) {
        this.executor = executor;
        this.dep = aVar;
        this.src = aVar2;
    }

    public final boolean claim() {
        Executor executor = this.executor;
        if (compareAndSetForkJoinTaskTag((short) 0, (short) 1)) {
            if (executor == null) {
                return true;
            }
            this.executor = null;
            executor.execute(this);
        }
        return false;
    }

    @Override // java8.util.concurrent.CompletableFuture$Completion
    public final boolean isLive() {
        return this.dep != null;
    }
}
