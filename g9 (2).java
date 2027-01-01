package io.adjoe.core.net;

import io.adjoe.executor.JoExecutor;
import io.adjoe.executor.JoExecutorScope;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class g9 {
    public static final Lazy a = kotlin.a.b(f9.a);

    public static final void a(Function0 function0) {
        function0.getClass();
        ((JoExecutorScope) a.getValue()).io(function0);
    }

    public static final JoExecutor a() {
        return ((JoExecutorScope) a.getValue()).io;
    }
}
