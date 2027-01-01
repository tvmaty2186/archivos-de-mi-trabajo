package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogcatLoggerKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d7 extends Lambda implements Function0 {
    public static final d7 a = new d7();

    public d7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        JoeLogger joeLogger = new JoeLogger(null, null, ((JoExecutorScope) g9.a.getValue()).cpu, 3, null);
        LogcatLoggerKt.withLogCatLogging(joeLogger, f7.a.getLabel(), c7.a);
        return joeLogger;
    }
}
