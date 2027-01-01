package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f9 extends Lambda implements Function0 {
    public static final f9 a = new f9();

    public f9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return JoExecutorScope.Companion.create$default(JoExecutorScope.INSTANCE, "io.adjoe.playtime.EXEC", 0, e9.a, 2, null);
    }
}
