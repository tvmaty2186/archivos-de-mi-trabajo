package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yb3 implements a1a, gc8 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public yb3(Executor executor) {
        this.c = executor;
    }

    public final synchronized void a(Executor executor, ic3 ic3Var) {
        try {
            executor.getClass();
            if (!this.a.containsKey(d12.class)) {
                this.a.put(d12.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(d12.class)).put(ic3Var, executor);
        } catch (Throwable th) {
            throw th;
        }
    }
}
